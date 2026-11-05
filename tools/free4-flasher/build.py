#!/usr/bin/env python3
"""Build the generic Free4 flasher APK using a local SDK/JDK. Never installs it.

The APK carries no firmware: it embeds only the bundle-signing public key (generated into build/assets).
Package name and signing key are fixed, so a later App update installs in place with `adb install -r`.
"""
from pathlib import Path
import argparse,hashlib,json,os,re,shutil,subprocess,tempfile,zipfile
import common
def version(path):return tuple(int(x) for x in re.findall(r'\d+',path.name))
def main():
    p=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument('--sdk',type=Path,help='Installed Android SDK root (or ANDROID_SDK_ROOT/ANDROID_HOME)')
    p.add_argument('--unsigned',action='store_true',help='Compile/package only; do not create keys or sign (embeds the public key only if it already exists)')
    a=p.parse_args()
    sdk=a.sdk or Path(os.environ.get('ANDROID_SDK_ROOT') or os.environ.get('ANDROID_HOME') or Path.home()/'Library/Android/sdk')
    java_home=common.jdk();java=java_home/'bin'
    tools=sdk/'build-tools';platforms=sdk/'platforms'
    if not tools.is_dir() or not platforms.is_dir():raise SystemExit('Set ANDROID_SDK_ROOT or --sdk to an existing Android SDK')
    bt=tools/'35.0.0' if (tools/'35.0.0').is_dir() else sorted((x for x in tools.iterdir() if x.is_dir()),key=version)[-1]
    platform=platforms/'android-35' if (platforms/'android-35').is_dir() else sorted((x for x in platforms.iterdir() if x.is_dir()),key=version)[-1]
    root=common.ANDROID;jar=platform/'android.jar';build=root/'build';classes=build/'classes';dex=build/'dex';assets=build/'assets'
    manifest=(root/'AndroidManifest.xml').read_text()
    code=int(re.search(r'android:versionCode="(\d+)"',manifest).group(1))
    app_version=int(re.search(r'APP_VERSION=(\d+);',(common.SOURCE/'MainActivity.java').read_text()).group(1))
    assert code==app_version,'AndroidManifest versionCode and MainActivity.APP_VERSION differ'
    # Stale classes or an old public key must not silently enter a new APK.
    for d in [classes,dex,assets]:
        if d.exists():shutil.rmtree(d)
        d.mkdir(parents=True)
    env=dict(os.environ,JAVA_HOME=str(java_home),PATH=str(java)+os.pathsep+os.environ.get('PATH',''))
    def run(*parts):subprocess.run(list(map(str,parts)),cwd=root,env=env,check=True)
    if not a.unsigned:
        with tempfile.TemporaryDirectory(prefix='free4-signer-') as temporary:
            created=common.ensure_bundle_key(common.compile_signer(Path(temporary)))
        if not common.APK_KEYSTORE.exists():
            run(java/'keytool','-genkeypair','-keystore',common.APK_KEYSTORE,'-storepass','local-flasher-only','-keypass','local-flasher-only','-alias','flasher','-keyalg','RSA','-keysize','2048','-validity','10950','-dname','CN=Local Free4 Flasher')
    else:created=False
    public=None
    if common.BUNDLE_PUBLIC.exists():
        shutil.copyfile(common.BUNDLE_PUBLIC,assets/'bundle-signing.pub.der');public=hashlib.sha256(common.BUNDLE_PUBLIC.read_bytes()).hexdigest()
    run(java/'javac','-source','8','-target','8','-encoding','UTF-8','-classpath',jar,'-d',classes,*sorted((root/'src').rglob('*.java')))
    run(bt/'d8','--min-api','26','--lib',jar,'--output',dex,*sorted(classes.rglob('*.class')))
    run(bt/'aapt2','link','--manifest',root/'AndroidManifest.xml','-I',jar,'-A',assets,'-o',build/'unsigned.apk')
    with zipfile.ZipFile(build/'unsigned.apk','a') as z:z.write(dex/'classes.dex','classes.dex')
    run(bt/'zipalign','-f','4',build/'unsigned.apk',build/'aligned.apk')
    with zipfile.ZipFile(build/'aligned.apk') as z:
        assert z.testzip() is None
        names=z.namelist()
        assert not any(n.endswith('.bin') for n in names),'The flasher APK must not carry firmware'
        if public:assert hashlib.sha256(z.read('assets/bundle-signing.pub.der')).hexdigest()==public
    summary={'package':common.PACKAGE,'version_code':code,'sdk':str(sdk),'bundle_public_key_sha256':public,'firmware_in_apk':False}
    if a.unsigned:
        print(json.dumps({'scope':'unsigned offline build only; no key creation/signing/device operations','apk':str(build/'aligned.apk'),**summary},indent=2))
        return
    apk=build/'free4-flasher.apk'
    run(bt/'apksigner','sign','--ks',common.APK_KEYSTORE,'--ks-key-alias','flasher','--ks-pass','pass:local-flasher-only','--key-pass','pass:local-flasher-only','--out',apk,build/'aligned.apk')
    run(bt/'apksigner','verify','--verbose',apk)
    print(json.dumps({'scope':'build only; no install/device operations','apk':str(apk),'apk_sha256':hashlib.sha256(apk.read_bytes()).hexdigest(),
        **summary,'new_bundle_key_created':created,'apk_keystore':str(common.APK_KEYSTORE)},indent=2))
if __name__=='__main__':main()
