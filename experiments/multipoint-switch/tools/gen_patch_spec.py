#!/usr/bin/env python3
"""Generate (or --check) patch-spec.json for the multipoint-switch experiment. Offline; needs capstone."""
import argparse, json, struct, sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parent))
from fwlib import *

SPEC = EXP / 'patch-spec.json'
TARGET_VERSION = '140'
DELAY_MS = 1000
AVRCP_PAUSED = 2

# Addresses inside app_bt_audio_event_handler (VA 0x2C15BC78) and its callees, B139 = 123 code layout.
HANDLER = (0x2C15BC78, 0x2C15C73C)
EXIT_R4 = 0x2C15BD1E          # epilogue: canary check, return r4
AVRCP_CONT = 0x2C15BD7A       # 'cmp r6, #2' after the AVRCP status traces
PREAMBLE = 0x2C15BD4C         # mov.w ip,#1 (trace argument only)
CAVE, CAVE_END = 0x2C15BD50, 0x2C15BD7A
HOOK = 0x2C15BE92             # trace after bl 0x2C111E98 in the 'both devices streaming' exit
GET_DEVICE = 0x2C1523EC       # app_bt_get_device(id)
TIMER_START = 0x2C1B34DC      # osTimerStart(id, ms)

# B141 only.
ANY_CALL = 0x2C158594         # read-only: 1 if any device has callsetup (+0xCC), call (+0xCD) or SCO (+0xCE)
LINK_CHECK = 0x2C121AB0       # same guard as the stock event-0x2C switch path, called with the current device
SWITCH = 0x2C11E01C           # app_ibrt_if_switch_streaming_a2dp: refuses with SCO or fewer than 2 streams
HOLE3, HOLE3_END = 0x2C15BDD4, 0x2C15BDE6     # trace on the AVRCP play-status confirmation path, then b 0x2C15BD1E
DEAD, DEAD_END = 0x2C15C5A2, 0x2C15C5D2       # A2DP delay-play block; only entry is 0x2C15BE4A when app_bt_manager+0x351 != 0
DEAD_ENTRY_SOURCE = 0x2C15BE4A

def build_edits():
    pre = h(0x2403) + b_n(PREAMBLE + 2, AVRCP_CONT)              # movs r4,#3 ; b.n continue
    pc = CAVE; cave = b''
    def emit(x):
        nonlocal pc, cave; cave += x; pc += len(x)
    emit(bcond_n(pc, EXIT_R4, EQ))                                # trigger device is already current
    emit(bl(pc, GET_DEVICE))                                       # r0 = current device
    emit(bytes.fromhex('90f87c30'))                                # ldrb.w r3,[r0,#0x7c]  AVRCP play status
    emit(h(0x2B00 | AVRCP_PAUSED))                                 # cmp r3,#2
    emit(bcond_n(pc, EXIT_R4, NE))                                 # only an explicit PAUSED arms the switch
    emit(bytes.fromhex('90f88530'))                                # ldrb.w r3,[r0,#0x85]  quick-switch armed
    done = pc + 2 + 2 + 4 + 4 + 4 + 4
    emit(cbnz(pc, done, 3))
    emit(h(0x2301))                                                # movs r3,#1
    emit(bytes.fromhex('80f88530'))                                # strb.w r3,[r0,#0x85]
    emit(bytes.fromhex('d0f88800'))                                # ldr.w r0,[r0,#0x88]  QUICK_SWITCH_FILTER timer
    assert DELAY_MS == 1000
    emit(bytes.fromhex('4ff47a71'))                                # mov.w r1,#1000
    emit(bl(pc, TIMER_START))
    assert pc == done
    emit(b_n(pc, EXIT_R4))
    while pc < CAVE_END: emit(h(0xBF00))
    assert pc == CAVE_END
    hook = bytes.fromhex('96f8b302') + bytes.fromhex('a842') + b_n(HOOK + 6, CAVE)   # ldrb.w r0,[r6,#0x2b3]; cmp r0,r5; b.n cave
    return [
        ('avrcp_status_trace_preamble_compact', PREAMBLE, pre,
         'Keep the only live effect (r4=3) of the AVRCP status trace block and jump over the freed bytes to 0x2C15BD7A.'),
        ('paused_current_arm_quick_switch', CAVE, cave,
         'If the triggering device is not current and the current device AVRCP status is PAUSED with its quick-switch '
         'filter idle, set dev+0x85=1 and osTimerStart(dev+0x88, 1000). Exit returns 0 like the original path.'),
        ('both_streaming_exit_hook', HOOK, hook,
         'Replace the trace in the both-streaming exit with: r0=current a2dp id (app_bt_manager+0x2B3); compare with '
         'triggering id r5; branch to the cave. The following original b 0x2C15BD1E stays (now unreachable).'),
    ]

