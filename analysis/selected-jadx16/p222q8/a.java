package p222q8;

import D3.w;
import H8.c;
import android.os.HandlerThread;
import android.os.Message;
import com.oplus.melody.btsdk.api.data.DeviceInfo;
import com.oplus.melody.btsdk.api.manager.DeviceInfoManager;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.btsdk.ota.IUpgradeListener;
import com.oplus.melody.btsdk.protocol.commands.l;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p131j8.d;
import p131j8.e;

/* JADX INFO: compiled from: HeadSetProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p222q8.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f26376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HandlerThread f26377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HeadsetCoreService f26378e;
    public WeakReference<IUpgradeListener> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DeviceInfoManager f26379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<e> f26380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<d> f26382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f26383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f26384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0283a f26387o;

    /* JADX INFO: renamed from: q8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HeadSetProcessor.java */
    public class C0283a implements b {
        public C0283a() {
        }

        @Override // q8.a.b
        public final void a(String str, d dVar, int i10) {
            synchronized (a.this.f26375b) {
                try {
                    c cVar = a.this.f26376c;
                    if (cVar != null) {
                        c.HandlerC0023c handlerC0023c = cVar.f1361b;
                        if (handlerC0023c != null) {
                            handlerC0023c.sendMessageAtFrontOfQueue(handlerC0023c.obtainMessage(-1, c.HandlerC0023c.f1371p));
                        }
                        a.this.f26376c = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            I8.a.d("HeadSetProcessor", new w(this, dVar, i10), str);
            if (i10 == 6) {
                a aVar = a.this;
                if (!aVar.f26386n) {
                    aVar.b();
                }
            }
            if (dVar.f24413b == 3 && i10 == 3) {
                a aVar2 = a.this;
                if (!aVar2.f26386n && aVar2.f26385m < 3) {
                    aVar2.e(dVar, this);
                    a.this.f26385m++;
                    return;
                }
            }
            a aVar3 = a.this;
            aVar3.getClass();
            aVar3.f26385m = 0;
            aVar3.f26384l += (long) dVar.c();
            a.this.f26382j.remove(dVar);
            a aVar4 = a.this;
            if (!aVar4.f26386n) {
                for (int size = aVar4.f26382j.size() - 1; size >= 0; size--) {
                    d dVar2 = aVar4.f26382j.get(size);
                    if (aVar4.e(dVar2, this)) {
                        return;
                    }
                    I8.a.f("HeadSetProcessor", "Start failed for device type " + dVar2);
                    aVar4.f26384l = aVar4.f26384l + ((long) dVar2.c());
                    aVar4.f26382j.remove(size);
                }
            }
            I8.a.a("HeadSetProcessor", "The upgrade task finished.");
            HandlerThread handlerThread = a.this.f26377d;
            if (handlerThread != null) {
                handlerThread.quit();
                a.this.f26377d = null;
            }
            IUpgradeListener iUpgradeListener = a.this.f.get();
            if (iUpgradeListener != null) {
                iUpgradeListener.q(i10, str);
            }
        }

        @Override // q8.a.b
        public final void b(int i10, String str) {
            a aVar = a.this;
            IUpgradeListener iUpgradeListener = aVar.f.get();
            if (iUpgradeListener != null) {
                long j10 = aVar.f26383k;
                if (j10 > 0) {
                    iUpgradeListener.b((int) (((((long) i10) + aVar.f26384l) * 100) / j10), str);
                }
            }
        }

        @Override // q8.a.b
        public final void d(String str) {
            a aVar = a.this;
            if (aVar.f26384l > 0) {
                I8.a.a("HeadSetProcessor", "This is not the first time we start upgrade.");
                return;
            }
            IUpgradeListener iUpgradeListener = aVar.f.get();
            if (iUpgradeListener != null) {
                iUpgradeListener.d(str);
            }
        }
    }

    /* JADX INFO: compiled from: HeadSetProcessor.java */
    public interface b {
        void a(String str, d dVar, int i10);

        void b(int i10, String str);

        void d(String str);
    }

    public a(String str, HeadsetCoreService headsetCoreService) {
        this.f24409a = str;
        this.f26375b = new Object();
        this.f26381i = 255;
        this.f26383k = 0L;
        this.f26384l = 0L;
        this.f26385m = 0;
        this.f26386n = false;
        this.f26387o = new C0283a();
        this.f26378e = headsetCoreService;
        this.f26379g = DeviceInfoManager.a.f18457a;
    }

    @Override // p222q8.b
    public final void a(p195o8.a aVar) {
        synchronized (this.f26375b) {
            c cVar = this.f26376c;
            if (cVar != null) {
                int i10 = aVar.f25658a;
                c.HandlerC0023c handlerC0023c = cVar.f1361b;
                if (handlerC0023c != null) {
                    handlerC0023c.sendMessage(Message.obtain(handlerC0023c, i10, aVar));
                }
            }
        }
    }

    public final boolean b() {
        I8.a.b("HeadSetProcessor", "cancelUpgrade device", this.f24409a);
        synchronized (this.f26375b) {
            try {
                c cVar = this.f26376c;
                if (cVar == null) {
                    return false;
                }
                cVar.d(16777218);
                this.f26386n = true;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(String str, int i10, p131j8.a aVar) {
        String str2 = this.f24409a;
        DeviceInfoManager deviceInfoManager = this.f26379g;
        if (i10 == 1) {
            DeviceInfo deviceInfoF = deviceInfoManager.f(str2);
            if (deviceInfoF != null) {
                aVar.a(str, deviceInfoF.getBatteryInfo());
            }
        } else if (i10 == 2) {
            DeviceInfo deviceInfoF2 = deviceInfoManager.f(str2);
            if (deviceInfoF2 != null) {
                aVar.a(str, deviceInfoF2.getVersionInfo());
                return true;
            }
        } else {
            if (i10 != 3) {
                return false;
            }
            DeviceInfo deviceInfoF3 = deviceInfoManager.f(str2);
            if (deviceInfoF3 != null) {
                aVar.a(str, deviceInfoF3.getUpgradeInfo());
                return true;
            }
        }
        return true;
    }

    public final boolean d() {
        synchronized (this.f26375b) {
            try {
                if (this.f26376c != null) {
                    return true;
                }
                I8.a.b("HeadSetProcessor", "Upgrade is not going for device", this.f24409a);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(d dVar, C0283a c0283a) {
        File file = dVar.f24412a;
        if (file == null || !file.exists()) {
            I8.a.a("HeadSetProcessor", "File is not valid when start upgrade.");
            return false;
        }
        I8.a.e("HeadSetProcessor", "startUpgrade: " + dVar);
        synchronized (this.f26375b) {
            try {
                if (this.f26376c != null) {
                    I8.a.b("HeadSetProcessor", "Upgrade is going for device", this.f24409a);
                    return false;
                }
                if (this.f26377d == null) {
                    HandlerThread handlerThread = new HandlerThread("HeadSetProcessor", 10);
                    this.f26377d = handlerThread;
                    handlerThread.start();
                }
                c cVar = new c(this.f26377d.getLooper(), this.f24409a, this.f26378e, c0283a);
                this.f26376c = cVar;
                cVar.n(dVar, this.f26381i);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f(List<d> list, IUpgradeListener iUpgradeListener) {
        this.f26382j = new ArrayList<>();
        for (d dVar : list) {
            File file = dVar.f24412a;
            if (file == null || !file.exists()) {
                I8.a.a("HeadSetProcessor", "File is not valid when start upgrade.");
            } else {
                this.f26382j.add(dVar);
                this.f26383k += (long) dVar.c();
            }
        }
        boolean zIsEmpty = this.f26382j.isEmpty();
        String str = this.f24409a;
        if (zIsEmpty) {
            I8.a.b("HeadSetProcessor", "There's no valid files for device", str);
            return false;
        }
        I8.a.c("HeadSetProcessor", new l(this, 25));
        this.f26386n = false;
        DeviceInfo deviceInfoF = this.f26379g.f(str);
        if (deviceInfoF != null) {
            this.f26380h = deviceInfoF.getUpgradeInfo();
        }
        this.f = new WeakReference<>(iUpgradeListener);
        return e(this.f26382j.get(this.f26382j.size() - 1), this.f26387o);
    }
}
