#!/usr/bin/env python3
"""Read-only B139 review. No builder imports, writes to firmware, sockets or devices."""
from pathlib import Path
import argparse
import hashlib
import json
import lzma
import re
import struct
import sys
from datetime import datetime, timezone

ROOT = Path(__file__).resolve().parents[3]
ANALYSIS = ROOT / "work/headset-analysis"
OUTPUT = ANALYSIS / "version139-review"
IDENTITIES = {
    "original_ota": (ANALYSIS / "1_all_123_0.bin", 1312151,
        "d734479e28d6a7cb040dd3e464c778debd5833fc28ea313f28b228ca1db14197"),
    "original_program": (ANALYSIS / "firmware123-program.bin", 2327508,
        "6b4b4a616f2b39ec2ce24640bd969009a54b8d61a2bd69d08e7fa715fb92bb69"),
    "b123_ota": (ANALYSIS / "patch123/built-candidates/OFFLINE_ONLY_B.ota.bin", 1312155,
        "b600c26e991816448ccc97b02a72e0ce70d11a198c6b6954b214a9ab85c8497e"),
    "b123_program": (ANALYSIS / "patch123/built-candidates/OFFLINE_ONLY_B.program.bin", 2327508,
        "2e378eb7e0577d64df9e97bd034d105d1dd3a06446b8ef24dace14a8cb2a9751"),
}
EDITS = [
    ("specified_mode_timer", 0xD3ECC, bytes.fromhex("40f2dc50"), bytes.fromhex("4ff4fa70")),
    ("cycle_status_timer", 0xD3724, bytes.fromhex("40f2dc50"), bytes.fromhex("4ff4fa70")),
    ("prompt_7_12_retry", 0xD351C, bytes.fromhex("80b1"), bytes.fromhex("00bf")),
]
PROTECTED = [
    ("anc_switch_mode_impl", 0xED6FC, 0xEE07C,
     "e5f514d987ad3932f725ddfe9e3a152d1468e387f925fc44e0342cb7f8b8fe23"),
    ("anc_fadein", 0xEF048, 0xEF100,
     "14bc38992ab2908632e44df5447027f381ce59b833d60b268d9208a37fd610b5"),
    ("anc_fadeout", 0xEF11C, 0xEF1C0,
     "63e44a41bbc4bbea36458c868d0041b6fe2ead769d2769390c54a106a5467638"),
    ("apply_state_cleanup", 0xD351E, 0xD353E,
     "c11135eb82509fb5e2379b15480ca1e536cee15dd28c085d36419d7b497ce13a"),
    ("prompt_0x33_retry", 0xD3564, 0xD3576,
     "68cf243cf33ebe375aa3831c9e4454342671ae8b18505c804a2817b855617c9c"),
]
CRC_RX = re.compile(rb"CRC32_OF_IMAGE=0x([0-9A-F]{8})\n")
VERSION_RX = re.compile(rb"(?:^|\n)SW_VER=([0-9]{3})\n")
LZMA_HEADER = bytes.fromhex("5d00000004ffffffffffffffff")

def need(condition, detail):
    if not condition:
        raise ValueError(detail)

def sha(data):
    return hashlib.sha256(data).hexdigest()

def identity(path, data):
    return {"path": str(path), "bytes": len(data), "sha256": sha(data)}

# Independent CRC implementation: generate the reflected polynomial table by
# bit operations. Neither zlib/binascii nor the builder's CRC helpers are used.
def crc32(data):
    table = []
    for value in range(256):
        remainder = value
        for _ in range(8):
            remainder = (remainder >> 1) ^ (0xEDB88320 if remainder & 1 else 0)
        table.append(remainder)
    state = 0xFFFFFFFF
    for value in data:
        state = (state >> 8) ^ table[(state ^ value) & 0xFF]
    return state ^ 0xFFFFFFFF

