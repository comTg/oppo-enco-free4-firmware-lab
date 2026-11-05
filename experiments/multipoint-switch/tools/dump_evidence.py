#!/usr/bin/env python3
"""Write the B139 disassembly excerpts behind analysis/findings.md. Offline; needs capstone."""
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parent))
from fwlib import *

RANGES = [
    ('music-ext-policy', 0x2C158C3C, 0x2C158CC8, 'app_bt_audio_music_ext_policy: focus arbitration between current holder (r0) and new request (r1)'),
    ('manager-init-config', 0x2C151E64, 0x2C151ED2, 'app_bt_manager_init: config bytes +0x338..+0x353 are written as constants'),
    ('focus-request', 0x2C1A5B68, 0x2C1A5CEE, 'focus request: empty stack grants; otherwise current holder ext_policy decides 0 fail / 1 grant / 2 delay'),
    ('focus-abandon', 0x2C1A5D2C, 0x2C1A5EF6, 'focus abandon: pop holder, next entry receives GAIN'),
    ('a2dp-request-focus', 0x2C15AC7C, 0x2C15AD24, 'A2DP focus request wrapper: DELAYED sets dev+0x110=-2, dev+0x115=1'),
    ('a2dp-focus-listener', 0x2C15AEE4, 0x2C15B178, 'A2DP focus change listener: LOSS / LOSS_TRANSIENT / GAIN handling'),
    ('event-avrcp-status', 0x2C15BD36, 0x2C15BDE6, 'event 1/2 AVRCP status: PAUSED waits 500ms (dev+0x8c), then continues at 0x2C15BD7A'),
    ('event-stream-start', 0x2C15BE1A, 0x2C15BE9C, 'events 0xA/0xB stream start and PLAYING: request focus; both-streaming exit at 0x2C15BE8E (hook site)'),
    ('event-stream-suspend', 0x2C15BF4C, 0x2C15BFC8, 'event 0xC stream suspend: stop quick switch, abandon focus'),
    ('event-paused-both-streaming', 0x2C15C392, 0x2C15C45C, 'PAUSED path: requires both devices streaming; current device arms quick switch'),
    ('event-arm-quick-switch', 0x2C15C6A8, 0x2C15C6EE, 'original arming: osTimerStart(dev+0x88, 2000), dev+0x85=1'),
    ('quick-switch-callback', 0x2C15A5E0, 0x2C15A62C, 'APP_AVRCP_QUICK_SWITCH_FILTER timer callback: switch only if still streaming and not PLAYING'),
    ('switch-streaming', 0x2C15C73C, 0x2C15C7EA, 'synchronized switch at trigger clock: event 0xD to the other streaming device'),
    ('ibrt-switch-entry', 0x2C11E01C, 0x2C11E062, 'app_ibrt_if_switch_streaming_a2dp: no SCO, >=2 streaming, run in BT thread'),
]

def main():
    prog = load_b139(); md = disassembler(); out = EXP / 'analysis'
    out.mkdir(exist_ok=True)
    for name, lo, hi, note in RANGES:
        lines = [f'# {note}', f'# source program sha256 {B139_PROGRAM_SHA}', '']
        lines += [f'{i.address:08x} {i.bytes.hex():10s} {i.mnemonic} {i.op_str}'.rstrip()
                  for i in md.disasm(prog[lo - BASE:hi - BASE], lo)]
        (out / f'{name}.txt').write_text('\n'.join(lines) + '\n')
        print(name, len(lines) - 3)

if __name__ == '__main__': main()
