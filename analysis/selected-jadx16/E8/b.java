package E8;

import Z4.e;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.melody.btsdk.api.data.DeviceInfo;
import com.oplus.melody.common.util.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p341z8.d;

/* JADX INFO: compiled from: TLVDataProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E8.a.b f783a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DeviceInfo f786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F8.b f787e;
    public final HandlerC0012b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HandlerC0012b f788g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E8.a.c f794m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f784b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f785c = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f789h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B8.a f790i = new B8.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f795n = new a();

    /* JADX INFO: compiled from: TLVDataProcessor.java */
    public class a implements d<Void> {
        public a() {
        }

        @Override // p341z8.d
        public final void a() {
            synchronized (b.this.f784b) {
                try {
                    try {
                        b bVar = b.this;
                        bVar.f793l = false;
                        bVar.f784b.notifyAll();
                    } catch (Exception e5) {
                        I8.a.h("TLVDataProcessor", "mWriteMtuCallback.onSuccess", e5);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p341z8.d
        public final void b() {
            synchronized (b.this.f784b) {
                try {
                    try {
                        b bVar = b.this;
                        bVar.f793l = false;
                        bVar.f784b.notifyAll();
                    } catch (Exception e5) {
                        I8.a.h("TLVDataProcessor", "mWriteMtuCallback.onError", e5);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: E8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TLVDataProcessor.java */
    public class HandlerC0012b extends Handler {
        public HandlerC0012b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10;
            ArrayList arrayList;
            byte[] bArr;
            byte b3 = 0;
            byte b10 = 2;
            byte b11 = 3;
            byte b12 = 1;
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                synchronized (b.this.f789h) {
                    try {
                        if (b.this.f789h.size() == 0) {
                            return;
                        }
                        byte[] bArr2 = (byte[]) b.this.f789h.remove(0);
                        b bVar = b.this;
                        synchronized (bVar) {
                            try {
                                if (bArr2 == null) {
                                    I8.a.a("TLVDataProcessor", "handleMTUData: dataContent is null");
                                    return;
                                }
                                F8.b bVar2 = bVar.f787e;
                                if (bVar2 == null) {
                                    I8.a.a("TLVDataProcessor", "handleMTUData: mMessageWrapper is null");
                                    return;
                                }
                                List<byte[]> listE = bVar2.e(bArr2);
                                if (listE != null && !listE.isEmpty()) {
                                    Iterator<byte[]> it = listE.iterator();
                                    while (it.hasNext()) {
                                        bVar.a(it.next());
                                    }
                                    return;
                                }
                                I8.a.a("TLVDataProcessor", "handleMTUData: spliceMTUPackages is empty");
                                return;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Object obj = message.obj;
            if (obj instanceof p195o8.a) {
                p195o8.a aVar = (p195o8.a) obj;
                b bVar3 = b.this;
                if (aVar == null) {
                    I8.a.l("TLVDataProcessor", "sendWrapData: packet is null, mMessageWrapper=" + bVar3.f787e);
                    return;
                }
                bVar3.getClass();
                byte[] bArr3 = aVar.f25661d;
                int length = bArr3.length + 5;
                byte[] bArr4 = new byte[length];
                e.g(aVar.f25658a, 0, 2, bArr4);
                e.g(aVar.f25659b, 2, 1, bArr4);
                e.g(aVar.f25660c, 3, 2, bArr4);
                System.arraycopy(bArr3, 0, bArr4, 5, bArr3.length);
                F8.b bVar4 = bVar3.f787e;
                if (bVar4 == null) {
                    I8.a.l("TLVDataProcessor", "sendWrapData: mMessageWrapper is null");
                    return;
                }
                bVar3.f792k = bVar4.f1014n;
                if (length == 0) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    if (length >= 10 && ((bArr4[1] << 8) | bArr4[0]) == 768) {
                        bVar4.f1007a = bArr4[9] == 3;
                    }
                    if (bVar4.f1016p == 102) {
                        if (length <= 2 || ((bArr4[1] << 8) | bArr4[0]) != 770) {
                            bVar4.f1012l = 500;
                            bVar4.f1015o = 500;
                        } else {
                            int i12 = bVar4.f1013m;
                            if (i12 <= 0 || i12 >= 660) {
                                bVar4.f1012l = 660;
                                bVar4.f1015o = 660;
                            } else {
                                bVar4.f1012l = i12;
                                bVar4.f1015o = i12;
                            }
                        }
                    } else if (length > 2) {
                        byte b13 = bArr4[1];
                        byte b14 = bArr4[0];
                        if (((b13 << 8) | b14) == 770 && bVar4.f1007a) {
                            bVar4.f1012l = 12388;
                            bVar4.f1015o = 12388;
                        } else if (length <= 2 || ((b13 << 8) | b14) != 770 || (i10 = bVar4.f1013m) <= 0 || i10 >= 660) {
                            bVar4.f1012l = 660;
                            bVar4.f1015o = 660;
                        } else {
                            bVar4.f1012l = i10;
                            bVar4.f1015o = i10;
                        }
                    } else {
                        bVar4.f1012l = 660;
                        bVar4.f1015o = 660;
                    }
                    int i13 = 0;
                    int i14 = 0;
                    byte b15 = 0;
                    int i15 = 0;
                    while (length > 0) {
                        int i16 = bVar4.f1015o;
                        byte b16 = b3;
                        byte b17 = (i16 > 129 && (i13 != 0 ? length > 124 : length > 125)) ? b10 : b12;
                        int i17 = i16 - b17;
                        byte b18 = b10;
                        int i18 = i17 - 3;
                        if (i13 == 0) {
                            if (length <= i18) {
                                b11 = b11;
                                b12 = b12;
                                i14 = length;
                                b12 = b16;
                                b15 = b12;
                            } else {
                                i14 = i17 - 4;
                                b11 = b11;
                                b15 = b12;
                                b12 = b15;
                            }
                        } else if (i13 > 0) {
                            int i19 = i17 - 4;
                            if (length <= i19) {
                                b15 = b11;
                                i14 = length;
                            } else {
                                i14 = i19;
                                b15 = b18;
                            }
                            u.a aVar2 = I8.a.f1526a;
                            if (u.l()) {
                                StringBuilder sbK = Va.b.k(b17, i18, "getFrameList, lengthSize = ", ", payloadSizeAndFSNSize = ", ", mDeviceMaxFrameSize = ");
                                sbK.append(bVar4.f1015o);
                                sbK.append("  , curFramePayloadSize = ");
                                sbK.append(i14);
                                I8.a.a("OPOv1Wrapper", sbK.toString());
                            }
                            b12 = b12;
                        } else {
                            b11 = b11;
                            b12 = b12;
                        }
                        int i20 = b12 != 0 ? i14 + 3 : i14 + 2;
                        byte[] bArr5 = new byte[i20 + 1 + b17];
                        bArr5[b16] = -86;
                        if (i20 == 0) {
                            bArr = new byte[b12];
                            bArr[b16] = b16;
                        } else {
                            int i21 = b16;
                            byte b19 = b12;
                            for (int i22 = i20; i22 != 0; i22 >>>= 7) {
                                i21++;
                            }
                            byte[] bArr6 = new byte[i21];
                            int i23 = b16;
                            while (i23 < i21) {
                                byte b20 = b17;
                                if (i23 == i21 - 1) {
                                    bArr6[i23] = (byte) (i20 & 127);
                                } else {
                                    bArr6[i23] = (byte) ((i20 & 127) | com.oplus.mydevices.sdk.device.DeviceInfo.FEATURE_SUPPORT_IN_EAR_DETECTION_MUSIC_MUTE);
                                }
                                i20 >>>= 7;
                                i23++;
                                b19 = 1;
                                b17 = b20;
                            }
                            bArr = bArr6;
                        }
                        byte b21 = b17;
                        int i24 = b16;
                        while (i24 < bArr.length) {
                            int i25 = i24 + 1;
                            bArr5[i25] = bArr[i24];
                            i24 = i25;
                        }
                        bArr5[b21 + 1] = b15;
                        bArr5[b21 + 2] = b16;
                        int i26 = b21 + 3;
                        if (b12 != 0) {
                            bArr5[i26] = (byte) i13;
                            i26 = b21 + 4;
                        }
                        int i27 = i15 + i14;
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, i15, i27);
                        int length2 = bArrCopyOfRange.length;
                        for (int i28 = b16; i28 < length2; i28++) {
                            bArr5[i26 + i28] = bArrCopyOfRange[i28];
                        }
                        arrayList2.add(bArr5);
                        i13++;
                        length -= i14;
                        i15 = i27;
                        b3 = b16;
                        b10 = b18;
                        b11 = b11;
                        b12 = 1;
                    }
                    arrayList = arrayList2;
                }
                byte b22 = b3;
                bVar3.f791j = bVar3.f787e.f1012l;
                if (arrayList == null || bVar3.f783a == null) {
                    return;
                }
                int size = arrayList.size();
                for (int i29 = b22; i29 < size; i29++) {
                    byte[] bArr7 = (byte[]) arrayList.get(i29);
                    u.a aVar3 = I8.a.f1526a;
                    if (u.l()) {
                        I8.a.a("TLVDataProcessor", "sendWrapData, cmd=0x" + Integer.toHexString(aVar.a()) + " index=" + i29 + '/' + size + " dataLength=" + bArr7.length);
                    }
                    synchronized (bVar3.f785c) {
                        bVar3.c(aVar, bArr7);
                    }
                }
            }
        }
    }

    public b(DeviceInfo deviceInfo, E8.a.b bVar, F8.b bVar2) {
        this.f786d = deviceInfo;
        this.f783a = bVar;
        this.f787e = bVar2;
        HandlerThread handlerThread = new HandlerThread("TLVDataProcessorSender");
        handlerThread.start();
        this.f = new HandlerC0012b(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("TLVDataProcessorReceiver");
        handlerThread2.start();
        this.f788g = new HandlerC0012b(handlerThread2.getLooper());
    }

    public final synchronized void a(byte[] bArr) {
        B8.a aVarD = this.f787e.d(bArr);
        if (aVarD == null) {
            I8.a.f("TLVDataProcessor", "handleFrame: Parse response packet fail.");
            return;
        }
        if (aVarD.f347c) {
            I8.a.l("TLVDataProcessor", "handleFrame: isSliced=" + aVarD.f347c + " isReceivedAll=" + aVarD.f346b + " isSuccess=true");
            B8.a aVar = this.f790i;
            if (aVar.f348d != 0) {
                byte[] bArr2 = aVar.f345a;
                byte[] bArr3 = new byte[bArr2.length + aVarD.f345a.length];
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                byte[] bArr4 = aVarD.f345a;
                System.arraycopy(bArr4, 0, bArr3, this.f790i.f345a.length, bArr4.length);
                this.f790i.f345a = bArr3;
            } else {
                aVar.f345a = aVarD.f345a;
            }
            B8.a aVar2 = this.f790i;
            byte[] bArr5 = aVar2.f345a;
            aVar2.f348d = bArr5.length;
            boolean z6 = aVarD.f346b;
            aVar2.f346b = z6;
            if (z6) {
                b(bArr5);
                B8.a aVar3 = this.f790i;
                aVar3.f346b = false;
                aVar3.f348d = 0;
                aVar3.f345a = null;
                aVar3.f347c = false;
            }
        } else {
            b(aVarD.f345a);
        }
    }

    public final void b(byte[] bArr) {
        p290v8.b.C0322b c0322b;
        E8.a.c cVar = this.f794m;
        if (cVar != null) {
            DeviceInfo deviceInfo = this.f786d;
            if (deviceInfo == null) {
                I8.a.f("MessageTransceiver", "The device info is null when receive data.");
                return;
            }
            E8.a aVar = E8.a.this;
            if (this != aVar.f778d || (c0322b = aVar.f779e) == null) {
                return;
            }
            c0322b.a(deviceInfo, bArr);
        }
    }

    public final void c(p195o8.a aVar, byte[] bArr) {
        long jCurrentTimeMillis;
        boolean z6;
        int length = bArr.length;
        ArrayList arrayList = new ArrayList();
        int i10 = this.f791j;
        if (length <= i10) {
            arrayList.add(bArr);
        } else {
            int i11 = length % i10 > 0 ? (length / i10) + 1 : length / i10;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = this.f791j;
                int i14 = i12 == i11 + (-1) ? length - (i13 * i12) : i13;
                int i15 = i13 * i12;
                arrayList.add(Arrays.copyOfRange(bArr, i15, i14 + i15));
                i12++;
            }
        }
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            byte[] bArr2 = (byte[]) arrayList.get(i16);
            u.a aVar2 = I8.a.f1526a;
            if (u.l()) {
                I8.a.a("TLVDataProcessor", "sendLinkPackageCommand: 0x" + Integer.toHexString(aVar.a()) + " index=" + i16 + '/' + size + " dataLength=" + bArr2.length + ", productType=" + aVar.f25662e);
            }
            try {
                synchronized (this.f784b) {
                    this.f793l = true;
                }
                E8.a.b bVar = this.f783a;
                a aVar3 = this.f795n;
                E8.a aVar4 = E8.a.this;
                int iA = this == aVar4.f778d ? aVar4.f775a.a(this.f786d, aVar, bArr2, aVar3) : -11;
                if (iA == 10) {
                    synchronized (this.f784b) {
                        try {
                            if (this.f793l) {
                                jCurrentTimeMillis = System.currentTimeMillis();
                                this.f784b.wait(AcBaseConstants.TIMEOUT_REQ);
                                z6 = this.f793l;
                            } else {
                                jCurrentTimeMillis = 0;
                                z6 = false;
                            }
                            this.f793l = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z6) {
                        I8.a.l("TLVDataProcessor", "sendLinkPackageCommand wait timeout: 0x" + Integer.toHexString(aVar.a()) + " index=" + i16 + '/' + size + " waitCostMs=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", productType=" + aVar.f25662e);
                    }
                } else {
                    synchronized (this.f784b) {
                        this.f793l = false;
                    }
                    I8.a.l("TLVDataProcessor", "sendLinkPackageCommand: 0x" + Integer.toHexString(aVar.a()) + " error=" + iA + " index=" + i16 + '/' + size + ", productType=" + aVar.f25662e);
                }
                int i17 = this.f792k;
                if (i17 > 0) {
                    Thread.sleep(i17);
                }
            } catch (InterruptedException e5) {
                I8.a.h("TLVDataProcessor", "sendLinkPackageCommand: 0x" + Integer.toHexString(aVar.a()) + " index=" + i16 + '/' + size + ", productType=" + aVar.f25662e, e5);
            }
        }
    }
}
