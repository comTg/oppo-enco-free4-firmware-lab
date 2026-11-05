import cn.local.free4flasher.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.zip.CRC32;

/** Offline paired streams only: exercises TrialEngine against a strict scripted peer. */
public final class ProtocolHarness {
    enum Mode { NORMAL, COMPLETE_IND, VERSION_TEXT, EARLY_COMPLETE_IND, BLOCK_REJECT, VALIDATION_REJECT, ERROR_IND, BAD_START }
    private static int cases, R;
    static int u(byte v){return v&255;}
    static long le(byte[] b,int p){return (long)u(b[p])|((long)u(b[p+1])<<8)|((long)u(b[p+2])<<16)|((long)u(b[p+3])<<24);}
    static void put(byte[] b,int p,long n){for(int i=0;i<4;i++)b[p+i]=(byte)(n>>>(i*8));}
    static void require(boolean yes,String why){if(!yes)throw new AssertionError(why);}
    static final class Peer implements Runnable {
        final InputStream input; final OutputStream output; final byte[] image;final Mode mode;
        volatile Throwable failure;volatile int commits, dataCount, validations,statusQueries;volatile boolean errorAck, completeAck;
        int received,verified;boolean started,validated;CRC32 crc=new CRC32();
        Peer(InputStream i,OutputStream o,byte[] b,Mode m){input=i;output=o;image=b;mode=m;}
        void reply(OpoCodec.Packet p,byte[] data)throws IOException{output.write(OpoCodec.encode(new OpoCodec.Packet(p.command|0x8000,p.sequence,data)));output.flush();}
        void indication(int cmd,int seq)throws IOException{output.write(OpoCodec.encode(new OpoCodec.Packet(cmd,seq,new byte[]{0})));output.flush();}
        public void run(){
            try{
                OpoCodec.Reader reader=new OpoCodec.Reader(input,512);
                OpoCodec.Packet p;
                while((p=reader.read())!=null){
                    byte[] a=p.payload;
                    switch(p.command){
                    case 0x100: require(a.length==0,"capability request payload");reply(p,new byte[]{0,(byte)255,(byte)255});break;
                    case 0x103: require(a.length==0,"PID request payload");
                        // A stale CFM must not satisfy the request.
                        output.write(OpoCodec.encode(new OpoCodec.Packet(0x8103,(p.sequence+1)&255,new byte[]{0,0,0,0})));output.flush();
                        reply(p,new byte[]{0,0x10,(byte)0x8c,6});if(mode==Mode.EARLY_COMPLETE_IND)indication(0x305,0xdf);break;
                    case 0x105: require(a.length==0,"version request payload");
                        String records="1,2,"+R+",2,2,"+R;byte[] text=(mode==Mode.VERSION_TEXT?records+"\0,":records).getBytes(StandardCharsets.UTF_8);byte[] version=new byte[text.length+2];version[1]=2;System.arraycopy(text,0,version,2,text.length);reply(p,version);break;
                    case 0x106: require(a.length==0,"battery request payload");reply(p,new byte[]{0,2,1,90,2,91});break;
                    case 0x109: require(a.length==0,"ear status query payload");statusQueries++;reply(p,new byte[]{0,2,1,0,2,4});break;
                    case 0x107: require(a.length==0,"OTA capability request payload");reply(p,new byte[]{0,1,1,1});break;
                    case 0x101: require(Arrays.equals(a,new byte[]{0,2}),"MTU request bytes");reply(p,new byte[]{0,0,2});break;
                    case 0x300:
                        require(statusQueries==2,"SYNC without two current in-box/off-ear checks");
                        byte[] md5=MessageDigest.getInstance("MD5").digest(image);require(a.length==5 && a[4]==1,"SYNC legacy shape/type");
                        require(Arrays.equals(Arrays.copyOf(a,4),Arrays.copyOfRange(md5,12,16)),"SYNC digest byte order");
                        byte[] sync=new byte[14];sync[1]=1;sync[3]=1;put(sync,4,4096);sync[8]=(byte)244;sync[9]=1;reply(p,sync);break;
                    case 0x301:
                        require(a.length==6 && a[0]==1 && a[1]==0 && le(a,2)==image.length,"START fields");started=true;
                        byte[] start=new byte[7];start[1]=(byte)(mode==Mode.BAD_START?2:1);reply(p,start);break;
                    case 0x302:
                        require(started,"DATA before START");require(a.length>=5 && a.length<=501,"DATA size vs MTU");require(le(a,0)==received,"DATA offset");
                        require(received-verified+a.length-4<=4096,"DATA crossed block boundary");
                        require(Arrays.equals(Arrays.copyOfRange(a,4,a.length),Arrays.copyOfRange(image,received,received+a.length-4)),"DATA differs from B");
                        dataCount++;
                        if(mode==Mode.ERROR_IND){indication(0x308,0xe0);break;}
                        crc.update(a,4,a.length-4);received+=a.length-4;reply(p,new byte[]{0,0,0});break;
                    case 0x303:
                        require(a.length==8 && le(a,0)==verified,"BLOCK_VERIFY offset");require(le(a,4)==crc.getValue(),"BLOCK_VERIFY CRC");
                        require(received==image.length || received-verified==4096,"premature block verification");
                        if(mode==Mode.BLOCK_REJECT){reply(p,new byte[]{0x11});break;}
                        verified=received;crc.reset();reply(p,new byte[]{0});
                        break;
                    case 0x304:
                        require(a.length==0 && received==image.length && verified==image.length,"VALIDATION before all data/block checks");validations++;
                        if(mode==Mode.VALIDATION_REJECT){reply(p,new byte[]{4,0,0});break;}
                        if(mode==Mode.COMPLETE_IND){validated=true;indication(0x305,0xdf);break;}
                        if(validations==1){reply(p,new byte[]{2,1,0});break;}
                        validated=true;reply(p,new byte[]{0,0,0});break;
                    case 0x306:
                        require(a.length==0 && validated && verified==image.length,"COMMIT without successful validation");
                        if(mode==Mode.COMPLETE_IND)require(completeAck,"COMMIT before 0305 acknowledgement");
                        commits++;reply(p,new byte[]{0});break;
                    case 0x8305:require(p.sequence==0xdf && Arrays.equals(a,new byte[]{0}),"0305 acknowledgement");completeAck=true;break;
                    case 0x8308:require(p.sequence==0xe0 && Arrays.equals(a,new byte[]{0}),"0308 acknowledgement");errorAck=true;break;
                    default:throw new AssertionError("unexpected opcode "+Integer.toHexString(p.command));
                    }
                }
            }catch(IOException closed){ /* The client owns lifecycle and closes on completion/rejection. */ }
            catch(Throwable ex){failure=ex;}
        }
    }
    static void run(FirmwareBundle bundle,Mode mode)throws Exception{
        byte[] b=bundle.image();
        PipedInputStream ci=new PipedInputStream(8192),si=new PipedInputStream(8192);
        PipedOutputStream so=new PipedOutputStream(ci),co=new PipedOutputStream(si);
        Peer peer=new Peer(si,so,b,mode);Thread server=new Thread(peer,"mock-"+mode);server.setDaemon(true);server.start();
        TrialEngine engine=new TrialEngine(ci,co,bundle,(kind,fields)->{});Throwable client=null;
        try{engine.probe();engine.flash();}catch(Throwable ex){client=ex;}finally{engine.close();so.close();si.close();server.join(2000);}
        if(peer.failure!=null)throw new AssertionError("peer "+mode,peer.failure);
        if(mode==Mode.NORMAL || mode==Mode.COMPLETE_IND || mode==Mode.VERSION_TEXT || mode==Mode.EARLY_COMPLETE_IND){require(client==null,"positive flow failed: "+client);require(peer.commits==1,"positive flow commit count");}
        else {require(client!=null,"negative flow accepted");require(peer.commits==0,"negative flow committed");}
        if(mode==Mode.ERROR_IND)require(peer.errorAck,"device error not acknowledged");
        if(mode==Mode.NORMAL || mode==Mode.EARLY_COMPLETE_IND)require(peer.validations==2,"status2 not polled before success");
        if(mode==Mode.BAD_START)require(peer.dataCount==0,"DATA after invalid START");
        cases++;System.out.println("ProtocolHarness PASS "+mode+" status_queries="+peer.statusQueries+" data="+peer.dataCount+" commit="+peer.commits);
    }
    public static void main(String[] args)throws Exception{
        FirmwareBundle bundle=FirmwareBundle.load(new File(args[1]),FirmwareBundle.publicKey(Files.readAllBytes(Paths.get(args[0]))));
        R=bundle.requireRunning;
        for(Mode mode:Mode.values())run(bundle,mode);
        System.out.println("ProtocolHarness PASS "+bundle.label+" "+cases+" offline cases; no device interaction.");
    }
}
