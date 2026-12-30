#!/usr/bin/env python3
"""Generate (or --check) patch-spec.json for B142. Offline; needs capstone."""
import argparse, hashlib, json, struct, sys
from pathlib import Path
EXP = Path(__file__).resolve().parents[1]
ROOT = EXP.parents[1]
SPEC = EXP / 'patch-spec.json'
B141 = ROOT / 'experiments/multipoint-switch/b141/firmware'
OTA_SHA = '3f1a24e1930f33633ec15ce4704eff8fcac82f5a1712431051c8d9ae9e1582f6'
PROGRAM_SHA = 'dd3f21bcb231f169e491e10b5a20556ea22d17d53f4dda00185d17010ea9cd1c'
BASE = 0x2C018000
OS_DELAY, APPLY_TIMER, APP_NOTIFY_TIMER = 0x2C1B16E4, 0x2C0EAC8C, 0x2C0B228C
TAP_TABLE = 0x2C2369F0

def mov_w(rd, imm8):                                    # mov.w rd, #imm8 (T2, no rotation)
    return struct.pack('<HH', 0xF04F, (rd << 8) | imm8)
def movs(rd, imm8): return struct.pack('<H', 0x2000 | (rd << 8) | imm8)

# id, VA, new bytes, kind, context (address, expected instruction) proving what the constant feeds, effect
EDITS = [
    ('single_tap_confirm_300', TAP_TABLE + 0x10, struct.pack('<H', 300), 'data', [
        (0x2C117CDE, 'ldr r3, [pc, #0xac]'), (0x2C117CE2, 'ldrh.w ip, [r3, #0x10]'),
        (0x2C11A580, 'ldr r1, [pc, #0x1d8]'), (0x2C11A582, 'ldrh r1, [r1, #0x10]'), (0x2C11A584, 'cmp r1, r3')],
     'Touch table +0x10: wait after the first tap is released before reporting a single tap, 400 -> 300 ms.'),
    ('cycle_status_initial_timer_200', 0x2C0EB724, mov_w(0, 200), 'code', [
        (0x2C0EB728, 'strb r4, [r3]'), (0x2C0EB72A, f'bl #{APPLY_TIMER:#x}')],
     'Gesture path (tap/long press): ANC apply timer 500 -> 200 ms (stock 1500).'),
    ('specified_mode_initial_timer_200', 0x2C0EBECC, mov_w(0, 200), 'code', [
        (0x2C0EBED0, f'bl #{APPLY_TIMER:#x}')],
     'App-selected mode path: ANC apply timer 500 -> 200 ms (stock 1500).'),
    ('both_worn_anc_timer_200', 0x2C0EBD8A, mov_w(3, 200), 'code', [
        (0x2C0EBD8E, 'mov r7, r3'), (0x2C0EBDA0, 'mov r0, r7'), (0x2C0EBDA6, f'bl #{APPLY_TIMER:#x}'),
        (0x2C0EBCCA, 'mov r0, r7'), (0x2C0EBCCC, f'bl #{APP_NOTIFY_TIMER:#x}')],
     'Both earbuds worn: ANC apply timer and the matching App status notification 800 -> 200 ms.'),
    ('fadeout_step_25', 0x2C107176, movs(0, 25), 'code', [
        (0x2C107140, 'movs r7, #0xa'), (0x2C107178, f'bl #{OS_DELAY:#x}'), (0x2C10717C, 'subs r7, #1')],
     'app_anc_fadeout: 10 steps of 45 -> 25 ms (450 -> 250 ms). Fade-in stays 450 ms to cover anc_set_switching_delay(450).'),
]
EXPECTED_OLD = {'single_tap_confirm_300': '9001', 'cycle_status_initial_timer_200': '4ff4fa70',
                'specified_mode_initial_timer_200': '4ff4fa70', 'both_worn_anc_timer_200': '4ff44873', 'fadeout_step_25': '2d20'}

