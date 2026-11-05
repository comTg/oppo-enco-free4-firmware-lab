#!/usr/bin/env python3
"""Rebuild archived A/B/B139 from archived inputs; no device operations."""
from pathlib import Path
import hashlib,json,subprocess,sys,tempfile
ROOT=Path(__file__).resolve().parents[1]
def run(*args):
    subprocess.run([sys.executable,*map(str,args)],cwd=ROOT,check=True,capture_output=True,text=True)
def sha(p):return hashlib.sha256(p.read_bytes()).hexdigest()
def main():
    scratch=ROOT/'.local';scratch.mkdir(exist_ok=True)
    checks=[]
    with tempfile.TemporaryDirectory(prefix='rebuild-',dir=scratch) as temporary:
        tmp=Path(temporary);ab=tmp/'ab';b139=tmp/'b139';spec=ROOT/'config/patch-spec-123.json'
        run(ROOT/'tools/build_offline_candidates.py',ROOT/'firmware/official-123/1_all_123_0.bin',spec,ab)
        for variant in ['A','B']:
            for kind in ['ota','program']:
                name=f'OFFLINE_ONLY_{variant}.{kind}.bin';expected=ROOT/'firmware/B123'/name
                assert (ab/name).read_bytes()==expected.read_bytes(),name
                checks.append({'file':name,'sha256':sha(expected),'rebuild_byte_identical':True})
        run(ROOT/'tools/build_b139.py',ab/'OFFLINE_ONLY_B.ota.bin',b139,spec)
        for kind in ['ota','program']:
            name=f'EXPERIMENTAL_B139.{kind}.bin';expected=ROOT/'firmware/B139'/name
            assert (b139/name).read_bytes()==expected.read_bytes(),name
            checks.append({'file':name,'sha256':sha(expected),'rebuild_byte_identical':True})
    print(json.dumps({'status':'PASS','scope':'local archived inputs only; no ADB/Bluetooth/network','checks':checks},ensure_ascii=False,indent=2))
if __name__=='__main__':main()
