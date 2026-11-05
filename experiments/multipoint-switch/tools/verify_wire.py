#!/usr/bin/env python3
"""Independent audit of the captured B140 trial bytes; no device IO and no OTA transmission."""
import pathlib, struct, zlib, hashlib, json, sys, argparse
EXP=pathlib.Path(__file__).resolve().parents[1]
PROJECT=EXP.parents[1]
def packets(blob):
    pos=0; result=[]; fragments=None; fsn=0
    while pos<len(blob):
        origin=pos
        assert blob[pos]==0xaa, ('marker',pos)
        pos+=1; length=0; shift=0
        while True:
            b=blob[pos];pos+=1;length|=(b&127)<<shift;shift+=7
            assert shift<=21
            if not b&128:break
        end=pos+length;assert end<=len(blob),('truncated',origin)
        control,reserved=blob[pos:pos+2]; assert reserved==0 and control in range(4)
        body=blob[pos+2:end];pos=end
        if control:
            seq=body[0];body=body[1:]
            if control==1:assert fragments is None and seq==0;fragments=bytearray();fsn=0
            else:assert fragments is not None
            assert seq==fsn;fsn=(fsn+1)&255;fragments.extend(body)
            if control!=3:continue
            body=bytes(fragments);fragments=None
        else:assert fragments is None
        cmd,seq,size=struct.unpack_from('<HBH',body)
        assert len(body)==size+5
        result.append((cmd,seq,body[5:]))
    assert fragments is None
    return result
def main(root,output,image_path=EXP/'firmware/EXPERIMENTAL_B140.ota.bin',tag='b140'):
    root=pathlib.Path(root)
    image=pathlib.Path(image_path).read_bytes()
    tx=packets((root/f'wire-{tag}-tx.bin').read_bytes());rx=packets((root/f'wire-{tag}-rx.bin').read_bytes())
    data=[p for p in tx if p[0]==0x302];blocks=[p for p in tx if p[0]==0x303]
    offset=0;reconstructed=bytearray()
    for _,seq,p in data:
        at=struct.unpack_from('<I',p)[0]; assert at==offset,('data discontinuity',at,offset)
        assert p[4:]==image[offset:offset+len(p)-4],('wrong file bytes',offset)
        reconstructed.extend(p[4:]);offset+=len(p)-4
    for i,(_,seq,p) in enumerate(blocks):
        start,crc=struct.unpack('<II',p)
        end=struct.unpack_from('<I',blocks[i+1][2])[0] if i+1<len(blocks) else offset
        assert crc==zlib.crc32(image[start:end]),('block CRC',start,end)
    rx_at=0;confirmations=[]
    for cmd,seq,payload in tx:
        if cmd&0x8000:continue
        expected=cmd|0x8000;response=None
        while rx_at<len(rx):
            c,s,p=rx[rx_at];rx_at+=1
            if c&0x8000:
                assert (c,s)==(expected,seq),('confirmation order',hex(c),s,hex(expected),seq)
                response=p;break
            if cmd==0x304 and c==0x305:
                assert p and p[0]==0;response=b'\0';break
        assert response is not None,('missing confirmation',hex(cmd),seq)
        confirmations.append({'command':f'{cmd:04X}','sequence':seq,'status':response[0] if response else None,'payload_hex':response.hex()})
    ota=[x for x in confirmations if int(x['command'],16) in range(0x300,0x309)]
    result={'scope':'independent audit of captured wire bytes; does not establish boot or acoustic behavior',
      'tx_packets':len(tx),'rx_packets':len(rx),'data_packets':len(data),'data_bytes':offset,
      'expected_image_bytes':len(image),'reconstructed_data_sha256':hashlib.sha256(reconstructed).hexdigest(),
      'expected_image_sha256':hashlib.sha256(image).hexdigest(),f'entire_{tag.upper()}_transmitted':bytes(reconstructed)==image,
      'block_verify_requests':len(blocks),'all_block_request_crcs_match':True,
      'ota_control_confirmations':[x for x in ota if x['command']!='0302' and x['command']!='0303'],
      'data_confirmation_status_counts':{str(s):sum(x['status']==s for x in ota if x['command']=='0302') for s in set(x['status'] for x in ota if x['command']=='0302')},
      'block_confirmation_status_counts':{str(s):sum(x['status']==s for x in ota if x['command']=='0303') for s in set(x['status'] for x in ota if x['command']=='0303')},
      'protocol_commit_accepted':any(x['command']=='0306' and x['status']==0 for x in ota)}
    output.parent.mkdir(parents=True,exist_ok=True)
    output.write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(result,ensure_ascii=False,indent=2))
if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('evidence',type=pathlib.Path);p.add_argument('--output',type=pathlib.Path,default=EXP/'checks/wire-audit.json');p.add_argument('--image',type=pathlib.Path,default=EXP/'firmware/EXPERIMENTAL_B140.ota.bin');p.add_argument('--tag',default='b140');a=p.parse_args();main(a.evidence,a.output,a.image,a.tag)
