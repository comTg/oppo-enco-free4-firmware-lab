from pathlib import Path
import struct,json
b=Path('work/headset-analysis/firmware123-program.bin').read_bytes();base=0x2c018000
names=['ela_set_noise_mode','ela_set_earbuds_tone_info','ela_get_earbuds_tone_vol','enco_ui_get_audio_prompt_volume','enco_ui_protocol_parse','anc_switch_byspp','app_anc_switch','app_anc_switch_locally','app_manage_enter_anc_mode','app_manage_set_user_anc_mode','enco_ui_set_anc_change_mode','enco_ui_get_anc_change_is_main_mode','enco_ui_anc_single_ear_set','enco_smart_anc_set_anc_mode']
rec=[]
for name in names:
 s=b.find(name.encode()+b'\0');p=struct.pack('<I',base+s);lits=[];i=0
 while True:
  i=b.find(p,i)
  if i<0:break
  lits.append(base+i);i+=4
 refs=[]
 for o in range(0,0x1a0000,2):
  h=struct.unpack_from('<H',b,o)[0]
  if h&0xf800==0x4800:
   lit=((base+o+4)&~3)+(h&255)*4
   if lit in lits:refs.append(hex(base+o))
 rec.append({'name':name,'string':hex(base+s),'literals':[hex(x) for x in lits],'literal_loads':refs})
print(json.dumps(rec,indent=2));Path('work/headset-analysis/native-trace/control-name-xrefs.json').write_text(json.dumps(rec,indent=2))
