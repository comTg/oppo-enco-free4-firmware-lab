package cn.local.free4trial;

import android.Manifest;
import android.app.Activity;
import android.bluetooth.*;
import android.content.pm.PackageManager;
import android.os.*;
import android.view.WindowManager;
import android.widget.*;
import org.json.JSONObject;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public final class MainActivity extends Activity {
    private static final String MAC="88:92:CC:E5:A3:C9";
    private static final UUID UUID_FREE4=UUID.fromString("0000079A-D102-11E1-9B23-00025B00A5A5");
    private TextView status;
    private Button probe,noise,none;
    private volatile BluetoothSocket socket;
    private KeyFunctionEngine engine;
    private boolean busy;
    private volatile boolean destroyed;
    private final Object resources=new Object();
    private FileOutputStream journal,tx,rx;
    private long started;
    private final SimpleDateFormat dates=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",Locale.US);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b); dates.setTimeZone(TimeZone.getTimeZone("UTC"));
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        LinearLayout layout=new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL); layout.setPadding(24,24,24,24);
        TextView title=new TextView(this); title.setText("Free4 右耳单击 → 噪声控制\n目标 068C10 / 双耳同为运行140或141\n只改右耳单击一项，不碰固件。先强行停止欢律。"); title.setTextSize(19); layout.addView(title);
        probe=new Button(this); probe.setText("连接并读取耳机"); layout.addView(probe);
        noise=new Button(this); noise.setText("右耳单击 = 噪声控制"); noise.setEnabled(false); layout.addView(noise);
        none=new Button(this); none.setText("右耳单击 = 无（恢复）"); none.setEnabled(false); layout.addView(none);
        status=new TextView(this); status.setTextSize(12); status.setTextIsSelectable(true);
        ScrollView scroll=new ScrollView(this); scroll.addView(status); layout.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        setContentView(layout);
        probe.setOnClickListener(v -> connectProbe());
        noise.setOnClickListener(v -> runWrite(KeyFunctionEngine.FUNCTION_NOISE_CONTROL));
        none.setOnClickListener(v -> runWrite(KeyFunctionEngine.FUNCTION_NONE));
        show("等待连接；尚未发送任何命令。");
    }
    private void setButtons(boolean ready) { probe.setEnabled(true); noise.setEnabled(ready); none.setEnabled(ready); }
    private void connectProbe() {
        if(busy) return;
        if(Build.VERSION.SDK_INT>=31 && (checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT)!=PackageManager.PERMISSION_GRANTED || checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN)!=PackageManager.PERMISSION_GRANTED)) {
            requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT,Manifest.permission.BLUETOOTH_SCAN},1); return;
        }
        busy=true; probe.setEnabled(false); noise.setEnabled(false); none.setEnabled(false);
        new Thread(() -> {
            try {
                synchronized(resources) {
                    if(destroyed) throw new IOException("Activity destroyed");
                    closeSession();
                    started=SystemClock.elapsedRealtime();
                    journal=new FileOutputStream(new File(getFilesDir(),"events-singletap.jsonl"),true);
                    tx=new FileOutputStream(new File(getFilesDir(),"wire-singletap-tx.bin"),true);
                    rx=new FileOutputStream(new File(getFilesDir(),"wire-singletap-rx.bin"),true);
                }
                event("session_start","package_version",1,"target_mac",MAC,"uuid",UUID_FREE4.toString());
                BluetoothAdapter adapter=((BluetoothManager)getSystemService(BLUETOOTH_SERVICE)).getAdapter();
                if(adapter==null || !adapter.isEnabled()) throw new IOException("手机蓝牙未开启");
                BluetoothDevice device=adapter.getRemoteDevice(MAC);
                if(device.getBondState()!=BluetoothDevice.BOND_BONDED) throw new IOException("目标耳机未配对，停止");
                adapter.cancelDiscovery();
                BluetoothSocket connecting=device.createRfcommSocketToServiceRecord(UUID_FREE4);
                synchronized(resources) {
                    if(destroyed) { connecting.close(); throw new IOException("Activity destroyed"); }
                    socket=connecting;
                }
                Thread timeout=new Thread(() -> { try { Thread.sleep(15000); if(!connecting.isConnected()) connecting.close(); } catch(Exception ignored) {} }); timeout.setDaemon(true); timeout.start();
                connecting.connect(); event("spp_connected");
                InputStream rawIn=connecting.getInputStream(); OutputStream rawOut=connecting.getOutputStream();
                InputStream input=new FilterInputStream(rawIn) {
                    @Override public int read() throws IOException { int n=in.read(); if(n>=0) { rx.write(n); rx.flush(); } return n; }
                    @Override public int read(byte[] b,int o,int n) throws IOException { int c=in.read(b,o,n); if(c>0) { rx.write(b,o,c); rx.flush(); } return c; }
                };
                OutputStream output=new OutputStream() {
                    public void write(int x) throws IOException { rawOut.write(x); tx.write(x); }
                    public void write(byte[] b,int o,int n) throws IOException { rawOut.write(b,o,n); tx.write(b,o,n); }
                    public void flush() throws IOException { rawOut.flush(); tx.flush(); }
                    public void close() throws IOException { rawOut.close(); }
                };
                synchronized(resources) {
                    if(destroyed) throw new IOException("Activity destroyed");
                    engine=new KeyFunctionEngine(input,output,this::event);
                }
                List<KeyFunctionEngine.Entry> table=engine.probe();
                String summary=describe(table);
                runOnUiThread(() -> { if(destroyed) return; busy=false; setButtons(true); show("读取通过；"+summary); });
            } catch(Exception e) { fail(e); }
        },"free4-probe").start();
    }
    private void runWrite(int function) {
        if(busy || engine==null) return;
        busy=true; probe.setEnabled(false); noise.setEnabled(false); none.setEnabled(false);
        new Thread(() -> {
            try {
                event("write_button_pressed","function",function);
                List<KeyFunctionEngine.Entry> table=engine.setRightSingleTap(function);
                String summary=describe(table);
                runOnUiThread(() -> { if(destroyed) return; busy=false; setButtons(true); show("已写入并读回核对；"+summary+"\n请单击右耳实测。"); });
            } catch(Exception e) { fail(e); }
        },"free4-write").start();
    }
    private static String describe(List<KeyFunctionEngine.Entry> table) {
        for(KeyFunctionEngine.Entry e:table)
            if(e.device==KeyFunctionEngine.DEVICE_RIGHT && e.action==KeyFunctionEngine.ACTION_CLICK)
                return "右耳单击功能码="+e.function+"（0=无，8=噪声控制）";
        return "右耳单击项缺失";
    }
    private void fail(Exception e) {
        event("stopped","reason",e.toString());
        try { if(socket!=null) socket.close(); } catch(Exception ignored) {}
        runOnUiThread(() -> { if(destroyed) return; busy=false; probe.setEnabled(true); noise.setEnabled(false); none.setEnabled(false); show("已停止："+e.getMessage()); });
    }
    private synchronized void event(String kind,Object... pairs) {
        try {
            JSONObject j=new JSONObject(); j.put("utc",dates.format(new Date())); j.put("elapsed_ms",SystemClock.elapsedRealtime()-started); j.put("event",kind);
            for(int i=0;i+1<pairs.length;i+=2) j.put(String.valueOf(pairs[i]),pairs[i+1]);
            if(journal!=null) { journal.write((j.toString()+"\n").getBytes("UTF-8")); journal.flush(); }
            android.util.Log.i("Free4SingleTap",j.toString());
            if(!kind.equals("packet")) runOnUiThread(() -> show(j.toString()));
        } catch(Exception e) { android.util.Log.e("Free4SingleTap","Journal failure",e); }
    }
    private void show(String s) {
        String old=status.getText().toString(); if(old.length()>12000) old=old.substring(old.length()-8000); status.setText(old+"\n"+s);
    }
    private void closeSession() throws Exception {
        synchronized(resources) {
        if(engine!=null) { engine.close(); engine=null; }
        if(socket!=null) { socket.close(); socket=null; }
        if(journal!=null) { journal.close(); journal=null; }
        if(tx!=null) { tx.close(); tx=null; }
        if(rx!=null) { rx.close(); rx=null; }
        }
    }
    @Override protected void onDestroy() {
        synchronized(resources) { destroyed=true; }
        try { closeSession(); } catch(Exception ignored) {}
        super.onDestroy();
    }
    @Override public void onBackPressed() {
        if(busy) show("任务执行中，请保持当前页面。异常会自动停止并记录。");
        else super.onBackPressed();
    }
}