def metadata(data, label, expected_version, outer=False, tail_start=None):
    if outer:
        need(tail_start is not None, label+": missing stream boundary")
        start = tail_start
        region = data[start:]
        need(region.startswith(b"CRC32_OF_IMAGE=0x"), label+": unexpected bytes after 18 streams")
        region.decode("ascii")
    else:
        start = data.rfind(b"\nCHIP=best1502p\nKERNEL=RTX5\n")
        need(start > len(data)-2048, label+": actual program metadata not near EOF")
        region = data[start:]
    versions = list(VERSION_RX.finditer(region))
    need(len(versions) == 1, label+": real metadata must contain exactly one numeric SW_VER")
    version = versions[0]
    need(version.group(1).decode() == expected_version, label+": unexpected SW_VER")
    crc_fields = list(CRC_RX.finditer(region))
    need(len(crc_fields) == 1, label+": metadata must contain one concrete CRC32 value")
    crc = crc_fields[0]
    absolute_value = start + crc.start(1)
    stored = int(crc.group(1),16)
    calculated = crc32(memoryview(data)[:absolute_value])
    need(stored == calculated, label+": CRC32 mismatch")
    need(region.count(b"PID=0x068C10\n") == 1, label+": PID mismatch")
    for item in [b"CHIP=best1502p\n",b"KERNEL=RTX5\n",b"HW_VER=002\n",
                 b"FLASH_BASE=0x2C000000\n",b"FLASH_NC_BASE=0x28000000\n",
                 b"OTA_CODE_OFFSET=0x18000\n",b"BUILD_DATE=May 16 2025 18:58:34\n",
                 b"REV_INFO=3e46941-dirty:kepler\n"]:
        need(region.count(item)==1,label+": changed identity metadata "+repr(item))
    return {"metadata_start":start,"version":expected_version,
            "version_value_offset":start+version.start(1),
            "crc_value_offset":absolute_value,"stored_crc32":f"{stored:08X}",
            "calculated_crc32":f"{calculated:08X}","crc_matches":True,
            "crc_coverage":"[0, crc_value_offset), including ASCII 0x prefix; excludes value and following bytes"}

def container(data, label):
    need(data[:4]==b"\xff"*4,label+": legacy magic changed")
    cursor = 4
    chunks = []
    raw_parts = []
    compressed_parts = []
    for index in range(18):
        need(cursor+17<=len(data),label+": missing chunk "+str(index))
        declared = struct.unpack_from(">I",data,cursor)[0]
        need(data[cursor+4:cursor+17]==LZMA_HEADER,label+": LZMA properties changed")
        # Deliberately detect EOS without trusting the declared frame length.
        decoder = lzma.LZMADecompressor(format=lzma.FORMAT_ALONE, memlimit=128*1024*1024)
        expected_raw = 131072 if index<17 else 99284
        raw = decoder.decompress(data[cursor+4:], max_length=expected_raw+1)
        need(decoder.eof,label+": LZMA stream lacks EOS")
        consumed = len(data)-cursor-4-len(decoder.unused_data)
        need(consumed==declared,label+": declared size differs from independently found EOS")
        need(len(raw)==expected_raw,label+": unexpected expanded chunk length")
        encoded = data[cursor+4:cursor+4+consumed]
        chunks.append({"index":index,"length_field_offset":cursor,"declared_compressed_bytes":declared,
                       "independent_stream_bytes":consumed,"raw_bytes":len(raw),
                       "compressed_sha256":sha(encoded),"raw_sha256":sha(raw)})
        compressed_parts.append(encoded)
        raw_parts.append(raw)
        cursor += 4+consumed
    raw = b"".join(raw_parts)
    need(len(raw)==2327508,label+": program total length changed")
    need(data[cursor:].startswith(b"CRC32_OF_IMAGE=0x"),label+": extra/missing stream or unexpected tail")
    return {"tail_start":cursor,"chunks":chunks,"raw":raw,"raw_parts":raw_parts,
            "compressed_parts":compressed_parts,"tail":data[cursor:]}

