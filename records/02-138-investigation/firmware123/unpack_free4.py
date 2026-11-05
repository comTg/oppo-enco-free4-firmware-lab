#!/usr/bin/env python3
"""Offline extractor for the exact OPPO Enco Free4 version-123 OTA sample.

Uses only the Python standard library. Never communicates with a device.
The program image produced here is an analysis artifact, not a flash package.
"""
import argparse
import hashlib
import json
import lzma
from pathlib import Path
import re
import struct

EXPECTED_SHA256 = 'd734479e28d6a7cb040dd3e464c778debd5833fc28ea313f28b228ca1db14197'


def unpack(source, destination):
    data = source.read_bytes()
    actual = hashlib.sha256(data).hexdigest()
    if actual != EXPECTED_SHA256:
        raise ValueError('This extractor is bound to the documented version-123 sample; input SHA-256 differs.')
    if data[:4] != b'\xff' * 4:
        raise ValueError('Unexpected package prefix')
    position, output_size = 4, 0
    parts, records = [], []
    while not data[position:].startswith(b'CRC32_OF_IMAGE='):
        if position + 4 > len(data):
            raise ValueError('Missing trailing metadata')
        size = struct.unpack_from('>I', data, position)[0]
        end = position + 4 + size
        if size == 0 or end > len(data):
            raise ValueError('Invalid compressed chunk length')
        decoder = lzma.LZMADecompressor(format=lzma.FORMAT_ALONE, memlimit=256 * 1024 * 1024)
        part = decoder.decompress(data[position + 4:end], max_length=131073)
        if not decoder.eof or decoder.unused_data or len(part) > 131072:
            raise ValueError('Unexpected LZMA chunk boundary or expanded size')
        records.append({'size_field_offset': position, 'compressed_offset': position + 4,
                        'compressed_bytes': size, 'decompressed_offset': output_size,
                        'decompressed_bytes': len(part), 'sha256': hashlib.sha256(part).hexdigest()})
        parts.append(part)
        output_size += len(part)
        position = end
    trailer = data[position:].decode('ascii')
    metadata = dict(line.lstrip('@').split('=', 1) for line in trailer.splitlines() if '=' in line)
    if metadata.get('PID') != '0x068C10' or metadata.get('SW_VER') != '123':
        raise ValueError('Unexpected product or software version')
    program = b''.join(parts)
    receipt = {'source_sha256': actual, 'chunks': records, 'program_bytes': len(program),
               'program_sha256': hashlib.sha256(program).hexdigest(),
               'trailer_offset': position, 'trailer_bytes': len(data) - position,
               'metadata': metadata, 'all_lzma_streams_complete': True,
               'crc32_of_image_scope_verified': False,
               'note': 'Offline analysis only. No patching, repacking, Bluetooth, or flashing.'}
    # A new directory prevents accidental replacement of previous artifacts.
    destination.mkdir(parents=True, exist_ok=False)
    (destination / 'program.bin').write_bytes(program)
    (destination / 'metadata.txt').write_text(trailer)
    (destination / 'receipt.json').write_text(json.dumps(receipt, ensure_ascii=False, indent=2) + '\n')
    strings = ['%08x %s' % (m.start(), m[0].decode('ascii'))
               for m in re.finditer(rb'[\x20-\x7e]{6,}', program)]
    (destination / 'strings.txt').write_text('\n'.join(strings) + '\n')
    print(json.dumps({'chunks': len(parts), 'program_bytes': len(program),
                      'program_sha256': receipt['program_sha256'],
                      'destination': str(destination.resolve())}, ensure_ascii=False, indent=2))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('package', type=Path)
    parser.add_argument('new_output_directory', type=Path)
    args = parser.parse_args()
    unpack(args.package, args.new_output_directory)
