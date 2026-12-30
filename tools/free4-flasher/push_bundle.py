#!/usr/bin/env python3
"""Copy one signed bundle into the installed flasher's private storage over ADB, then read it back.

File transfer only: does not launch the App, connect Bluetooth or send any earbud command.
Needs the flasher (cn.local.free4flasher, debuggable) installed and an ADB connection.
"""
from pathlib import Path
import argparse,hashlib,json,os,re,shutil,subprocess,tempfile,time
import common
def adb_path():
    found=shutil.which('adb')
    if found:return found
    sdk=Path(os.environ.get('ANDROID_SDK_ROOT') or os.environ.get('ANDROID_HOME') or Path.home()/'Library/Android/sdk')
    if (sdk/'platform-tools/adb').is_file():return str(sdk/'platform-tools/adb')
    raise SystemExit('adb not found; install Android platform-tools or set ANDROID_SDK_ROOT')
def main():
    p=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument('bundle',type=Path,help='Bundle directory from make_bundle.py')
    p.add_argument('--serial',help='adb device serial (adb devices -l)')
    p.add_argument('--replace',action='store_true',help='Replace a bundle with the same label already in the App')
    a=p.parse_args()
    bundle=a.bundle.resolve()
    # Verify before sending: a bundle the phone would reject is never transferred.
    with tempfile.TemporaryDirectory(prefix='free4-signer-') as temporary:
        verified=common.signer(common.compile_signer(Path(temporary)),'verify-bundle',common.BUNDLE_PUBLIC,bundle)
    label=re.search(r'\blabel=(\S+)',verified).group(1)
    if label!=bundle.name:raise SystemExit(f'Directory name {bundle.name} differs from manifest label {label}')
    adb=[adb_path()]+(['-s',a.serial] if a.serial else [])
    def run(command,stdin=None):
        r=subprocess.run(adb+command,stdin=stdin,capture_output=True)
        if r.returncode:raise SystemExit(' '.join(command)+' failed:\n'+r.stdout.decode(errors='replace')+r.stderr.decode(errors='replace'))
        return r.stdout.decode()
    # `adb shell` returns the device-side exit status; exec-in/exec-out do not, so data transfer is checked by SHA readback.
    def app(shell):return run(['shell',f"run-as {common.PACKAGE} sh -c '{shell}'"])
    if 'package:' not in run(['shell','pm','path',common.PACKAGE]):raise SystemExit(f'{common.PACKAGE} is not installed; install the flasher APK once (build.py)')
    target=f'files/bundles/{label}';staging=f'files/bundles/.incoming-{label}'
    exists=app(f'[ -e {target} ] && echo present || echo absent').strip()
    if exists not in ('present','absent'):raise SystemExit('Unexpected run-as output: '+exists)
    if exists=='present' and not a.replace:raise SystemExit(f'{label} already exists in the App; pass --replace to overwrite it')
    # The staging directory is this script's own scratch space inside the App.
    app(f'rm -rf {staging} && mkdir -p {staging}')
    readback={}
    for name in common.BUNDLE_FILES:
        with open(bundle/name,'rb') as f:run(['exec-in',f"run-as {common.PACKAGE} sh -c 'cat > {staging}/{name}'"],stdin=f)
        # exec-in returns once the data is sent; over slow Wi-Fi the phone may still be writing. Wait for the full size, then hash.
        size=(bundle/name).stat().st_size;deadline=time.monotonic()+120
        while (written:=int(app(f'stat -c %s {staging}/{name}')))<size:
            if time.monotonic()>deadline:raise SystemExit(f'{name}: phone wrote only {written} of {size} bytes in 120s; staging left at {staging}')
            time.sleep(0.5)
        local=hashlib.sha256((bundle/name).read_bytes()).hexdigest()
        remote=app(f'sha256sum {staging}/{name}').split()[0]
        if remote!=local:raise SystemExit(f'{name}: phone copy {remote} differs from local {local}; staging left at {staging}')
        readback[name]=remote
    app((f'rm -rf {target} && ' if exists=='present' else '')+f'mv {staging} {target}')
    listing=app(f'ls -l {target}')
    print(json.dumps({'scope':'ADB file transfer into App storage only; no App launch, Bluetooth or earbud command',
        'package':common.PACKAGE,'label':label,'path':target,'replaced':exists=='present','verify':verified,
        'phone_sha256':readback,'listing':listing.strip().splitlines()},ensure_ascii=False,indent=2))
if __name__=='__main__':main()
