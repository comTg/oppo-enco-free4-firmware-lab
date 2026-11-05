import cn.local.free4trial.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Offline paired streams only: exercises KeyFunctionEngine against a strict scripted peer. Never opens a socket. */
public final class KeyFunctionEngineTest {
    enum Mode {
        SET_NOISE, REVERT, ALREADY_SET, SET_THEN_REVERT, STALE_CFM, INDICATION, RUNNING141_SET_NOISE,
        WRONG_PID, RUNNING139, MIXED_140_139, MIXED_140_141, RUNNING142, RIGHT_VERSION_MISSING, BACKUP_PRESENT,
        CAPABILITY_BIT_MISSING, CAPABILITY_REJECTED, BATTERY_REJECTED, STATUS_MALFORMED,
        READ_REJECTED, READ_LENGTH_MISMATCH, EMPTY_TABLE, RIGHT_CLICK_MISSING, RIGHT_CLICK_DUPLICATE,
        RIGHT_CLICK_BUTTON_6, READ_TIMEOUT, WRITE_WITHOUT_PROBE, BAD_ARGUMENT,
        SET_REJECTED, SET_EMPTY, READBACK_UNCHANGED, READBACK_OTHER_CHANGED
    }
    private static int cases;
    static void require(boolean yes,String why){if(!yes)throw new AssertionError(why);}
    static byte[] hex(String s){byte[] b=new byte[s.length()/2];for(int i=0;i<b.length;i++)b[i]=(byte)Integer.parseInt(s.substring(2*i,2*i+2),16);return b;}

    static final class Peer implements Runnable {
        final InputStream input; final OutputStream output; final Mode mode;
        volatile Throwable failure; volatile int writes, reads;
        int rightClick, leftLong=8;
        Peer(InputStream i,OutputStream o,Mode m,int rc){input=i;output=o;mode=m;rightClick=rc;}
        void reply(OpoCodec.Packet p,byte[] data)throws IOException{output.write(OpoCodec.encode(new OpoCodec.Packet(p.command|0x8000,p.sequence,data)));output.flush();}
        void raw(int cmd,int seq,byte[] data)throws IOException{output.write(OpoCodec.encode(new OpoCodec.Packet(cmd,seq,data)));output.flush();}
        byte[] table(){
            List<int[]> e=new ArrayList<>(Arrays.asList(
                new int[]{1,1,1,0},new int[]{1,1,2,6},new int[]{1,1,3,5},new int[]{1,1,4,leftLong},
                new int[]{2,mode==Mode.RIGHT_CLICK_BUTTON_6?6:1,1,rightClick},new int[]{2,1,2,6},new int[]{2,1,3,5},new int[]{2,1,4,8}));
            if(mode==Mode.RIGHT_CLICK_MISSING)e.remove(4);
            if(mode==Mode.RIGHT_CLICK_DUPLICATE)e.add(new int[]{2,1,1,rightClick});
            int declared=mode==Mode.EMPTY_TABLE?0:e.size()+(mode==Mode.READ_LENGTH_MISMATCH?1:0);
            int count=mode==Mode.EMPTY_TABLE?0:e.size();
            byte[] b=new byte[2+4*count];b[0]=(byte)(mode==Mode.READ_REJECTED?1:0);b[1]=(byte)declared;
            for(int i=0;i<count;i++)for(int k=0;k<4;k++)b[2+4*i+k]=(byte)e.get(i)[k];
            return b;
        }
        public void run(){
            try{
                OpoCodec.Reader reader=new OpoCodec.Reader(input);
                OpoCodec.Packet p;
                while((p=reader.read())!=null){
                    byte[] a=p.payload;
                    // A stale CFM with the wrong sequence must never satisfy the pending request.
                    if(mode==Mode.STALE_CFM)raw(p.command|0x8000,(p.sequence+7)&255,new byte[]{0,0,0,0});
                    switch(p.command){
                    case 0x100: require(a.length==0,"capability payload");
                        reply(p,mode==Mode.CAPABILITY_REJECTED?new byte[]{2,(byte)0xff}:new byte[]{0,(byte)(mode==Mode.CAPABILITY_BIT_MISSING?0xf7:0xff),(byte)0xff});break;
                    case 0x103: require(a.length==0,"PID payload");
                        reply(p,mode==Mode.WRONG_PID?new byte[]{0,0x11,(byte)0x8c,6}:new byte[]{0,0x10,(byte)0x8c,6});break;
                    case 0x105: require(a.length==0,"version payload");
                        String v=mode==Mode.RUNNING139?"1,2,139,2,2,139":mode==Mode.MIXED_140_139?"1,2,140,2,2,139"
                            :mode==Mode.MIXED_140_141?"1,2,140,2,2,141":mode==Mode.RUNNING142?"1,2,142,2,2,142"
                            :mode==Mode.RIGHT_VERSION_MISSING?"1,2,141,3,1,01"
                            :mode==Mode.RUNNING141_SET_NOISE?"1,2,141,2,2,141,3,1,01,3,2,105"
                            :mode==Mode.BACKUP_PRESENT?"1,2,140,1,3,139,2,2,140":"1,2,140,2,2,140,3,1,01,3,2,105";
                        byte[] t=v.getBytes(StandardCharsets.UTF_8);byte[] r=new byte[t.length+2];r[1]=(byte)(v.split(",").length/3);
                        System.arraycopy(t,0,r,2,t.length);reply(p,r);break;
                    case 0x106: require(a.length==0,"battery payload");
                        reply(p,mode==Mode.BATTERY_REJECTED?new byte[]{5}:new byte[]{0,3,1,50,2,50,3,(byte)(90|128)});break;
                    case 0x109: require(a.length==0,"ear status payload");
                        reply(p,mode==Mode.STATUS_MALFORMED?new byte[]{0,3,1,4,2}:new byte[]{0,3,1,2,2,2,3,4});break;
                    case 0x108: require(Arrays.equals(a,new byte[]{2,3,1}),"0x0108 request bytes");reads++;
                        if(mode==Mode.READ_TIMEOUT)break;
                        reply(p,table());break;
                    case 0x401:
                        require(a.length==5 && a[0]==1 && a[1]==2 && a[2]==1 && a[3]==1 && (a[4]==0 || a[4]==8),"0x0401 item bytes "+KeyFunctionEngine.hex(a));
                        writes++;
                        if(mode==Mode.INDICATION)raw(0x0410,0x21,new byte[]{1,2,1,1,a[4]});
                        if(mode==Mode.SET_REJECTED){reply(p,new byte[]{3});break;}
                        if(mode==Mode.SET_EMPTY){reply(p,new byte[0]);break;}
                        if(mode!=Mode.READBACK_UNCHANGED)rightClick=a[4];
                        if(mode==Mode.READBACK_OTHER_CHANGED)leftLong=0;
                        reply(p,new byte[]{0});break;
                    default:throw new AssertionError("unexpected opcode "+Integer.toHexString(p.command));
                    }
                }
            }catch(IOException closed){ /* client owns the lifecycle */ }
            catch(Throwable ex){failure=ex;}
        }
    }

