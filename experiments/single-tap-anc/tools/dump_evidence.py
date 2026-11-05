#!/usr/bin/env python3
"""Write (or --check) the B140 disassembly excerpts behind analysis/findings.md. Offline; needs capstone."""
import argparse, json, sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parent))
from fwdis import *

# name -> (note, [(lo, hi), ...]); all addresses are B140 (= official 123 layout) virtual addresses.
RANGES = {
    'capsensor-click-event': ('app_capsensor_click_event: touch event (r0-1 indexes the tbh) -> key code passed to 0x2C0D8B68. '
        'Case 7 (touch event 8) -> key 1 = click, unless timer 0x200E30E8 (armed by the double-click path) is running',
        [(0x2C10DF88, 0x2C10E1E8)]),
    'key-handler-registration': ('0x2C0D8B68 forwards to the callback stored at 0x200B45B8; 0x2C0F7FBC registers 0x2C0F7DA8 there. '
        '0x2C0F7DA8 remaps key codes (1->1 click, 2->2, 3->3, 6->6 longpress, 0xB->7) and posts 0x2C0F7EE4, '
        'which calls the handler stored by 0x2C0F8044; 0x2C0B60A2 registers 0x2C0B4518 (enco UI key dispatcher)',
        [(0x2C0D8B50, 0x2C0D8B80), (0x2C0F7DA8, 0x2C0F7F3C), (0x2C0F7FBC, 0x2C0F7FE0), (0x2C0F8044, 0x2C0F804C), (0x2C0B60A2, 0x2C0B60A8)]),
    'earside': ('debug command parser: "earside L" stores 0, "earside R" stores 1 at 0x200B286C+0 (local ear side)',
        [(0x2C0B5640, 0x2C0B5722)]),
    'key-lookup': ('function-code lookup used by dispatcher/executor: r0=local side (0 L / 1 R), r1=UI event. '
        'Normal mode (+0x1C4==0): L click +0x3C, double +0x3D, triple +0x3E, long +0x41; R click +0x45, double +0x46, triple +0x47, long +0x4A',
        [(0x2C0B01E8, 0x2C0B037A)]),
    'key-defaults': ('key-function defaults: word +0x3C=0x06050400 (L click 0, double 4, triple 5), word +0x44=0x05040000 '
        '(R click +0x45 = 0, double 4, triple 5), +0x41=+0x4A=0x0B (long press = noise control)',
        [(0x2C0B0384, 0x2C0B03DC)]),
    'key-get-set': ('protocol-side get 0x2C0B9110(r0 dev 2=L 3=R, r1 action 0=click..6) and set 0x2C0B91D4(dev 2/3/5=both, action, func). '
        'Set has no function-code filter; it persists via 0x2C0E3600(1,5,0x200B289F,0x25) and schedules 0x2C0B18C0 (500ms peer sync)',
        [(0x2C0B9110, 0x2C0B91D0), (0x2C0B91D4, 0x2C0B9374)]),
    'protocol-key-item': ('0x0401 item handler: [deviceType 1/2/4 -> 2/3/5, button, action, function]. action 1->0 click, 2->1 double, '
        '3->2 triple, 4->5 long, 5 slide (two calls), 6->6; function via proto->internal table 0x2C22066C (8 -> 0x0B)',
        [(0x2C0BBB80, 0x2C0BBC98)]),
    'key-dispatch': ('enco UI key dispatcher 0x2C0B4518: r8=local side, func=lookup(side,event); func 0x0B is blocked only when '
        '0x2C0EC250 says the cycle mask cannot cycle; event 1 plays prompt 0x26 then reaches executor 0x2C0B3EEC',
        [(0x2C0B4518, 0x2C0B4672), (0x2C0B47F4, 0x2C0B480C), (0x2C0B4948, 0x2C0B4974)]),
    'key-executor': ('executor 0x2C0B3EEC: after reporting the event, switch on event-1; click (case 0), triple, long press and event 7 '
        'go to 0x2C0B42AE -> func=lookup(side,event) -> 0x2C0B3A58(func,0,0), the same call for click and long press',
        [(0x2C0B402E, 0x2C0B4070), (0x2C0B42AE, 0x2C0B42C4)]),
    'key-function-exec': ('0x2C0B3A58(func): optional delayed execution via 0x2C0B39A0, then switch on func-1; '
        'case 10 (func 0x0B) -> 0x2C0EB61C app_manage_anc_status_change, independent of which gesture fired',
        [(0x2C0B39A0, 0x2C0B3A30), (0x2C0B3A58, 0x2C0B3B0A)]),
    'anc-cycle': ('app_manage_anc_status_change: walk next-mode table 0x2C2255E4 from current mode (0x2009DBD3) until a mode allowed by '
        'cycle mask 0x2009DBD4 (OFF bit0, TRANSPARENCY bit1, ANC bit2 ...); apply timer at 0x2C0EB724 is the B139 500-tick edit',
        [(0x2C0EB61C, 0x2C0EB740), (0x2C0EB79C, 0x2C0EB7E0)]),
    'anc-cycle-guard': ('0x2C0EC250: inspects cycle mask 0x2009DBD4; nonzero return makes the dispatcher drop noise-control key presses',
        [(0x2C0EC250, 0x2C0EC32A)]),
    'key-config-sync': ('0x2C0B18C0: after a set, (re)start a 500ms timer whose callback syncs key configuration to the peer',
        [(0x2C0B18C0, 0x2C0B1900)]),
}
TABLES = {
    'protocol-function-to-internal': (0x2C22066C, 29, 'index = protocol function - 1; value = internal function code'),
    'internal-function-to-protocol': (0x2C220654, 23, 'index = internal function - 1; value = protocol function code'),
    'anc-next-mode': (0x2C2255E4, 9, 'next[manager mode]; manager modes 0 STRONG,1 BALANCE,2 WEAK,3 TRANSPARENCY,4 TALKTHRU,5 OFF,6 SMART,7 NC,8 MAX'),
}
# The only byte differences from official 123 inside these ranges; anything else means the layout assumption broke.
EXPECTED_DIFFS_VS_123 = {0x2C0EB724: ('40f2dc50', '4ff4fa70')}

