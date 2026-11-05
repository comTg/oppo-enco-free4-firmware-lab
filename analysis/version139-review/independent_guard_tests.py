#!/usr/bin/env python3
"""In-memory negative controls for the independent validator; no firmware writes."""
import hashlib
import importlib.util
import json
from pathlib import Path
from datetime import datetime, timezone

HERE=Path(__file__).resolve().parent
spec=importlib.util.spec_from_file_location("independent_validator",HERE/"independent_validate_b139.py")
v=importlib.util.module_from_spec(spec)
spec.loader.exec_module(v)
root=v.ROOT
ota_path=root/"outputs/enco-free4-B139-trial/candidates/EXPERIMENTAL_B139.ota.bin"
program_path=root/"outputs/enco-free4-B139-trial/candidates/EXPERIMENTAL_B139.program.bin"
ota=ota_path.read_bytes();program=program_path.read_bytes()
bprogram=v.IDENTITIES["b123_program"][0].read_bytes()
m=v.metadata(program,"candidate","139")
bm=v.metadata(bprogram,"B123","123")
results=[]

def rejected(name,operation):
    try:
        operation()
    except (ValueError,EOFError) as error:
        results.append({"name":name,"rejected":True,"reason":str(error)})
    else:
        raise AssertionError("negative guard accepted "+name)

bad=bytearray(program);bad[0x80000]^=1
rejected("extra program-code difference outside approved fields",
         lambda:v.restrict_program(bprogram,bytes(bad),bm,m,True))
bad_protected=bytearray(program);bad_protected[0xED700]^=1
rejected("protected ANC function corruption",lambda:v.protected(bytes(bad_protected)))
rejected("inner metadata still123",lambda:v.metadata(bprogram,"inner still123","139"))
bad_crc=bytearray(program);bad_crc[m["crc_value_offset"]]=ord("0")
rejected("inner stored CRC tamper",lambda:v.metadata(bytes(bad_crc),"bad inner CRC","139"))
bad_length=bytearray(ota);bad_length[7]^=1
rejected("container declared length differs from LZMA EOS",lambda:v.container(bytes(bad_length),"bad stream length"))
rejected("program truncation",lambda:v.restrict_program(bprogram,program[:-1],bm,m,True))
assert v.crc32(b"123456789")==0xCBF43926
receipt={"created_utc":datetime.now(timezone.utc).isoformat(),"mode":"all corruption is in memory; actual firmware files are not modified",
         "crc_known_vector":"CBF43926","negative_checks":results,
         "candidate_files_unchanged":ota_path.read_bytes()==ota and program_path.read_bytes()==program,
         "validator_sha256":hashlib.sha256((HERE/"independent_validate_b139.py").read_bytes()).hexdigest()}
(HERE/"independent-guard-tests.json").write_text(json.dumps(receipt,ensure_ascii=False,indent=2)+"\n")
print(json.dumps({"negative_checks_passed":len(results),"candidate_files_unchanged":receipt["candidate_files_unchanged"]}))