class Asm:
    """Sequential emitter for one contiguous span; pads with NOPs up to `end`."""
    def __init__(self, start, end): self.start, self.pc, self.end, self.code = start, start, end, b''
    def __call__(self, x):
        self.code += x; self.pc += len(x)
        if self.pc > self.end: raise ValueError(f'span {self.start:#x} overflow')
    def finish(self):
        while self.pc < self.end: self(h(0xBF00))
        return self.code

def build_edits_b141():
    b140 = {ident: (va, new) for ident, va, new, _ in build_edits()}
    # Planned addresses, checked against the emitted layout below.
    latest, out, arm = DEAD + 4, DEAD + 16, DEAD + 20
    flag_check = HOLE3 + 2

    a = Asm(CAVE, CAVE_END)                                        # entry, call guard, dispatch
    a(bcond_n(a.pc, EXIT_R4, EQ))                                   # triggering device is already current
    a(bl(a.pc, ANY_CALL))                                           # any callsetup / call / SCO on either device
    a(h(0x2800))                                                    # cmp r0,#0
    a(bcond_n(a.pc, EXIT_R4, NE))                                   # leave all call handling to stock code
    a(bytes.fromhex('96f8b302'))                                    # ldrb.w r0,[r6,#0x2b3]  current a2dp id
    a(bl(a.pc, GET_DEVICE))
    a(h(0x4680))                                                    # mov r8,r0  current device
    a(bytes.fromhex('97f87c30'))                                    # ldrb.w r3,[r7,#0x7c]  triggering device AVRCP status
    a(h(0x2B01))                                                    # cmp r3,#1 (PLAYING)
    a(bcond_w(a.pc, latest, EQ))                                    # latest explicit play wins
    a(bytes.fromhex('98f87c30'))                                    # ldrb.w r3,[r8,#0x7c]  current device AVRCP status
    a(h(0x2B00 | AVRCP_PAUSED))                                     # cmp r3,#2
    a(bcond_n(a.pc, EXIT_R4, NE))
    a(b_n(a.pc, flag_check))
    cave = a.finish()

    a = Asm(HOLE3, HOLE3_END)                                       # original path: movs r4,#0 at 0x2C15BDD2, then return
    a(b_n(a.pc, EXIT_R4))
    assert a.pc == flag_check
    a(bytes.fromhex('98f88530'))                                    # ldrb.w r3,[r8,#0x85]  quick-switch armed
    a(h(0x2B00))                                                    # cmp r3,#0
    a(bcond_n(a.pc, EXIT_R4, NE))
    a(b_w(a.pc, arm))
    hole3 = a.finish()

    a = Asm(DEAD, DEAD_END)
    a(b_w(a.pc, EXIT_R4))                                           # former delay-play entry now just returns
    assert a.pc == latest
    a(h(0x4640))                                                    # mov r0,r8
    a(bl(a.pc, LINK_CHECK))                                         # same guard as stock event 0x2C
    a(cbz(a.pc, out, 0))
    a(bl(a.pc, SWITCH))                                             # synchronized switch to the other streaming device
    assert a.pc == out
    a(b_w(a.pc, EXIT_R4))
    assert a.pc == arm
    a(h(0x2301))                                                    # movs r3,#1
    a(bytes.fromhex('88f88530'))                                    # strb.w r3,[r8,#0x85]
    a(bytes.fromhex('d8f88800'))                                    # ldr.w r0,[r8,#0x88]  QUICK_SWITCH_FILTER timer
    a(bytes.fromhex('4ff47a71'))                                    # mov.w r1,#1000
    a(bl(a.pc, TIMER_START))
    a(b_n(a.pc, out))
    dead = a.finish()

    pre_va, pre = b140['avrcp_status_trace_preamble_compact']
    hook_va, hook = b140['both_streaming_exit_hook']
    return [
        ('avrcp_status_trace_preamble_compact', pre_va, pre,
         'Same as B140: keep r4=3 of the AVRCP status trace block and jump over the freed bytes to 0x2C15BD7A.'),
        ('b141_entry_call_guard_dispatch', CAVE, cave,
         'Exit unless the triggering device is not current and no device has callsetup/call/SCO (0x2C158594). '
         'r8=current device. Triggering device AVRCP PLAYING -> latest-play switch; else current PAUSED -> flag check.'),
        ('avrcp_confirm_trace_to_flag_check', HOLE3, hole3,
         'The AVRCP confirmation path keeps r4=0 and returns at once (trace removed). Freed bytes: if the current '
         'device quick-switch filter is idle, continue to the 1000ms arming code.'),
        ('both_streaming_exit_hook', hook_va, hook,
         'Same as B140: r0=current a2dp id; compare with triggering id r5; branch to the entry code.'),
        ('delay_play_dead_block_to_switch_and_arm', DEAD, dead,
         'Former A2DP delay-play block (entry needs app_bt_manager+0x351 != 0, only ever written 0 at init) now returns at '
         'its entry. Latest-play: if 0x2C121AB0(current) then app_ibrt_if_switch_streaming_a2dp. Arm: dev+0x85=1 and '
         'osTimerStart(dev+0x88, 1000) exactly as B140.'),
    ]

