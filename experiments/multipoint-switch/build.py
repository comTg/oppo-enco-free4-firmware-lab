#!/usr/bin/env python3
"""Build EXPERIMENTAL_B<target> from the archived B139 OTA using a patch-spec (default B140). Offline only; no device IO."""
import argparse, hashlib, json, lzma, pathlib, re, struct, zlib

EXP = pathlib.Path(__file__).resolve().parent
ROOT = EXP.parents[1]
CRC = b'CRC32_OF_IMAGE=0x'
STREAMS, STREAM_SIZE, LAST_SIZE = 18, 131072, 99284
FILTERS = [{'id': lzma.FILTER_LZMA1, 'dict_size': 64 * 1024 * 1024, 'lc': 3, 'lp': 0, 'pb': 2,
            'mode': lzma.MODE_NORMAL, 'nice_len': 64, 'mf': lzma.MF_BT4}]

def sha(b): return hashlib.sha256(b).hexdigest()

def crc_info(b):
    p = b.rfind(CRC) + len(CRC)
    if p < len(CRC) or not re.fullmatch(rb'[0-9A-Fa-f]{8}', b[p:p + 8]): raise ValueError('Missing real CRC')
    return {'offset': p, 'stored': int(b[p:p + 8], 16), 'calculated': zlib.crc32(b[:p])}

def crc_valid(b):
    x = crc_info(b)
    if x['stored'] != x['calculated']: raise ValueError('CRC mismatch')

def fix_crc(b):
    x = crc_info(b); p = x['offset']
    out = b[:p] + f"{x['calculated']:08X}".encode() + b[p + 8:]; crc_valid(out); return out

def decode(b):
    if b[:4] != b'\xff' * 4: raise ValueError('Wrong container header')
    crc_valid(b); p = 4; parts = []; records = []
    for i in range(STREAMS):
        size = struct.unpack_from('>I', b, p)[0]; p += 4
        if not 0 < size <= len(b) - p: raise ValueError('Invalid compressed span')
        compressed = b[p:p + size]
        d = lzma.LZMADecompressor(format=lzma.FORMAT_ALONE, memlimit=256 * 1024 * 1024)
        raw = d.decompress(compressed, max_length=STREAM_SIZE + 1)
        if not d.eof or d.unused_data or len(raw) != (STREAM_SIZE if i < STREAMS - 1 else LAST_SIZE):
            raise ValueError('Bad stream %d' % i)
        parts.append(raw); records.append((compressed, raw)); p += size
    if not b[p:].startswith(CRC): raise ValueError('Missing final trailer')
    raw = b''.join(parts); crc_valid(raw)
    return raw, records, b[p:]

def change_version(b, old, new):
    o, n = b'\nSW_VER=%s\n' % old.encode(), b'\nSW_VER=%s\n' % new.encode()
    if len(old) != len(new) or b.count(o) != 1 or n in b: raise ValueError('Ambiguous version field')
    at = b.index(o) + len(b'\nSW_VER=')
    return b[:at] + new.encode() + b[at + len(new):], at

def check_anc(raw):
    """B139's ANC edits and protected regions must survive untouched."""
    anc = json.loads((ROOT / 'config/patch-spec-123.json').read_text())
    for edit in anc['edits']:
        if edit['id'] not in anc['variants'][1]['edits']: continue
        at = edit['raw_offset']; want = bytes.fromhex(edit['replacement_hex'])
        if raw[at:at + len(want)] != want: raise ValueError('ANC edit changed: ' + edit['id'])
    for name, r in anc['protected_regions'].items():
        start, end = int(r['start_raw'], 16), int(r['end_raw_exclusive'], 16)
        if sha(raw[start:end]) != r['sha256']: raise ValueError('ANC protected region changed: ' + name)

