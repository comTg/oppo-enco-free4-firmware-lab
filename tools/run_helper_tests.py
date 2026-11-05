#!/usr/bin/env python3
"""Compile/run pure Java protocol mocks; never loads Android or connects devices."""
from pathlib import Path
import hashlib,json,os,shutil,subprocess,tempfile
ROOT=Path(__file__).resolve().parents[1]
def java_bin():
    choices=[]
    if os.environ.get('JAVA_HOME'):choices.append(Path(os.environ['JAVA_HOME'])/'bin')
    choices.append(Path('/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home/bin'))
    located=shutil.which('javac')
    if located:choices.append(Path(located).parent)
    for choice in choices:
        if all((choice/tool).is_file() for tool in ['java','javac']):return choice
    raise SystemExit('Set JAVA_HOME to an installed JDK17')
def main():
    helper=ROOT/'tools/android-helper';source=helper/'src/cn/local/free4trial';tests=helper/'test';asset=helper/'assets/B.ota.bin'
    # This archived helper is the B139 tool; its asset identity is fixed by its build receipt, not by the device state.
    expected=next(f['sha256'] for f in json.loads((ROOT/'prebuilt/helper-build-receipt.json').read_text())['files'] if f['path']=='assets/B.ota.bin')
    assert hashlib.sha256(asset.read_bytes()).hexdigest()==expected
    scratch=ROOT/'.local';scratch.mkdir(exist_ok=True);results=[];java=java_bin()
    with tempfile.TemporaryDirectory(prefix='java-tests-',dir=scratch) as temporary:
        classes=Path(temporary)
        files=[source/'OpoCodec.java',source/'TrialEngine.java',tests/'CodecTest.java',tests/'TrialEngineTest.java',tests/'ProtocolHarness.java']
        subprocess.run([str(java/'javac'),'-encoding','UTF-8','-d',str(classes),*map(str,files)],cwd=ROOT,check=True,capture_output=True,text=True)
        for name in ['CodecTest','TrialEngineTest','ProtocolHarness']:
            command=[str(java/'java'),'-cp',str(classes),name]
            command.append(str(ROOT/'analysis/protocol') if name=='CodecTest' else str(asset))
            p=subprocess.run(command,cwd=ROOT,capture_output=True,text=True,timeout=120)
            if p.returncode:
                raise SystemExit(name+' failed:\n'+p.stdout+'\n'+p.stderr)
            results.append({'test':name,'exit_code':p.returncode,'output':p.stdout.strip()})
    print(json.dumps({'status':'PASS','scope':'pure Java mocked streams; no Android/ADB/Bluetooth/network','asset_sha256':expected,'results':results},ensure_ascii=False,indent=2))
if __name__=='__main__':main()