def protected(program):
    result=[]
    for name,lo,hi,expected in PROTECTED:
        actual=sha(program[lo:hi])
        need(actual==expected,"protected region changed: "+name)
        result.append({"name":name,"start":hex(lo),"end_exclusive":hex(hi),"sha256":actual,"unchanged":True})
    return result

def changed_spans(before,after):
    need(len(before)==len(after),"diff input lengths differ")
    spans=[]
    for at,(a,b) in enumerate(zip(before,after)):
        if a!=b:
            if spans and spans[-1][1]==at:spans[-1][1]=at+1
            else:spans.append([at,at+1])
    return [{"start":lo,"start_hex":hex(lo),"end_exclusive":hi,
             "before_hex":before[lo:hi].hex(),"after_hex":after[lo:hi].hex()} for lo,hi in spans]

def restrict_program(base,candidate,base_meta,candidate_meta,allow_version):
    need(len(candidate)==len(base)==2327508,"program length changed")
    need(base_meta["crc_value_offset"]==candidate_meta["crc_value_offset"],"inner CRC field moved")
    need(base_meta["version_value_offset"]==candidate_meta["version_value_offset"],"inner SW_VER field moved")
    restored=bytearray(candidate)
    c=base_meta["crc_value_offset"]
    restored[c:c+8]=base[c:c+8]
    if allow_version:
        v=base_meta["version_value_offset"]
        restored[v:v+3]=base[v:v+3]
    need(bytes(restored)==base,"unapproved program differences outside real version/CRC fields")

def check_b_code(original,b_program,original_meta,b_meta):
    restored=bytearray(b_program)
    reviewed=[]
    for name,at,before,after in EDITS:
        need(original[at:at+len(before)]==before,name+": source instruction mismatch")
        need(b_program[at:at+len(after)]==after,name+": B instruction not preserved")
        restored[at:at+len(before)]=before
        reviewed.append({"name":name,"offset":hex(at),"original":before.hex(),"candidate":after.hex()})
    need(original_meta["crc_value_offset"]==b_meta["crc_value_offset"],"B inner CRC moved")
    c=original_meta["crc_value_offset"]
    restored[c:c+8]=original[c:c+8]
    need(bytes(restored)==original,"B123 contains unapproved changes beyond 3 code edits/inner CRC")
    return reviewed

def public_container(info):
    return {"tail_start":info["tail_start"],"chunk_count":len(info["chunks"]),"chunks":info["chunks"]}

