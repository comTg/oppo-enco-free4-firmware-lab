#!/usr/bin/env python3
"""Build two strictly offline experiments from one SHA-bound Free4 123 OTA.

This program has no Bluetooth, network, downgrade or flashing functionality.
Its output is untested research data, not a firmware release.
"""
import argparse
import hashlib
import json
import lzma
from pathlib import Path
import re
import struct
import sys
import zlib

SOURCE_OTA_SHA256 = 'd734479e28d6a7cb040dd3e464c778debd5833fc28ea313f28b228ca1db14197'
SOURCE_PROGRAM_SHA256 = '6b4b4a616f2b39ec2ce24640bd969009a54b8d61a2bd69d08e7fa715fb92bb69'
CRC_PREFIX = b'CRC32_OF_IMAGE=0x'
CHUNK_SIZE = 131072


def sha(data):
    return hashlib.sha256(data).hexdigest()


def crc_record(data):
    pos = data.rfind(CRC_PREFIX)
    if pos < 0:
        raise ValueError('Missing image CRC field')
    value_start = pos + len(CRC_PREFIX)
    value = data[value_start:value_start + 8]
    if not re.fullmatch(rb'[0-9a-fA-F]{8}', value):
        raise ValueError('Invalid image CRC field')
    calculated = zlib.crc32(data[:value_start])
    return {'marker_offset': pos, 'value_offset': value_start,
            'stored': int(value, 16), 'calculated': calculated,
            'matches': int(value, 16) == calculated}


def update_crc(data):
    info = crc_record(data)
    pos = info['value_offset']
    updated = data[:pos] + ('%08X' % info['calculated']).encode('ascii') + data[pos + 8:]
    if not crc_record(updated)['matches']:
        raise ValueError('Failed to update image CRC')
    return updated


def unpack(data):
    if data[:4] != b'\xff' * 4:
        raise ValueError('Unexpected package prefix')
    pos, raw_offset = 4, 0
    records, parts = [], []
    while not data[pos:].startswith(CRC_PREFIX):
        if pos + 4 > len(data):
            raise ValueError('Truncated length field')
        length = struct.unpack_from('>I', data, pos)[0]
        end = pos + 4 + length
        if length == 0 or end > len(data):
            raise ValueError('Invalid compressed length')
        compressed = data[pos + 4:end]
        decoder = lzma.LZMADecompressor(format=lzma.FORMAT_ALONE,
                                       memlimit=256 * 1024 * 1024)
        raw = decoder.decompress(compressed, max_length=CHUNK_SIZE + 1)
        if not decoder.eof or decoder.unused_data or len(raw) > CHUNK_SIZE:
            raise ValueError('Invalid or oversized LZMA stream')
        records.append({'size_field_offset': pos, 'compressed': compressed,
                        'raw_offset': raw_offset, 'raw': raw})
        parts.append(raw)
        raw_offset += len(raw)
        pos = end
    if not crc_record(data)['matches']:
        raise ValueError('OTA CRC mismatch')
    program = b''.join(parts)
    if not crc_record(program)['matches']:
        raise ValueError('Program CRC mismatch')
    return program, records, data[pos:]


def repack(program, original_records, trailer):
    pieces, changed_chunks = [b'\xff' * 4], []
    for index, record in enumerate(original_records):
        start = record['raw_offset']
        part = program[start:start + len(record['raw'])]
        if part == record['raw']:
            compressed = record['compressed']
        else:
            compressed = lzma.compress(part, format=lzma.FORMAT_ALONE, filters=[{
                'id': lzma.FILTER_LZMA1, 'dict_size': 64 * 1024 * 1024,
                'lc': 3, 'lp': 0, 'pb': 2, 'mode': lzma.MODE_NORMAL,
                'nice_len': 64, 'mf': lzma.MF_BT4}])
            if compressed[:13] != record['compressed'][:13]:
                raise ValueError('Changed LZMA header properties')
            if lzma.decompress(compressed, format=lzma.FORMAT_ALONE) != part:
                raise ValueError('LZMA round trip mismatch')
            changed_chunks.append(index)
        pieces.append(struct.pack('>I', len(compressed)))
        pieces.append(compressed)
    pieces.append(trailer)
    return update_crc(b''.join(pieces)), changed_chunks


