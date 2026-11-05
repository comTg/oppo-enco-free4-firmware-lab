package com.oplus.melody.btsdk.protocol.commands;

import android.os.Looper;
import android.os.Message;
import com.oplus.melody.btsdk.api.data.BatteryInfo;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p016b0.C0627c;

/* JADX INFO: compiled from: UpgradePropertyProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Looper f18513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap<String, a> f18514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HeadsetCoreService f18515c;

    /* JADX INFO: compiled from: UpgradePropertyProcessor.java */
    public class a extends H8.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f18516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final e f18517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0197a f18518e;
        public final b f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f18519g;

        /* JADX INFO: renamed from: com.oplus.melody.btsdk.protocol.commands.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UpgradePropertyProcessor.java */
        public class C0197a extends H8.b {
            public C0197a() {
            }

            @Override // H8.b
            public final void a() {
                a aVar = a.this;
                t.this.f18515c.E(aVar.f18519g);
                I8.a.b("UpgradeStage", "Enter BatteryState", aVar.f18519g);
            }

            @Override // H8.b
            public final boolean c(Message message) {
                if (message.what != 3) {
                    return false;
                }
                for (BatteryInfo batteryInfo : (List) message.obj) {
                    if (C0627c.u(batteryInfo.mDeviceType) == 1 && batteryInfo.mLevel == 0) {
                        batteryInfo.toString();
                        return true;
                    }
                }
                a aVar = a.this;
                aVar.g(aVar.f18517d);
                return true;
            }
        }

        /* JADX INFO: compiled from: UpgradePropertyProcessor.java */
        public class b extends H8.b {
            public b() {
            }

            @Override // H8.b
            public final void a() {
                I8.a.b("UpgradeStage", "Enter CompleteState", a.this.f18519g);
            }

            @Override // H8.b
            public final boolean c(Message message) {
                if (message.what != 4) {
                    return false;
                }
                a aVar = a.this;
                t.this.f18515c.o0(aVar.f18519g);
                return true;
            }
        }

        /* JADX INFO: compiled from: UpgradePropertyProcessor.java */
        public class c extends H8.b {
            public c() {
            }

            @Override // H8.b
            public final void a() {
                I8.a.b("UpgradeStage", "Enter state DefaultState", a.this.f18519g);
            }

            @Override // H8.b
            public final boolean c(Message message) {
                if (message.what != 0) {
                    I8.a.c("UpgradeStage", new M8.q(2, message));
                    return true;
                }
                a aVar = a.this;
                aVar.g(aVar.f18516c);
                return true;
            }
        }

        /* JADX INFO: compiled from: UpgradePropertyProcessor.java */
        public class d extends H8.b {
            public d() {
            }

            @Override // H8.b
            public final void a() {
                a aVar = a.this;
                t.this.f18515c.K(aVar.f18519g);
                I8.a.b("UpgradeStage", "Enter state RemoteVersionState", aVar.f18519g);
            }

            @Override // H8.b
            public final boolean c(Message message) {
                if (message.what != 1) {
                    return false;
                }
                a aVar = a.this;
                aVar.g(aVar.f18518e);
                return true;
            }
        }

        /* JADX INFO: compiled from: UpgradePropertyProcessor.java */
        public class e extends H8.b {
            public e() {
            }

            @Override // H8.b
            public final void a() {
                a aVar = a.this;
                I8.a.b("UpgradeStage", "Enter upgradeCapabilityState", aVar.f18519g);
                t.this.f18515c.h0(aVar.f18519g);
            }

            @Override // H8.b
            public final boolean c(Message message) {
                if (message.what != 2) {
                    return false;
                }
                a aVar = a.this;
                aVar.d(4);
                aVar.g(aVar.f);
                return true;
            }
        }

        public a(Looper looper, String str) {
            super("PropertyStateMachine", looper);
            H8.b cVar = new c();
            d dVar = new d();
            this.f18516c = dVar;
            e eVar = new e();
            this.f18517d = eVar;
            C0197a c0197a = new C0197a();
            this.f18518e = c0197a;
            b bVar = new b();
            this.f = bVar;
            this.f18519g = str;
            H8.c.HandlerC0023c handlerC0023c = this.f1361b;
            Object obj = H8.c.HandlerC0023c.f1371p;
            handlerC0023c.a(cVar, null);
            a(dVar, cVar);
            a(eVar, cVar);
            a(c0197a, cVar);
            a(bVar, cVar);
            this.f1361b.f1383m = cVar;
            f();
        }
    }

    public final void a(String str, List<p131j8.e> list) {
        if (str == null) {
            I8.a.f("UpgradeStage", "Address is null when receive upgrade capability info.");
            return;
        }
        if (list == null) {
            I8.a.f("UpgradeStage", "Upgrade information list is null.");
            return;
        }
        a aVar = this.f18514b.get(str);
        if (aVar == null) {
            I8.a.f("UpgradeStage", "Can't find the state machine when receive upgrade capability info.");
            return;
        }
        H8.c.HandlerC0023c handlerC0023c = aVar.f1361b;
        if (handlerC0023c == null) {
            return;
        }
        handlerC0023c.sendMessage(Message.obtain(handlerC0023c, 2, list));
    }

    public final void b(String str) {
        if (str == null) {
            I8.a.f("UpgradeStage", "Address is null when start record upgrade stage.");
            return;
        }
        ConcurrentHashMap<String, a> concurrentHashMap = this.f18514b;
        if (concurrentHashMap.get(str) != null) {
            I8.a.f("UpgradeStage", "The statemachine already exists.");
            return;
        }
        a aVar = new a(this.f18513a, str);
        concurrentHashMap.put(str, aVar);
        aVar.d(0);
    }
}
