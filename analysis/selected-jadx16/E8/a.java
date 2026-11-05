package E8;

import android.os.Message;
import com.oplus.melody.btsdk.api.data.DeviceInfo;
import p304w8.e;

/* JADX INFO: compiled from: MessageTransceiver.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements D8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F8.b f776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeviceInfo f777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E8.b f778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p290v8.b.C0322b f779e;

    /* JADX INFO: renamed from: E8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessageTransceiver.java */
    public class C0011a extends C8.a {
        public C0011a() {
        }

        @Override // C8.a
        public final void a(DeviceInfo deviceInfo, int i10, int i11, boolean z6) {
            DeviceInfo deviceInfo2;
            String deviceAddress;
            if (i10 != 3 || deviceInfo == null || (deviceInfo2 = a.this.f777c) == null || (deviceAddress = deviceInfo2.getDeviceAddress()) == null || !deviceAddress.equals(deviceInfo.getDeviceAddress())) {
                return;
            }
            a aVar = a.this;
            aVar.getClass();
            I8.a.a("MessageTransceiver", "cleanMessageQueue");
            E8.b bVar = aVar.f778d;
            if (bVar != null) {
                E8.b.HandlerC0012b handlerC0012b = bVar.f788g;
                if (handlerC0012b != null) {
                    handlerC0012b.removeCallbacksAndMessages(null);
                }
                E8.b.HandlerC0012b handlerC0012b2 = bVar.f;
                if (handlerC0012b2 != null) {
                    handlerC0012b2.removeCallbacksAndMessages(null);
                }
                synchronized (bVar.f789h) {
                    bVar.f789h.clear();
                }
                F8.b bVar2 = bVar.f787e;
                bVar2.f1010j = 0;
                bVar2.f1009c = 0;
            }
        }
    }

    /* JADX INFO: compiled from: MessageTransceiver.java */
    public class b {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MessageTransceiver.java */
    public class c {
        public c() {
        }
    }

    public a(DeviceInfo deviceInfo, e eVar, F8.b bVar) {
        C0011a c0011a = new C0011a();
        b bVar2 = new b();
        c cVar = new c();
        this.f777c = deviceInfo;
        this.f775a = eVar;
        this.f776b = bVar;
        E8.b bVar3 = new E8.b(deviceInfo, bVar2, bVar);
        this.f778d = bVar3;
        bVar3.f794m = cVar;
        eVar.d(c0011a);
    }

    @Override // D8.a
    public final void a(DeviceInfo deviceInfo, p195o8.a aVar) {
        F8.b bVar = this.f776b;
        if (bVar != null) {
            bVar.f1016p = aVar.f25662e;
            bVar.f1013m = deviceInfo.getUpgradeMTU();
        }
        E8.b bVar2 = this.f778d;
        bVar2.getClass();
        if (aVar.f25661d == null) {
            I8.a.l("TLVDataProcessor", "sendData: packet or data is null");
            return;
        }
        Integer.toHexString(aVar.a());
        G8.a.C0019a.f1193a.a();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = aVar;
        bVar2.f.sendMessage(messageObtain);
    }

    @Override // D8.a
    public final void b(byte[] bArr) {
        E8.b bVar = this.f778d;
        if (bArr == null) {
            bVar.getClass();
            I8.a.f("TLVDataProcessor", "receiveMTUData dataContent is null.");
            return;
        }
        synchronized (bVar.f789h) {
            bVar.f789h.add(bArr);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            bVar.f788g.sendMessage(messageObtain);
        }
    }
}
