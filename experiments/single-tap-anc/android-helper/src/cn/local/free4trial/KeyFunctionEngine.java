package cn.local.free4trial;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;

/** Single-connection key-function client for a running140/141 Free4. Never touches firmware; writes only the right-ear single-tap slot. */
public final class KeyFunctionEngine implements Closeable {
    public static final int DEVICE_RIGHT = 2, BUTTON = 1, ACTION_CLICK = 1;
    public static final int FUNCTION_NONE = 0, FUNCTION_NOISE_CONTROL = 8;
    /** What HeyMelody (com.heytap.headset) sends with 0x0108; see analysis/app-evidence.md. */
    static final byte[] READ_REQUEST = {2, 3, 1};
    /** 0x8100 bit 3 covers {0x0108, 0x0401, 0x0416} (i8.a.a[3]). */
    static final int KEY_FUNCTION_CAPABILITY_MASK = 0x08;
    /** B140 and B141 are byte-identical across every key-path range (tools/dump_evidence.py --check); both ears must agree. */
    static final Set<Integer> SUPPORTED_RUNNING = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(140, 141)));
    public interface Log { void event(String kind, Object... fields); }

    public static final class Entry {
        public final int device, button, action, function;
        Entry(byte[] p, int at) { device=u(p[at]); button=u(p[at+1]); action=u(p[at+2]); function=u(p[at+3]); }
        boolean rightClick() { return device==DEVICE_RIGHT && action==ACTION_CLICK; }
        @Override public boolean equals(Object o) {
            if(!(o instanceof Entry)) return false;
            Entry e=(Entry)o; return device==e.device && button==e.button && action==e.action && function==e.function;
        }
        @Override public int hashCode() { return Objects.hash(device,button,action,function); }
        @Override public String toString() { return device+"/"+button+"/"+action+"/"+function; }
    }

    private final InputStream input;
    private final OutputStream output;
    private final Log log;
    private final BlockingQueue<OpoCodec.Packet> incoming = new LinkedBlockingQueue<>();
    private volatile IOException readerFailure;
    private volatile boolean closed;
    private int sequence;
    private List<Entry> table;

    public KeyFunctionEngine(InputStream input, OutputStream output, Log log) {
        this.input=input; this.output=output; this.log=log;
        Thread reader = new Thread(() -> {
            try {
                OpoCodec.Reader frames = new OpoCodec.Reader(input);
                while (!closed) {
                    OpoCodec.Packet p = frames.read();
                    if (p == null) throw new EOFException("Bluetooth stream ended");
                    logPacket("rx", p);
                    if ((p.command & 0x8000) != 0) incoming.add(p);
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
        output.write(OpoCodec.encode(p)); output.flush(); logPacket("tx", p);
    }
    private byte[] request(int command, byte[] payload) throws Exception {
        check();
        int seq=sequence; sequence=(sequence+1)&255;
        send(new OpoCodec.Packet(command,seq,payload));
        long deadline=System.nanoTime()+TimeUnit.SECONDS.toNanos(5);
        while(System.nanoTime()<deadline) {
            OpoCodec.Packet p=incoming.poll(25, TimeUnit.MILLISECONDS);
            if (p!=null) {
                if (p.command==(command|0x8000) && p.sequence==seq) return p.payload;
                log.event("unmatched_confirmation", "command", String.format("%04X",p.command), "sequence",p.sequence);
            }
            check();
        }
        throw new IOException(String.format("Timeout waiting for %04X sequence %d",command|0x8000,seq));
    }
    private void check() throws IOException {
        if (readerFailure!=null) throw readerFailure;
        if (closed) throw new IOException("Connection closed");
    }
    private static void length(byte[] p,int min,int max,String stage) throws IOException {
        if(p.length<min || p.length>max) throw new IOException(stage+" malformed response length="+p.length);
    }
    private static void success(byte[] p,String stage) throws IOException {
        if(p.length==0 || p[0]!=0) throw new IOException(stage+" rejected status="+(p.length==0?"missing":u(p[0])));
    }

    /** Identity and state checks for this connection; returns the key table. Sends no write command. */
    public List<Entry> probe() throws Exception {
        table=null;
        log.event("stage","name","probe");
        byte[] capability=request(0x100,new byte[0]); length(capability,2,65535,"capability"); success(capability,"capability");
        if((capability[1]&KEY_FUNCTION_CAPABILITY_MASK)==0) throw new IOException("Device does not report the key-function command group");
        byte[] pid=request(0x103,new byte[0]); length(pid,4,4,"PID"); success(pid,"PID");
        int product=u(pid[1])|(u(pid[2])<<8)|(u(pid[3])<<16);
        if(product!=0x068C10) throw new IOException("Wrong product PID="+Integer.toHexString(product));
        byte[] version=request(0x105,new byte[0]); length(version,3,65535,"version"); success(version,"version");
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
        // The static analysis is bound to the B140/B141 images (= official 123 code); any other state is read-only.
        Integer left=running.get(1), rightRunning=running.get(2);
        if(left==null || !left.equals(rightRunning) || !SUPPORTED_RUNNING.contains(left))
            throw new IOException("Readback only: requires both running versions 140 or both 141; observed "+raw);
        if(!backup.isEmpty()) throw new IOException("Unexpected pending backup versions; stopping: "+raw);
        // Recorded for the trial log only (AGENTS.md); a key-function write does not depend on battery or case state.
        byte[] battery=request(0x106,new byte[0]); success(battery,"battery"); length(battery,2,65535,"battery");
        int bc=u(battery[1]); length(battery,2+2*bc,2+2*bc,"battery");
        for(int i=0;i<bc;i++) { int b=u(battery[3+2*i]); log.event("battery","device_type",u(battery[2+2*i]),"level",b&127,"charging",(b&128)!=0); }
        byte[] status=request(0x109,new byte[0]); success(status,"EAR_STATUS"); length(status,2,65535,"EAR_STATUS");
        int sc=u(status[1]); length(status,2+2*sc,2+2*sc,"EAR_STATUS");
        for(int i=0;i<sc;i++) { int r=u(status[3+2*i]);
            log.event("ear_status","device_type",u(status[2+2*i]),"raw",r,"in_box",(r&1)==0,"in_ear",(r&2)!=0,"cover_closed",(r&4)==0); }
        List<Entry> current=readTable();
        Entry right=rightClick(current);
        if(right.button!=BUTTON) throw new IOException("Right single-tap entry uses unexpected button="+right.button);
        table=current;
        log.event("probe_passed","pid","068C10","running",left,"right_single_tap_function",right.function,"entries",current.toString());
        return current;
    }

    private List<Entry> readTable() throws Exception {
        byte[] p=request(0x108,READ_REQUEST.clone()); success(p,"KEY_FUNCTION"); length(p,2,65535,"KEY_FUNCTION");
        int count=u(p[1]); if(count==0) throw new IOException("Empty key-function table");
        length(p,2+4*count,2+4*count,"KEY_FUNCTION");
        List<Entry> entries=new ArrayList<>();
        for(int i=0;i<count;i++) entries.add(new Entry(p,2+4*i));
        log.event("key_functions","entries",entries.toString());
        return entries;
    }

    private static Entry rightClick(List<Entry> entries) throws IOException {
        Entry found=null;
        for(Entry e:entries) if(e.rightClick()) {
            if(found!=null) throw new IOException("Duplicate right single-tap entries");
            found=e;
        }
        if(found==null) throw new IOException("Device did not report a right single-tap entry; not writing");
        return found;
    }

    private static List<Entry> others(List<Entry> entries) {
        List<Entry> rest=new ArrayList<>();
        for(Entry e:entries) if(!e.rightClick()) rest.add(e);
        return rest;
    }

    /** Writes one 0x0401 item for the right single tap, then rereads and requires that only that slot changed. */
    public List<Entry> setRightSingleTap(int function) throws Exception {
        if(function!=FUNCTION_NONE && function!=FUNCTION_NOISE_CONTROL) throw new IllegalArgumentException("Only functions 0 and 8 are allowed");
        if(table==null) throw new IOException("Successful current-connection probe is required");
        List<Entry> before=table;
        if(rightClick(before).function==function) { log.event("already_set","function",function); return before; }
        table=null;
        byte[] item={1,(byte)DEVICE_RIGHT,(byte)BUTTON,(byte)ACTION_CLICK,(byte)function};
        log.event("stage","name","write","item_hex",hex(item));
        byte[] r=request(0x401,item); length(r,1,65535,"SET_KEY_FUNCTION"); success(r,"SET_KEY_FUNCTION");
        List<Entry> after=readTable();
        Entry right=rightClick(after);
        if(right.function!=function) throw new IOException("Readback right single-tap function="+right.function+", expected "+function);
        if(!others(before).equals(others(after))) throw new IOException("Other key-function entries changed: before="+before+" after="+after);
        table=after;
        log.event("write_verified","right_single_tap_function",function,"entries",after.toString());
        return after;
    }

    public void close() throws IOException { closed=true; try { input.close(); } finally { output.close(); } }
    static int u(byte b) { return b&255; }
    public static String hex(byte[] bytes) { StringBuilder b=new StringBuilder(); for(byte x:bytes) b.append(String.format("%02x",x&255)); return b.toString(); }
}
