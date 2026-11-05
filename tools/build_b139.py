#!/usr/bin/env python3
"""Make a SHA-bound B123 copy labelled139. Offline only; no device IO."""
import argparse, hashlib, json, lzma, pathlib, re, struct, zlib

B_OTA_SHA='b600c26e991816448ccc97b02a72e0ce70d11a198c6b6954b214a9ab85c8497e'
B_RAW_SHA='2e378eb7e0577d64df9e97bd034d105d1dd3a06446b8ef24dace14a8cb2a9751'
CRC=b'CRC32_OF_IMAGE=0x'
OLD=b'\nSW_VER=123\n'
NEW=b'\nSW_VER=139\n'
def sha(b):return hashlib.sha256(b).hexdigest()
def crc_info(b):
    p=b.rfind(CRC)+len(CRC)
    if p<len(CRC) or not re.fullmatch(rb'[0-9A-Fa-f]{8}',b[p:p+8]):raise ValueError('Missing real CRC')
    return {'offset':p,'stored':int(b[p:p+8],16),'calculated':zlib.crc32(b[:p])}
def crc_valid(b):
    x=crc_info(b)
    if x['stored']!=x['calculated']:raise ValueError('CRC mismatch')
def fix_crc(b):
    x=crc_info(b);p=x['offset'];out=b[:p]+f"{x['calculated']:08X}".encode()+b[p+8:];crc_valid(out);return out
def decode(b):
    if b[:4]!=b'\xff'*4:raise ValueError('Wrong container header')
    crc_valid(b);p=4;parts=[];records=[]
    for i in range(18):
        size=struct.unpack_from('>I',b,p)[0];start=p;p+=4
        if not 0<size<=len(b)-p:raise ValueError('Invalid compressed span')
        compressed=b[p:p+size];d=lzma.LZMADecompressor(format=lzma.FORMAT_ALONE,memlimit=256*1024*1024)
        raw=d.decompress(compressed,max_length=131073)
        if not d.eof or d.unused_data or len(raw)!=(131072 if i<17 else 99284):raise ValueError('Bad stream')
        parts.append(raw);records.append((start,compressed,raw));p+=size
    if not b[p:].startswith(CRC):raise ValueError('Missing final trailer')
    raw=b''.join(parts);crc_valid(raw)
    return raw,records,b[p:]
def change_version(b):
    if b.count(OLD)!=1 or NEW in b:raise ValueError('Ambiguous version field')
    offset=b.index(OLD)+len(b'\nSW_VER=')
    changed=b[:offset]+b'139'+b[offset+3:]
    return changed,offset
def build(source,destination,spec_file):
    data=source.read_bytes()
    if sha(data)!=B_OTA_SHA:raise ValueError('Input is not the verified B123 OTA')
    raw,records,trailer=decode(data)
    if sha(raw)!=B_RAW_SHA:raise ValueError('B123 program hash mismatch')
    modified,version_at=change_version(raw);modified=fix_crc(modified)
    meta,outer_version_at=change_version(trailer)
    spec=json.loads(spec_file.read_text())
    for edit in spec['edits']:
        at=edit['raw_offset'];expected=bytes.fromhex(edit['replacement_hex'])
        if modified[at:at+len(expected)]!=expected:raise ValueError('B code changed: '+edit['id'])
    for name,r in spec['protected_regions'].items():
        start,end=int(r['start_raw'],16),int(r['end_raw_exclusive'],16)
        if sha(modified[start:end])!=r['sha256']:raise ValueError('Protected region changed: '+name)
    allowed=set(range(version_at,version_at+3))|set(range(crc_info(raw)['offset'],crc_info(raw)['offset']+8))
    delta=[i for i,(a,b) in enumerate(zip(raw,modified)) if a!=b]
    if len(raw)!=len(modified) or not set(delta)<=allowed:raise ValueError('Unapproved raw diff')
    pieces=[b'\xff'*4];recompressed=[];raw_at=0
    for i,(_,compressed,before) in enumerate(records):
        after=modified[raw_at:raw_at+len(before)];raw_at+=len(before)
        if before!=after:
            fresh=lzma.compress(after,format=lzma.FORMAT_ALONE,filters=[{'id':lzma.FILTER_LZMA1,'dict_size':64*1024*1024,'lc':3,'lp':0,'pb':2,'mode':lzma.MODE_NORMAL,'nice_len':64,'mf':lzma.MF_BT4}])
            if fresh[:13]!=compressed[:13]:raise ValueError('LZMA header changed')
            compressed=fresh;recompressed.append(i)
        pieces.extend([struct.pack('>I',len(compressed)),compressed])
    pieces.append(meta);packed=fix_crc(b''.join(pieces))
    roundtrip,checked,new_meta=decode(packed)
    if roundtrip!=modified or recompressed!=[17]:raise ValueError('Readback/changed streams mismatch')
    for i in range(17):
        if checked[i][1]!=records[i][1]:raise ValueError('Unchanged stream modified')
    # Trailer CRC and true software-version are the only permitted metadata differences.
    permitted=set(range(len(CRC),len(CRC)+8))|set(range(outer_version_at,outer_version_at+3))
    if len(trailer)!=len(new_meta) or not {i for i,(a,b) in enumerate(zip(trailer,new_meta)) if a!=b}<=permitted:raise ValueError('Other trailer metadata changed')
    if destination.exists():raise ValueError('Output directory must be new')
    destination.mkdir(parents=True)
    (destination/'EXPERIMENTAL_B139.ota.bin').write_bytes(packed)
    (destination/'EXPERIMENTAL_B139.program.bin').write_bytes(modified)
    result={'status':'OFFLINE_VERIFIED_NOT_RUNTIME_VERIFIED','code_base_version':123,'advertised_version':139,
      'official_139_firmware':False,'source_ota_sha256':B_OTA_SHA,'source_program_sha256':B_RAW_SHA,
      'program_bytes':len(modified),'program_sha256':sha(modified),'ota_bytes':len(packed),'ota_sha256':sha(packed),
      'ota_md5':hashlib.md5(packed).hexdigest(),'sync_md5_tail4':hashlib.md5(packed).digest()[-4:].hex(),
      'inner_version_digit_offset':version_at,'outer_version_digit_offset':len(packed)-len(new_meta)+outer_version_at,
      'program_changed_offsets_from_B123':delta,'code_instruction_changes_from_B123':0,
      'program_crc':crc_info(modified),'ota_crc':crc_info(packed),'recompressed_streams':[17],
      'all_17_unchanged_streams_identical':True,'all_B_instruction_edits_preserved':True,
      'all_protected_regions_unchanged':True,'pid_unchanged':'068C10','hw_unchanged':'002',
      'recovery_verified':False,'device_IO_performed_by_builder':False}
    (destination/'build-receipt.json').write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(result,ensure_ascii=False,indent=2))
if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('source_B_ota',type=pathlib.Path);parser.add_argument('new_destination',type=pathlib.Path);parser.add_argument('original_patch_spec',type=pathlib.Path)
    a=parser.parse_args();build(a.source_B_ota,a.new_destination,a.original_patch_spec)
