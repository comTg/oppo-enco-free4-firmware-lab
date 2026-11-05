#!/usr/bin/env python3
"""Read-only local integrity/container verification. No ADB, Bluetooth or network."""
from pathlib import Path
import argparse, hashlib, json, lzma, re, struct, zlib
ROOT=Path(__file__).resolve().parents[1]
PREFIX=b'CRC32_OF_IMAGE=0x'
def digest(data):return hashlib.sha256(data).hexdigest()
def crc(data):
    marker=data.rfind(PREFIX)
    if marker<0:raise ValueError('Missing CRC field')
    at=marker+len(PREFIX);value=data[at:at+8]
    if not re.fullmatch(rb'[0-9A-Fa-f]{8}',value):raise ValueError('Invalid CRC value')
    expected=zlib.crc32(data[:at]);assert int(value,16)==expected,'CRC mismatch'
    return f'{expected:08X}'
def metadata(data):
    # A real version line, not the earlier NUL-terminated search-key/template.
    versions=re.findall(rb'\nSW_VER=([0-9]+)\n',data)
    assert len(versions)==1,'Ambiguous real software version'
    return versions[0].decode()
def firmware(ota_path,raw_path=None):
    ota=Path(ota_path).read_bytes();assert ota[:4]==b'\xff'*4,'Wrong OTA header'
    outer_crc=crc(ota);at=4;parts=[];sizes=[]
    for i in range(18):
        size=struct.unpack_from('>I',ota,at)[0];at+=4
        assert 0<size<=len(ota)-at,'Invalid declared stream length'
        decoder=lzma.LZMADecompressor(format=lzma.FORMAT_ALONE,memlimit=256*1024*1024)
        part=decoder.decompress(ota[at:at+size],max_length=131073)
        assert decoder.eof and not decoder.unused_data,'Stream boundary mismatch'
        assert len(part)==(131072 if i<17 else 99284),'Unexpected decoded size'
        parts.append(part);sizes.append(size);at+=size
    assert ota[at:].startswith(PREFIX),'Unexpected container tail'
    raw=b''.join(parts);inner_crc=crc(raw)
    assert metadata(raw)==metadata(ota[at:]),'Inner/outer version mismatch'
    assert b'\nPID=0x068C10\n' in raw and b'\nPID=0x068C10\n' in ota[at:]
    if raw_path:assert raw==Path(raw_path).read_bytes(),'Decoded bytes differ from saved program'
    return {'ota':str(ota_path),'bytes':len(ota),'sha256':digest(ota),'program_sha256':digest(raw),
      'software_version':metadata(raw),'streams':18,'inner_crc':inner_crc,'outer_crc':outer_crc}
# Third-party APKs are not committed to Git (reference/apps/README.md); verify them only when present locally.
def not_distributed(relative):return relative.startswith('reference/apps/') and relative.endswith('.apk')
def verify_manifest():
    path=ROOT/'SHA256SUMS.txt';count=0;skipped=[]
    for line in path.read_text().splitlines():
        expected,relative=line.split('  ',1);target=(ROOT/relative).resolve()
        assert ROOT in target.parents,'Manifest path outside archive'
        if not target.is_file() and not_distributed(relative):skipped.append(relative);continue
        assert target.is_file(),'Missing archived file: '+relative
        assert digest(target.read_bytes())==expected,'Hash mismatch: '+relative
        count+=1
    return count,skipped
def main():
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--skip-manifest',action='store_true');p.add_argument('--ota',type=Path);p.add_argument('--program',type=Path);a=p.parse_args()
    if a.ota:print(json.dumps(firmware(a.ota,a.program),ensure_ascii=False,indent=2));return
    result={'scope':'offline only; no device operations','manifest_files_checked':0,'manifest_skipped_not_distributed':[],'firmware':[]}
    if not a.skip_manifest:result['manifest_files_checked'],result['manifest_skipped_not_distributed']=verify_manifest()
    for item in json.loads((ROOT/'config/artifacts.json').read_text())['firmware']:
        result['firmware'].append(firmware(ROOT/item['ota'],ROOT/item['program']))
    state=json.loads((ROOT/'CURRENT_STATE.json').read_text())
    final=next(x for x in result['firmware'] if x['software_version']==str(state['advertised_version']))
    assert final['sha256']==state['candidate_sha256']
    print(json.dumps(result,ensure_ascii=False,indent=2))
if __name__=='__main__':main()
