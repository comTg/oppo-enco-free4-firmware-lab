from pathlib import Path
import struct,hashlib,json,re
W=Path(__file__).parent
b=(W.parents[1]/'firmware123-program.bin').read_bytes();B=0x2c018000
H=hashlib.sha256(b).hexdigest();assert H=='6b4b4a616f2b39ec2ce24640bd969009a54b8d61a2bd69d08e7fa715fb92bb69'
u32=lambda a:struct.unpack_from('<I',b,a-B)[0]
rom_source=u32(0x2c018060);ram_start=u32(0x2c018064);ram_end=u32(0x2c018068)
mode_tables=[]
for idx,ram in enumerate([0x2009daac,0x2009da74,0x2009db1c,0x2009dae4],1):
 a=rom_source+ram-ram_start
 slots=[u32(a+4*i) for i in range(14)]
 mode_tables.append({'selected_mode':idx,'ram':hex(ram),'initializer_source':hex(a),'function_slots':[hex(v) for v in slots], 'validate_slot_0x24':hex(slots[9])})
assert [x['validate_slot_0x24'] for x in mode_tables]==['0xc0e2489','0xc0e2489','0xc0e2489','0xc0e1cb1']
# TBB encoded at 0x2c0e0732; PC after instruction is table base 0x2c0e0736.
tbb=0x2c0e0736
branches={hex(0x300+i):hex(tbb+2*b[tbb-B+i]) for i in range(8)}
assert branches['0x304']=='0x2c0e0804'
f={
 'sample':{'path':str((W.parents[1]/'firmware123-program.bin').resolve()),'size':len(b),'sha256':H,'base':hex(B),'alias':'0x0c018000','method':'static Capstone Thumb/M-class disassembly and direct byte reads; no device commands'},
 'verdict':{'138_to_123_confirmed':False,'reliable_recovery_confirmed':False,'conditional_flash_gate_satisfied':False,'reason':'138 application, device bootloader, boot-time installer/rollback policy, device flash contents and independent recovery transport are unavailable. 123 application code alone cannot establish failed-boot recovery.'},
 'normal_protocol_reachability':{
  'evidence':['0x2c0f3178..3208 accepts command 0x0300..0304 and 0x0306..0307; 0x2c0f31a4 branches to 0x2c0e06e4', '0x2c0e06e4 dispatcher reads command halfword at request+6 and TBB dispatches command-0x300','0x2c01803a..4c copies initializer source to RAM, resolving OTA function tables','0x2c0e2314 selects tables via global0x200bf718 and array0x2c225528, default0x2009db1c'],
  'initializer':{'source':hex(rom_source),'ram_start':hex(ram_start),'ram_end':hex(ram_end)},'jump_targets':branches,'mode_tables':mode_tables,
  'commit_chain':['0x0304 -> TBB0x2c0e0804 -> branch0x2c0e081e -> handler0x2c0e0420','0x2c0e0454 loads selected table+0x24, calls at0x2c0e0456','modes1,2,3/default table resolve slot+0x24 to0x0c0e2489; mode4 selects alternate validator0x0c0e1cb1','0x2c0e2488 validates length/tailCRC, marks staged first word, computes whole received-package CRC, writes and reads back commit record'],
  'limitation':'Static reachable application path. Not proof the connected138 uses the same path or selected mode.'},
 'proven_in_123_code':[
  {'claim':'Main firmware staging base is0x254000 for normal OTA mode callbacks','addresses':['0x2c0e1edc..1ee6','0x2c0e1faa..1fb4','0x2c0e186c..187c','0x2c0e18ac..1a10'], 'details':'Init/reset stores0x254000 to receive-state offsets+4 and+0x10. Receive path calls0x2c0df9b0 and bounds received total to0x142000.'},
  {'claim':'Commit requests erase/program of flash offset0x1000, separate from active application image','addresses':['0x2c0e2518','0x2c0e254e','0x2c0c7340..7366','0x2c0c73c8..73d2','0x2c0cda14..da6e','0x2c0cdaa8..dae8','0x2c0cdafc..db60'], 'details':'0x2c0c7340 requests erase0x1000 bytes atoffset0x1000 and writes20bytes throughlogicalflash selector2.0x2c0c73c8 reads20bytes there. Record fields are magic0xBE57EC1C,received length,computed CRC,0,0. Flash read selector2 maps to0x28000000+offset. Calls are statically observed requests, not device write verification.'},
  {'claim':'CRC32 integrity checks are explicit before commit','addresses':['0x2c0df8b4..df98e','0x2c0df834..df898','0x2c0e24de..25ae'], 'details':'Tail scanner searches CRC32_OF_IMAGE=0x and parses8hex; compares computed CRC. Whole staged-image CRC requires firstwordmagic0xBE57EC1C,normalizes firstword toFFFFFFFF inRAM before CRC. Failed CRC clears transferflag0xFF via0x2c0df740 and returns error4. This is not cryptographic authenticity.'},
  {'claim':'123 contains a metadata compatibility path that compares staged and running information','addresses':['0x2c0e2774..2932','0x2c0c744c','0x2c0c749c','0x2c0c7540','0x2c0c758c','0x2c0c76fc','0x2c0c77a8','0x2c0c7824'], 'details':'Checks staged magic,PID equality/nonzero,CHIP string,MFR,hardware and software digits. Software compares equality at0x2c0e2892and0x2c0e291c; mismatch proceeds toward OTA-reason/shutdown path at0x2c0e28ae..28e8. These instructions do not implement a numeric greater-than anti-downgrade test. Cannot generalize to138 or bootloader policy.'},
  {'claim':'NV extension main/backup records are configuration copies with schema/CRC checks','addresses':['0x2c148a34..8a54','0x2c148348..83e0','0x2c148bc0..bde','0x2c148bfa..8cce','0x2c148db0..ddc'], 'details':'NV mainbase0x283FC000 and backup+0x1000. Validity routine requiresmagic0x4E455860,low16bitsversion0x12,size<=0xFF0,CRCmatchandpayloadsize<=0xF10. Inittemplateword0x00030012andpayload0xF10. Invalid/old records can trigger rebuild/default initialization. This is not firmware A/B recovery;138NVschema and preserved field semantics are unknown.'},
  {'claim':'Application watchdog IRQ paths do not establish old-firmware selection','addresses':['0x2c10e99c..e9cc','0x2c10e9e0..ea28'], 'details':'Both invoke diagnostic/assert machinery,with IRQ-state context. No old-image selection or trialbootcounter was identified in these specific handlers.'}
 ],
 'inferences':[
  {'claim':'Observed normal path resembles received compressed package staging plus low-flash activation record','basis':'Original package is18LZMAstreams,normal receive base0x254000,commitrecord0x1000,applicationimageoffset0x18000. This description does not prove boot-time decompression or old-image retention.'},
  {'claim':'Final installation/boot decisions cross the supplied sample boundary','basis':'Sample excludes flash0..0x17FFF yet app accesses recordat0x1000 and hardwareversionat0x2000; supplied code establishes those requests,not the bootloader consumer. No bootloader recovery implementation can be examined from this sample.'},
  {'claim':'Normal App OTA depends on the application command dispatcher being alive','basis':'03xx transport handler0x2c0f31a4 reaches application0x2c0e06e4; cannot serve as independent failed-boot recovery unless separate ROM/bootloader transport is proved.'}
 ],
 'unresolved':[
  'Connected138 downgrade/version/antirollback and signature policy;123receivingcodecannotanswerit',
  'Actualbootloader image,power-failureatomicity,journaling,decompression,erase/programsequenceandwhetheractivecodegetsreplaced',
  'Whetherany complete oldfirmwarebackup,A/B trialslot,successfulbootconfirmation,bootcounterorwatchdog rollback exists',
  'Independent recovery mode invocation and transport on this exact Free4 hardware,including whetherit works when appcannotboot',
  'Availabilityoforiginal138packageorfullflashdump anddevice-specificcalibration/NVbackups',
  '138 NVschemaandcompatibilitywith1230x12recordformat;possibleconfigurationrebuilddoesnotprovefunctionalcompatibility',
  'Genericota_control_init at0x2c0cd3ec passes flash_size-0x2000region to module0xA,overlapping metadatafactoryrange ifflashsizeassumptionholds. Do not assign this as actual bootcontrol or factoryoverwrite:range/API/controllersemanticsnotresolved. Normalcommitrequests useoffset0x1000,notthisarithmeticbase.'
 ],
 'negative_search_boundary':{'strings_patterns':'rollback,boot_count,boot counter,antirollback,downgrade,signature,secure boot,lzma,decompress,wdt','limitation':'Bounded strings search and selected handler disassembly. Absence of terms is not proof of feature absence,especiallyROMstrings/codeoutside sample.'},
 'files': ['startup-data-copy.txt','app-protocol-ota-forward.txt','cmd-030x-dispatch-exact.txt','ota-control.txt','boot-info-record.txt','validation-crc-reader.txt','normal-ota-validation.txt','ota-mode-callbacks.txt','common-flash-interface.txt','post-upgrade-startup.txt','version-and-crc-readers.txt','nv-validity-check.txt','nv-record-init.txt','watchdog.txt']
}
(W/'recovery-findings.json').write_text(json.dumps(f,ensure_ascii=False,indent=2)+'\n')
print(json.dumps({'sha256':H,'vtable_validators':[(x['selected_mode'],x['validate_slot_0x24'])for x in mode_tables],'jump_targets':branches,'verdict':f['verdict']},ensure_ascii=False,indent=2))
