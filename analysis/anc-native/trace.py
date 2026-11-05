from capstone import *
from capstone.arm import *
from pathlib import Path
import struct,json
W=Path(__file__).parent;b=(W.parent/'firmware123-program.bin').read_bytes();base=0x2c018000
md=Cs(CS_ARCH_ARM,CS_MODE_THUMB|CS_MODE_MCLASS|CS_MODE_LITTLE_ENDIAN);md.detail=True;md.skipdata=True
aliases=[0x2c018000,0x0c018000,0x28018000]
def literal(addr):
 o=addr-base
 if not 0<=o<=len(b)-4:return ''
 v=struct.unpack_from('<I',b,o)[0];extra=[]
 for a in aliases:
  p=v-a
  if 0<=p<len(b):
   z=b.find(b'\0',p,p+180)
   if z>p and all(32<=c<=126 for c in b[p:z]):extra.append(repr(b[p:z].decode()))
 return ' ; [%08x]=%08x %s'%(addr,v,' '.join(extra))
def dump(lo,hi,name):
 out=[]
 for i in md.disasm(b[lo:hi],base+lo):
  note=''
  if i.id in [ARM_INS_LDR,ARM_INS_VLDR] and len(i.operands)>=2 and i.operands[1].type==ARM_OP_MEM and i.operands[1].mem.base==ARM_REG_PC:
   note=literal(((i.address+4)&~3)+i.operands[1].mem.disp)
  out.append(f'{i.address:08x} {i.bytes.hex():12s} {i.mnemonic:8s} {i.op_str}{note}')
 (W/(name+'.txt')).write_text('\n'.join(out))
for lo,hi,name in [(0xef048,0xef100,'fadein'),(0xef11c,0xef1c0,'fadeout'),(0xed000,0xee100,'anc-switch'),(0x197000,0x19a000,'rtx'),(0x1996ce,0x199708,'delay'),(0x81d54,0x82098,'anc-delay-config')]:dump(lo,hi,name)
# Scan each halfword for an exact BL target; this avoids linear-disassembly alignment errors over literal pools.
targets={base+0xef048:'app_anc_fadein',base+0xef11c:'app_anc_fadeout',base+0x1996e4:'osDelay_candidate',base+0xed6e0:'switch_candidate',base+0x81d54:'anc_set_switching_delay'}
hits=[]
for o in range(0,0x1a0000,2):
 h=struct.unpack_from('<H',b,o)[0]
 if h&0xf800 != 0xf000:continue
 i=next(md.disasm(b[o:o+4],base+o,count=1),None)
 if i and i.id==ARM_INS_BL:
  target=i.operands[0].imm
  if target in targets:hits.append({'address':hex(base+o),'target':hex(target),'symbol':targets[target]})
(W/'calls.json').write_text(json.dumps(hits,indent=2));print(json.dumps(hits,indent=2))
