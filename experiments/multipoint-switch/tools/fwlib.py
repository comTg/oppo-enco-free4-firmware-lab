"""Shared offline helpers for the multipoint-switch experiment: image access, Thumb encoders, disassembly."""
from pathlib import Path
import hashlib, struct

EXP = Path(__file__).resolve().parents[1]
ROOT = EXP.parents[1]
B139_OTA = ROOT / 'firmware/B139/EXPERIMENTAL_B139.ota.bin'
B139_PROGRAM = ROOT / 'firmware/B139/EXPERIMENTAL_B139.program.bin'
B139_OTA_SHA = 'ac099061b9342f7a23dc755f7ef959072910a4c8f05f22910998aa169d9e2fe9'
B139_PROGRAM_SHA = '64c622c10a174120219abdacf787e03511b344de46ffa2a036cf2605852e0b18'
BASE = 0x2C018000
ALIASES = (0x2C018000, 0x0C018000, 0x28018000)

def sha(data): return hashlib.sha256(data).hexdigest()

def load_b139():
    data = B139_PROGRAM.read_bytes()
    if sha(data) != B139_PROGRAM_SHA: raise ValueError('B139 program SHA mismatch')
    return data

def u16(b, o): return struct.unpack_from('<H', b, o)[0]
def u32(b, o): return struct.unpack_from('<I', b, o)[0]

# Thumb-2 encoders for the few instructions the patch needs. Every result is re-checked by disassembly.
def h(x): return struct.pack('<H', x)

def b_n(pc, target):
    off = target - (pc + 4)
    if off % 2 or not -2048 <= off <= 2046: raise ValueError('b.n out of range')
    return h(0xE000 | ((off >> 1) & 0x7FF))

def bcond_n(pc, target, cond):
    off = target - (pc + 4)
    if off % 2 or not -256 <= off <= 254: raise ValueError('b<cond>.n out of range')
    return h(0xD000 | (cond << 8) | ((off >> 1) & 0xFF))

def cbnz(pc, target, rn, nonzero=True):
    off = target - (pc + 4)
    if off % 2 or not 0 <= off <= 126: raise ValueError('cbz/cbnz out of range')
    return h((0xB900 if nonzero else 0xB100) | (((off >> 6) & 1) << 9) | (((off >> 1) & 0x1F) << 3) | rn)

def cbz(pc, target, rn): return cbnz(pc, target, rn, nonzero=False)

def bl(pc, target):
    off = target - (pc + 4)
    if off % 2 or not -(1 << 24) <= off < (1 << 24): raise ValueError('bl out of range')
    s = (off >> 24) & 1; i1 = (off >> 23) & 1; i2 = (off >> 22) & 1
    j1 = (1 ^ i1) ^ s; j2 = (1 ^ i2) ^ s
    return h(0xF000 | (s << 10) | ((off >> 12) & 0x3FF)) + h(0xD000 | (j1 << 13) | (j2 << 11) | ((off >> 1) & 0x7FF))

def b_w(pc, target):
    off = target - (pc + 4)
    if off % 2 or not -(1 << 24) <= off < (1 << 24): raise ValueError('b.w out of range')
    s = (off >> 24) & 1; i1 = (off >> 23) & 1; i2 = (off >> 22) & 1
    j1 = (1 ^ i1) ^ s; j2 = (1 ^ i2) ^ s
    return h(0xF000 | (s << 10) | ((off >> 12) & 0x3FF)) + h(0x9000 | (j1 << 13) | (j2 << 11) | ((off >> 1) & 0x7FF))

def bcond_w(pc, target, cond):
    off = target - (pc + 4)
    if off % 2 or not -(1 << 20) <= off < (1 << 20): raise ValueError('b<cond>.w out of range')
    s = (off >> 20) & 1; j2 = (off >> 19) & 1; j1 = (off >> 18) & 1
    return h(0xF000 | (s << 10) | (cond << 6) | ((off >> 12) & 0x3F)) + h(0x8000 | (j1 << 13) | (j2 << 11) | ((off >> 1) & 0x7FF))

EQ, NE = 0, 1

def disassembler():
    from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB, CS_MODE_MCLASS, CS_MODE_LITTLE_ENDIAN
    md = Cs(CS_ARCH_ARM, CS_MODE_THUMB | CS_MODE_MCLASS | CS_MODE_LITTLE_ENDIAN)
    md.detail = True
    return md

def disasm_lines(md, data, va):
    out = []; end = va
    for i in md.disasm(data, va):
        out.append(f'{i.address:08x} {i.bytes.hex():10s} {i.mnemonic} {i.op_str}'.rstrip()); end = i.address + i.size
    if end != va + len(data): raise ValueError(f'Undecodable bytes at {end:08x}')
    return out
