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
    private Button probe,flash;
    private volatile BluetoothSocket socket;
    private TrialEngine engine;
    private boolean busy;
    private volatile boolean destroyed;
    private final Object resources=new Object();
    private FileOutputStream journal,tx,rx;
    private long started;
    private final SimpleDateFormat dates=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",Locale.US);
    private PowerManager.WakeLock awake;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b); dates.setTimeZone(TimeZone.getTimeZone("UTC"));
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        LinearLayout layout=new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL); layout.setPadding(24,24,24,24);
        TextView title=new TextView(this); title.setText("Free4 B141 后播放优先试刷\n目标 068C10 / 运行140 → 标记141\n恢复能力未验证。首次启动请保持离耳。"); title.setTextSize(19); layout.addView(title);
        probe=new Button(this); probe.setText("连接并读取耳机"); layout.addView(probe);
        flash=new Button(this); flash.setText("尝试刷入 B141（后播放优先）"); flash.setEnabled(false); layout.addView(flash);
        status=new TextView(this); status.setTextSize(12); status.setTextIsSelectable(true);
        ScrollView scroll=new ScrollView(this); scroll.addView(status); layout.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        setContentView(layout);
        probe.setOnClickListener(v -> connectProbe());
        flash.setOnClickListener(v -> runFlash());
        show("等待连接；尚未发送升级命令。");
    }
    private void connectProbe() {
        if(busy) return;
        if(Build.VERSION.SDK_INT>=31 && (checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT)!=PackageManager.PERMISSION_GRANTED || checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN)!=PackageManager.PERMISSION_GRANTED)) {
            requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT,Manifest.permission.BLUETOOTH_SCAN},1); return;
        }
        busy=true; probe.setEnabled(false); flash.setEnabled(false);
        new Thread(() -> {
            try {
                synchronized(resources) {
                    if(destroyed) throw new IOException("Activity destroyed");
                    closeSession();
                    started=SystemClock.elapsedRealtime();
                    journal=new FileOutputStream(new File(getFilesDir(),"events-b141.jsonl"),true);
                    tx=new FileOutputStream(new File(getFilesDir(),"wire-b141-tx.bin"),true);
                    rx=new FileOutputStream(new File(getFilesDir(),"wire-b141-rx.bin"),true);
                }
                event("session_start","package_version",4,"target_mac",MAC,"uuid",UUID_FREE4.toString());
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
                ByteArrayOutputStream bytes=new ByteArrayOutputStream();
                try(InputStream asset=getAssets().open("B.ota.bin")) { byte[] chunk=new byte[8192]; int n; while((n=asset.read(chunk))>=0) bytes.write(chunk,0,n); }
                synchronized(resources) {
                    if(destroyed) throw new IOException("Activity destroyed");
                    engine=new TrialEngine(input,output,bytes.toByteArray(),this::event);
                }
                engine.probe();
                runOnUiThread(() -> { if(destroyed) return; busy=false; flash.setEnabled(true); probe.setEnabled(true); show("查询校验通过；可以尝试 B141。"); });
            } catch(Exception e) { fail(e); }
        },"free4-probe").start();
    }
    private void runFlash() {
        if(busy || engine==null) return;
        busy=true; probe.setEnabled(false); flash.setEnabled(false);
        awake=((PowerManager)getSystemService(POWER_SERVICE)).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK,"Free4Trial:OTA"); awake.acquire(30*60*1000L);
        new Thread(() -> {
            try {
                event("trial_button_pressed","candidate","B140_LATEST_PLAY_AS141","recovery_verified",false);
                engine.flashB();
                event("trial_end","result","commit_accepted_not_boot_verified");
                engine.close(); socket.close();
                runOnUiThread(() -> show("提交已确认；仍需重连读取版本，尚不能认定启动成功。"));
            } catch(Exception e) { fail(e); }
            finally { if(awake!=null && awake.isHeld()) awake.release(); busy=false; }
        },"free4-ota").start();
    }
    private void fail(Exception e) {
        event("stopped","reason",e.toString(),"running_firmware_verified",false);
        try { if(socket!=null) socket.close(); } catch(Exception ignored) {}
        runOnUiThread(() -> { if(destroyed) return; busy=false; probe.setEnabled(true); flash.setEnabled(false); show("已停止："+e.getMessage()); });
    }
    private synchronized void event(String kind,Object... pairs) {
        try {
            JSONObject j=new JSONObject(); j.put("utc",dates.format(new Date())); j.put("elapsed_ms",SystemClock.elapsedRealtime()-started); j.put("event",kind);
            for(int i=0;i+1<pairs.length;i+=2) j.put(String.valueOf(pairs[i]),pairs[i+1]);
            if(journal!=null) { journal.write((j.toString()+"\n").getBytes("UTF-8")); journal.flush(); }
            android.util.Log.i("Free4Trial",j.toString());
            if(!kind.equals("packet") && !kind.equals("data_confirmed")) runOnUiThread(() -> show(j.toString()));
        } catch(Exception e) { android.util.Log.e("Free4Trial","Journal failure",e); }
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
        if(awake!=null && awake.isHeld()) awake.release();
        super.onDestroy();
    }
    @Override public void onBackPressed() {
        if(busy) show("任务执行中，请保持当前页面。异常会自动停止并记录。");
        else super.onBackPressed();
    }
}