def branch_targets_into(md, prog, spans):
    """All branches in the code area whose target lands in any span (end-exclusive)."""
    hits = []
    def inside(t): return any(lo <= t < hi for lo, hi in spans)
    for o in range(0, 0x1B8000, 2):                                # 32-bit B.W/BL by halfword scan (alignment-safe)
        h1 = u16(prog, o)
        if h1 & 0xF800 != 0xF000: continue
        i = next(md.disasm(prog[o:o + 4], BASE + o, count=1), None)
        if i and i.mnemonic.split('.')[0] in ('b', 'bl', 'beq', 'bne', 'bhi', 'bls', 'bge', 'blt', 'bgt', 'ble', 'bcs', 'bcc', 'bmi', 'bpl', 'bvs', 'bvc', 'bhs', 'blo') \
                and i.size == 4 and i.op_str.startswith('#') and inside(int(i.op_str[1:], 16)):
            hits.append(f'{i.address:08x} {i.mnemonic} {i.op_str}')
    lo, hi = HANDLER                                                # 16-bit branches and tbh tables of the host function
    for i in md.disasm(prog[lo - BASE:hi - BASE], lo):
        if i.size == 2 and i.mnemonic.startswith(('b', 'cb')) and i.op_str.split(', ')[-1].startswith('#') \
                and inside(int(i.op_str.split(', ')[-1][1:], 16)):
            hits.append(f'{i.address:08x} {i.mnemonic} {i.op_str}')
    table = 0x2C15BCBA
    for k in range(0x2A):
        t = table + 2 * u16(prog, table - BASE + 2 * k)
        if inside(t): hits.append(f'tbh[event {k + 3:#x}] -> {t:08x}')
    return sorted(set(hits))

