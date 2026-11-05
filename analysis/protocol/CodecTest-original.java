import cn.local.free4trial.OpoCodec;
import cn.local.free4trial.OpoCodec.Packet;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/** Standard-library-only offline checks. Never opens Bluetooth or other sockets. */
public final class CodecTest {
    private static int checks;
    private static final Pattern OBJECT = Pattern.compile("\\{[^{}]*\\}", Pattern.DOTALL);
    private static void ok(boolean condition, String detail) {
        checks++;
        if (!condition) throw new AssertionError(detail);
    }
    private static byte[] hex(String s) {
        if ((s.length() & 1) != 0) throw new IllegalArgumentException("odd hex");
        byte[] b = new byte[s.length()/2];
        for (int i=0;i<b.length;i++) b[i]=(byte)Integer.parseInt(s.substring(2*i,2*i+2),16);
        return b;
    }
    private static String stringField(String object, String name) {
        Matcher m=Pattern.compile("\""+name+"\"\\s*:\\s*\"([^\"]*)\"").matcher(object);
        if (!m.find()) throw new AssertionError("missing "+name);
        return m.group(1);
    }
    private static int intField(String object, String name) {
        Matcher m=Pattern.compile("\""+name+"\"\\s*:\\s*(\\d+)").matcher(object);
        if (!m.find()) throw new AssertionError("missing "+name);
        return Integer.parseInt(m.group(1));
    }
    private static void same(Packet actual, Packet expected) {
        ok(actual != null, "packet missing");
        ok(actual.command==expected.command, "command mismatch");
        ok(actual.sequence==expected.sequence, "sequence mismatch");
        ok(Arrays.equals(actual.payload,expected.payload), "payload mismatch");
    }
    private static final class SplitStream extends InputStream {
        private final byte[] bytes;
        private int offset, turn;
        private final int[] chunks={1,2,7,3,11};
        SplitStream(byte[] bytes) { this.bytes=bytes; }
        public int read() { return offset==bytes.length ? -1 : bytes[offset++]&255; }
        public int read(byte[] out,int start,int length) {
            if (length==0) return 0;
            if (offset==bytes.length) return -1;
            int count=Math.min(length,Math.min(chunks[turn++%chunks.length],bytes.length-offset));
            System.arraycopy(bytes,offset,out,start,count);offset+=count;return count;
        }
    }
    private static byte[] concat(byte[]... arrays) throws IOException {
        ByteArrayOutputStream b=new ByteArrayOutputStream();for(byte[] a:arrays)b.write(a);return b.toByteArray();
    }
    private static byte[] wireBody(byte[] body) throws IOException {
        ByteArrayOutputStream out=new ByteArrayOutputStream();out.write(0xaa);
        int length=body.length;
        do {int part=length&127;length>>>=7;out.write(part|(length!=0?128:0));}while(length!=0);
        out.write(body);return out.toByteArray();
    }
    private static byte[] fragment(int control,int fsn,byte[] data) throws IOException {
        return wireBody(concat(new byte[]{(byte)control,0,(byte)fsn},data));
    }
    private static void rejected(String name,byte[] bytes,boolean eof) throws Exception {
        OpoCodec.Reader reader=new OpoCodec.Reader(new SplitStream(bytes));
        try { reader.read();throw new AssertionError("accepted invalid: "+name); }
        catch(IOException expected) { ok(!eof || expected instanceof EOFException,"not EOFException: "+name); }
        try { reader.read();throw new AssertionError("resumed failed reader: "+name); }
        catch(IOException expected) { checks++; }
    }
    private static void golden(Path directory) throws Exception {
        ByteArrayOutputStream multi=new ByteArrayOutputStream();
        List<Packet> packets=new ArrayList<>();
        for(String filename:new String[]{"frame-fixtures.json","query-and-fragment-fixtures.json"}) {
            String text=Files.readString(directory.resolve(filename));Matcher objects=OBJECT.matcher(text);
            int count=0;
            while(objects.find()) {
                String object=objects.group();String frameKey=object.contains("\"opo_frame\"")?"opo_frame":object.contains("\"frame\"")?"frame":null;
                if(frameKey==null)continue;
                String commandKey=object.contains("\"command\"")?"command":"cmd";
                Packet packet=new Packet(Integer.decode(stringField(object,commandKey)),intField(object,"seq"),hex(stringField(object,"payload")));
                byte[] frame=hex(stringField(object,frameKey));
                ok(Arrays.equals(OpoCodec.encode(packet),frame),"golden encode mismatch: "+stringField(object,"name"));
                same(new OpoCodec.Reader(new SplitStream(frame)).read(),packet);
                multi.write(frame);packets.add(packet);count++;
            }
            ok(count==(filename.startsWith("frame-")?9:6),"golden fixture count changed");
        }
        OpoCodec.Reader reader=new OpoCodec.Reader(new SplitStream(multi.toByteArray()));
        for(Packet packet:packets)same(reader.read(),packet);
        ok(reader.read()==null,"EOF after coalesced golden packets");
        String fragmentText=Files.readString(directory.resolve("query-and-fragment-fixtures.json"));
        Matcher section=Pattern.compile("\"frames\"\\s*:\\s*\\[([^]]+)\\]",Pattern.DOTALL).matcher(fragmentText);
        ok(section.find(),"missing independent fragment fixture");
        Matcher frames=Pattern.compile("\"([0-9a-f]+)\"").matcher(section.group(1));
        ByteArrayOutputStream wire=new ByteArrayOutputStream();List<byte[]> fs=new ArrayList<>();
        while(frames.find()){byte[] f=hex(frames.group(1));wire.write(f);fs.add(f);}
        ok(fs.size()==2 && fs.get(0).length==660 && fs.get(1).length==561,"independent fragment sizes");
        Path bFile=directory.getParent().getParent().resolve("patch123/built-candidates/OFFLINE_ONLY_B.ota.bin");
        byte[] firmware=Files.readAllBytes(bFile);byte[] expectedPayload=new byte[1204];System.arraycopy(firmware,0,expectedPayload,4,1200);
        same(new OpoCodec.Reader(new SplitStream(wire.toByteArray())).read(),new Packet(0x302,32,expectedPayload));
        rejected("fragment EOF",fs.get(0),true);
        byte[] badOrder=fs.get(1).clone();badOrder[5]=2;
        rejected("wrong FSN",concat(fs.get(0),badOrder),false);
        rejected("duplicate fragment",concat(fs.get(0),fs.get(0)),false);
        rejected("single interrupted chain",concat(fs.get(0),OpoCodec.encode(new Packet(1,2,new byte[0]))),false);
    }
    private static void boundaries() throws Exception {
        for(int size:new int[]{0,1,116,117,118,119,120,121,122,123,124,125,126,127,128,649,650}) {
            byte[] payload=new byte[size];for(int i=0;i<size;i++)payload[i]=(byte)i;
            Packet p=new Packet(0xffff,255,payload);byte[] wire=OpoCodec.encode(p);
            ok(wire.length<=660,"frame limit");same(new OpoCodec.Reader(new SplitStream(wire)).read(),p);
        }
        try {OpoCodec.encode(new Packet(1,1,new byte[651]));throw new AssertionError("oversized encode");}catch(IllegalArgumentException expected){checks++;}
        try {OpoCodec.encode(new Packet(1,1,new byte[501]),510);throw new AssertionError("negotiated frame limit");}catch(IllegalArgumentException expected){checks++;}
        byte[] from=new byte[]{1};Packet p=new Packet(1,1,from);from[0]=2;ok(p.payload[0]==1,"constructor defensive copy");
        for(int[] fields:new int[][]{{-1,0},{65536,0},{0,-1},{0,256}}) {
            try {new Packet(fields[0],fields[1],new byte[0]);throw new AssertionError("invalid fields");}catch(IllegalArgumentException expected){checks++;}
        }
        try {new Packet(1,1,new byte[65536]);throw new AssertionError("oversized TLV");}catch(IllegalArgumentException expected){checks++;}
        ok(new OpoCodec.Reader(new ByteArrayInputStream(new byte[0])).read()==null,"empty stream EOF");
        byte[] normal=OpoCodec.encode(new Packet(0x8306,255,new byte[]{0}));
        InputStream zeroRead=new ByteArrayInputStream(normal) {boolean zero=true;public synchronized int read(byte[] b,int o,int l){if(zero){zero=false;return 0;}return super.read(b,o,l);}};
        same(new OpoCodec.Reader(zeroRead).read(),new Packet(0x8306,255,new byte[]{0}));
        // Header split across fragments, including the 8-bit FSN wrap used by byte-cast senders.
        byte[] tlv=new byte[305];tlv[0]=2;tlv[1]=3;tlv[2]=(byte)200;tlv[3]=44;tlv[4]=1;
        for(int i=5;i<tlv.length;i++)tlv[i]=(byte)(i*13);
        ByteArrayOutputStream chain=new ByteArrayOutputStream();
        for(int i=0;i<tlv.length;i++)chain.write(fragment(i==0?1:i==tlv.length-1?3:2,i&255,new byte[]{tlv[i]}));
        same(new OpoCodec.Reader(new SplitStream(chain.toByteArray())).read(),new Packet(0x302,200,Arrays.copyOfRange(tlv,5,tlv.length)));
        byte[] maximumPayload=new byte[65535];
        for(int i=0;i<maximumPayload.length;i++) maximumPayload[i]=(byte)(i*7);
        byte[] maximumTlv=new byte[65540];maximumTlv[0]=5;maximumTlv[1]=(byte)0x81;maximumTlv[2]=(byte)255;
        maximumTlv[3]=(byte)255;maximumTlv[4]=(byte)255;
        System.arraycopy(maximumPayload,0,maximumTlv,5,maximumPayload.length);
        ByteArrayOutputStream maximumWire=new ByteArrayOutputStream();int fsn=0;
        for(int off=0;off<maximumTlv.length;off+=654) {
            int end=Math.min(off+654,maximumTlv.length);
            maximumWire.write(fragment(off==0?1:end==maximumTlv.length?3:2,fsn++&255,Arrays.copyOfRange(maximumTlv,off,end)));
        }
        same(new OpoCodec.Reader(new SplitStream(maximumWire.toByteArray())).read(),new Packet(0x8105,255,maximumPayload));
    }
    private static void invalid() throws Exception {
        rejected("marker",hex("ab0700000001000000"),false);
        rejected("only AA",hex("aa"),true);
        rejected("varint partial",hex("aa80"),true);
        rejected("varint noncanonical",hex("aa8700"),false);
        rejected("varint third byte",hex("aa8080"),false);
        rejected("physical oversized",hex("aa9205"),false);
        rejected("body too short",hex("aa0100"),false);
        rejected("body EOF",hex("aa07000000010000"),true);
        rejected("control bits",wireBody(hex("04000001000000")),false);
        rejected("reserved",wireBody(hex("00010001000000")),false);
        rejected("TLV header",wireBody(hex("000000010000")),false);
        rejected("TLV truncated payload",wireBody(hex("00000001000100")),false);
        rejected("TLV trailing byte",wireBody(hex("0000000100000000")),false);
        rejected("fragment no payload",wireBody(hex("010000")),false);
        rejected("first FSN nonzero",fragment(1,1,new byte[]{0}),false);
        rejected("middle without first",fragment(2,0,new byte[]{0}),false);
        rejected("final without first",fragment(3,0,new byte[]{0}),false);
        rejected("final short TLV",concat(fragment(1,0,new byte[]{1}),fragment(3,1,new byte[]{2})),false);
        rejected("nonfinal complete TLV",fragment(1,0,hex("0100000000")),false);
        byte[] declaredHeader=hex("010000ffff");
        try {new OpoCodec.Reader(new ByteArrayInputStream(fragment(1,0,declaredHeader)),660,16).read();throw new AssertionError("declared TLV limit");}catch(IOException expected){checks++;}
        try {new OpoCodec.Reader(new ByteArrayInputStream(fragment(1,0,new byte[17])),660,16).read();throw new AssertionError("reassembly limit");}catch(IOException expected){checks++;}
        rejected("fragment trailing beyond TLV",concat(fragment(1,0,hex("0100000100")),fragment(3,1,hex("0000"))),false);
    }
    public static void main(String[] args) throws Exception {
        Path directory=Paths.get(args.length==0?"work/headset-analysis/flash-trial/protocol":args[0]);
        golden(directory);boundaries();invalid();
        System.out.println("CodecTest PASS: "+checks+" checks; offline golden/fragment/stream/invalid cases only.");
    }
}
