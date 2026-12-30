#!/usr/bin/env python3
"""Compile/run the flasher's pure Java tests with a throwaway key pair.

Never loads Android, ADB, Bluetooth or network, and never reads the real signing keys in .local/free4-flasher/.
Test bundles are made by make_bundle.write_bundle from the archived B140/B141/B142 OTAs, so they pass the real checks.
"""
from pathlib import Path
import json,subprocess,tempfile
import common
from make_bundle import write_bundle
ROOT=common.ROOT;MP=ROOT/'experiments/multipoint-switch'
# (label, OTA dir, OTA name, require_running, allowed_backup): B140/B141 reproduce the two single-version helpers;
# the third exercises the B139-style "both earbuds report an allowed backup" path.
CASES=[('B140',MP/'firmware','EXPERIMENTAL_B140.ota.bin',139,[]),
       ('B141',MP/'b141/firmware','EXPERIMENTAL_B141.ota.bin',140,[]),
       ('B141-backup123',MP/'b141/firmware','EXPERIMENTAL_B141.ota.bin',140,[123]),
       ('B142',ROOT/'experiments/response-timing/firmware','EXPERIMENTAL_B142.ota.bin',141,[])]
def main():
    java=common.jdk()/'bin';tests=common.ANDROID/'test';results=[];scratch=ROOT/'.local';scratch.mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix='free4-flasher-tests-',dir=scratch) as temporary:
        work=Path(temporary);classes=work/'classes';classes.mkdir()
        files=[common.SOURCE/n for n in ['OpoCodec.java','TrialEngine.java','FirmwareBundle.java']]+[common.HERE/'signer/BundleSign.java']
        files+=[tests/n for n in ['CodecTest.java','TrialEngineTest.java','ProtocolHarness.java','BundleTest.java']]
        subprocess.run([str(java/'javac'),'-encoding','UTF-8','-d',str(classes),*map(str,files)],cwd=ROOT,check=True,capture_output=True,text=True)
        private=work/'test.pk8';public=work/'test.pub.der'
        common.signer(classes,'keygen',private,public)
        bundles={}
        for label,folder,name,require,backup in CASES:
            made=write_bundle(folder/name,folder/'build-receipt.json',require,label,'offline test bundle',backup,work/'bundles'/label,private,public,classes)
            bundles[label]=Path(made['bundle'])
        def java_run(name,*args):
            p=subprocess.run([str(java/'java'),'-cp',str(classes),name,*map(str,args)],cwd=ROOT,capture_output=True,text=True,timeout=300)
            if p.returncode:raise SystemExit(name+' '+' '.join(map(str,args[-1:]))+' failed:\n'+p.stdout+'\n'+p.stderr)
            results.append({'test':name,'bundle':Path(str(args[-1])).name,'exit_code':p.returncode,'output':p.stdout.strip()})
        java_run('CodecTest',ROOT/'analysis/protocol')
        for label in bundles:
            java_run('TrialEngineTest',public,bundles[label])
            java_run('ProtocolHarness',public,bundles[label])
        java_run('BundleTest',private,public,bundles['B141'])
    print(json.dumps({'status':'PASS','scope':'pure Java mocked streams and throwaway keys; no Android/ADB/Bluetooth/network, real keys not read',
        'bundles':[c[0] for c in CASES],'results':results},ensure_ascii=False,indent=2))
if __name__=='__main__':main()
