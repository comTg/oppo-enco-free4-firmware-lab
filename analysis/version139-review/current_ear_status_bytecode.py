from loguru import logger
logger.remove()
from androguard.core.apk import APK
from androguard.core.dex import DEX
from pathlib import Path
import struct
W=Path(__file__).parent
apk=APK('work/headset-analysis/recovery-audit/current-app/phone-base.apk')
lines=[]
wanted={'Lcom/oplus/melody/btsdk/multidevice/HeadsetCoreService;','Lcom/oplus/melody/btsdk/api/data/StatusInfo;','Lcom/oplus/melody/model/repository/earphone/EarStatusDTO;'}
for ix,raw in enumerate(apk.get_all_dex()):
 d=DEX(raw)
 for cn in list(wanted):
  c=d.get_class(cn)
  if not c:continue
  for m in c.get_methods():
   take=False
   if cn.endswith('/StatusInfo;') and m.get_name()=='<init>' and m.get_descriptor()=='(I [B)V':take=True
   if cn.endswith('/EarStatusDTO;') and m.get_name()=='bothInBox':take=True
   if cn.endswith('/HeadsetCoreService;') and m.get_code():
    # A request builder for 0109 contains literal 265 (const/16 instruction).
    bb=m.get_code().get_bc().get_raw()
    if b'\x09\x01' in bb:
     inst=list(m.get_instructions())
     take=any('265' in i.get_output() and i.get_name().startswith('const') for i in inst)
     if take and not any('Lo8/' in i.get_output() or 'protocol/commands/' in i.get_output() for i in inst):take=False
   if take:
    lines.append(f'dex{ix+1} {m.get_class_name()}->{m.get_name()}{m.get_descriptor()}')
    off=0
    for i in m.get_instructions():lines.append(f'{off:04x} {i.get_name():24s} {i.get_output()}');off+=i.get_length()
  wanted.remove(cn)
 if not wanted:break
(W/'current-ear-status-bytecode.txt').write_text('\n'.join(lines)+'\n')
print('found_classes',3-len(wanted),'lines',len(lines),'missing',wanted)