def build(destination, spec_path=EXP / 'patch-spec.json'):
    spec = json.loads(spec_path.read_text()); src = spec['source']
    data = (ROOT / src['ota']).read_bytes()
    if sha(data) != src['ota_sha256']: raise ValueError('Input is not the verified B139 OTA')
    raw, records, trailer = decode(data)
    if sha(raw) != src['program_sha256']: raise ValueError('B139 program hash mismatch')
    check_anc(raw)

    modified = bytearray(raw); allowed = set()
    for edit in spec['edits']:
        at = int(edit['raw_offset_hex'], 16); old = bytes.fromhex(edit['expected_hex']); new = bytes.fromhex(edit['replacement_hex'])
        if len(old) != len(new) or edit['length'] != len(new): raise ValueError('Edit length mismatch: ' + edit['id'])
        if raw[at:at + len(old)] != old: raise ValueError('Unexpected original bytes: ' + edit['id'])
        modified[at:at + len(new)] = new; allowed |= set(range(at, at + len(new)))
    modified, version_at = change_version(bytes(modified), src['source_version'], spec['target_version'])
    modified = fix_crc(modified); program_crc = crc_info(modified)
    allowed |= set(range(version_at, version_at + 3)) | set(range(program_crc['offset'], program_crc['offset'] + 8))
    delta = [i for i, (a, b) in enumerate(zip(raw, modified)) if a != b]
    if len(raw) != len(modified) or not set(delta) <= allowed: raise ValueError('Unapproved raw diff')
    check_anc(modified)

    meta, outer_version_at = change_version(trailer, src['source_version'], spec['target_version'])
    pieces = [b'\xff' * 4]; recompressed = []; at = 0
    for i, (compressed, before) in enumerate(records):
        after = modified[at:at + len(before)]; at += len(before)
        if before != after:
            fresh = lzma.compress(after, format=lzma.FORMAT_ALONE, filters=FILTERS)
            if fresh[:13] != compressed[:13]: raise ValueError('LZMA header changed')
            compressed = fresh; recompressed.append(i)
        pieces += [struct.pack('>I', len(compressed)), compressed]
    pieces.append(meta); packed = fix_crc(b''.join(pieces))

    roundtrip, checked, new_meta = decode(packed)
    edit_streams = sorted({int(e['raw_offset_hex'], 16) // STREAM_SIZE for e in spec['edits']} | {STREAMS - 1})
    if roundtrip != modified or recompressed != edit_streams: raise ValueError('Readback/changed streams mismatch')
    for i in range(STREAMS):
        if i not in recompressed and checked[i][0] != records[i][0]: raise ValueError('Unchanged stream modified')
    permitted = set(range(len(CRC), len(CRC) + 8)) | set(range(outer_version_at, outer_version_at + 3))
    if len(trailer) != len(new_meta) or not {i for i, (a, b) in enumerate(zip(trailer, new_meta)) if a != b} <= permitted:
        raise ValueError('Other trailer metadata changed')
    if b'\nPID=0x068C10\n' not in modified or b'\nPID=0x068C10\n' not in new_meta: raise ValueError('PID changed')

    if destination.exists(): raise ValueError('Output directory must be new')
    destination.mkdir(parents=True)
    name = 'EXPERIMENTAL_B%s' % spec['target_version']
    (destination / (name + '.ota.bin')).write_bytes(packed)
    (destination / (name + '.program.bin')).write_bytes(modified)
    result = {'status': 'OFFLINE_VERIFIED_NOT_RUNTIME_VERIFIED', 'code_base_version': src['code_base_version'],
              'source_version': src['source_version'], 'advertised_version': spec['target_version'],
              'official_firmware': False, 'source_ota_sha256': src['ota_sha256'], 'source_program_sha256': src['program_sha256'],
              'patch_spec_sha256': sha(spec_path.read_bytes()),
              'program_bytes': len(modified), 'program_sha256': sha(modified),
              'ota_bytes': len(packed), 'ota_sha256': sha(packed), 'ota_md5': hashlib.md5(packed).hexdigest(),
              'sync_md5_tail4': hashlib.md5(packed).digest()[-4:].hex(),
              'inner_version_digit_offset': version_at, 'outer_version_digit_offset': len(packed) - len(new_meta) + outer_version_at,
              'program_changed_offsets_from_B139': delta, 'changed_byte_count': len(delta),
              'code_edits': [e['id'] for e in spec['edits']],
              'program_crc': crc_info(modified), 'ota_crc': crc_info(packed), 'recompressed_streams': recompressed,
              'unchanged_streams_identical': True, 'anc_edits_and_protected_regions_preserved': True,
              'pid_unchanged': '068C10', 'recovery_verified': False, 'device_IO_performed_by_builder': False}
    (destination / 'build-receipt.json').write_text(json.dumps(result, ensure_ascii=False, indent=2) + '\n')
    print(json.dumps(result, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('new_destination', type=pathlib.Path)
    parser.add_argument('--spec', type=pathlib.Path, default=EXP / 'patch-spec.json', help='patch definition (default: B140)')
    a = parser.parse_args(); build(a.new_destination, a.spec.resolve())
