#!/usr/bin/env python3
"""Local SDK-only APK build. Does not install or contact a device."""
import pathlib, subprocess, os, zipfile, hashlib, json
ROOT=pathlib.Path(__file__).resolve().parent
JAVA=pathlib.Path('/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home/bin')
SDK=pathlib.Path('/Users/admin/Library/Android/sdk')
BT=SDK/'build-tools/35.0.0'
JAR=SDK/'platforms/android-35/android.jar'
BUILD=ROOT/'build'
BUILD.mkdir(exist_ok=True)
(BUILD/'classes').mkdir(exist_ok=True)
(BUILD/'dex').mkdir(exist_ok=True)
env=dict(os.environ,JAVA_HOME=str(JAVA.parent),PATH=str(JAVA)+':'+os.environ['PATH'])
def run(*args): subprocess.run([str(x) for x in args],check=True,env=env,cwd=ROOT)
run(JAVA/'javac','-source','8','-target','8','-encoding','UTF-8','-classpath',JAR,'-d',BUILD/'classes',*sorted((ROOT/'src').rglob('*.java')))
run(BT/'d8','--min-api','26','--lib',JAR,'--output',BUILD/'dex',*sorted((BUILD/'classes').rglob('*.class')))
run(BT/'aapt2','link','--manifest',ROOT/'AndroidManifest.xml','-I',JAR,'-A',ROOT/'assets','-o',BUILD/'unsigned.apk')
with zipfile.ZipFile(BUILD/'unsigned.apk','a') as z: z.write(BUILD/'dex/classes.dex','classes.dex')
run(BT/'zipalign','-f','4',BUILD/'unsigned.apk',BUILD/'aligned.apk')
if not (ROOT/'trial.keystore').exists():
    run(JAVA/'keytool','-genkeypair','-keystore',ROOT/'trial.keystore','-storepass','local-trial-only','-keypass','local-trial-only','-alias','trial','-keyalg','RSA','-keysize','2048','-validity','3650','-dname','CN=Local Free4 Trial')
run(BT/'apksigner','sign','--ks',ROOT/'trial.keystore','--ks-key-alias','trial','--ks-pass','pass:local-trial-only','--key-pass','pass:local-trial-only','--out',BUILD/'free4-b-trial.apk',BUILD/'aligned.apk')
run(BT/'apksigner','verify','--verbose',BUILD/'free4-b-trial.apk')
files=[ROOT/'assets/B.ota.bin',BUILD/'free4-b-trial.apk',*sorted((ROOT/'src').rglob('*.java'))]
receipt={'scope':'build only; no device actions','files':[{'path':str(p.relative_to(ROOT)), 'size':p.stat().st_size,'sha256':hashlib.sha256(p.read_bytes()).hexdigest()} for p in files]}
(BUILD/'build-receipt.json').write_text(json.dumps(receipt,ensure_ascii=False,indent=2)+'\n')
print(json.dumps(receipt,ensure_ascii=False,indent=2))
