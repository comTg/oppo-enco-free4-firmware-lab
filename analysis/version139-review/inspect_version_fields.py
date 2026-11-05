from pathlib import Path
import hashlib,json,re,lzma,zlib,struct
from capstone import *
from capstone.arm import *
W=Path(__file__).parent;P=W.parent/'patch123/built-candidates/OFFLINE_ONLY_B.program.bin';O=W.parent/'patch123/built-candidates/OFFLINE_ONLY_B.ota.bin'
b=P.read_bytes();o=O.read_bytes();base=0x2c018000
assert hashlib.sha256(b).hexdigest()=='2e378eb7e0577d64df9e97bd034d105d1dd3a06446b8ef24dace14a8cb2a9751'
assert hashlib.sha256(o).hexdigest()=='b600c26e991816448ccc97b02a72e0ce70d11a198c6b6954b214a9ab85c8497e'
pos=4;parts=[];chunks=[]
while not o[pos:].startswith(b'CRC32_OF_IMAGE=0x'):
 n=int.from_bytes(o[pos:pos+4],'big');q=pos+4
 d=lzma.LZMADecompressor(format=lzma.FORMAT_ALONE);p=d.decompress(o[q:]);assert d.eof
 consumed=len(o)-q-len(d.unused_data);assert n==consumed
 chunks.append({'index':len(parts),'ota_data_start':q,'compressed_length':n,'program_start':sum(map(len,parts)),'program_length':len(p)})
 parts.append(p);pos=q+n
assert len(parts)==18 and b''.join(parts)==b

def field(data):
 matches=list(re.finditer(rb'(?m)^SW_VER=(\d{3})\r?$',data));assert len(matches)==1
 m=matches[0];v=m.start(1);return {'marker_raw_offset':m.start(),'marker_raw_hex':hex(m.start()),'digits_raw_offset':v,'digits_raw_hex':hex(v),'expected_hex':data[v:v+3].hex(),'expected_ascii':data[v:v+3].decode(),'proposed_hex':b'139'.hex(),'proposed_ascii':'139','minimal_changed_raw_offsets':[hex(v+i) for i,(x,y) in enumerate(zip(b'123',b'139')) if x!=y]}

def crc(data):
 a=[m for m in re.finditer(rb'CRC32_OF_IMAGE=0x([0-9A-Fa-f]{8})(?=\n|$)',data) if m.start()>len(data)-1024];assert len(a)==1
 m=a[0];e=m.start(1);v=int(m.group(1),16);assert zlib.crc32(data[:e])&0xffffffff==v
 return {'marker_offset':m.start(),'covered_end_exclusive':e,'value_raw_hex':hex(e),'value':m.group(1).decode(),'verified':True}
allkeys=[]
for data,name in [(b,'B.program'),(o,'B.ota')]:
 allkeys.append({'carrier':name,'SW_VER_occurrences':[{'offset':hex(m.start()),'following':repr(data[m.start():m.start()+20])} for m in re.finditer(b'SW_VER=',data)]})