def build(source, spec_file, destination):
    ota = source.read_bytes()
    if sha(ota) != SOURCE_OTA_SHA256:
        raise ValueError('Input is not the documented original version-123 OTA')
    spec = json.loads(spec_file.read_text())
    if spec['input']['program_sha256'] != SOURCE_PROGRAM_SHA256:
        raise ValueError('Patch specification targets a different image')
    program, records, trailer = unpack(ota)
    if sha(program) != SOURCE_PROGRAM_SHA256 or len(records) != 18:
        raise ValueError('Unexpected decompressed program')
    if b'\nSW_VER=123\n' not in trailer or b'\nPID=0x068C10\n' not in trailer:
        raise ValueError('Unexpected version or product')
    baseline, changed = repack(program, records, trailer)
    if baseline != ota or changed:
        raise ValueError('Unmodified baseline is not byte-identical')
    if destination.exists():
        raise ValueError('Output directory must be new')
    destination.mkdir(parents=True)
    edits = {entry['id']: entry for entry in spec['edits']}
    report = {'status': 'OFFLINE_EXPERIMENT_NOT_TESTED_OR_VALIDATED_FOR_DEVICE',
              'source_ota_sha256': sha(ota), 'source_program_sha256': sha(program),
              'source_ota_crc': crc_record(ota), 'source_program_crc': crc_record(program),
              'unmodified_repack_byte_identical': True,
              'software_version_spoofed': False, 'device_commands_sent': False,
              'python_version': sys.version, 'variants': []}
    for variant in spec['variants']:
        result = bytearray(program)
        approved = set()
        applied = []
        for edit_id in variant['edits']:
            edit = edits[edit_id]
            offset = edit['raw_offset']
            before = bytes.fromhex(edit['expected_hex'])
            after = bytes.fromhex(edit['replacement_hex'])
            if len(before) != len(after) or bytes(result[offset:offset + len(before)]) != before:
                raise ValueError('Patch byte or width mismatch: ' + edit_id)
            result[offset:offset + len(after)] = after
            approved.update(range(offset, offset + len(after)))
            applied.append({'id': edit_id, 'raw_offset_hex': hex(offset),
                            'before_hex': before.hex(), 'after_hex': after.hex()})
        code_changed = {i for i, (a, b) in enumerate(zip(program, result)) if a != b}
        if len(result) != len(program) or not code_changed <= approved:
            raise ValueError('Unexpected code modification')
        result = update_crc(bytes(result))
        crc_offset = crc_record(program)['value_offset']
        all_changed = {i for i, (a, b) in enumerate(zip(program, result)) if a != b}
        if not all_changed <= approved | set(range(crc_offset, crc_offset + 8)):
            raise ValueError('Unexpected post-CRC modification')
        for name, region in spec['protected_regions'].items():
            start = int(region['start_raw'], 16)
            end = int(region['end_raw_exclusive'], 16)
            if sha(result[start:end]) != region['sha256']:
                raise ValueError('Protected region changed: ' + name)
        packed, recompressed = repack(result, records, trailer)
        expanded, checked_records, checked_trailer = unpack(packed)
        if expanded != result or len(checked_records) != len(records):
            raise ValueError('Candidate package readback mismatch')
        for index, (old, new) in enumerate(zip(records, checked_records)):
            if index not in recompressed and old['compressed'] != new['compressed']:
                raise ValueError('An unchanged compressed chunk changed')
        # Keep the original version and all trailer fields other than its CRC value.
        offset = len(CRC_PREFIX)
        if trailer[:offset] + trailer[offset + 8:] != checked_trailer[:offset] + checked_trailer[offset + 8:]:
            raise ValueError('Unexpected trailer metadata change')
        stem = 'OFFLINE_ONLY_' + ('A' if '_A_' in variant['id'] else 'B')
        (destination / (stem + '.ota.bin')).write_bytes(packed)
        (destination / (stem + '.program.bin')).write_bytes(result)
        item = {'id': variant['id'], 'files': [stem + '.ota.bin', stem + '.program.bin'],
                'purpose': variant['purpose'], 'edits': applied,
                'instruction_changed_bytes': len(code_changed),
                'total_program_changed_bytes_including_crc': len(all_changed),
                'program_bytes': len(result), 'program_sha256': sha(result),
                'ota_bytes': len(packed), 'ota_sha256': sha(packed),
                'program_crc': crc_record(result), 'ota_crc': crc_record(packed),
                'recompressed_chunks_zero_based': recompressed,
                'all_protected_regions_unchanged': True,
                'package_decompression_equals_modified_program': True,
                'version': '123', 'product_id': '068C10', 'runtime_verified': False,
                'installability_verified': False}
        report['variants'].append(item)
        print(json.dumps({'variant': stem, 'ota_bytes': len(packed),
                          'ota_sha256': item['ota_sha256'], 'recompressed_chunks': recompressed}), flush=True)
    (destination / 'build-receipt.json').write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n')
    (destination / 'EXPERIMENT_ONLY.txt').write_text(
        'Offline version-123 research candidates. Not tested on hardware.\n'
        'No downgrade, boot, recovery, signature, acoustic, or TWS validation.\n'
        'Version remains123. No 138 image or backup is included.\n'
        'Do not treat checksum/round-trip success as device compatibility.\n')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('original_123_ota', type=Path)
    parser.add_argument('patch_spec', type=Path)
    parser.add_argument('new_output_directory', type=Path)
    args = parser.parse_args()
    build(args.original_123_ota, args.patch_spec, args.new_output_directory)