def generate():
    prog = load_b139(); md = disassembler(); edits = []
    patched = bytearray(prog)
    for ident, va, new, effect in build_edits():
        o = va - BASE; old = prog[o:o + len(new)]
        patched[o:o + len(new)] = new
        edits.append({'id': ident, 'address_hex': f'{va:#010x}', 'raw_offset_hex': f'{o:#x}', 'length': len(new),
                      'expected_hex': old.hex(), 'replacement_hex': new.hex(), 'effect': effect,
                      'before_disassembly': disasm_lines(md, old, va), 'after_disassembly': disasm_lines(md, new, va)})
    freed = [(PREAMBLE + 4, CAVE_END), (HOOK, HOOK + 8)]
    reach_before = branch_targets_into(md, prog, freed)
    reach_after = [x for x in branch_targets_into(md, bytes(patched), [(CAVE, CAVE_END)])
                   if not CAVE <= int(x[:8], 16) < CAVE_END]       # the cave's own forward cbnz is internal
    expected_after = [f'{HOOK + 6:08x} b #{CAVE:#x}']
    if reach_before: raise ValueError('Original code branches into reused bytes: ' + ', '.join(reach_before))
    if reach_after != expected_after: raise ValueError('Unexpected entries into the cave: ' + ', '.join(reach_after))
    return {
        'schema_version': 1,
        'status': 'OFFLINE_EXPERIMENT_NOT_VALIDATED_ON_DEVICE',
        'source': {'ota': 'firmware/B139/EXPERIMENTAL_B139.ota.bin', 'ota_sha256': B139_OTA_SHA,
                   'program': 'firmware/B139/EXPERIMENTAL_B139.program.bin', 'program_sha256': B139_PROGRAM_SHA,
                   'code_base_version': 123, 'source_version': '139', 'chip': 'best1502p', 'pid': '068C10',
                   'code_base_hex': f'{BASE:#x}'},
        'target_version': TARGET_VERSION,
        'behaviour': {'trigger': 'B starts streaming or reports AVRCP PLAYING while both devices stream and A is current',
                      'condition': 'A AVRCP play status == PAUSED(2) and A quick-switch filter idle',
                      'action': f'start A QUICK_SWITCH_FILTER timer for {DELAY_MS}ms; expiry uses the original callback 0x2C15A5E0',
                      'unchanged': ['A PLAYING (including silent playback) never triggers',
                                    'STOPPED/unknown status never triggers',
                                    'original 2000ms paused-path timer and 500ms AVRCP confirmation',
                                    'focus policy app_bt_audio_music_ext_policy 0x2C158C3C',
                                    'B139 ANC edits and protected regions']},
        'hook_context': {'r4': 0, 'r5': 'triggering device id', 'r6': 'app_bt_manager 0x200FC090',
                         'r7': 'triggering device', 'flags': 'set by cmp in hook, consumed by first cave instruction',
                         'callees': {f'{GET_DEVICE:#010x}': 'app_bt_get_device', f'{TIMER_START:#010x}': 'osTimerStart'},
                         'exit': f'{EXIT_R4:#010x} returns r4 (0) exactly like the replaced b 0x2C15BD1E'},
        'device_fields': {'0x7c': 'AVRCP play status (0 stopped, 1 playing, 2 paused)', '0x85': 'quick-switch filter armed',
                          '0x88': 'APP_AVRCP_QUICK_SWITCH_FILTER timer id', 'app_bt_manager+0x2B3': 'current playing a2dp id'},
        'edits': edits,
        'reachability': {'original_branches_into_reused_bytes': reach_before, 'patched_entries_into_cave': reach_after},
        'anc_spec_still_enforced': 'config/patch-spec-123.json',
        'limitations': ['Static analysis plus emulation only; no runtime, acoustic, TWS sync, battery or stability validation.',
                        'Does not address A reporting PLAYING while silent.',
                        'Reliable recovery is not verified.'],
    }