info={'scope':'Read-only examination of actual B123 files; no candidate constructed and no device access.',
 'source_program':{'path':str(P.resolve()),'bytes':len(b),'sha256':hashlib.sha256(b).hexdigest()},'source_ota':{'path':str(O.resolve()),'bytes':len(o),'sha256':hashlib.sha256(o).hexdigest()},
 'ota_expansion_equals_program':True,'lzma_chunks':chunks,'program_version_field':field(b),'outer_version_field_before_recompression_only':field(o),'program_crc':crc(b),'outer_crc':crc(o),'all_SW_VER_keys':allkeys,
 'ASCII_123_occurrences_program':[{'offset':hex(m.start()),'context':repr(b[max(0,m.start()-2):m.start()+18]),'classification':'real version metadata' if m.start()==field(b)['digits_raw_offset'] else 'hexadecimal digit lookup table; leave unchanged'} for m in re.finditer(b'123',b)],
 'additional_chip_metadata':[{'offset':hex(m.start()),'context':repr(b[m.start():m.start()+160]),'action':'leave unchanged'} for m in re.finditer(b'CHIP=best1502p',b)],
 'minimal_scope':'Modify exactly the three-byte digits field program SW_VER123→139 and outer SW_VER123→139; actual change is2ASCII bytes each. Recompute inner CRC and repack18streams; update outer CRC and derive new outer metadata offset after repacking. Do not globally replace123/010203/binary123.',
 'CRC_nuance':'Inner program SW_VER is before inner CRC marker and is covered. Outer SW_VER is after the stored outer CRC digits and is outside that CRC coverage; outer CRC still changes because the compressed inner program/CRC bytes change.',
 'preserve':['B ANC3instruction patches','all other code/data','SW_VER search-key literal atprogram raw0x1ae2bc','hex digit tables at0x26532,0x26543,0x26879,0x2688d','HW_VER002','PID068C10','CHIPbest1502p','MFR_ID0','NV_REC_DEV_VER2','embedded sensor_hub/NUTTX metadata','all boot/entrypoint/header words'],
 'secondary_copy':'Only2SW_VER= keys inexpanded program: search literal and real trailing metadata. The other CHIP header at0x1f9849 is explicitly sensor_hub/NUTTX without SW_VER. No secondary SW_VER123 metadata copy located; no justification to edit a guessed boot copy or runtime binary constant.',
 'native_SW_decision':{'running_reader':'0x2c0c744c searches SW_VER= in current image tail at0x2c2501ec, length512, reads3digits using0x2c0fc74c. Changing program metadata changes what this123 reader reports; it does not change the underlying code lineage.','staged_reader':'0x2c0c749c requiresstage magicBE57EC1C; reads tailSW_VER at0x28253e00+record length, validates3digitvalues<=9. Outer metadata must agree with program metadata to avoid staged/running disagreement after installation.','install_checks':'0x2c0e2774 checksmagic/PID/CHIP/MFR/HW beforeSW.0x2c0e2892 cmp first2digits,0x2c0e291c cmp third digit, use equality. If same goes2920→28ec returns0 withoutOTAshutdown. Ifdifferent and stageddigitsnotFF goes28ae..28e8 toOTA reason/deferredshutdown.','relation_to139':'139 differs from138 and is valid3ASCIIdecimaldigits. The123 native function establishes different/not-different, notnew>old. It therefore cannot confirm thatnumeric139>138 is sufficient. Device currently running138 and bootloader implementation are unavailable; no claim abouttheir policy.'},
 'risk_boundary':'This is relabeling a123-derived B candidate to139, not official139 firmware. Even successfulCRC/transfer/ACK do not proveacceptedboot,installability,compatibility,recovery,orimprovedspeed.'}
(W/'version-field-review.json').write_text(json.dumps(info,ensure_ascii=False,indent=2)+'\n')
md=Cs(CS_ARCH_ARM,CS_MODE_THUMB|CS_MODE_MCLASS|CS_MODE_LITTLE_ENDIAN);md.detail=True;md.skipdata=True
for lo,hi,name in [(0xaf44c,0xaf540,'native-current-and-staged-version-readers'),(0xca774,0xca938,'native-metadata-SW-decision')]:
 ls=[]
 for i in md.disasm(b[lo:hi],base+lo):
  note=''
  if i.id==ARM_INS_LDR and len(i.operands)>1 and i.operands[1].type==ARM_OP_MEM and i.operands[1].mem.base==ARM_REG_PC:
   a=((i.address+4)&~3)+i.operands[1].mem.disp;x=a-base
   if 0<=x<len(b)-4:note=' ; literal %08x=%08x'%(a,struct.unpack_from('<I',b,x)[0])
  ls.append(f'{i.address:08x} raw{i.address-base:06x} {i.bytes.hex():12s} {i.mnemonic:8s} {i.op_str}{note}')
 (W/(name+'.txt')).write_text('\n'.join(ls)+'\n')
print(json.dumps({k:info[k] for k in ['program_version_field','outer_version_field_before_recompression_only','program_crc','outer_crc']},indent=2))
