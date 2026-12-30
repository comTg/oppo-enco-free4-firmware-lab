#!/usr/bin/env python3
"""Independent check of the archived B142 against B141 and official 123. Shares no code with build.py. Offline; needs capstone."""
import hashlib, json, lzma, re, struct, zlib
from pathlib import Path
from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB, CS_MODE_MCLASS
EXP = Path(__file__).resolve().parents[1]; ROOT = EXP.parents[1]; BASE = 0x2C018000
sha = lambda b: hashlib.sha256(b).hexdigest()
new = (EXP / 'firmware/EXPERIMENTAL_B142.program.bin').read_bytes(); ota = (EXP / 'firmware/EXPERIMENTAL_B142.ota.bin').read_bytes()
old = (ROOT / 'experiments/multipoint-switch/b141/firmware/EXPERIMENTAL_B141.program.bin').read_bytes()
receipt = json.loads((EXP / 'firmware/build-receipt.json').read_text())
assert (sha(new), sha(ota)) == (receipt['program_sha256'], receipt['ota_sha256']), 'receipt SHA mismatch'

at, raw = 4, b''                                         # unpack the container from scratch
for _ in range(18):
    n = struct.unpack_from('>I', ota, at)[0]; raw += lzma.decompress(ota[at + 4:at + 4 + n], format=lzma.FORMAT_ALONE); at += 4 + n
assert ota[:4] == b'\xff' * 4 and raw == new, 'OTA does not unpack to the archived program'
def crc_ok(b):
    m = list(re.finditer(rb'CRC32_OF_IMAGE=0x([0-9A-F]{8})', b))[-1]; return zlib.crc32(b[:m.start(1)]) == int(m[1], 16), m.start(1)
assert crc_ok(new)[0] and crc_ok(ota)[0], 'CRC'
assert re.findall(rb'\nSW_VER=(\d+)\n', new) == re.findall(rb'\nSW_VER=(\d+)\n', ota[at:]) == [b'142'], 'version'

# Every changed run must be one of these; values are what the CPU will read, decoded here rather than taken from the spec.
md = Cs(CS_ARCH_ARM, CS_MODE_THUMB | CS_MODE_MCLASS)
ins = lambda b, va: (lambda i: f'{i.mnemonic} {i.op_str}')(next(md.disasm(b[va - BASE:va - BASE + 4], va, 1)))
CODE = {0x2C0EB724: ('mov.w r0, #0x1f4', 'mov.w r0, #0xc8'), 0x2C0EBECC: ('mov.w r0, #0x1f4', 'mov.w r0, #0xc8'),
        0x2C0EBD8A: ('mov.w r3, #0x320', 'mov.w r3, #0xc8'), 0x2C107176: ('movs r0, #0x2d', 'movs r0, #0x19')}
SIZE = {0x2C107176: 2}
for va, (a, b) in CODE.items(): assert (ins(old, va), ins(new, va)) == (a, b), hex(va)
table = lambda b: struct.unpack_from('<16h', b, 0x2C2369F0 - BASE)
before, after = table(old), table(new)
assert [(i, x, y) for i, (x, y) in enumerate(zip(before, after)) if x != y] == [(8, 400, 300)], 'touch table'
approved = {o for va in CODE for o in range(va - BASE, va - BASE + SIZE.get(va, 4))} | {0x2C236A00 - BASE, 0x2C236A01 - BASE}
v = new.index(b'\nSW_VER=142\n') + 8; approved |= set(range(v, v + 3)) | set(range(crc_ok(new)[1], crc_ok(new)[1] + 8))
changed = {i for i, (x, y) in enumerate(zip(old, new)) if x != y}
assert len(old) == len(new) and changed <= approved, 'unapproved bytes'

# Call and multipoint code: whole audio-manager range and the HFP callback are byte-identical to B141.
same = {'audio_manager_and_hfp_2c151000_2c15e000': (0x2C151000, 0x2C15E000), 'ibrt_switch_entry_2c11df00_2c11e100': (0x2C11DF00, 0x2C11E100),
        'key_executor_and_call_media_2c0b3a58_2c0b4a00': (0x2C0B3A58, 0x2C0B4A00), 'call_media_2c0b8aa4_2c0b8ccc': (0x2C0B8AA4, 0x2C0B8CCC),
        'anc_mode_switch_impl': (0x2C1056FC, 0x2C10607C), 'fadein': (0x2C107048, 0x2C107100), 'gesture_state_machine': (0x2C11996C, 0x2C11A9A0)}
for name, (lo, hi) in same.items(): assert old[lo - BASE:hi - BASE] == new[lo - BASE:hi - BASE], name
result = {'status': 'PASS', 'scope': 'offline; shares no code with build.py', 'ota_sha256': sha(ota), 'program_sha256': sha(new),
          'changed_bytes': len(changed), 'changed_va': [f'{BASE + i:#010x}' for i in sorted(changed)],
          'instructions': {f'{va:#010x}': {'B141': a, 'B142': b} for va, (a, b) in CODE.items()},
          'touch_table_halfwords': {'B141': before, 'B142': after}, 'identical_ranges': sorted(same)}
(EXP / 'checks').mkdir(exist_ok=True)
(EXP / 'checks/build-check.json').write_text(json.dumps(result, indent=2) + '\n'); print(json.dumps(result, indent=1))
