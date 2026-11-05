from pathlib import Path
from capstone import *
from capstone.arm import *
import struct,json,hashlib,re
W=Path(__file__).parent;b=(W.parents[1]/'firmware123-program.bin').read_bytes();base=0x2c018000
assert hashlib.sha256(b).hexdigest()=='6b4b4a616f2b39ec2ce24640bd969009a54b8d61a2bd69d08e7fa715fb92bb69'
md=Cs(CS_ARCH_ARM,CS_MODE_THUMB|CS_MODE_MCLASS|CS_MODE_LITTLE_ENDIAN);md.detail=True;md.skipdata=True
names=['ota_control_init: norflash_api register failed,ret = %d.','InteractionOtaErase: norflash_api_erase failed. ret = %d','InteractionOtaProgram: norflash_api_write failed. ret = %d','CRC32_OF_IMAGE=0x','SW_VER=','HW_VER=','MFR_ID=','bp section_init: module register failed! result = %d.','sync breakpoint','validation done','OTA exit','check update_info faster','check update_info2 faster','bolck verify','OTA upgrade sync','reset last block','reset block req','enco_get_ota_version','enco_earbuds_upgrade_finish_normal','enco_earbuds_upgrade_finish_with_sync','app_wdt_irq_handle','pmu_wdt_irq_handle','nv_record_extension_init','nv_record_extension_flush_bak','nv_record_extension_flush_main','nv_record_rebuild','enco_ver_reboot_timerout_handler']
results=[]
for name in names:
 ss=b.find(name.encode()+b'\0')
 if ss<0:continue
 literals=[]
 for alias in [base,0xc018000]:
  patt=struct.pack('<I',alias+ss);i=0
  while True:
   i=b.find(patt,i)
   if i<0:break
   literals.append(base+i);i+=4
 refs=[]
 for o in range(0,0x1a0000,2):
  h=struct.unpack_from('<H',b,o)[0]
  if h&0xf800==0x4800:
   lit=((base+o+4)&~3)+(h&255)*4
   if lit in literals:refs.append(base+o)
  elif h in [0xf8df,0xf85f]:
   h2=struct.unpack_from('<H',b,o+2)[0];delta=h2&0xfff
   lit=((base+o+4)&~3)+(delta if h==0xf8df else -delta)
   if lit in literals:refs.append(base+o)
 results.append({'name':name,'string_raw':hex(ss),'literal_addresses':[hex(x) for x in literals],'literal_loads':[hex(x) for x in refs]})
(W/'string-xrefs.json').write_text(json.dumps(results,indent=2));print(json.dumps(results,indent=2))

def litnote(addr):
 o=addr-base
 if not 0<=o<len(b)-4:return ''
 v=struct.unpack_from('<I',b,o)[0];n=''
 for alias in [base,0xc018000]:
  p=v-alias
  if 0<=p<len(b):
   z=b.find(b'\0',p,min(len(b),p+200))
   if z>p and all(32<=q<=126 for q in b[p:z]):n=repr(b[p:z].decode())
 return ' ; [%08x]=%08x %s'%(addr,v,n)
def dump(lo,hi,name):
 lines=[]
 for i in md.disasm(b[lo:hi],base+lo):
  n=''
  if i.id in [ARM_INS_LDR,ARM_INS_VLDR] and len(i.operands)>1 and i.operands[1].type==ARM_OP_MEM and i.operands[1].mem.base==ARM_REG_PC:n=litnote(((i.address+4)&~3)+i.operands[1].mem.disp)
  lines.append(f'{i.address:08x} {i.bytes.hex():12s} {i.mnemonic:8s} {i.op_str}{n}')
 (W/(name+'.txt')).write_text('\n'.join(lines)+'\n')
