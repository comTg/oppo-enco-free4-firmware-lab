"""Offline helpers for the single-tap experiment: B140 image access and jump-table-aware Thumb disassembly."""
from pathlib import Path
import hashlib, re, struct

EXP = Path(__file__).resolve().parents[1]
ROOT = EXP.parents[1]
B140_PROGRAM = ROOT / 'experiments/multipoint-switch/firmware/EXPERIMENTAL_B140.program.bin'
B140_PROGRAM_SHA = 'f01e7b96ae14ec3da190bee6ad7c7cd36df23a75093f4b9e1dfd57d2da977c9a'
# B141 belongs to experiments/multipoint-switch/b141; its identity comes from that build receipt, not from here.
B141_PROGRAM = ROOT / 'experiments/multipoint-switch/b141/firmware/EXPERIMENTAL_B141.program.bin'
B141_RECEIPT = ROOT / 'experiments/multipoint-switch/b141/firmware/build-receipt.json'
OFFICIAL_123_PROGRAM = ROOT / 'firmware/official-123/firmware123-program.bin'
OFFICIAL_123_PROGRAM_SHA = '6b4b4a616f2b39ec2ce24640bd969009a54b8d61a2bd69d08e7fa715fb92bb69'
BASE = 0x2C018000
ALIASES = (0x2C018000, 0x0C018000, 0x28018000)

def sha(data): return hashlib.sha256(data).hexdigest()

def load(path, expected):
    data = Path(path).read_bytes()
    if sha(data) != expected: raise ValueError(f'{path} SHA mismatch')
    return data

def load_b140(): return load(B140_PROGRAM, B140_PROGRAM_SHA)
def load_123(): return load(OFFICIAL_123_PROGRAM, OFFICIAL_123_PROGRAM_SHA)

def load_b141():
    import json
    expected = json.loads(B141_RECEIPT.read_text())['program_sha256']
    return load(B141_PROGRAM, expected), expected

def diff_runs(a, b):
    """[(va, length)] of differing byte runs between two equal-length images."""
    assert len(a) == len(b), 'image length differs'
    runs = []; i = 0
    while i < len(a):
        if a[i] != b[i]:
            start = i
            while i < len(a) and a[i] != b[i]: i += 1
            runs.append((start + BASE, i - start))
        i += 1
    return runs

def disassembler():
    from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB, CS_MODE_MCLASS, CS_MODE_LITTLE_ENDIAN
    return Cs(CS_ARCH_ARM, CS_MODE_THUMB | CS_MODE_MCLASS | CS_MODE_LITTLE_ENDIAN)

class Image:
    def __init__(self, data):
        self.data = data; self.md = disassembler()

    def offset(self, va):
        for base in ALIASES:
            if base <= va < base + len(self.data): return va - base
        return None

    def u32(self, va): return struct.unpack_from('<I', self.data, self.offset(va))[0]

    def cstr(self, va):
        o = self.offset(va)
        if o is None: return None
        end = self.data.find(b'\0', o)
        s = self.data[o:end]
        return s.decode() if 0 < len(s) < 200 and all(32 <= c < 127 for c in s) else None

    def _literal(self, ins):
        """Annotate pc-relative literal loads with the word and, when printable, the C string it points to."""
        if not (ins.mnemonic.startswith('ldr') and '[pc' in ins.op_str): return ''
        m = re.search(r'#(0x[0-9a-f]+|\d+)\]', ins.op_str)
        lit = ((ins.address + 4) & ~3) + (int(m.group(1), 0) if m else 0)
        if self.offset(lit) is None or self.offset(lit) + 4 > len(self.data): return ''
        word = self.u32(lit); text = self.cstr(word)
        return f' ; [{lit:08x}]={word:08x}' + (f" '{text}'" if text else '')

    def disasm(self, lo, hi):
        """Linear sweep that decodes tbb/tbh and 'ldr pc, [rX, rY, lsl #2]' tables instead of treating them as code.
        The case count comes from the closest preceding 'cmp rN, #imm'; every table in the ranges used here is
        guarded that way, and the printed targets are re-checked against the code that follows."""
        out = []; a = lo; last_cmp = None
        while a < hi:
            o = self.offset(a)
            ins = next(self.md.disasm(self.data[o:o + 4], a, 1), None)
            if ins is None:
                out.append(f'{a:08x} {self.data[o:o + 2].hex():10s} .hword'); a += 2; continue
            out.append(f'{ins.address:08x} {ins.bytes.hex():10s} {ins.mnemonic} {ins.op_str}'.rstrip() + self._literal(ins))
            m = re.match(r'cmp(\.w)? \w+, #(0x[0-9a-f]+|\d+)$', f'{ins.mnemonic} {ins.op_str}')
            if m: last_cmp = int(m.group(2), 0)
            a += ins.size
            if ins.mnemonic in ('tbb', 'tbh') and last_cmp is not None:
                width = 1 if ins.mnemonic == 'tbb' else 2
                for k in range(last_cmp + 1):
                    e = self.data[self.offset(a) + k] if width == 1 else struct.unpack_from('<H', self.data, self.offset(a) + 2 * k)[0]
                    out.append(f'          case {k}: -> {a + 2 * e:08x}')
                a += (last_cmp + 1) * width; a += a & 1
            elif ins.mnemonic.startswith('ldr') and ins.op_str.startswith('pc, [r') and 'lsl #2' in ins.op_str and last_cmp is not None:
                table = (a + 3) & ~3  # preceded by 'adr rX, #4', which lands on the next word boundary
                for k in range(last_cmp + 1):
                    out.append(f'          case {k}: -> {self.u32(table + 4 * k) & ~1:08x}')
                a = table + 4 * (last_cmp + 1)
        return out