    static void run(Mode mode)throws Exception{
        int initial=(mode==Mode.REVERT||mode==Mode.ALREADY_SET)?8:0;
        PipedInputStream ci=new PipedInputStream(8192),si=new PipedInputStream(8192);
        PipedOutputStream so=new PipedOutputStream(ci),co=new PipedOutputStream(si);
        Peer peer=new Peer(si,so,mode,initial);Thread server=new Thread(peer,"mock-"+mode);server.setDaemon(true);server.start();
        List<String> events=Collections.synchronizedList(new ArrayList<>());
        KeyFunctionEngine engine=new KeyFunctionEngine(ci,co,(kind,fields)->events.add(kind));
        Throwable client=null;boolean probed=false;List<KeyFunctionEngine.Entry> result=null;
        try{
            if(mode!=Mode.WRITE_WITHOUT_PROBE){engine.probe();probed=true;}
            switch(mode){
            case REVERT: result=engine.setRightSingleTap(0);break;
            case BAD_ARGUMENT: result=engine.setRightSingleTap(5);break;
            case SET_THEN_REVERT: engine.setRightSingleTap(8);result=engine.setRightSingleTap(0);break;
            default: result=engine.setRightSingleTap(8);
            }
        }catch(Throwable ex){client=ex;}
        // After any failure no further write may be sent on this connection without a new probe.
        // (BAD_ARGUMENT is rejected before any state change, so the probed table legitimately stays usable.)
        if(client!=null && probed && mode!=Mode.BAD_ARGUMENT){
            int before=peer.writes;
            try{engine.setRightSingleTap(8);throw new AssertionError("write after failure accepted");}
            catch(IOException expected){}
            require(peer.writes==before,"write sent after a failure");
        }
        engine.close();so.close();si.close();server.join(2000);
        if(peer.failure!=null)throw new AssertionError("peer "+mode,peer.failure);
        EnumSet<Mode> positive=EnumSet.of(Mode.SET_NOISE,Mode.REVERT,Mode.ALREADY_SET,Mode.SET_THEN_REVERT,Mode.STALE_CFM,Mode.INDICATION,Mode.RUNNING141_SET_NOISE);
        EnumSet<Mode> postWrite=EnumSet.of(Mode.SET_REJECTED,Mode.SET_EMPTY,Mode.READBACK_UNCHANGED,Mode.READBACK_OTHER_CHANGED);
        if(positive.contains(mode)){
            require(client==null,"positive flow failed: "+client);
            int expectedFinal=(mode==Mode.REVERT||mode==Mode.SET_THEN_REVERT)?0:8;
            require(peer.rightClick==expectedFinal,"final right click "+peer.rightClick);
            require(peer.writes==(mode==Mode.ALREADY_SET?0:mode==Mode.SET_THEN_REVERT?2:1),"write count "+peer.writes);
            require(result!=null && result.toString().contains("2/1/1/"+expectedFinal),"returned table "+result);
            if(mode!=Mode.ALREADY_SET)require(events.contains("write_verified"),"missing write_verified");
            require(events.contains("battery") && events.contains("ear_status"),"battery/ear status not recorded");
            if(mode==Mode.STALE_CFM)require(events.contains("unmatched_confirmation"),"stale CFM not observed");
            if(mode==Mode.INDICATION)require(events.contains("unhandled_indication"),"indication not logged");
        }else if(postWrite.contains(mode)){
            require(client instanceof IOException,"post-write failure not reported: "+client);
            require(peer.writes==1,"post-write case write count "+peer.writes);
            require(!events.contains("write_verified"),"failure reported as verified");
        }else{
            require(client!=null,"negative flow accepted");
            require(peer.writes==0,"negative flow wrote "+peer.writes);
            if(mode==Mode.BAD_ARGUMENT)require(client instanceof IllegalArgumentException,"bad argument type "+client);
        }
        cases++;
        System.out.println("PASS "+mode+" reads="+peer.reads+" writes="+peer.writes+" right_click="+peer.rightClick+" error="+(client==null?"none":client.getMessage()));
    }
    public static void main(String[] args)throws Exception{
        for(Mode mode:Mode.values())run(mode);
        System.out.println("KeyFunctionEngineTest PASS: "+cases+" offline cases; no Android, Bluetooth, TCP or UDP.");
    }
}
