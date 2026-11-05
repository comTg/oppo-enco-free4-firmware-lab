"""Offline protocol fixtures only. No sockets, Bluetooth, Android or subprocess calls."""
from pathlib import Path
import struct,hashlib,zlib,json

def varint(x):
    out=bytearray()
    while x>=128:out.append((x&127)|128);x>>=7
    out.append(x);return bytes(out)

def tlv(command,sequence,payload):
    if not 0<=command<=65535 or not 0<=sequence<=255 or len(payload)>65535:raise ValueError('field overflow')
    return struct.pack('<HBH',command,sequence,len(payload))+payload

def frame_single(command,sequence,payload):
    t=tlv(command,sequence,payload);body=b'\0\0'+t
    return b'\xaa'+varint(len(body))+body

def frames(command,sequence,payload,max_frame=660):
    """OPOv1 logical fragmentation, independently expressed from E8/b's loop."""
    t=tlv(command,sequence,payload)
    single=frame_single(command,sequence,payload)
    if len(single)<=max_frame:return [single]
    out=[];pos=0;fsn=0
    while pos<len(t):
        if fsn>255:raise ValueError('FSN overflow')
        take=min(len(t)-pos,max_frame-5)
        while 1+len(varint(3+take))+3+take>max_frame:take-=1
        if take<=0:raise ValueError('frame MTU too small')
        ctrl=1 if fsn==0 else 3 if pos+take==len(t) else 2
        body=bytes([ctrl,0,fsn])+t[pos:pos+take]
        out.append(b'\xaa'+varint(len(body))+body)
        pos+=take;fsn+=1
    return out

def unframe_exact(frame):
    assert frame[0]==0xaa
    value=shift=0;p=1
    while True:
        v=frame[p];p+=1;value|=(v&127)<<shift
        if not v&128:break
        shift+=7
    assert value==len(frame)-p
    ctrl=frame[p]&3
    return ctrl,frame[p+2:] if ctrl==0 else frame[p+3:]

if __name__=='__main__':
    W=Path(__file__).parent;root=W.parents[1]
    p=root/'patch123/built-candidates/OFFLINE_ONLY_B.ota.bin'
    b=p.read_bytes();md5=hashlib.md5(b).digest()
    assert hashlib.sha256(b).hexdigest()=='b600c26e991816448ccc97b02a72e0ce70d11a198c6b6954b214a9ab85c8497e'
    assert b[:4]!=struct.pack('<I',1196118095)
    file_type=1 # illustrative only; MUST be confirmed from device UpgradeInfo before use
    samples=[('legacy_sync',0x300,0,md5[-4:]+bytes([file_type])),('legacy_start_resume0',0x301,1,bytes([file_type,0])+struct.pack('<I',len(b))),('data_offset0_first16',0x302,2,struct.pack('<I',0)+b[:16]),('block_verify_first4096',0x303,3,struct.pack('<II',0,zlib.crc32(b[:4096]))),('validation',0x304,4,b''),('commit',0x306,5,b''),('abort',0x307,6,b''),('transfer_complete_response_seq0x44',0x8305,0x44,b'\0'),('error_response_seq0x45',0x8308,0x45,b'\0')]
    j={'scope':'offline fixtures; example type1 and sequences are not device-negotiated','file':{'path':str(p.resolve()),'size':len(b),'sha256':hashlib.sha256(b).hexdigest(),'md5':md5.hex(),'sync_md5_tail4':md5[-4:].hex(),'protocol_version':0,'section_offset':0,'section_size':len(b)},'examples':[]}
    for name,cmd,seq,data in samples:
        f=frame_single(cmd,seq,data);ctrl,decoded=unframe_exact(f)
        assert ctrl==0 and decoded==tlv(cmd,seq,data)
        j['examples'].append({'name':name,'command':hex(cmd),'seq':seq,'payload':data.hex(),'tlv':tlv(cmd,seq,data).hex(),'opo_frame':f.hex()})
    tests=[]
    for n in [0,1,116,117,118,119,120,121,122,123,124,125,126,127,128,650,651,652,653,654,655,656,657,658,659,660,4096,5985]:
        data=bytes(x&255 for x in range(n));fs=frames(0x302,9,data,660)
        reconstructed=b''.join(unframe_exact(x)[1] for x in fs)
        assert reconstructed==tlv(0x302,9,data)
        assert all(len(x)<=660 for x in fs)
        if len(fs)>1:assert unframe_exact(fs[0])[0]==1 and unframe_exact(fs[-1])[0]==3
        tests.append({'payload_length':n,'frame_lengths':[len(x)for x in fs]})
    j['offline_roundtrip_checks']=tests
    (W/'frame-fixtures.json').write_text(json.dumps(j,indent=2)+'\n')
    print(json.dumps({'file':j['file'],'sync_frame':j['examples'][0]['opo_frame'],'start_frame':j['examples'][1]['opo_frame'],'checks':len(tests)},indent=2))
