#!/usr/bin/env python3
"""Create a signed Free4 firmware bundle from an offline-verified OTA. Never touches ADB, Bluetooth or network.

Signs only after: container/18 LZMA streams/both CRCs/inner-outer SW_VER/PID pass (tools/verify_project.py),
the OTA matches its build receipt, and the signed bundle verifies with the same code the phone runs.
"""
from pathlib import Path
import argparse,hashlib,json,os,re,shutil,sys,tempfile
import common
sys.path.insert(0,str(common.ROOT/'tools'))
from verify_project import firmware
# Same canonical order as FirmwareBundle.KEYS.
KEYS=['format','label','description','pid','ota_sha256','ota_size','software_version','code_base_version','require_running','allowed_backup']
LABEL=re.compile(r'[A-Za-z0-9][A-Za-z0-9_-]{0,31}')
def write_bundle(ota,receipt,require_running,label,description,allowed_backup,out,private,public,classes):
    """Shared with run_tests.py, so test bundles pass through the same checks as real ones."""
    if out.exists():raise SystemExit(f'Output already exists: {out}')
    if not LABEL.fullmatch(label):raise SystemExit('label must match [A-Za-z0-9][A-Za-z0-9_-]{0,31}')
    if not 0<len(description)<=200 or any(ord(c)<32 or 127<=ord(c)<160 for c in description):raise SystemExit('description: 1-200 characters, no control characters')
    info=firmware(ota)
    data=ota.read_bytes();rec=json.loads(receipt.read_text())
    if rec.get('ota_sha256')!=info['sha256'] or rec.get('ota_bytes')!=len(data):raise SystemExit('OTA differs from its build receipt')
    version=int(info['software_version'])
    if str(rec.get('advertised_version'))!=str(version):raise SystemExit('Receipt advertised_version differs from the OTA SW_VER')
    if require_running==version:raise SystemExit(f'require_running equals the bundle version {version}')
    fields={'format':'free4-bundle-1','label':label,'description':description,'pid':'068C10','ota_sha256':info['sha256'],
        'ota_size':len(data),'software_version':version,'code_base_version':int(rec['code_base_version']),
        'require_running':require_running,'allowed_backup':','.join(map(str,sorted(set(allowed_backup))))}
    out.parent.mkdir(parents=True,exist_ok=True)
    # Assemble beside the target and rename at the end, so a half-written bundle never carries the final name.
    staging=Path(tempfile.mkdtemp(prefix='.incoming-'+label+'-',dir=out.parent))
    try:
        (staging/'manifest.txt').write_bytes(''.join(f'{k}={fields[k]}\n' for k in KEYS).encode('utf-8'))
        shutil.copyfile(ota,staging/'firmware.ota.bin')
        common.signer(classes,'sign',private,staging/'manifest.txt',staging/'manifest.sig')
        verified=common.signer(classes,'verify-bundle',public,staging)
        os.rename(staging,out)
    except BaseException:
        shutil.rmtree(staging,ignore_errors=True);raise
    return {'bundle':str(out),**fields,'manifest_sha256':hashlib.sha256((out/'manifest.txt').read_bytes()).hexdigest(),
        'public_key_sha256':hashlib.sha256(public.read_bytes()).hexdigest(),'verify':verified}
def main():
    p=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument('--ota',type=Path,required=True,help='Complete .ota.bin produced by an offline build')
    p.add_argument('--receipt',type=Path,required=True,help='That build\'s build-receipt.json (ota_sha256, ota_bytes, advertised_version, code_base_version)')
    p.add_argument('--require-running',type=int,required=True,help='Version both earbuds must be running before this bundle may be flashed')
    p.add_argument('--label',required=True,help='Bundle name, e.g. B142')
    p.add_argument('--description',required=True,help='One line shown in the App')
    p.add_argument('--allowed-backup',default='',help='Comma-separated backup versions tolerated on both earbuds; empty = no backup allowed')
    p.add_argument('--out',type=Path,help='Default: .local/free4-flasher/bundles/<label>')
    a=p.parse_args()
    if not re.fullmatch(r'([1-9][0-9]{0,4}(,[1-9][0-9]{0,4})*)?',a.allowed_backup):raise SystemExit('--allowed-backup must be like 123 or 123,138')
    backups=[int(x) for x in a.allowed_backup.split(',') if x]
    out=a.out or common.KEYS/'bundles'/a.label
    with tempfile.TemporaryDirectory(prefix='free4-signer-') as temporary:
        classes=common.compile_signer(Path(temporary))
        created=common.ensure_bundle_key(classes)
        result=write_bundle(a.ota.resolve(),a.receipt.resolve(),a.require_running,a.label,a.description,backups,out.resolve(),common.BUNDLE_PRIVATE,common.BUNDLE_PUBLIC,classes)
    result['new_bundle_key_created']=created
    if created:result['note']='A new bundle key was created: rebuild and reinstall the flasher App (build.py) before pushing this bundle.'
    result['scope']='offline bundle creation only; no ADB/Bluetooth/network'
    print(json.dumps(result,ensure_ascii=False,indent=2))
if __name__=='__main__':main()