def generate():
    from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB, CS_MODE_MCLASS
    md = Cs(CS_ARCH_ARM, CS_MODE_THUMB | CS_MODE_MCLASS)
    prog = (B141 / 'EXPERIMENTAL_B141.program.bin').read_bytes()
    if hashlib.sha256(prog).hexdigest() != PROGRAM_SHA: raise ValueError('B141 program SHA mismatch')
    if hashlib.sha256((B141 / 'EXPERIMENTAL_B141.ota.bin').read_bytes()).hexdigest() != OTA_SHA: raise ValueError('B141 OTA SHA mismatch')
    def one(data, va):
        i = next(md.disasm(data, va, 1)); return i, f'{i.mnemonic} {i.op_str}'
    edits = []
    for ident, va, new, kind, context, effect in EDITS:
        o = va - BASE; old = prog[o:o + len(new)]
        if old.hex() != EXPECTED_OLD[ident]: raise ValueError(f'{ident}: unexpected original bytes {old.hex()}')
        for a, text in context:
            got = one(prog[a - BASE:a - BASE + 4], a)[1]
            if got != text: raise ValueError(f'{ident}: context {a:#x} is "{got}", expected "{text}"')
        e = {'id': ident, 'address_hex': f'{va:#010x}', 'raw_offset_hex': f'{o:#x}', 'length': len(new), 'kind': kind,
             'expected_hex': old.hex(), 'replacement_hex': new.hex(), 'effect': effect,
             'context': [f'{a:08x} {t}' for a, t in context]}
        if kind == 'code':
            (b, bt), (n, nt) = one(old, va), one(new, va)
            if b.size != len(old) or n.size != len(new): raise ValueError(ident + ': instruction size changed')
            e['before_disassembly'], e['after_disassembly'] = bt, nt
        else:
            e['before_value'], e['after_value'] = struct.unpack('<H', old)[0], struct.unpack('<H', new)[0]
        edits.append(e)
    # The two literal loads used by the tap window really point at the touch table.
    for load in (0x2C117CDE, 0x2C11A580):
        imm = one(prog[load - BASE:load - BASE + 4], load)[1].split('#')[1].rstrip(']')
        if struct.unpack_from('<I', prog, ((load + 4) & ~3) + int(imm, 16) - BASE)[0] != TAP_TABLE: raise ValueError('Touch table literal moved')
    regions = json.loads((ROOT / 'config/patch-spec-123.json').read_text())['protected_regions']
    touched = {n: [e['id'] for e in edits if int(r['start_raw'], 16) < int(e['raw_offset_hex'], 16) + e['length']
                   and int(e['raw_offset_hex'], 16) < int(r['end_raw_exclusive'], 16)] for n, r in regions.items()}
    touched = {n: v for n, v in touched.items() if v}
    if touched != {'app_anc_fadeout': ['fadeout_step_25']}: raise ValueError(f'Unexpected protected-region overlap: {touched}')
    return {
        'schema_version': 1, 'status': 'OFFLINE_EXPERIMENT_NOT_VALIDATED_ON_DEVICE',
        'source': {'ota': 'experiments/multipoint-switch/b141/firmware/EXPERIMENTAL_B141.ota.bin', 'ota_sha256': OTA_SHA,
                   'program': 'experiments/multipoint-switch/b141/firmware/EXPERIMENTAL_B141.program.bin', 'program_sha256': PROGRAM_SHA,
                   'code_base_version': 123, 'source_version': '141', 'chip': 'best1502p', 'pid': '068C10', 'code_base_hex': f'{BASE:#x}'},
        'target_version': '142',
        'includes': 'everything in B141 (B139 ANC gate, B140/B141 multipoint); only the constants below change',
        'nominal_wait_ms': {'single_tap_to_switched': {'B141': 400 + 500 + 200 + 450 + 100 + 450, 'B142': 300 + 200 + 200 + 250 + 100 + 450},
                            'both_worn_timer': {'B141': 800, 'B142': 200}, 'scope': 'sum of requested waits read from code, not a measurement'},
        'edits': edits,
        'supersedes_b139_edits': {'cycle_status_initial_timer_500': 'cycle_status_initial_timer_200',
                                  'specified_mode_initial_timer_500': 'specified_mode_initial_timer_200'},
        'kept_b139_edits': ['anc_prompt_gate_no_retry_7_12'],
        'protected_region_exceptions': {'app_anc_fadeout': {
            'edit': 'fadeout_step_25', 'approved': 'user, 2026-12-29',
            'rule': 'restoring the edit bytes must reproduce the original protected-region SHA256'}},
        'unchanged': ['all multipoint and call code', 'double/triple tap follow-up wait (touch table +0x12)', 'long press 1500 ms',
                      'fade-in, 100 ms gap, 600 ms ANC open settle', 'first-ear 1400 ms, single-ear 100 ms, take-off immediate'],
        'limitations': ['Static analysis only; no runtime, acoustic, TWS sync, battery or stability validation.',
                        'The tap window is shared with taps made during calls.', 'Reliable recovery is not verified.'],
    }

def main():
    p = argparse.ArgumentParser(description=__doc__); p.add_argument('--check', action='store_true'); a = p.parse_args()
    text = json.dumps(generate(), ensure_ascii=False, indent=2) + '\n'
    if a.check:
        if SPEC.read_text() != text: raise SystemExit('patch-spec.json differs from regenerated definition')
        print('patch-spec.json matches regenerated definition'); return
    SPEC.write_text(text); print(text)
if __name__ == '__main__': main()
