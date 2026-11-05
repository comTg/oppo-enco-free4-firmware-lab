#!/usr/bin/env python3
"""Compile/run the single-tap helper's pure Java protocol mocks; never loads Android or connects devices."""
from pathlib import Path
import json,os,shutil,subprocess,tempfile
HELPER=Path(__file__).resolve().parent
EXP=HELPER.parent
ROOT=EXP.parents[1]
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
    source=HELPER/'src/cn/local/free4trial';tests=HELPER/'test'
    scratch=ROOT/'.local';scratch.mkdir(exist_ok=True);results=[];java=java_bin()
    with tempfile.TemporaryDirectory(prefix='singletap-java-tests-',dir=scratch) as temporary:
        classes=Path(temporary)
        files=[source/'OpoCodec.java',source/'KeyFunctionEngine.java',tests/'CodecTest.java',tests/'KeyFunctionEngineTest.java']
        c=subprocess.run([str(java/'javac'),'-encoding','UTF-8','-d',str(classes),*map(str,files)],cwd=ROOT,capture_output=True,text=True)
        if c.returncode:raise SystemExit('javac failed:\n'+c.stdout+c.stderr)
        for name,args in [('CodecTest',[str(ROOT/'analysis/protocol')]),('KeyFunctionEngineTest',[])]:
            p=subprocess.run([str(java/'java'),'-cp',str(classes),name,*args],cwd=ROOT,capture_output=True,text=True,timeout=180)
            if p.returncode:raise SystemExit(name+' failed:\n'+p.stdout+'\n'+p.stderr)
            results.append({'test':name,'exit_code':p.returncode,'output':p.stdout.strip()})
    print(json.dumps({'status':'PASS','scope':'pure Java mocked streams; no Android/ADB/Bluetooth/network','results':results},ensure_ascii=False,indent=2))
if __name__=='__main__':main()