def generate_b141():
    prog = load_b139(); md = disassembler(); edits = []
    patched = bytearray(prog)
    for ident, va, new, effect in build_edits_b141():
        o = va - BASE; old = prog[o:o + len(new)]
        patched[o:o + len(new)] = new
        edits.append({'id': ident, 'address_hex': f'{va:#010x}', 'raw_offset_hex': f'{o:#x}', 'length': len(new),
                      'expected_hex': old.hex(), 'replacement_hex': new.hex(), 'effect': effect,
                      'before_disassembly': disasm_lines(md, old, va), 'after_disassembly': disasm_lines(md, new, va)})
    patched = bytes(patched)
    # Bytes whose original meaning is replaced must have no other entry; span starts that stay entries are excluded.
    freed = [(PREAMBLE + 4, CAVE_END), (HOOK, HOOK + 8), (HOLE3 + 1, HOLE3_END), (DEAD + 1, DEAD_END)]
    reach_before = branch_targets_into(md, prog, freed)
    dead_entries = branch_targets_into(md, prog, [(DEAD, DEAD + 1)])
    new_code = [(CAVE, CAVE_END), (HOLE3 + 2, HOLE3_END), (DEAD + 4, DEAD_END)]
    reach_after = [x for x in branch_targets_into(md, patched, new_code)
                   if not any(lo <= int(x[:8], 16) < hi for lo, hi in new_code)]
    if reach_before: raise ValueError('Original code branches into reused bytes: ' + ', '.join(reach_before))
    if dead_entries != [f'{DEAD_ENTRY_SOURCE:08x} bne.w #{DEAD:#x}']: raise ValueError('Unexpected delay-play entries')
    if reach_after != [f'{HOOK + 6:08x} b #{CAVE:#x}']: raise ValueError('Unexpected entries into new code: ' + ', '.join(reach_after))
    # The dead block's entry condition: app_bt_manager+0x351 is written only by the init word store at +0x350.
    init_store = prog[0x2C151ECA - BASE:0x2C151ECE - BASE].hex()
    if init_store != 'c5f85033' or prog[0x2C152074 - BASE:0x2C152078 - BASE] != bytes.fromhex('01000101'):
        raise ValueError('app_bt_manager init config store changed')
    return {
        'schema_version': 1,
        'status': 'OFFLINE_EXPERIMENT_NOT_VALIDATED_ON_DEVICE',
        'source': {'ota': 'firmware/B139/EXPERIMENTAL_B139.ota.bin', 'ota_sha256': B139_OTA_SHA,
                   'program': 'firmware/B139/EXPERIMENTAL_B139.program.bin', 'program_sha256': B139_PROGRAM_SHA,
                   'code_base_version': 123, 'source_version': '139', 'chip': 'best1502p', 'pid': '068C10',
                   'code_base_hex': f'{BASE:#x}'},
        'target_version': '141',
        'includes': 'all B140 behaviour; B140 cave bytes are rewritten into the B141 entry code',
        'behaviour': {
            'trigger': 'B starts streaming or reports AVRCP PLAYING while both devices stream and B is not current',
            'call_guard': 'no action at all if any device has callsetup, call or SCO (0x2C158594); stock call logic untouched',
            'latest_play': 'B AVRCP PLAYING -> if 0x2C121AB0(current) then app_ibrt_if_switch_streaming_a2dp '
                           '(same guard as stock event 0x2C; entry itself refuses with SCO or fewer than 2 streams)',
            'paused_current': f'else current PAUSED and filter idle -> start current QUICK_SWITCH_FILTER timer for {DELAY_MS}ms (B140)',
            'behaviour_change': 'pressing play on B while A plays switches to B; when B pauses, the stock paused path returns to A',
            'unchanged': ['every call, ringtone, SCO and second-call path', 'focus policies 0x2C158C3C / 0x2C158BC4 / 0x2C159338',
                          'stock 2000ms paused-path timer and 500ms AVRCP confirmation', 'B139 ANC edits and protected regions']},
        'hook_context': {'r4': 0, 'r5': 'triggering device id', 'r6': 'app_bt_manager 0x200FC090',
                         'r7': 'triggering device', 'r8': 'set to current device by the entry code (restored by the epilogue)',
                         'callees': {f'{ANY_CALL:#010x}': 'any call activity (read-only)', f'{GET_DEVICE:#010x}': 'app_bt_get_device',
                                     f'{LINK_CHECK:#010x}': 'link check used by stock event 0x2C',
                                     f'{SWITCH:#010x}': 'app_ibrt_if_switch_streaming_a2dp', f'{TIMER_START:#010x}': 'osTimerStart'},
                         'exit': f'{EXIT_R4:#010x} returns r4 (0) like the replaced b 0x2C15BD1E'},
        'invariants': {'app_bt_manager+0x351': 'only written by the init word store 0x01010001 at +0x350 (0x2C151ECA); '
                                               'so the delay-play block was unreachable',
                       'delay_play_entry_sources': dead_entries},
        'edits': edits,
        'reachability': {'original_branches_into_reused_bytes': reach_before, 'patched_entries_into_new_code': reach_after},
        'anc_spec_still_enforced': 'config/patch-spec-123.json',
        'limitations': ['Static analysis only; no emulation, runtime, acoustic, TWS sync, battery or stability validation.',
                        'A stale AVRCP PLAYING on B can make a short B stream (e.g. notification) take over until B suspends.',
                        'Reliable recovery is not verified.'],
    }

VARIANTS = {'b140': (generate, SPEC), 'b141': (generate_b141, EXP / 'b141' / 'patch-spec.json')}

def main():
    p = argparse.ArgumentParser(description=__doc__); p.add_argument('--check', action='store_true')
    p.add_argument('--variant', choices=sorted(VARIANTS), default='b140'); a = p.parse_args()
    make, path = VARIANTS[a.variant]
    spec = make(); text = json.dumps(spec, ensure_ascii=False, indent=2) + '\n'
    if a.check:
        if path.read_text() != text: raise SystemExit(f'{path.name} differs from regenerated definition')
        print(f'{path.relative_to(EXP)} matches regenerated definition'); return
    path.parent.mkdir(exist_ok=True); path.write_text(text); print(text)

if __name__ == '__main__': main()
