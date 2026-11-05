package cn.local.free4flasher;

import android.Manifest;
import android.app.Activity;
import android.bluetooth.*;
import android.content.pm.PackageManager;
import android.os.*;
import android.view.WindowManager;
import android.widget.*;
import org.json.JSONObject;
import java.io.*;
import java.security.PublicKey;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Installed once. Firmware arrives as signed bundles pushed into files/bundles/<label>/ by push_bundle.py;
 * only bundles that verify against the embedded public key can be selected.
 */
public final class MainActivity extends Activity {
    private static final int APP_VERSION=1;
    private static final String MAC="88:92:CC:E5:A3:C9";
    private static final UUID UUID_FREE4=UUID.fromString("0000079A-D102-11E1-9B23-00025B00A5A5");
    private static final String PUBLIC_KEY_ASSET="bundle-signing.pub.der";
    private TextView status;
    private RadioGroup choices;
    private Button probe,flash;
    private final List<FirmwareBundle> bundles=new ArrayList<>();
    private FirmwareBundle selected,probedBundle;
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
        TextView title=new TextView(this); title.setText("Free4 刷写器\n目标 068C10 / "+MAC+"\n恢复能力未验证。刷写前双耳离耳放回充电盒。"); title.setTextSize(19); layout.addView(title);
        choices=new RadioGroup(this); layout.addView(choices);
        probe=new Button(this); probe.setText("连接并读取耳机"); probe.setEnabled(false); layout.addView(probe);
        flash=new Button(this); flash.setText("刷入所选固件包"); flash.setEnabled(false); layout.addView(flash);
        status=new TextView(this); status.setTextSize(12); status.setTextIsSelectable(true);
        ScrollView scroll=new ScrollView(this); scroll.addView(status); layout.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        setContentView(layout);
        choices.setOnCheckedChangeListener((group,id) -> select(id>=1 && id<=bundles.size() ? bundles.get(id-1) : null));
        probe.setOnClickListener(v -> connectProbe());
        flash.setOnClickListener(v -> runFlash());
        show("等待选择固件包；尚未发送升级命令。");
    }
    @Override protected void onResume() { super.onResume(); if(!busy) scan(); }

    /** Bundles are re-verified on every resume, so a newly pushed bundle appears without reinstalling anything. */
    private void scan() {
        busy=true; probe.setEnabled(false); flash.setEnabled(false);
        new Thread(() -> {
            List<FirmwareBundle> valid=new ArrayList<>(); List<String> rejected=new ArrayList<>();
            File root=new File(getFilesDir(),"bundles");
            File[] dirs=root.listFiles(); if(dirs==null) dirs=new File[0];
            Arrays.sort(dirs);
            PublicKey key=null; String keyError=null;
            try(InputStream in=getAssets().open(PUBLIC_KEY_ASSET)) { key=FirmwareBundle.publicKey(readAll(in)); }
            catch(Exception e) { keyError="App 未内置可用的固件包公钥："+e.getMessage(); }
            for(File dir:dirs) {
                if(!dir.isDirectory() || dir.getName().startsWith(".")) continue;
                try {
                    if(key==null) throw new IOException(keyError);
                    FirmwareBundle bundle=FirmwareBundle.load(dir,key);
                    if(!bundle.label.equals(dir.getName())) throw new IOException("目录名与 manifest label 不一致");
                    valid.add(bundle);
                } catch(Exception e) { rejected.add(dir.getName()+"：不可用 — "+e.getMessage()); }
            }
            runOnUiThread(() -> {
                if(destroyed) return;
                bundles.clear(); bundles.addAll(valid); choices.removeAllViews(); choices.clearCheck(); select(null);
                for(int i=0;i<bundles.size();i++) {
                    FirmwareBundle x=bundles.get(i); RadioButton r=new RadioButton(this); r.setId(i+1);
                    r.setText(x.label+"："+x.description+"\n需双耳 running"+x.requireRunning+" → 标记"+x.softwareVersion
                        +(x.allowedBackup.isEmpty()?"，不允许backup":"，允许双耳backup "+x.allowedBackup)+"\n验签通过 · OTA "+x.otaSha256.substring(0,12)+"…");
                    choices.addView(r);
                }
                for(String reason:rejected) { TextView t=new TextView(this); t.setText(reason); t.setEnabled(false); choices.addView(t); }
                busy=false;
                show(bundles.isEmpty() ? "没有可用固件包。请在 Mac 上运行 make_bundle.py 和 push_bundle.py。" : "找到 "+bundles.size()+" 个可用固件包，请选择。");
            });
        },"free4-scan").start();
    }
    private void select(FirmwareBundle bundle) {
        selected=bundle;
        probe.setEnabled(!busy && bundle!=null);
        flash.setEnabled(!busy && bundle!=null && bundle==probedBundle && engine!=null);
        flash.setText(bundle==null ? "刷入所选固件包" : "刷入 "+bundle.label);
    }
    private void connectProbe() {
        if(busy || selected==null) return;
        if(Build.VERSION.SDK_INT>=31 && (checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT)!=PackageManager.PERMISSION_GRANTED || checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN)!=PackageManager.PERMISSION_GRANTED)) {
            requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT,Manifest.permission.BLUETOOTH_SCAN},1); return;
        }
        final FirmwareBundle target=selected;
        busy=true; probedBundle=null; probe.setEnabled(false); flash.setEnabled(false); setChoicesEnabled(false);
        new Thread(() -> {
            try {
                synchronized(resources) {
                    if(destroyed) throw new IOException("Activity destroyed");
                    closeSession();
                    started=SystemClock.elapsedRealtime();
                    File logs=new File(getFilesDir(),"logs/"+target.label);
                    if(!logs.isDirectory() && !logs.mkdirs()) throw new IOException("Cannot create "+logs);
                    journal=new FileOutputStream(new File(logs,"events.jsonl"),true);
                    tx=new FileOutputStream(new File(logs,"wire-tx.bin"),true);
                    rx=new FileOutputStream(new File(logs,"wire-rx.bin"),true);
                }
                event("session_start","app_version",APP_VERSION,"bundle",target.label,"manifest_sha256",target.manifestSha256,"target_mac",MAC,"uuid",UUID_FREE4.toString());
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
                    engine=new TrialEngine(input,output,target,this::event);
                }
                engine.probe();
                runOnUiThread(() -> { if(destroyed) return; busy=false; probedBundle=target; setChoicesEnabled(true); select(selected); show("查询校验通过；可以尝试 "+target.label+"。"); });
            } catch(Exception e) { fail(e); }
        },"free4-probe").start();
    }
    private void runFlash() {
        final FirmwareBundle target=probedBundle;
        if(busy || engine==null || target==null || target!=selected) return;
        busy=true; probe.setEnabled(false); flash.setEnabled(false); setChoicesEnabled(false);
        awake=((PowerManager)getSystemService(POWER_SERVICE)).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK,"Free4Flasher:OTA"); awake.acquire(30*60*1000L);
        new Thread(() -> {
            try {
                event("flash_button_pressed","bundle",target.label,"software_version",target.softwareVersion,"recovery_verified",false);
                engine.flash();
                event("flash_end","result","commit_accepted_not_boot_verified");
                engine.close(); socket.close();
                runOnUiThread(() -> { probedBundle=null; setChoicesEnabled(true); select(selected); show("提交已确认；仍需重连读取版本，尚不能认定启动成功。"); });
            } catch(Exception e) { fail(e); }
            finally { if(awake!=null && awake.isHeld()) awake.release(); busy=false; }
        },"free4-ota").start();
    }
    private void fail(Exception e) {
        event("stopped","reason",e.toString(),"running_firmware_verified",false);
        try { if(socket!=null) socket.close(); } catch(Exception ignored) {}
        runOnUiThread(() -> { if(destroyed) return; busy=false; probedBundle=null; setChoicesEnabled(true); select(selected); show("已停止："+e.getMessage()); });
    }
    private void setChoicesEnabled(boolean enabled) { for(int i=0;i<choices.getChildCount();i++) if(choices.getChildAt(i) instanceof RadioButton) choices.getChildAt(i).setEnabled(enabled); }
    private synchronized void event(String kind,Object... pairs) {
        try {
            JSONObject j=new JSONObject(); j.put("utc",dates.format(new Date())); j.put("elapsed_ms",SystemClock.elapsedRealtime()-started); j.put("event",kind);
            for(int i=0;i+1<pairs.length;i+=2) j.put(String.valueOf(pairs[i]),pairs[i+1]);
            if(journal!=null) { journal.write((j.toString()+"\n").getBytes("UTF-8")); journal.flush(); }
            android.util.Log.i("Free4Flasher",j.toString());
            if(!kind.equals("packet") && !kind.equals("data_confirmed")) runOnUiThread(() -> show(j.toString()));
        } catch(Exception e) { android.util.Log.e("Free4Flasher","Journal failure",e); }
    }
    private void show(String s) {
        String old=status.getText().toString(); if(old.length()>12000) old=old.substring(old.length()-8000); status.setText(old+"\n"+s);
    }
    private static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream bytes=new ByteArrayOutputStream(); byte[] chunk=new byte[8192]; int n;
        while((n=in.read(chunk))>=0) bytes.write(chunk,0,n);
        return bytes.toByteArray();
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
