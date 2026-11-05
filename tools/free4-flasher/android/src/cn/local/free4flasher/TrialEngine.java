package cn.local.free4flasher;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.zip.CRC32;

/**
 * A single-connection legacy OTA client. Never changes firmware bytes or metadata.
 * Image identity and the running/backup precondition come from a signature-verified FirmwareBundle; the protocol gates are fixed.
 */
public final class TrialEngine implements Closeable {
    public interface Log { void event(String kind, Object... fields); }
    private final FirmwareBundle bundle;
    private final InputStream input;
    private final OutputStream output;
    private final Log log;
    private final BlockingQueue<OpoCodec.Packet> incoming = new LinkedBlockingQueue<>();
    private volatile IOException readerFailure;
    private volatile String deviceError;
    private volatile boolean closed, completeInd, validationPhase;
    private int sequence, mtu;
    private boolean probed, attempted;
    private int otaType = -1;
    private final byte[] image;

    public TrialEngine(InputStream input, OutputStream output, FirmwareBundle bundle, Log log) throws Exception {
        byte[] image=bundle.image();
        // Second, independent identity check: the bundle was verified at load time, the engine re-hashes its own copy.
        if (image.length != bundle.otaSize || !hex(MessageDigest.getInstance("SHA-256").digest(image)).equals(bundle.otaSha256))
            throw new IOException("Bundle image identity mismatch");
        this.input=input; this.output=output; this.bundle=bundle; this.image=image; this.log=log;
        log.event("image_verified", "bundle", bundle.label, "manifest_sha256", bundle.manifestSha256,
            "size", image.length, "sha256", bundle.otaSha256, "md5", hex(MessageDigest.getInstance("MD5").digest(image)),
            "software_version", bundle.softwareVersion, "code_base_version", bundle.codeBaseVersion,
            "require_running", bundle.requireRunning, "allowed_backup", bundle.allowedBackup.toString(), "recovery_verified", false);
        Thread reader = new Thread(() -> {
            try {
                OpoCodec.Reader frames = new OpoCodec.Reader(input);
                while (!closed) {
                    OpoCodec.Packet p = frames.read();
                    if (p == null) throw new EOFException("Bluetooth stream ended");
                    logPacket("rx", p);
                    if (p.command == 0x305 || p.command == 0x308) {
                        send(new OpoCodec.Packet(p.command | 0x8000, p.sequence, new byte[]{0}));
                        if (p.payload.length < 1) deviceError="Malformed OTA indication";
                        else if (p.command == 0x308) deviceError="Device ERROR_IND code="+u(p.payload[0]);
                        else if (p.payload[0] != 0) deviceError="TRANSFER_COMPLETE_IND status="+u(p.payload[0]);
                        else if(validationPhase) completeInd=true;
                        else log.event("early_transfer_complete_ignored", "validation_phase",false);
                    } else if ((p.command & 0x8000) != 0) incoming.add(p);
                    else log.event("unhandled_indication", "command", String.format("%04X",p.command));
                }
            } catch (IOException e) { if (!closed) { readerFailure=e; log.event("reader_stopped", "reason", e.toString()); } }
        }, "free4-rx");
        reader.setDaemon(true); reader.start();
    }

