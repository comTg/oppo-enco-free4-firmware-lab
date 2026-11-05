"""Shared paths and JDK helpers for the Free4 flasher tools. No ADB, Bluetooth or network."""
from pathlib import Path
import os,shutil,subprocess
HERE=Path(__file__).resolve().parent
ROOT=HERE.parents[1]
ANDROID=HERE/'android'
SOURCE=ANDROID/'src/cn/local/free4flasher'
PACKAGE='cn.local.free4flasher'
# Private keys live only here (.local/ is ignored by Git). Losing them means rebuilding the App and re-signing bundles.
KEYS=ROOT/'.local/free4-flasher'
BUNDLE_PRIVATE=KEYS/'bundle-signing.pk8'
BUNDLE_PUBLIC=KEYS/'bundle-signing.pub.der'
APK_KEYSTORE=KEYS/'apk.keystore'
BUNDLE_FILES=['manifest.txt','manifest.sig','firmware.ota.bin']
def jdk():
    choices=[]
    if os.environ.get('JAVA_HOME'):choices.append(Path(os.environ['JAVA_HOME']))
    choices.append(Path('/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home'))
    located=shutil.which('javac')
    if located:choices.append(Path(located).resolve().parent.parent)
    for home in choices:
        if all((home/'bin'/tool).is_file() for tool in ['java','javac','keytool']):return home
    raise SystemExit('Set JAVA_HOME to an installed JDK17')
def compile_signer(classes):
    """BundleSign is compiled with the App's FirmwareBundle, so Mac-side verification is the phone's verification."""
    java=jdk()/'bin'
    subprocess.run([str(java/'javac'),'-encoding','UTF-8','-d',str(classes),str(SOURCE/'FirmwareBundle.java'),str(HERE/'signer/BundleSign.java')],check=True,capture_output=True,text=True)
    return classes
def signer(classes,*args):
    p=subprocess.run([str(jdk()/'bin/java'),'-cp',str(classes),'BundleSign',*map(str,args)],capture_output=True,text=True)
    if p.returncode:raise SystemExit('BundleSign '+str(args[0])+' failed:\n'+p.stdout+p.stderr)
    return p.stdout.strip()
def ensure_bundle_key(classes):
    """Create the bundle signing key pair once. Returns True if it was created now."""
    present=[p.exists() for p in (BUNDLE_PRIVATE,BUNDLE_PUBLIC)]
    if all(present):return False
    if any(present):raise SystemExit(f'Only half of the bundle key pair exists in {KEYS}; refusing to guess')
    KEYS.mkdir(parents=True,exist_ok=True)
    signer(classes,'keygen',BUNDLE_PRIVATE,BUNDLE_PUBLIC)
    return True
