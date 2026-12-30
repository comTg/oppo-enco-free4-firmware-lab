#!/usr/bin/env python3
"""Build EXPERIMENTAL_B142 from the archived B141 OTA and patch-spec.json. Offline only; no device IO."""
import argparse, hashlib, importlib.util, json, lzma, pathlib, struct
EXP = pathlib.Path(__file__).resolve().parent
ROOT = EXP.parents[1]
# Container, CRC and version helpers are the ones that built B140/B141.
_spec = importlib.util.spec_from_file_location('multipoint_build', ROOT / 'experiments/multipoint-switch/build.py')
mp = importlib.util.module_from_spec(_spec); _spec.loader.exec_module(mp)
sha = mp.sha

def check_regions(raw, spec, patched):
    """B139's prompt gate and all protected regions stay intact; the one approved exception must be exactly the listed edit."""
    anc = json.loads((ROOT / 'config/patch-spec-123.json').read_text())
    edits = {e['id']: e for e in spec['edits']}
    for old in anc['edits']:
        if old['id'] not in anc['variants'][1]['edits']: continue
        at = old['raw_offset']; want = bytes.fromhex(old['replacement_hex'])
        replacement = spec['supersedes_b139_edits'].get(old['id'])
        if replacement and patched:
            new = edits[replacement]
            if int(new['raw_offset_hex'], 16) != at: raise ValueError('Superseding edit is at another address: ' + replacement)
            want = bytes.fromhex(new['replacement_hex'])
        elif not replacement and old['id'] not in spec['kept_b139_edits']: raise ValueError('B139 edit not accounted for: ' + old['id'])
        if raw[at:at + len(want)] != want: raise ValueError('ANC edit changed: ' + old['id'])
    for name, r in anc['protected_regions'].items():
        start, end = int(r['start_raw'], 16), int(r['end_raw_exclusive'], 16); region = bytearray(raw[start:end])
        exception = spec['protected_region_exceptions'].get(name)
        if exception and patched:
            e = edits[exception['edit']]; o = int(e['raw_offset_hex'], 16) - start
            new, old = bytes.fromhex(e['replacement_hex']), bytes.fromhex(e['expected_hex'])
            if region[o:o + len(new)] != new: raise ValueError('Approved exception not applied: ' + name)
            region[o:o + len(old)] = old
        if sha(bytes(region)) != r['sha256']: raise ValueError('Protected region changed: ' + name)

def build(destination, spec_path):
    if destination.exists(): raise ValueError('Output directory must be new')
    spec = json.loads(spec_path.read_text()); src = spec['source']; old_v, new_v = src['source_version'], spec['target_version']
    data = (ROOT / src['ota']).read_bytes()
    if sha(data) != src['ota_sha256']: raise ValueError('Input is not the verified source OTA')
    raw, records, trailer = mp.decode(data)
    if sha(raw) != src['program_sha256']: raise ValueError('Source program hash mismatch')
    check_regions(raw, spec, patched=False)

    modified = bytearray(raw); allowed = set()
    for e in spec['edits']:
        at = int(e['raw_offset_hex'], 16); old, new = bytes.fromhex(e['expected_hex']), bytes.fromhex(e['replacement_hex'])
        if len(old) != len(new) or e['length'] != len(new): raise ValueError('Edit length mismatch: ' + e['id'])
        if raw[at:at + len(old)] != old: raise ValueError('Unexpected original bytes: ' + e['id'])
        modified[at:at + len(new)] = new; allowed |= set(range(at, at + len(new)))
    modified, version_at = mp.change_version(bytes(modified), old_v, new_v)
    modified = mp.fix_crc(modified); program_crc = mp.crc_info(modified)
    allowed |= set(range(version_at, version_at + 3)) | set(range(program_crc['offset'], program_crc['offset'] + 8))
    delta = [i for i, (a, b) in enumerate(zip(raw, modified)) if a != b]
    if len(raw) != len(modified) or not set(delta) <= allowed: raise ValueError('Unapproved raw diff')
    check_regions(modified, spec, patched=True)

    meta, outer_version_at = mp.change_version(trailer, old_v, new_v)
    pieces = [b'\xff' * 4]; recompressed = []; at = 0
    for i, (compressed, before) in enumerate(records):
        after = modified[at:at + len(before)]; at += len(before)
        if before != after:
            fresh = lzma.compress(after, format=lzma.FORMAT_ALONE, filters=mp.FILTERS)
            if fresh[:13] != compressed[:13]: raise ValueError('LZMA header changed')
            compressed = fresh; recompressed.append(i)
        pieces += [struct.pack('>I', len(compressed)), compressed]
    pieces.append(meta); packed = mp.fix_crc(b''.join(pieces))

    roundtrip, checked, new_meta = mp.decode(packed)
    expected_streams = sorted({int(e['raw_offset_hex'], 16) // mp.STREAM_SIZE for e in spec['edits']} | {mp.STREAMS - 1})
    if roundtrip != modified or recompressed != expected_streams: raise ValueError('Readback/changed streams mismatch')
    if any(checked[i][0] != records[i][0] for i in range(mp.STREAMS) if i not in recompressed): raise ValueError('Unchanged stream modified')
    permitted = set(range(len(mp.CRC), len(mp.CRC) + 8)) | set(range(outer_version_at, outer_version_at + 3))
    if len(trailer) != len(new_meta) or not {i for i, (a, b) in enumerate(zip(trailer, new_meta)) if a != b} <= permitted:
        raise ValueError('Other trailer metadata changed')
    if b'\nPID=0x068C10\n' not in modified or b'\nPID=0x068C10\n' not in new_meta: raise ValueError('PID changed')

    destination.mkdir(parents=True); name = f'EXPERIMENTAL_B{new_v}'
    (destination / (name + '.ota.bin')).write_bytes(packed); (destination / (name + '.program.bin')).write_bytes(modified)
    result = {'status': 'OFFLINE_VERIFIED_NOT_RUNTIME_VERIFIED', 'code_base_version': src['code_base_version'],
              'source_version': old_v, 'advertised_version': new_v, 'official_firmware': False,
              'source_ota_sha256': src['ota_sha256'], 'source_program_sha256': src['program_sha256'], 'patch_spec_sha256': sha(spec_path.read_bytes()),
              'program_bytes': len(modified), 'program_sha256': sha(modified), 'ota_bytes': len(packed), 'ota_sha256': sha(packed),
              'ota_md5': hashlib.md5(packed).hexdigest(), 'sync_md5_tail4': hashlib.md5(packed).digest()[-4:].hex(),
              f'program_changed_offsets_from_B{old_v}': delta, 'changed_byte_count': len(delta), 'edits': [e['id'] for e in spec['edits']],
              'program_crc': mp.crc_info(modified), 'ota_crc': mp.crc_info(packed), 'recompressed_streams': recompressed,
              'unchanged_streams_identical': True, 'protected_regions': 'unchanged except approved exceptions',
              'protected_region_exceptions': {k: v['edit'] for k, v in spec['protected_region_exceptions'].items()},
              'pid_unchanged': '068C10', 'recovery_verified': False, 'device_IO_performed_by_builder': False}
    (destination / 'build-receipt.json').write_text(json.dumps(result, ensure_ascii=False, indent=2) + '\n')
    print(json.dumps(result, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('new_destination', type=pathlib.Path)
    build(parser.parse_args().new_destination, EXP / 'patch-spec.json')