def validate(ota_path,program_path,allow_pending=False):
    report={"created_utc":datetime.now(timezone.utc).isoformat(),
            "method":"Independent read-only parser; EOS-derived chunk boundaries; own reflected CRC; exhaustive byte-difference restoration",
            "imports_builder":False,"device_operations":False,"inputs":{}}
    data={}
    for name,(path,size,digest) in IDENTITIES.items():
        raw=path.read_bytes()
        report["inputs"][name]=identity(path,raw)
        need(len(raw)==size and sha(raw)==digest,"identity guard rejected "+name)
        data[name]=raw
    need(crc32(b"123456789")==0xCBF43926,"independent CRC known vector failed")
    original_c=container(data["original_ota"],"original OTA")
    b_c=container(data["b123_ota"],"B123 OTA")
    need(original_c["raw"]==data["original_program"],"original OTA/program mismatch")
    need(b_c["raw"]==data["b123_program"],"B123 OTA/program mismatch")
    original_m=metadata(data["original_program"],"original program","123")
    b_m=metadata(data["b123_program"],"B123 program","123")
    report["baseline"]={"original_program":original_m,"b123_program":b_m,
        "original_outer":metadata(data["original_ota"],"original OTA","123",True,original_c["tail_start"]),
        "b123_outer":metadata(data["b123_ota"],"B123 OTA","123",True,b_c["tail_start"]),
        "b_edits":check_b_code(data["original_program"],data["b123_program"],original_m,b_m),
        "protected":protected(data["b123_program"]),"all_baseline_checks_passed":True}
    if not ota_path.exists() or not program_path.exists():
        report.update(status="PENDING_CANDIDATE_FILES",candidate_static_passed=False,
                      candidate_ota=str(ota_path),candidate_program=str(program_path))
        need(allow_pending,"candidate files not yet present")
        return report
    ota=ota_path.read_bytes();program=program_path.read_bytes()
    candidate_c=container(ota,"B139 OTA")
    need(candidate_c["raw"]==program,"candidate OTA expansion does not equal program file byte-for-byte")
    m=metadata(program,"B139 program","139")
    outer=metadata(ota,"B139 OTA","139",True,candidate_c["tail_start"])
    restrict_program(data["b123_program"],program,b_m,m,True)
    candidate_protected=protected(program)
    for name,at,before,after in EDITS:
        need(program[at:at+len(after)]==after,"B139 lost B edit "+name)
    raw_changes=[i for i in range(18) if candidate_c["raw_parts"][i]!=b_c["raw_parts"][i]]
    packed_changes=[i for i in range(18) if candidate_c["compressed_parts"][i]!=b_c["compressed_parts"][i]]
    need(raw_changes==[17],"B139 expanded differences extend outside final metadata chunk")
    need(packed_changes==[17],"B139 recompressed/changed chunks outside final chunk")
    tail=bytearray(candidate_c["tail"]);old_tail=b_c["tail"]
    need(len(tail)==len(old_tail),"outer metadata length changed")
    for key,width in [("version_value_offset",3),("crc_value_offset",8)]:
        at=outer[key]-candidate_c["tail_start"]
        old_at=report["baseline"]["b123_outer"][key]-b_c["tail_start"]
        need(at==old_at,"outer field layout changed")
        tail[at:at+width]=old_tail[at:at+width]
    need(bytes(tail)==old_tail,"outer metadata changed beyond real SW_VER/CRC")
    need(ota[:4]==data["b123_ota"][:4],"outer prefix changed")
    report.update(status="OFFLINE_STRUCTURE_REVIEW_PASSED",candidate_static_passed=True,
        candidate={"ota":identity(ota_path,ota),"program":identity(program_path,program),
                   "inner":m,"outer":outer,"container":public_container(candidate_c),
                   "compressed_chunks_changed_from_b123":packed_changes,
                   "expanded_chunks_changed_from_b123":raw_changes,
                   "program_diff_from_b123":changed_spans(data["b123_program"],program),
                   "program_diff_from_original123":changed_spans(data["original_program"],program),
                   "outer_tail_diff_from_b123":changed_spans(old_tail,candidate_c["tail"]),
                   "protected_regions":candidate_protected,
                   "B_code_edits_preserved":True,"metadata_139_consistent":True,
                   "unapproved_program_differences":False,"ota_expansion_equals_program":True},
        official_139=False,vendor_signature_verified=False,installability_verified=False,
        running_firmware_verified=False,recovery_verified=False,acoustic_effect_verified=False)
    return report

def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--ota",type=Path,default=ROOT/"outputs/enco-free4-B139-trial/candidates/EXPERIMENTAL_B139.ota.bin")
    parser.add_argument("--program",type=Path,default=ROOT/"outputs/enco-free4-B139-trial/candidates/EXPERIMENTAL_B139.program.bin")
    parser.add_argument("--allow-pending",action="store_true")
    parser.add_argument("--report",type=Path,default=OUTPUT/"independent-review.json")
    args=parser.parse_args()
    try:
        report=validate(args.ota,args.program,args.allow_pending)
        code=0
    except Exception as ex:
        report={"created_utc":datetime.now(timezone.utc).isoformat(),"status":"REJECTED",
                "candidate_static_passed":False,"reason":str(ex),"device_operations":False}
        code=1
    args.report.parent.mkdir(parents=True,exist_ok=True)
    args.report.write_text(json.dumps(report,ensure_ascii=False,indent=2)+"\n")
    print(json.dumps({k:report[k] for k in ["status","candidate_static_passed","reason"] if k in report},ensure_ascii=False))
    return code

if __name__=="__main__":
    sys.exit(main())
