import cn.local.free4flasher.FirmwareBundle;
import cn.local.free4flasher.OpoCodec;
import cn.local.free4flasher.TrialEngine;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.CRC32;

/**
 * Offline stream simulation. It never imports Android or opens a socket.
 * Version records are generated from the bundle (R=require_running, T=software_version), so the same cases
 * reproduce the B140 (R=139) and B141 (R=140) single-version helpers.
 */
public final class TrialEngineTest {
    private static int R, T;
    private static boolean allowed123;
    private enum Case { SYNC_REJECT, START_REJECT, DATA_REJECT, DATA_TIMEOUT,
        FINAL_DATA_EARLY_IND, CLOSED_BEFORE_FLASH,
        BACKUP_ABSENT_SUCCESS, COVER_OPEN_SUCCESS,
        RUNNING_PREVIOUS_STOP, RUNNING_TARGET_STOP, MIXED_RUNNING_STOP, BACKUP123,
        RUNNING123_BACKUP138_STOP, BACKUP_ONLY123_STOP,
        PARTIAL_BACKUP_STOP, MISSING_RUNNING_STOP, BACKUP_PREVIOUS_STOP,
        OUT_OF_BOX_STOP, IN_EAR_STOP, MISSING_STATUS_STOP, DUPLICATE_STATUS_STOP,
        EMPTY_STATUS_STOP, REJECTED_STATUS_STOP, SHORT_STATUS_STOP,
        SECOND_STATUS_OUT_STOP, SECOND_STATUS_IN_EAR_STOP,
        SECOND_STATUS_MISSING_STOP, SECOND_STATUS_REJECTED_STOP }
    private static boolean positive(Case test) {
        return test==Case.FINAL_DATA_EARLY_IND
            ||test==Case.BACKUP_ABSENT_SUCCESS||test==Case.COVER_OPEN_SUCCESS
            ||(test==Case.BACKUP123&&allowed123);
    }
    private static boolean secondStatus(Case test) { return test.name().startsWith("SECOND_STATUS_"); }
    private static boolean versionReject(Case test) {
        return EnumSet.of(Case.RUNNING_PREVIOUS_STOP,Case.RUNNING_TARGET_STOP,Case.MIXED_RUNNING_STOP,
            Case.BACKUP123,Case.RUNNING123_BACKUP138_STOP,
            Case.BACKUP_ONLY123_STOP,Case.PARTIAL_BACKUP_STOP,
            Case.MISSING_RUNNING_STOP,Case.BACKUP_PREVIOUS_STOP).contains(test);
    }
    private static final class Feed extends InputStream {
        final BlockingQueue<Integer> queue=new LinkedBlockingQueue<>();
        volatile boolean closed;
        void add(byte[] bytes) { for(byte b:bytes) queue.add(b&255); }
        public int read() throws IOException {
            try { return queue.take(); }
            catch(InterruptedException e) { Thread.currentThread().interrupt(); throw new IOException(e); }
        }
        public int read(byte[] b,int o,int n) throws IOException {
            if(n==0) return 0;
            int first=read(); if(first<0)return -1;
            b[o]=(byte)first; int count=1;
            while(count<n) { Integer next=queue.poll(); if(next==null)break;
                if(next<0) { queue.add(-1);break; } b[o+count++]=(byte)(int)next; }
            return count;
        }
        public void close() { closed=true;queue.add(-1); }
    }
    private static void require(boolean b,String message) throws IOException {
        if(!b)throw new IOException("Simulator invariant: "+message);
    }
    private static long u32(byte[] p,int at) {
        return (p[at]&255L)|((p[at+1]&255L)<<8)|((p[at+2]&255L)<<16)|((p[at+3]&255L)<<24);
    }
    private static void put32(byte[] p,int at,long value) {
        for(int i=0;i<4;i++)p[at+i]=(byte)(value>>>(8*i));
    }
    private static final class Device extends OutputStream {
        final Feed input=new Feed();
        final byte[] image;
        final Case test;
        final List<Integer> commands=new ArrayList<>();
        final CRC32 blockCrc=new CRC32();
        int received,blockStart,blockBytes,commits,validationQueries,indAcks,statusQueries;
        boolean sync,start;
        Device(byte[] image,Case test) { this.image=image;this.test=test; }
        public void write(int value) throws IOException { throw new IOException("Unexpected partial write"); }
        public synchronized void write(byte[] frame,int off,int length) throws IOException {
            OpoCodec.Packet p=new OpoCodec.Reader(new ByteArrayInputStream(Arrays.copyOfRange(frame,off,off+length))).read();
            require(p!=null,"empty outgoing frame");commands.add(p.command);
            byte[] response;
            switch(p.command) {
                case 0x100: response=new byte[]{0,(byte)255};break;
                case 0x103: response=new byte[]{0,0x10,(byte)0x8c,0x06};break;
                case 0x105:
                    // Default: both earbuds running the bundle's require_running, no earbud backup records.
                    String records="1,2,"+R+",2,2,"+R;
                    if(test==Case.RUNNING_PREVIOUS_STOP)records="1,2,"+(R-1)+",2,2,"+(R-1);
                    if(test==Case.RUNNING_TARGET_STOP)records="1,2,"+T+",2,2,"+T;
                    if(test==Case.MIXED_RUNNING_STOP)records="1,2,"+R+",2,2,"+T;
                    if(test==Case.BACKUP123)records="1,2,"+R+",1,3,123,2,2,"+R+",2,3,123";
                    if(test==Case.RUNNING123_BACKUP138_STOP)records="1,2,123,1,3,138,2,2,123,2,3,138";
                    if(test==Case.BACKUP_ONLY123_STOP)records="1,3,123,2,3,123";
                    if(test==Case.PARTIAL_BACKUP_STOP)records="1,2,"+R+",1,3,"+R+",2,2,"+R;
                    if(test==Case.MISSING_RUNNING_STOP)records="1,2,"+R+",2,3,"+R;
                    if(test==Case.BACKUP_PREVIOUS_STOP)records="1,2,"+R+",1,3,"+(R-1)+",2,2,"+R+",2,3,"+(R-1);
                    byte[] text=records.getBytes(StandardCharsets.UTF_8);
                    response=new byte[text.length+2];response[1]=(byte)(records.split(",").length/3);
                    System.arraycopy(text,0,response,2,text.length);break;
                case 0x106: response=new byte[]{0,2,1,95,2,96};break;
                case 0x109:
                    require(p.payload.length==0,"0109 query must be empty");
                    statusQueries++;
                    // Raw SDK bits: bit0=0 in box, bit1=0 off ear; bit2 is cover state only.
                    response=new byte[]{0,2,1,0,2,4};
                    if(test==Case.COVER_OPEN_SUCCESS)response=new byte[]{0,2,1,4,2,4};
                    if(test==Case.OUT_OF_BOX_STOP||(test==Case.SECOND_STATUS_OUT_STOP&&statusQueries==2))response=new byte[]{0,2,1,1,2,0};
                    if(test==Case.IN_EAR_STOP||(test==Case.SECOND_STATUS_IN_EAR_STOP&&statusQueries==2))response=new byte[]{0,2,1,2,2,0};
                    if(test==Case.MISSING_STATUS_STOP||(test==Case.SECOND_STATUS_MISSING_STOP&&statusQueries==2))response=new byte[]{0,1,1,0};
                    if(test==Case.DUPLICATE_STATUS_STOP)response=new byte[]{0,2,1,0,1,0};
                    if(test==Case.EMPTY_STATUS_STOP)response=new byte[]{0,0};
                    if(test==Case.REJECTED_STATUS_STOP||(test==Case.SECOND_STATUS_REJECTED_STOP&&statusQueries==2))response=new byte[]{5};
                    if(test==Case.SHORT_STATUS_STOP)response=new byte[]{0,2,1,0};
                    break;
                case 0x107: response=new byte[]{0,1,1,1};break;
                case 0x101: response=new byte[]{0,0,2};break;
                case 0x300:
                    require(statusQueries==2,"SYNC must follow two independent in-box/off-ear queries");
                    require(!sync&&!start,"duplicate SYNC");sync=true;
                    require(p.payload.length==5&&p.payload[4]==1,"SYNC type/length");
                    try {
                        byte[] md5=MessageDigest.getInstance("MD5").digest(image);
                        require(Arrays.equals(Arrays.copyOf(p.payload,4),Arrays.copyOfRange(md5,12,16)),"SYNC digest");
                    } catch(java.security.NoSuchAlgorithmException e) { throw new IOException(e); }
                    if(test==Case.SYNC_REJECT)response=new byte[]{7};
                    else { response=new byte[14];response[1]=1;response[3]=1;put32(response,4,4096);response[8]=(byte)0xf4;response[9]=1; }
                    break;
                case 0x301:
                    require(sync&&!start,"START order");start=true;
                    require(p.payload.length==6&&p.payload[0]==1&&p.payload[1]==0&&u32(p.payload,2)==image.length,"START content");
                    if(test==Case.START_REJECT)response=new byte[]{18};
                    else { response=new byte[7];response[1]=1; }
                    break;
                case 0x302:
                    require(start&&validationQueries==0,"DATA order");
                    require(p.payload.length>4&&u32(p.payload,0)==received,"DATA offset");
                    int size=p.payload.length-4;
                    require(size<=497&&blockBytes+size<=4096,"negotiated transfer/block bound");
                    require(received+size<=image.length,"DATA exceeds B length");
                    for(int i=0;i<size;i++) require(p.payload[4+i]==image[received+i],"DATA differs from B");
                    if(test==Case.DATA_TIMEOUT)return;
                    if(test==Case.DATA_REJECT) { response=new byte[]{3,0,0};break; }
                    received+=size;blockBytes+=size;blockCrc.update(p.payload,4,size);
                    // Before the final DATA confirmation, so this is outside ValidationState.
                    if(test==Case.FINAL_DATA_EARLY_IND&&received==image.length)
                        input.add(OpoCodec.encode(new OpoCodec.Packet(0x305,211,new byte[]{0})));
                    response=new byte[]{0,0,0};break;
                case 0x303:
                    require(p.payload.length==8&&u32(p.payload,0)==blockStart,"BLOCK offset");
                    require(u32(p.payload,4)==blockCrc.getValue(),"BLOCK CRC");
                    require(blockBytes==4096||received==image.length,"BLOCK boundary");
                    blockStart=received;blockBytes=0;blockCrc.reset();response=new byte[]{0};break;
                case 0x304:
                    require(received==image.length&&blockBytes==0,"VALIDATION before full verified transfer");
                    validationQueries++;response=new byte[]{0,0,0};break;
                case 0x306:
                    commits++;
                    require(received==image.length&&blockBytes==0&&validationQueries>0,"COMMIT without current VALIDATION");
                    require(commits==1,"duplicate COMMIT");response=new byte[]{0};break;
                case 0x8305:
                    require(p.sequence==211&&Arrays.equals(p.payload,new byte[]{0}),"IND acknowledgment");indAcks++;return;
                default: throw new IOException(String.format("Unexpected outgoing command %04X",p.command));
            }
            input.add(OpoCodec.encode(new OpoCodec.Packet(p.command|0x8000,p.sequence,response)));
        }
    }
    private static void run(FirmwareBundle bundle,Case test) throws Exception {
        Device device=new Device(bundle.image(),test);AtomicInteger earlyIgnored=new AtomicInteger();
        TrialEngine engine=new TrialEngine(device.input,device,bundle,(kind,pairs)->{
            if(kind.equals("early_transfer_complete_ignored"))earlyIgnored.incrementAndGet();
        });
        Throwable error=null;long elapsed=0;boolean probed=false;
        try {
            long start=System.nanoTime();
            try {
                engine.probe();probed=true;
                if(test==Case.CLOSED_BEFORE_FLASH)engine.close();
                engine.flash();
            } catch(Exception e) { error=e; }
            elapsed=TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-start);
            if(positive(test)) {
                if(error!=null)throw new AssertionError(test+" failed",error);
                if(device.commits!=1||device.validationQueries!=1||device.statusQueries!=2)
                    throw new AssertionError("Missing status/validation or duplicate commit");
                if(test==Case.FINAL_DATA_EARLY_IND&&(device.indAcks!=1||earlyIgnored.get()!=1))
                    throw new AssertionError("Early IND bypassed validation");
            } else {
                if(error==null)throw new AssertionError(test+" unexpectedly succeeded");
                if(device.commits!=0)throw new AssertionError(test+" emitted COMMIT");
                if(test==Case.SYNC_REJECT&&device.commands.contains(0x301))throw new AssertionError("START after SYNC rejection");
                if(test==Case.START_REJECT&&device.commands.contains(0x302))throw new AssertionError("DATA after START rejection");
                if((test==Case.DATA_REJECT||test==Case.DATA_TIMEOUT)&&device.commands.contains(0x303))throw new AssertionError("BLOCK after unconfirmed DATA");
                if(test==Case.DATA_TIMEOUT) {
                    if(!error.getMessage().contains("Timeout waiting for 8302"))throw new AssertionError("Wrong timeout failure",error);
                    if(elapsed<4500||elapsed>7500)throw new AssertionError("Expected one five-second timeout, observed "+elapsed+" ms");
                }
                if(test==Case.CLOSED_BEFORE_FLASH&&device.commands.contains(0x300))throw new AssertionError("SYNC after close");
                if(test.name().endsWith("_STOP")||test==Case.BACKUP123) {
                    if(device.commands.contains(0x300))throw new AssertionError(test+" emitted SYNC");
                    if(secondStatus(test)) {
                        if(!probed||device.statusQueries!=2)throw new AssertionError("Second check did not run after successful probe");
                    } else if(probed)throw new AssertionError(test+" passed initial probe");
                    if(versionReject(test)&&device.statusQueries!=0)throw new AssertionError("Version rejection did not stop promptly");
                }
            }
            System.out.println("PASS "+test+" probe="+probed+" status_queries="+device.statusQueries+" sync="+device.commands.contains(0x300)+" commits="+device.commits+" validation="+device.validationQueries+
                " received="+device.received+" elapsed_ms="+elapsed+" error="+(error==null?"none":error.getMessage()));
        } finally { engine.close(); }
    }
    public static void main(String[] args) throws Exception {
        FirmwareBundle bundle=FirmwareBundle.load(new File(args[1]),FirmwareBundle.publicKey(Files.readAllBytes(Paths.get(args[0]))));
        R=bundle.requireRunning;T=bundle.softwareVersion;allowed123=bundle.allowedBackup.contains(123);
        // The fixed 123/138 records below must stay distinct from the bundle's own versions.
        require(R!=123&&R!=138&&R-1!=123&&T!=R,"bundle versions collide with fixed test records");
        for(Case test:Case.values())run(bundle,test);
        System.out.println("TrialEngineTest PASS "+bundle.label+" require_running="+R+" software_version="+T+" allowed_backup="+bundle.allowedBackup
            +": "+Case.values().length+" offline cases; no Android, Bluetooth, TCP or UDP.");
    }
}