    private void logPacket(String direction, OpoCodec.Packet p) {
        log.event("packet", "direction", direction, "command", String.format("%04X",p.command),
            "sequence", p.sequence, "payload_size", p.payload.length,
            "payload_hex", hex(Arrays.copyOf(p.payload, Math.min(p.payload.length, 80))),
            "payload_truncated", p.payload.length > 80);
    }
    private synchronized void send(OpoCodec.Packet p) throws IOException {
        if (closed) throw new IOException("Connection closed");
        byte[] frame = OpoCodec.encode(p, mtu>0 ? Math.min(660,mtu) : 660);
        output.write(frame); output.flush(); logPacket("tx", p);
    }
    private OpoCodec.Packet request(int command, byte[] payload, boolean allowCompletionInd) throws Exception {
        check();
        int seq=sequence; sequence=(sequence+1)&255;
        send(new OpoCodec.Packet(command,seq,payload));
        long deadline=System.nanoTime()+TimeUnit.SECONDS.toNanos(5);
        while(System.nanoTime()<deadline) {
            // A successful 0305 can replace a pending validation response, never a DATA/block ACK.
            if (deviceError!=null) throw new IOException(deviceError);
            OpoCodec.Packet p=incoming.poll(25, TimeUnit.MILLISECONDS);
            if (p!=null) {
                if (p.command==(command|0x8000) && p.sequence==seq) return p;
                log.event("unmatched_confirmation", "command", String.format("%04X",p.command), "sequence",p.sequence);
            }
            if (allowCompletionInd && completeInd) return null;
            if (readerFailure!=null) throw readerFailure;
            if (closed) throw new IOException("Connection closed");
        }
        throw new IOException(String.format("Timeout waiting for %04X sequence %d",command|0x8000,seq));
    }
    private byte[] query(int cmd) throws Exception { return request(cmd,new byte[0],false).payload; }
    private void check() throws IOException {
        if (deviceError!=null) throw new IOException(deviceError);
        if (readerFailure!=null) throw readerFailure;
        if (closed) throw new IOException("Connection closed");
    }
    private static void length(byte[] p,int min,int max,String stage) throws IOException {
        if(p.length<min || p.length>max) throw new IOException(stage+" malformed response length="+p.length);
    }
    private static void success(byte[] p,String stage) throws IOException {
        if(p.length==0 || p[0]!=0) throw new IOException(stage+" rejected status="+(p.length==0?"missing":u(p[0])));
    }
    public void probe() throws Exception {
        if(attempted) throw new IOException("Reconnect before another operation");
        log.event("stage","name","probe");
        byte[] capability=query(0x100); length(capability,2,65535,"capability"); success(capability,"capability");
        byte[] pid=query(0x103); length(pid,4,4,"PID"); success(pid,"PID");
        int product=u(pid[1])|(u(pid[2])<<8)|(u(pid[3])<<16);
        if(product!=0x068C10) throw new IOException("Wrong product PID="+Integer.toHexString(product));
        byte[] version=query(0x105); length(version,3,65535,"version"); success(version,"version");
        int n=u(version[1]); String raw=new String(version,2,version.length-2,StandardCharsets.UTF_8);
        String[] triples=raw.split(",");
        if(n==0 || triples.length!=n*3) throw new IOException("Unexpected version triples: "+raw);
        Map<Integer,Integer> running=new HashMap<>(), backup=new HashMap<>();
        for(int i=0;i<n;i++) {
            int dev=Integer.parseInt(triples[i*3]); int vt=Integer.parseInt(triples[i*3+1]);
            if((dev==1 || dev==2) && (vt==2 || vt==3)) {
                Map<Integer,Integer> target=vt==2?running:backup;
                if(target.put(dev,Integer.parseInt(triples[i*3+2].trim()))!=null) throw new IOException("Duplicate earbud version record");
            }
        }
        log.event("versions","raw",raw,"count",n,"running",running.toString(),"backup",backup.toString());
        Integer required=bundle.requireRunning;
        if(!required.equals(running.get(1)) || !required.equals(running.get(2)))
            throw new IOException("Readback only: "+bundle.label+" requires both running versions "+required+"; observed "+raw);
        // Empty allowed set: no backup at all (B140/B141 rule). Otherwise both earbuds must report an allowed backup (B139 rule).
        if(!backup.isEmpty() && (backup.size()!=2 || !bundle.allowedBackup.contains(backup.get(1)) || !bundle.allowedBackup.contains(backup.get(2))))
            throw new IOException("Unexpected pending backup versions; not overwriting: "+raw);
        byte[] battery=query(0x106); length(battery,2,65535,"battery"); success(battery,"battery");
        int bc=u(battery[1]); length(battery,2+2*bc,2+2*bc,"battery");
        Set<Integer> chargedEars=new HashSet<>();
        for(int i=0;i<bc;i++) {
            int d=u(battery[2+2*i]), b=u(battery[3+2*i]);
            log.event("battery","device_type",d,"level",b&127,"charging",(b&128)!=0);
            if(d==1 || d==2) { if((b&127)<50 || (b&127)>100) throw new IOException("Earbud battery too low/invalid"); chargedEars.add(d); }
        }
        if(chargedEars.size()!=2) throw new IOException("Need independent battery reports for both earbuds");
        requireBothInBox();
        byte[] info=query(0x107); length(info,2,65535,"OTA capabilities"); success(info,"OTA capabilities");
        int count=u(info[1]); length(info,2+count*2,65535,"OTA capabilities");
        boolean supported=false;
        for(int i=0;i<count;i++) {
            int type=u(info[2+2*i]), flags=u(info[3+2*i]);
            log.event("ota_capability","type",type,"flags",flags);
            if(type==1 && (flags&1)!=0) supported=true;
        }
        if(!supported) throw new IOException("Earbud OTA type 1 not supported");
        otaType=1;
        byte[] negotiated=request(0x101,new byte[]{0,2},false).payload;
        length(negotiated,3,3,"MTU"); success(negotiated,"MTU"); mtu=u(negotiated[1])|(u(negotiated[2])<<8);
        if(mtu<32 || mtu>65535) throw new IOException("Invalid negotiated MTU "+mtu);
        probed=true; log.event("probe_passed","pid","068C10","ota_type",otaType,"mtu",mtu);
    }