def render(img):
    files = {}
    for name, (note, segments) in RANGES.items():
        lines = [f'# {note}', f'# source program sha256 {B140_PROGRAM_SHA} (B140; identical to official 123 here except noted)', '']
        for lo, hi in segments:
            lines += [f'## {lo:08x}-{hi:08x}'] + img.disasm(lo, hi) + ['']
        files[f'{name}.txt'] = '\n'.join(lines)
    lines = [f'# byte tables, source program sha256 {B140_PROGRAM_SHA}', '']
    for name, (va, n, note) in TABLES.items():
        o = img.offset(va); vals = list(img.data[o:o + n])
        lines += [f'## {name} @ {va:08x} ({note})', ', '.join(f'{i + 1}:{v:#x}' for i, v in enumerate(vals)), '']
    files['tables.txt'] = '\n'.join(lines)
    return files

def diff_vs_123(b140, o123):
    found = {}
    spans = [s for _, segs in RANGES.values() for s in segs] + [(va, va + n) for va, n, _ in TABLES.values()]
    for lo, hi in spans:
        o = lo - BASE
        a = o
        while a < hi - BASE:
            if b140[a] != o123[a]:
                start = a
                while a < hi - BASE and b140[a] != o123[a]: a += 1
                found[start + BASE] = (o123[start:a].hex(), b140[start:a].hex())
            a += 1
    return found

def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--check', action='store_true', help='compare saved excerpts and 123/B140 bytes; write checks/evidence-check.json')
    a = p.parse_args()
    b140 = load_b140(); img = Image(b140); files = render(img); out = EXP / 'analysis'
    diffs = diff_vs_123(b140, load_123())
    assert diffs == EXPECTED_DIFFS_VS_123, f'unexpected 123/B140 differences: {diffs}'
    if not a.check:
        out.mkdir(exist_ok=True)
        for name, text in files.items(): (out / name).write_text(text + '\n')
        print(json.dumps({'written': sorted(files)}, indent=2)); return
    mismatched = [n for n, t in files.items() if (out / n).read_text() != t + '\n']
    # The helper also accepts running141: every excerpted range must be byte-identical in the B141 image.
    b141, b141_sha = load_b141()
    spans = [s for _, segs in RANGES.values() for s in segs] + [(va, va + n) for va, n, _ in TABLES.values()]
    b141_range_diffs = [f'{lo:08x}-{hi:08x}' for lo, hi in spans if b140[lo - BASE:hi - BASE] != b141[lo - BASE:hi - BASE]]
    ok = not mismatched and not b141_range_diffs
    result = {'status': 'PASS' if ok else 'FAIL', 'scope': 'offline static excerpts; no device operations',
              'b140_program_sha256': B140_PROGRAM_SHA, 'official_123_program_sha256': OFFICIAL_123_PROGRAM_SHA,
              'b141_program_sha256': b141_sha,
              'excerpts_checked': sorted(files), 'mismatched_excerpts': mismatched,
              'differences_vs_official_123': {f'{k:08x}': {'official_123': o, 'b140': n} for k, (o, n) in sorted(diffs.items())},
              'b141_excerpted_ranges_differing_from_b140': b141_range_diffs,
              'b141_all_differences_from_b140': [{'va': f'{va:08x}', 'bytes': n} for va, n in diff_runs(b140, b141)],
              'note': 'only the B139 cycle-path apply timer (1500->500 ticks) differs from official 123 inside the excerpted ranges; '
                      'B141 differs from B140 only in the multipoint event handler and the version/CRC fields'}
    (EXP / 'checks').mkdir(exist_ok=True)
    (EXP / 'checks/evidence-check.json').write_text(json.dumps(result, ensure_ascii=False, indent=2) + '\n')
    print(json.dumps(result, ensure_ascii=False, indent=2))
    if not ok: raise SystemExit(1)

if __name__ == '__main__': main()
