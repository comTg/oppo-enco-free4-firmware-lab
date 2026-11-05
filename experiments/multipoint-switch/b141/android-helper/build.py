#!/usr/bin/env python3
"""Build the B141 latest-play trial helper using a local SDK/JDK. Never installs it."""
from pathlib import Path
import argparse,hashlib,json,os,re,shutil,subprocess,zipfile
ROOT=Path(__file__).resolve().parent
def version(path):return tuple(int(x) for x in re.findall(r'\d+',path.name))
def main():
    p=argparse.ArgumentParser(description=__doc__)
    p.add_argument('--sdk',type=Path,help='Installed Android SDK root (or ANDROID_SDK_ROOT/ANDROID_HOME)')
    p.add_argument('--java-home',type=Path,help='Installed JDK17 root (or JAVA_HOME)')
    p.add_argument('--unsigned',action='store_true',help='Compile/package only; do not create or read any signing key')
    a=p.parse_args()
    sdk=a.sdk or Path(os.environ.get('ANDROID_SDK_ROOT') or os.environ.get('ANDROID_HOME') or Path.home()/'Library/Android/sdk')
    java_home=a.java_home or (Path(os.environ['JAVA_HOME']) if os.environ.get('JAVA_HOME') else Path('/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home'))
    java=java_home/'bin'
    if not (java/'javac').is_file():
        located=shutil.which('javac')
        if located:java=Path(located).parent;java_home=java.parent
    if not all((java/n).is_file() for n in ['java','javac','keytool']):raise SystemExit('Set JAVA_HOME or --java-home to JDK17')
    tools=sdk/'build-tools';platforms=sdk/'platforms'
    if not tools.is_dir() or not platforms.is_dir():raise SystemExit('Set ANDROID_SDK_ROOT or --sdk to an existing Android SDK')
    bt=tools/'35.0.0' if (tools/'35.0.0').is_dir() else sorted((x for x in tools.iterdir() if x.is_dir()),key=version)[-1]
    platform=platforms/'android-35' if (platforms/'android-35').is_dir() else sorted((x for x in platforms.iterdir() if x.is_dir()),key=version)[-1]
    jar=platform/'android.jar';build=ROOT/'build';classes=build/'classes';dex=build/'dex'
    # Stale classes must not silently enter a new experimental APK.
    for d in [classes,dex]:
        if d.exists():shutil.rmtree(d)
        d.mkdir(parents=True)
    asset=ROOT/'assets/B.ota.bin';engine=(ROOT/'src/cn/local/free4trial/TrialEngine.java').read_text()
    expected=re.search(r'EXPECTED_SHA\s*=\s*"([0-9a-f]{64})"',engine).group(1)
    expected_size=int(re.search(r'EXPECTED_SIZE\s*=\s*(\d+)',engine).group(1))
    assert len(asset.read_bytes())==expected_size and hashlib.sha256(asset.read_bytes()).hexdigest()==expected,'Asset and Engine identity differ'
    env=dict(os.environ,JAVA_HOME=str(java_home),PATH=str(java)+os.pathsep+os.environ.get('PATH',''))
    def run(*parts):subprocess.run(list(map(str,parts)),cwd=ROOT,env=env,check=True)
    run(java/'javac','-source','8','-target','8','-encoding','UTF-8','-classpath',jar,'-d',classes,*sorted((ROOT/'src').rglob('*.java')))
    run(bt/'d8','--min-api','26','--lib',jar,'--output',dex,*sorted(classes.rglob('*.class')))
    run(bt/'aapt2','link','--manifest',ROOT/'AndroidManifest.xml','-I',jar,'-A',ROOT/'assets','-o',build/'unsigned.apk')
    with zipfile.ZipFile(build/'unsigned.apk','a') as z:z.write(dex/'classes.dex','classes.dex')
    run(bt/'zipalign','-f','4',build/'unsigned.apk',build/'aligned.apk')
    if a.unsigned:
        with zipfile.ZipFile(build/'aligned.apk') as z:
            assert z.testzip() is None
            assert hashlib.sha256(z.read('assets/B.ota.bin')).hexdigest()==expected
        print(json.dumps({'scope':'unsigned offline build only; no signing key/device operations','sdk':str(sdk),'apk':str(build/'aligned.apk'),'asset_sha256':expected},indent=2))
        return
    private=ROOT/'.local';private.mkdir(exist_ok=True);key=private/'trial.keystore'
    if not key.exists():run(java/'keytool','-genkeypair','-keystore',key,'-storepass','local-trial-only','-keypass','local-trial-only','-alias','trial','-keyalg','RSA','-keysize','2048','-validity','3650','-dname','CN=Local Free4 Trial')
    run(bt/'apksigner','sign','--ks',key,'--ks-key-alias','trial','--ks-pass','pass:local-trial-only','--key-pass','pass:local-trial-only','--out',build/'free4-b141-trial.apk',build/'aligned.apk')
    run(bt/'apksigner','verify','--verbose',build/'free4-b141-trial.apk')
    apk=build/'free4-b141-trial.apk'
    print(json.dumps({'scope':'build only; no install/device operations','sdk':str(sdk),'apk':str(apk),'apk_sha256':hashlib.sha256(apk.read_bytes()).hexdigest(),'asset_sha256':expected,'new_local_signing_key_not_original_trial_key':True},indent=2))
if __name__=='__main__':main()