    private void requireBothInBox() throws Exception {
        byte[] p=query(0x109); success(p,"EAR_STATUS"); length(p,2,65535,"EAR_STATUS");
        int count=u(p[1]); if(count==0) throw new IOException("Missing earbud status records");
        length(p,2+count*2,2+count*2,"EAR_STATUS");
        Set<Integer> inside=new HashSet<>();
        for(int i=0;i<count;i++) {
            int dev=u(p[2+2*i]), raw=u(p[3+2*i]);
            boolean inBox=(raw&1)==0, inEar=(raw&2)!=0;
            log.event("ear_status","device_type",dev,"raw",raw,"in_box",inBox,"in_ear",inEar,"cover_closed",(raw&4)==0);
            if(dev==1 || dev==2) {
                if(!inBox || inEar || !inside.add(dev)) throw new IOException("Both earbuds must remain in their charging sockets, off ears");
            }
        }
        if(inside.size()!=2) throw new IOException("Missing independent in-box reports for both earbuds");
    }

    /** One foreground protocol-0 attempt; never modifies version or ignores a rejection. */
    public void flash() throws Exception {
        if(!probed || attempted) throw new IOException("Successful current-connection probe is required");
        attempted=true; completeInd=false; check();
        requireBothInBox();
        byte[] md5=MessageDigest.getInstance("MD5").digest(image);
        byte[] sync=new byte[]{md5[12],md5[13],md5[14],md5[15],(byte)otaType};
        log.event("stage","name","sync","recovery_verified",false);
        byte[] s=request(0x300,sync,false).payload; success(s,"SYNC"); length(s,14,65535,"SYNC");
        if(u(s[1])!=otaType || u(s[2])!=0) throw new IOException("SYNC type mismatch or unknown cold resume point="+u(s[2]));
        if(u(s[3])>1) throw new IOException("Unknown block-check flag="+u(s[3]));
        boolean blockCheck=s[3]==1; long blockLong=le32(s,4); int remoteTransfer=u(s[8])|(u(s[9])<<8);
        if(blockLong==0 || blockLong>Integer.MAX_VALUE || remoteTransfer==0) throw new IOException("Invalid SYNC block/transfer sizes");
        int blockSize=(int)blockLong;
        int transfer=Math.min(500,Math.min(remoteTransfer,Math.min(blockSize,mtu-15)));
        if(transfer<=0) throw new IOException("Invalid bounded transfer size");
        log.event("negotiated","block_check",blockCheck,"block_size",blockSize,"transfer_size",transfer,"remote_transfer",remoteTransfer);
        byte[] start=new byte[6]; start[0]=(byte)otaType; start[1]=0; put32(start,2,image.length);
        log.event("stage","name","start");
        byte[] a=request(0x301,start,false).payload; success(a,"START"); length(a,7,65535,"START");
        if(u(a[1])!=otaType || u(a[2])!=0 || le32(a,3)!=0)
            throw new IOException("Fresh START requires type match, resume 0 and offset 0");
        int offset=0,blockStart=0,blockBytes=0,lastPercent=-1;
        CRC32 crc=new CRC32();
        log.event("stage","name","transfer");
        while(offset<image.length) {
            if(completeInd) throw new IOException("Premature transfer-complete indication");
            int size=Math.min(transfer,image.length-offset);
            if(blockCheck) size=Math.min(size,blockSize-blockBytes);
            if(size<=0) throw new IOException("Invalid data chunk boundary");
            byte[] data=new byte[size+4]; put32(data,0,offset); System.arraycopy(image,offset,data,4,size);
            byte[] ack=request(0x302,data,false).payload;
            length(ack,3,3,"DATA"); success(ack,"DATA");
            crc.update(image,offset,size); offset+=size; blockBytes+=size;
            log.event("data_confirmed","offset",offset,"length",size);
            waitMs(u(ack[1])|(u(ack[2])<<8));
            if(blockCheck && (blockBytes==blockSize || offset==image.length)) {
                byte[] check=new byte[8]; put32(check,0,blockStart); put32(check,4,crc.getValue());
                byte[] b=request(0x303,check,false).payload;
                length(b,1,65535,"BLOCK_VERIFY"); success(b,"BLOCK_VERIFY");
                log.event("block_verified","start",blockStart,"length",blockBytes,"crc32",String.format("%08X",crc.getValue()));
                blockStart=offset; blockBytes=0; crc.reset();
            }
            int percent=offset*100/image.length;
            if(percent!=lastPercent) { lastPercent=percent; log.event("progress","percent",percent,"confirmed_bytes",offset); }
        }
        log.event("stage","name","validation");
        validationPhase=true;
        long limit=System.nanoTime()+TimeUnit.MINUTES.toNanos(5);
        boolean validated=false;
        while(System.nanoTime()<limit) {
            check();
            if(completeInd) { validated=true; break; }
            OpoCodec.Packet v=request(0x304,new byte[0],true);
            if(v==null) { validated=true; break; }
            length(v.payload,3,65535,"VALIDATION");
            int status=u(v.payload[0]), delay=u(v.payload[1])|(u(v.payload[2])<<8);
            if(status==0) { validated=true; break; }
            if(status!=2) throw new IOException("VALIDATION rejected status="+status);
            waitMs(delay);
        }
        if(!validated) throw new IOException("Validation did not finish within 5 minutes");
        validationPhase=false;
        log.event("stage","name","commit");
        byte[] c=request(0x306,new byte[0],false).payload; length(c,1,1,"COMMIT"); success(c,"COMMIT");
        log.event("protocol_commit_accepted","running_firmware_verified",false,"bundle",bundle.label,"image_sha256",bundle.otaSha256);
    }
    private void waitMs(int delay) throws Exception { if(delay>0) Thread.sleep(delay); check(); }
    public void close() throws IOException { closed=true; try { input.close(); } finally { output.close(); } }
    static int u(byte b) { return b&255; }
    static long le32(byte[] p,int i) { return (long)u(p[i])|((long)u(p[i+1])<<8)|((long)u(p[i+2])<<16)|((long)u(p[i+3])<<24); }
    static void put32(byte[] p,int i,long n) { for(int j=0;j<4;j++) p[i+j]=(byte)(n>>>(8*j)); }
    public static String hex(byte[] bytes) { StringBuilder b=new StringBuilder(); for(byte x:bytes) b.append(String.format("%02x",x&255)); return b.toString(); }
}
