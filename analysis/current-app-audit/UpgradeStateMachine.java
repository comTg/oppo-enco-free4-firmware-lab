package p366y8;

import Ab.A0;
import B8.i;
import B8.k;
import Ic.N;
import U8.T;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.material.internal.ViewUtils;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.btsdk.protocol.commands.y;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0889o;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.common.util.FirmwareFileDO;
import com.oplus.melody.common.util.Y;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.zip.CRC32;
import p072eb.J;
import p112h4.j;

/* JADX INFO: compiled from: UpgradeStateMachine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends P8.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseArray<String> f34685x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f34686y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f34687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0363d f34688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f34689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f34690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f34691g;
    public final b h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p337w8.b f34692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f34693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HeadsetCoreService f34694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WeakReference<y8.a.b> f34695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseArray<p337w8.a> f34696m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f34697n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p266r8.d f34698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34700q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34701r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34702s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f34703t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f34704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public T f34705v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public T f34706w;

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public static class a extends P8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34707a;

        public a(String str) {
            this.f34707a = str;
        }

        @Override // P8.b, P8.a
        public final String getName() {
            return this.f34707a;
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        sparseArray.put(ViewUtils.EDGE_TO_EDGE_FLAGS, "CMD_UPGRADE_SYNC_REQ");
        sparseArray.put(33536, "CMD_UPGRADE_SYNC_CFM");
        sparseArray.put(769, "CMD_UPGRADE_START_REQ");
        sparseArray.put(33537, "CMD_UPGRADE_START_CFM");
        sparseArray.put(770, "CMD_UPGRADE_DATA_REQ");
        sparseArray.put(33538, "CMD_UPGRADE_DATA_CFM");
        sparseArray.put(771, "CMD_UPGRADE_BLOCK_VERIFY_REQ");
        sparseArray.put(33539, "CMD_UPGRADE_BLOCK_VERIFY_CFM");
        sparseArray.put(772, "CMD_UPGRADE_IS_VALIDATION_DONE_REQ");
        sparseArray.put(33540, "CMD_UPGRADE_IS_VALIDATION_DONE_CFM");
        sparseArray.put(773, "CMD_UPGRADE_TRANSFER_COMPLETE_IND");
        sparseArray.put(33541, "CMD_UPGRADE_TRANSFER_COMPLETE_RSP");
        sparseArray.put(774, "CMD_UPGRADE_COMMIT_REQ");
        sparseArray.put(33542, "CMD_UPGRADE_COMMIT_CFM");
        sparseArray.put(775, "CMD_UPGRADE_ABORT_REQ");
        sparseArray.put(33543, "CMD_UPGRADE_ABORT_CFM");
        sparseArray.put(776, "CMD_UPGRADE_ERROR_IND");
        sparseArray.put(33544, "CMD_UPGRADE_ERROR_RSP");
        sparseArray.put(778, "CMD_UPGRADE_SWITCH_REQ");
        sparseArray.put(33546, "CMD_UPGRADE_SWITCH_CFM");
        sparseArray.put(16777217, "CMD_START_UPGRADE");
        sparseArray.put(16777218, "CMD_CANCEL_UPGRADE");
        sparseArray.put(16777219, "CMD_START_REQUEST");
        sparseArray.put(16777220, "CMD_PREPARE_TRANSFER");
        sparseArray.put(16777221, "CMD_DATA_REQUEST");
        sparseArray.put(16777222, "CMD_BLOCK_VERIFY_REQUEST");
        sparseArray.put(16777223, "CMD_VALIDATION_DONE_REQUEST");
        sparseArray.put(16777224, "CMD_UPGRADE_REQUEST");
        sparseArray.put(16777225, "CMD_UPGRADE_FINISH");
        sparseArray.put(16777226, "CMD_UPGRADE_SWITCH");
        sparseArray.put(33554433, "CMD_START_UPGRADE_TIMEOUT");
        sparseArray.put(33554434, "CMD_CANCEL_UPGRADE_TIMEOUT");
        sparseArray.put(33554435, "CMD_START_REQUEST_TIMEOUT");
        sparseArray.put(33554436, "CMD_PREPARE_TRANSFER_TIMEOUT");
        sparseArray.put(33554437, "CMD_DATA_REQUEST_TIMEOUT");
        sparseArray.put(33554438, "CMD_BLOCK_VERIFY_REQUEST_TIMEOUT");
        sparseArray.put(33554439, "CMD_VALIDATION_DONE_REQUEST_TIMEOUT");
        sparseArray.put(33554440, "CMD_UPGRADE_REQUEST_TIMEOUT");
        f34685x = sparseArray;
        f34686y = new byte[0];
    }

    public d(Looper looper, String str, HeadsetCoreService headsetCoreService, p366y8.a.C0362a c0362a) {
        super(looper, "UpgradeStateMachine");
        c cVar = new c();
        this.f34687c = cVar;
        C0363d c0363d = new C0363d();
        this.f34688d = c0363d;
        e eVar = new e();
        this.f34689e = eVar;
        g gVar = new g();
        this.f34690f = gVar;
        f fVar = new f();
        this.f34691g = fVar;
        b bVar = new b();
        this.h = bVar;
        this.f34699p = false;
        this.f34700q = -1;
        this.f34701r = -1;
        this.f34702s = 0;
        this.f34703t = 6000;
        this.f34704u = null;
        this.f34705v = null;
        this.f34706w = null;
        this.f34692i = w8.b.a.f33778a;
        this.f34693j = str;
        this.f34694k = headsetCoreService;
        this.f34695l = new WeakReference<>(c0362a);
        this.f34696m = new SparseArray<>();
        P8.c.HandlerC0055c handlerC0055c = this.f4819b;
        Object obj = P8.c.HandlerC0055c.f4830p;
        handlerC0055c.a(cVar, null);
        a(c0363d, cVar);
        a(eVar, cVar);
        a(gVar, cVar);
        a(fVar, cVar);
        a(bVar, cVar);
        this.f4819b.f4842m = cVar;
        f();
    }

    public static void h(d dVar, Message message, a aVar) {
        dVar.getClass();
        Q8.a.c("UpgradeStateMachine", new N(dVar, aVar, message, 6));
    }

    public static void i(d dVar, int i10) {
        y8.a.b bVar = dVar.f34695l.get();
        if (bVar != null) {
            for (int i11 = 0; i11 < dVar.f34702s; i11++) {
                FirmwareFileDO.b bVarA = dVar.f34698o.a(i11);
                if (bVarA != null) {
                    i10 = bVarA.getSizeCompress() + i10;
                }
            }
            bVar.b(i10, dVar.f34693j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    public static boolean j(d dVar, p337w8.a aVar, int i10) {
        boolean z10;
        WhitelistConfigDTO.Function function;
        SparseArray<p337w8.a> sparseArray = dVar.f34696m;
        int iIndexOfKey = sparseArray.indexOfKey(aVar.a());
        if (iIndexOfKey < 0) {
            Q8.a.m("UpgradeStateMachine", "onCfmReceivedFromDevice NOT_FOUND 0x" + Integer.toHexString(aVar.a()));
            if (dVar.f34704u == null) {
                WhitelistConfigDTO whitelistConfigDTOA = p236p8.a.C0313a.f31524a.a(dVar.f34693j);
                if (whitelistConfigDTOA == null || (function = whitelistConfigDTOA.getFunction()) == null) {
                    z10 = false;
                } else {
                    if (Y.e(function.getFirmwareCheckCommandId(), whitelistConfigDTOA.getMinVersion() >= 14000000)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                dVar.f34704u = Boolean.valueOf(z10);
            }
            if (dVar.f34704u.booleanValue()) {
                return false;
            }
        } else {
            sparseArray.removeAt(iIndexOfKey);
        }
        C0897y.a aVar2 = Q8.a.f5077a;
        if (C0897y.l()) {
            Q8.a.a("UpgradeStateMachine", "onCfmReceivedFromDevice 0x" + Integer.toHexString(aVar.a()));
        }
        if (((-16777216) & i10) == 33554432) {
            dVar.c(i10);
        }
        return true;
    }

    public static void k(d dVar, p337w8.a aVar) {
        dVar.getClass();
        Q8.a.c("UpgradeStateMachine", new p280s8.a(aVar, 1));
        dVar.f34692i.getClass();
        dVar.f34694k.z0(dVar.f34693j, p337w8.b.b(aVar, new byte[]{0}));
    }

    public static boolean l(d dVar, int i10, byte[] bArr, int i11) {
        p337w8.b bVar = dVar.f34692i;
        String str = dVar.f34693j;
        p337w8.a aVarA = bVar.a(str, i10, bArr);
        if (!dVar.f34694k.z0(str, aVarA)) {
            Q8.a.m("UpgradeStateMachine", "sendCommandToDevice FAILURE 0x" + Integer.toHexString(aVarA.a()));
            return false;
        }
        Q8.a.c("UpgradeStateMachine", new y(aVarA, 2));
        dVar.f34696m.put(aVarA.a(), aVarA);
        if (((-16777216) & i11) != 33554432) {
            return true;
        }
        dVar.c(i11);
        Message messageObtain = Message.obtain(dVar.f4819b, i11, aVarA.a(), 0);
        P8.c.HandlerC0055c handlerC0055c = dVar.f4819b;
        if (handlerC0055c == null) {
            return true;
        }
        handlerC0055c.sendMessageDelayed(messageObtain, 5000L);
        return true;
    }

    @Override // P8.c
    public final String b(Message message) {
        StringBuilder sb2 = new StringBuilder("msg = ");
        String str = f34685x.get(message.what);
        if (TextUtils.isEmpty(str)) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(message.what));
        } else {
            sb2.append(str);
        }
        if (message.obj != null) {
            sb2.append(", obj = ");
            sb2.append(message.obj);
        }
        sb2.append(", arg1 = ");
        sb2.append(message.arg1);
        sb2.append(", arg2 = ");
        sb2.append(message.arg2);
        return sb2.toString();
    }

    public final CompletableFuture<Void> m(final int i10) {
        T t10 = this.f34705v;
        this.f34705v = new T(5000L, TimeUnit.MILLISECONDS);
        if (t10 != null) {
            t10.cancel(true);
        }
        e(16777226, i10);
        return this.f34705v.whenComplete(new BiConsumer() { // from class: y8.c
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f34683a.f34697n = i10;
            }
        });
    }

    public final void n(p266r8.d dVar, int i10) {
        this.f34698o = dVar;
        int i11 = dVar.f32274b;
        T t10 = this.f34706w;
        this.f34706w = new T(5000L, TimeUnit.MILLISECONDS);
        if (t10 != null) {
            t10.cancel(true);
        }
        e(16777227, i11);
        T t11 = this.f34706w;
        CompletableFuture.allOf(t11, m(i10)).thenAccept((Consumer<? super Void>) new Bc.e(3, this, t11)).exceptionally((Function<Throwable, ? extends Void>) new j(this, 15));
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class b extends a {
        public b() {
            super("CompleteState");
        }

        @Override // P8.b
        public final boolean c(Message message) {
            d dVar = d.this;
            d.h(dVar, message, this);
            int i10 = message.what;
            if (i10 != 16777225) {
                switch (i10) {
                    case 33554433:
                    case 33554434:
                    case 33554435:
                    case 33554436:
                    case 33554437:
                    case 33554438:
                    case 33554439:
                    case 33554440:
                        dVar.e(16777225, 5);
                        return true;
                    default:
                        return false;
                }
            }
            int i11 = message.arg1;
            y8.a.b bVar = dVar.f34695l.get();
            String str = dVar.f34693j;
            if (bVar != null) {
                bVar.a(str, dVar.f34698o, i11);
            } else {
                Q8.a.a("UpgradeStateMachine", "listener is null when finish.");
            }
            dVar.c(33554433);
            dVar.c(33554434);
            dVar.c(33554436);
            dVar.c(33554437);
            dVar.c(33554436);
            dVar.c(33554438);
            dVar.c(33554439);
            dVar.c(33554440);
            SparseArray<p337w8.a> sparseArray = dVar.f34696m;
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                dVar.f34694k.u0(str, sparseArray.valueAt(i12));
            }
            sparseArray.clear();
            dVar.g(dVar.f34687c);
            return true;
        }

        @Override // P8.b
        public final void a() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class c extends a {
        public c() {
            super("DefaultState");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:95:0x01c5 A[RETURN] */
        @Override // P8.b
        public final boolean c(Message message) {
            byte[] bArr;
            d dVar = d.this;
            d.h(dVar, message, this);
            int i10 = message.what;
            b bVar = dVar.h;
            switch (i10) {
                case ViewUtils.EDGE_TO_EDGE_FLAGS /* 768 */:
                case 769:
                case 770:
                case 771:
                case 772:
                case 773:
                case 774:
                case 775:
                    return true;
                case 776:
                    p337w8.a aVar = (p337w8.a) message.obj;
                    d.k(dVar, aVar);
                    byte[] bArr2 = aVar.f33774d;
                    if (bArr2.length < 1) {
                        Q8.a.f("UpgradeStateMachine", "The error indication data length is not valid");
                        dVar.e(16777225, 1);
                        dVar.g(bVar);
                        return true;
                    }
                    byte b10 = bArr2[0];
                    J.b(b10, "The error indication code is ", "UpgradeStateMachine");
                    dVar.e(16777225, b10);
                    dVar.g(bVar);
                    return true;
                default:
                    switch (i10) {
                        case 33536:
                        case 33537:
                        case 33538:
                        case 33539:
                        case 33540:
                        case 33541:
                        case 33542:
                        case 33544:
                            return true;
                        case 33543:
                            if (!d.j(dVar, (p337w8.a) message.obj, 33554434)) {
                                Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_ABORT_CFM twice!!");
                                return true;
                            }
                            dVar.e(16777225, 260);
                            dVar.g(bVar);
                            return true;
                        default:
                            switch (i10) {
                                case 33546:
                                    if (!d.j(dVar, (p337w8.a) message.obj, 0)) {
                                        Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_SWITCH_CFM twice!!");
                                        return true;
                                    }
                                    T t10 = dVar.f34705v;
                                    if (t10 != null) {
                                        t10.complete(null);
                                        return true;
                                    }
                                    Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_SWITCH_CFM future is null");
                                    return true;
                                case 33547:
                                    p337w8.a aVar2 = (p337w8.a) message.obj;
                                    if (!d.j(dVar, aVar2, 0)) {
                                        Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_GET_MTU_CFM twice!!");
                                        return true;
                                    }
                                    T t11 = dVar.f34706w;
                                    if (t11 == null) {
                                        Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_GET_MTU_CFM future is null");
                                        return true;
                                    }
                                    byte[] bArr3 = aVar2.f33774d;
                                    if (bArr3 != null && bArr3.length >= 4 && bArr3[0] == 0 && bArr3[1] == dVar.f34698o.f32274b) {
                                        t11.complete(Integer.valueOf(p206n7.d.d(bArr3, 2, 2, true)));
                                        return true;
                                    }
                                    t11.completeExceptionally(MelodyException.f(0, "OTA获取MTU异常, data=" + Wa.a.g(bArr3)));
                                    return true;
                                default:
                                    String str = dVar.f34693j;
                                    switch (i10) {
                                        case 16777217:
                                            if (((Number) dVar.f34698o.f32276d.getValue()).intValue() < 1) {
                                                bArr = new byte[5];
                                                byte[] bArr4 = (byte[]) dVar.f34698o.f32278f.getValue();
                                                int iMin = Math.min(bArr4.length, 4);
                                                System.arraycopy(bArr4, bArr4.length - iMin, bArr, 0, iMin);
                                                bArr[4] = (byte) dVar.f34698o.f32274b;
                                            } else {
                                                bArr = new byte[6];
                                                p266r8.d dVar2 = dVar.f34698o;
                                                bArr[4] = (byte) dVar2.f32274b;
                                                bArr[5] = (byte) dVar2.b();
                                            }
                                            d.l(dVar, ViewUtils.EDGE_TO_EDGE_FLAGS, bArr, 33554433);
                                            dVar.g(dVar.f34688d);
                                            return true;
                                        case 16777218:
                                            if (!d.l(dVar, 775, d.f34686y, 33554434)) {
                                                Q8.a.b("UpgradeStateMachine", "Failed to cancel upgrade, switch to complete state.", str);
                                                dVar.e(16777225, 260);
                                                dVar.g(bVar);
                                                return true;
                                            }
                                            return true;
                                        case 16777219:
                                        case 16777220:
                                        case 16777221:
                                        case 16777222:
                                        case 16777223:
                                        case 16777224:
                                        case 16777225:
                                            return true;
                                        case 16777226:
                                            int i11 = message.arg1;
                                            p266r8.d dVar3 = dVar.f34698o;
                                            T t12 = dVar.f34705v;
                                            if (dVar3 == null || ((Number) dVar3.f32276d.getValue()).intValue() < 1) {
                                                if (t12 != null) {
                                                    t12.complete(null);
                                                    return true;
                                                }
                                            } else if (!d.l(dVar, 778, new byte[]{(byte) i11}, 0) && t12 != null) {
                                                t12.completeExceptionally(MelodyException.f(0, "Failed to send CMD_UPGRADE_SWITCH_REQ"));
                                                return true;
                                            }
                                            return true;
                                        case 16777227:
                                            T t13 = dVar.f34706w;
                                            int i12 = message.arg1;
                                            WhitelistConfigDTO whitelistConfigDTOA = p236p8.a.C0313a.f31524a.a(str);
                                            boolean z10 = (whitelistConfigDTOA == null || whitelistConfigDTOA.getFunction() == null || !Y.e(whitelistConfigDTOA.getFunction().getUpgradeMtu(), false)) ? false : true;
                                            Q8.a.d("UpgradeStateMachine", new k(z10, 28), str);
                                            if (z10) {
                                                if (!d.l(dVar, 779, new byte[]{(byte) i12}, 0) && t13 != null) {
                                                    t13.completeExceptionally(MelodyException.f(0, "Failed to send CMD_UPGRADE_GET_MTU_REQ"));
                                                    return true;
                                                }
                                            } else if (t13 != null) {
                                                t13.complete(null);
                                                return true;
                                            }
                                            return true;
                                        default:
                                            switch (i10) {
                                                case 33554433:
                                                case 33554434:
                                                case 33554435:
                                                case 33554436:
                                                case 33554437:
                                                case 33554438:
                                                case 33554439:
                                                case 33554440:
                                                    dVar.e(16777225, 5);
                                                    dVar.g(bVar);
                                                    return true;
                                                default:
                                                    return false;
                                            }
                                    }
                            }
                    }
            }
        }

        @Override // P8.b
        public final void a() {
        }

        @Override // P8.b
        public final void b() {
        }
    }

    /* JADX INFO: renamed from: y8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class C0363d extends a {
        public C0363d() {
            super("InitialState");
        }

        @Override // P8.b
        public final void a() {
            d dVar = d.this;
            y8.a.b bVar = dVar.f34695l.get();
            if (bVar != null) {
                bVar.d(dVar.f34693j);
            }
        }

        @Override // P8.b
        public final boolean c(Message message) {
            d dVar = d.this;
            d.h(dVar, message, this);
            int i10 = message.what;
            b bVar = dVar.h;
            if (i10 != 33536) {
                if (i10 != 16777219) {
                    switch (i10) {
                        case 33554433:
                        case 33554434:
                        case 33554435:
                        case 33554436:
                        case 33554437:
                        case 33554438:
                        case 33554439:
                        case 33554440:
                            dVar.e(16777225, 5);
                            dVar.g(bVar);
                            return true;
                        default:
                            return false;
                    }
                }
                FirmwareFileDO.a headerInfo = ((FirmwareFileDO) dVar.f34698o.f32275c.getValue()).getHeaderInfo();
                FirmwareFileDO.b bVarA = dVar.f34698o.a(dVar.f34702s);
                if (headerInfo == null || bVarA == null) {
                    Q8.a.f("UpgradeStateMachine", "Unable to getTransferSectionInfo=" + bVarA + " at " + dVar.f34702s + " header=" + headerInfo);
                    dVar.e(16777225, 4);
                    dVar.g(bVar);
                    return true;
                }
                if (C0897y.l()) {
                    Q8.a.e("UpgradeStateMachine", "CMD_START_REQUEST " + bVarA.getName() + " at " + dVar.f34702s);
                }
                d.i(dVar, 0);
                int i11 = ((Number) dVar.f34698o.f32276d.getValue()).intValue() >= 1 ? 142 : 6;
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.put((byte) dVar.f34698o.f32274b);
                byteBufferOrder.put((byte) message.arg1);
                byteBufferOrder.putInt(bVarA.getSizeCompress());
                if (i11 > byteBufferOrder.position()) {
                    byteBufferOrder.put((byte) headerInfo.getPkgType());
                    byteBufferOrder.putInt(bVarA.getSizeRaw());
                    byteBufferOrder.putInt(bVarA.getId());
                    byteBufferOrder.putInt(headerInfo.getHashId());
                    byte[] hash = bVarA.getHash();
                    if (hash == null || hash.length == 0) {
                        hash = new byte[32];
                    } else if (hash.length != 32) {
                        hash = Arrays.copyOf(hash, 32);
                    }
                    byteBufferOrder.put(hash);
                    byteBufferOrder.put(com.oplus.melody.common.util.J.a(3, bVarA.getSoftVersion()));
                    byteBufferOrder.put(com.oplus.melody.common.util.J.a(24, bVarA.getBuildTime()));
                    byteBufferOrder.put(com.oplus.melody.common.util.J.a(32, bVarA.getName()));
                    byte[] hashCompress = bVarA.getHashCompress();
                    if (hashCompress == null || hashCompress.length == 0) {
                        hashCompress = new byte[32];
                    } else if (hashCompress.length != 32) {
                        hashCompress = Arrays.copyOf(hashCompress, 32);
                    }
                    byteBufferOrder.put(hashCompress);
                }
                d.l(dVar, 769, byteBufferOrder.array(), 33554435);
                dVar.g(dVar.f34689e);
                return true;
            }
            p337w8.a aVar = (p337w8.a) message.obj;
            if (!d.j(dVar, aVar, 33554433)) {
                Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_SYNC_CFM twice!!");
                return true;
            }
            byte[] bArr = aVar.f33774d;
            if (bArr.length == 0) {
                Q8.a.f("UpgradeStateMachine", "The length of sync confirm data 0.");
                dVar.e(16777225, 2);
                dVar.g(bVar);
                return true;
            }
            byte b10 = bArr[0];
            if (b10 != 0) {
                Q8.a.f("UpgradeStateMachine", "Sync confirm is not success. status=0x" + Integer.toHexString(b10));
                dVar.e(16777225, b10);
                dVar.g(bVar);
                return true;
            }
            if (bArr.length < 14) {
                Q8.a.f("UpgradeStateMachine", "The length of sync confirm data is not valide.");
                dVar.e(16777225, 2);
                dVar.g(bVar);
                return true;
            }
            int i12 = bArr[1] & 255;
            int i13 = dVar.f34698o.f32274b;
            if (i12 != i13) {
                Q8.a.f("UpgradeStateMachine", "Current " + i13 + " type is not same with the remote :" + i12);
                dVar.e(16777225, 2);
                dVar.g(bVar);
                return true;
            }
            byte b11 = bArr[2];
            if (b11 != 0) {
                Q8.a.a("UpgradeStateMachine", "Resume point is not start, no need check the params.");
                dVar.e(16777219, b11);
                return true;
            }
            dVar.f34699p = bArr[3] == 1;
            dVar.f34700q = p206n7.d.d(bArr, 4, 4, true);
            int iD = p206n7.d.d(bArr, 8, 2, true);
            dVar.f34701r = iD;
            int i14 = dVar.f34703t;
            if (i13 == 3) {
                i14 = 12388;
            }
            int i15 = i14 - 15;
            int[] iArr = {dVar.f34700q, i15};
            for (int i16 = 0; i16 < 2; i16++) {
                int i17 = iArr[i16];
                if (iD > i17) {
                    iD = i17;
                }
            }
            dVar.f34701r = iD;
            if (C0897y.l()) {
                StringBuilder sb2 = new StringBuilder("Need block check ");
                sb2.append(dVar.f34699p);
                sb2.append(", block size = ");
                sb2.append(dVar.f34700q);
                sb2.append(", transfer size = ");
                androidx.appcompat.widget.a.p(sb2, dVar.f34701r, ", size by mtu = ", i15, ", MTU = ");
                sb2.append(dVar.f34703t);
                Q8.a.a("UpgradeStateMachine", sb2.toString());
            }
            if (dVar.f34701r > 0) {
                dVar.e(16777219, b11);
                return true;
            }
            Q8.a.f("UpgradeStateMachine", "The transfer size is not valid with value ");
            dVar.e(16777225, 2);
            dVar.g(bVar);
            return true;
        }

        @Override // P8.b
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class e extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RandomAccessFile f34711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f34712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f34713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f34714e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f34715f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f34716g;
        public int h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CRC32 f34717i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f34718j;

        public e() {
            super("TransferState");
            this.f34711b = null;
            this.f34712c = 0;
            this.f34713d = 0;
            this.f34714e = 0;
            this.f34715f = 0;
            this.f34716g = 0;
            this.h = 0;
            this.f34718j = 0;
        }

        @Override // P8.b
        public final void b() {
            d dVar = d.this;
            dVar.c(16777221);
            dVar.c(16777222);
            C0889o.b(this.f34711b);
            this.f34711b = null;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
        @Override // P8.b
        public final boolean c(Message message) {
            int i10;
            d dVar = d.this;
            d.h(dVar, message, this);
            int i11 = message.what;
            g gVar = dVar.f34690f;
            b bVar = dVar.h;
            switch (i11) {
                case 33537:
                    p337w8.a aVar = (p337w8.a) message.obj;
                    if (!d.j(dVar, aVar, 33554435)) {
                        Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_START_CFM twice!!");
                        return true;
                    }
                    byte[] bArr = aVar.f33774d;
                    if (bArr.length == 0) {
                        Q8.a.f("UpgradeStateMachine", "The length of start confirm data 0.");
                        dVar.e(16777225, 2);
                        dVar.g(bVar);
                        return true;
                    }
                    byte b10 = bArr[0];
                    if (b10 != 0) {
                        J.b(b10, "The status code of start confirm is failure, code=", "UpgradeStateMachine");
                        dVar.e(16777225, 1);
                        dVar.g(bVar);
                        return true;
                    }
                    if (bArr.length < 7) {
                        Q8.a.f("UpgradeStateMachine", "The data length of start confirm is not valid");
                        dVar.e(16777225, 2);
                        dVar.g(bVar);
                        return true;
                    }
                    byte b11 = bArr[1];
                    byte b12 = bArr[2];
                    if (b12 == 1) {
                        Q8.a.a("UpgradeStateMachine", "Resume point PRE_VALIDATE indicate the device need to be validated");
                        dVar.d(16777223);
                        dVar.g(gVar);
                        return true;
                    }
                    f fVar = dVar.f34691g;
                    if (b12 == 2) {
                        Q8.a.a("UpgradeStateMachine", "Resume point PRE_UPGRADE indicate the device need to be upgraded.");
                        dVar.d(16777224);
                        dVar.g(fVar);
                        return true;
                    }
                    if (b12 != 3) {
                        if (b12 != 0) {
                            J.b(b12, "Could not recognize the resume point value. ", "UpgradeStateMachine");
                            dVar.e(16777225, 2);
                            dVar.g(bVar);
                            return true;
                        }
                        this.f34712c = p206n7.d.d(bArr, 3, 4, true);
                        Q8.a.m("UpgradeStateMachine", "Resume point START indicate that the file offset is " + this.f34712c);
                        if (this.f34712c >= 0) {
                            dVar.d(16777220);
                            return true;
                        }
                        dVar.e(16777225, 2);
                        dVar.g(bVar);
                        return true;
                    }
                    int i12 = dVar.f34702s + 1;
                    dVar.f34702s = i12;
                    if (i12 < dVar.f34698o.b()) {
                        Q8.a.m("UpgradeStateMachine", "Resume point POST_UPGRADE indicate sending next file " + dVar.f34702s);
                        dVar.e(16777219, 0);
                        dVar.g(dVar.f34688d);
                        return true;
                    }
                    if (((Number) dVar.f34698o.f32276d.getValue()).intValue() >= 1) {
                        Q8.a.a("UpgradeStateMachine", "Resume point POST_UPGRADE indicate that the device need to be upgraded.");
                        dVar.d(16777224);
                        dVar.g(fVar);
                        return true;
                    }
                    Q8.a.a("UpgradeStateMachine", "Resume point POST_UPGRADE indicate that the device has been upgraded.");
                    dVar.e(16777225, 0);
                    dVar.g(bVar);
                    return true;
                case 33538:
                    p337w8.a aVar2 = (p337w8.a) message.obj;
                    if (!d.j(dVar, aVar2, 33554437)) {
                        Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_DATA_CFM twice!!");
                        return true;
                    }
                    byte[] bArr2 = aVar2.f33774d;
                    if (bArr2.length == 0) {
                        StringBuilder sb2 = new StringBuilder("The data length of data confirm is 0, offset = ");
                        sb2.append(this.f34712c);
                        sb2.append(", last size = ");
                        sb2.append(this.f34713d);
                        sb2.append(", total = ");
                        p093g0.c.d(sb2, this.f34715f, "UpgradeStateMachine");
                        dVar.e(16777225, 2);
                        dVar.g(bVar);
                        return true;
                    }
                    byte b13 = bArr2[0];
                    if (b13 != 0) {
                        StringBuilder sbK = A0.k(b13, "Error occured when receiving data confirm. dataCfmStatus=", ", offset = ");
                        sbK.append(this.f34712c);
                        sbK.append(", last size = ");
                        sbK.append(this.f34713d);
                        sbK.append(", total = ");
                        p093g0.c.d(sbK, this.f34715f, "UpgradeStateMachine");
                        dVar.e(16777225, b13);
                        dVar.g(bVar);
                        return true;
                    }
                    if (bArr2.length != 3) {
                        StringBuilder sb3 = new StringBuilder("The data length of data confirm is not valid, offset = ");
                        sb3.append(this.f34712c);
                        sb3.append(", last size = ");
                        sb3.append(this.f34713d);
                        sb3.append(", total = ");
                        p093g0.c.d(sb3, this.f34715f, "UpgradeStateMachine");
                        dVar.e(16777225, 2);
                        dVar.g(bVar);
                        return true;
                    }
                    int iD = p206n7.d.d(bArr2, 1, 2, true);
                    int i13 = this.f34712c + this.f34713d;
                    this.f34712c = i13;
                    this.f34713d = 0;
                    d.i(dVar, i13);
                    int i14 = this.f34712c;
                    int i15 = this.f34713d;
                    boolean z10 = i14 + i15 == this.f34715f;
                    if (z10 && i15 == dVar.f34701r) {
                        Q8.a.a("UpgradeStateMachine", "Success receive the data, need send empty request.");
                        long j4 = iD;
                        P8.c.HandlerC0055c handlerC0055c = dVar.f4819b;
                        if (handlerC0055c != null) {
                            handlerC0055c.sendMessageDelayed(Message.obtain(handlerC0055c, 16777221), j4);
                            return true;
                        }
                    } else {
                        if (dVar.f34699p && (this.h == dVar.f34700q || z10)) {
                            dVar.d(16777222);
                            return true;
                        }
                        if (z10) {
                            dVar.d(16777223);
                            dVar.g(gVar);
                            return true;
                        }
                        long j10 = iD;
                        P8.c.HandlerC0055c handlerC0055c2 = dVar.f4819b;
                        if (handlerC0055c2 != null) {
                            handlerC0055c2.sendMessageDelayed(Message.obtain(handlerC0055c2, 16777221), j10);
                            return true;
                        }
                    }
                    return true;
                case 33539:
                    p337w8.a aVar3 = (p337w8.a) message.obj;
                    if (!d.j(dVar, aVar3, 33554438)) {
                        Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_BLOCK_VERIFY_CFM twice!!");
                        return true;
                    }
                    byte[] bArr3 = aVar3.f33774d;
                    if (bArr3.length == 0) {
                        Q8.a.f("UpgradeStateMachine", "The length of block verify confirm is 0");
                        dVar.e(16777225, 2);
                        dVar.g(bVar);
                        return true;
                    }
                    byte b14 = bArr3[0];
                    Q8.a.c("UpgradeStateMachine", new i(this, b14, 12));
                    if (b14 == 19 || b14 == 17) {
                        int i16 = this.f34718j;
                        this.f34718j = i16 + 1;
                        if (i16 < 3) {
                            int iD2 = b14 == 19 ? 5 <= bArr3.length ? p206n7.d.d(bArr3, 1, 4, true) : -1 : this.f34712c - this.h;
                            if (C0897y.l()) {
                                Q8.a.a("UpgradeStateMachine", "processMessage: 0x" + Integer.toHexString(b14) + " resend offset=" + iD2 + " total=" + this.f34715f);
                            }
                            if (iD2 >= 0 && iD2 < this.f34715f) {
                                try {
                                    this.f34711b.seek(this.f34714e + iD2);
                                    this.f34712c = iD2;
                                    this.h = 0;
                                    CRC32 crc32 = this.f34717i;
                                    if (crc32 != null) {
                                        crc32.reset();
                                    }
                                    dVar.d(16777221);
                                    return true;
                                } catch (Exception e3) {
                                    Q8.a.f("UpgradeStateMachine", "transfer msg error " + e3);
                                }
                            }
                        }
                    }
                    if (b14 != 0) {
                        Q8.a.f("UpgradeStateMachine", "Block verify check failed. offset " + this.f34716g + ", status 0x" + Integer.toHexString(b14));
                        dVar.e(16777225, b14);
                        dVar.g(bVar);
                    } else {
                        this.f34716g += this.h;
                        this.h = 0;
                        this.f34718j = 0;
                        CRC32 crc33 = this.f34717i;
                        if (crc33 != null) {
                            crc33.reset();
                        }
                        if (this.f34712c + this.f34713d == this.f34715f) {
                            dVar.d(16777223);
                            dVar.g(gVar);
                        } else {
                            dVar.d(16777221);
                        }
                    }
                    return true;
                default:
                    switch (i11) {
                        case 16777220:
                            try {
                                p266r8.d dVar2 = dVar.f34698o;
                                File file = dVar2.f32273a;
                                FirmwareFileDO.b bVarA = dVar2.a(dVar.f34702s);
                                if (bVarA != null) {
                                    this.f34714e = bVarA.getOffset();
                                    this.f34715f = bVarA.getSizeCompress();
                                }
                                if (this.f34712c > this.f34715f) {
                                    Q8.a.f("UpgradeStateMachine", "The offset is " + this.f34712c + " greater than that of the file " + this.f34715f);
                                    dVar.e(16777225, 2);
                                    dVar.g(bVar);
                                    return true;
                                }
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                                this.f34711b = randomAccessFile;
                                randomAccessFile.skipBytes(this.f34714e + this.f34712c);
                                if (dVar.f34699p) {
                                    this.f34717i = new CRC32();
                                    this.f34716g = this.f34712c;
                                    this.h = 0;
                                }
                                dVar.d(16777221);
                                return true;
                            } catch (IOException unused) {
                                dVar.e(16777225, 1);
                                dVar.g(bVar);
                            }
                            break;
                        case 16777221:
                            int i17 = dVar.f34701r;
                            int i18 = this.f34715f - this.f34712c;
                            int iMin = Math.min(i17, i18);
                            if (dVar.f34699p && (iMin = Math.min(iMin, (i10 = dVar.f34700q - this.h))) < 0) {
                                J.b(i10, "block left ", "UpgradeStateMachine");
                            }
                            if (iMin < 0) {
                                Q8.a.f("UpgradeStateMachine", "Read size is not valid. transferSize = " + i17 + ", file left = " + i18);
                            }
                            if (iMin < 0) {
                                dVar.e(16777225, 2);
                                dVar.g(bVar);
                                return true;
                            }
                            byte[] bArr4 = new byte[iMin + 4];
                            p206n7.d.b(this.f34712c, 0, 4, bArr4);
                            int i19 = iMin;
                            int i20 = 4;
                            while (i19 > 0) {
                                try {
                                    int i21 = this.f34711b.read(bArr4, i20, i19);
                                    if (i21 < 0) {
                                        Q8.a.f("UpgradeStateMachine", "Read failed. offset = " + (this.f34712c + i20) + ", left = " + i19 + ", readSize = " + iMin);
                                        if (i19 > 0) {
                                            Q8.a.f("UpgradeStateMachine", "Read operation has been interrupted.");
                                            dVar.e(16777225, 1);
                                            dVar.g(bVar);
                                            return true;
                                        }
                                        d.l(dVar, 770, bArr4, 33554437);
                                        this.f34713d = iMin;
                                        if (dVar.f34699p) {
                                            this.f34717i.update(bArr4, 4, iMin);
                                            this.h += iMin;
                                        }
                                        Q8.a.c("UpgradeStateMachine", new p327vb.e(this, 5));
                                        return true;
                                    }
                                    i19 -= i21;
                                    i20 += i21;
                                } catch (IOException unused2) {
                                    Q8.a.f("UpgradeStateMachine", "Exception when read data from stream");
                                    dVar.e(16777225, 1);
                                    dVar.g(bVar);
                                }
                                break;
                            }
                            if (i19 > 0) {
                                Q8.a.f("UpgradeStateMachine", "Read operation has been interrupted.");
                                dVar.e(16777225, 1);
                                dVar.g(bVar);
                                return true;
                            }
                            d.l(dVar, 770, bArr4, 33554437);
                            this.f34713d = iMin;
                            if (dVar.f34699p) {
                                this.f34717i.update(bArr4, 4, iMin);
                                this.h += iMin;
                            }
                            Q8.a.c("UpgradeStateMachine", new p327vb.e(this, 5));
                            return true;
                        case 16777222:
                            byte[] bArr5 = new byte[8];
                            p206n7.d.b(this.f34716g, 0, 4, bArr5);
                            p206n7.d.b((int) this.f34717i.getValue(), 4, 4, bArr5);
                            d.l(dVar, 771, bArr5, 33554438);
                            return true;
                        default:
                            switch (i11) {
                                case 33554433:
                                case 33554434:
                                case 33554435:
                                case 33554436:
                                case 33554437:
                                case 33554438:
                                case 33554439:
                                case 33554440:
                                    dVar.e(16777225, 5);
                                    dVar.g(bVar);
                                    return true;
                                default:
                                    return false;
                            }
                    }
                    break;
            }
        }

        @Override // P8.b
        public final void a() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class f extends a {
        public f() {
            super("UpdateState");
        }

        @Override // P8.b
        public final boolean c(Message message) {
            d dVar = d.this;
            d.h(dVar, message, this);
            int i10 = message.what;
            b bVar = dVar.h;
            if (i10 != 33542) {
                if (i10 != 16777224) {
                    switch (i10) {
                        case 33554433:
                        case 33554434:
                        case 33554435:
                        case 33554436:
                        case 33554437:
                        case 33554438:
                        case 33554439:
                        case 33554440:
                            dVar.e(16777225, 5);
                            dVar.g(bVar);
                            return true;
                        default:
                            return false;
                    }
                }
                if (dVar.f34697n != 1) {
                    d.l(dVar, 774, d.f34686y, 33554440);
                    return true;
                }
                Q8.a.a("UpgradeStateMachine", "Background upgrade, just finish upgrading.");
                dVar.e(16777225, 0);
                dVar.g(bVar);
                return true;
            }
            p337w8.a aVar = (p337w8.a) message.obj;
            if (!d.j(dVar, aVar, 33554440)) {
                Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_COMMIT_CFM twice!!");
                return true;
            }
            byte[] bArr = aVar.f33774d;
            if (bArr.length != 1) {
                Q8.a.f("UpgradeStateMachine", "The length of commit cfm data is not valid");
                dVar.e(16777225, 2);
                dVar.g(bVar);
                return true;
            }
            byte b10 = bArr[0];
            Q8.a.c("UpgradeStateMachine", new p292t4.b(b10, 6));
            dVar.e(16777225, b10);
            dVar.g(bVar);
            return true;
        }

        @Override // P8.b
        public final void a() {
        }

        @Override // P8.b
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class g extends a {
        public g() {
            super("ValidationState");
        }

        @Override // P8.b
        public final void b() {
            d.this.c(16777223);
        }

        @Override // P8.b
        public final boolean c(Message message) {
            d dVar = d.this;
            d.h(dVar, message, this);
            int i10 = message.what;
            f fVar = dVar.f34691g;
            C0363d c0363d = dVar.f34688d;
            b bVar = dVar.h;
            if (i10 == 773) {
                p337w8.a aVar = (p337w8.a) message.obj;
                d.k(dVar, aVar);
                byte[] bArr = aVar.f33774d;
                if (bArr.length <= 0 || bArr[0] != 0) {
                    Q8.a.f("UpgradeStateMachine", "The data of transfer complete ind is not valid " + com.oplus.melody.common.util.J.c(bArr));
                    dVar.e(16777225, 2);
                    dVar.g(bVar);
                    return true;
                }
                int i11 = dVar.f34702s + 1;
                dVar.f34702s = i11;
                if (i11 < dVar.f34698o.b()) {
                    Q8.a.c("UpgradeStateMachine", new p327vb.e(this, 6));
                    dVar.e(16777219, 0);
                    dVar.g(c0363d);
                    return true;
                }
                Q8.a.a("UpgradeStateMachine", "The transfer complete ind is received, goto upgrade.");
                dVar.d(16777224);
                dVar.g(fVar);
                return true;
            }
            if (i10 != 33540) {
                if (i10 == 16777223) {
                    d.l(dVar, 772, d.f34686y, 33554439);
                    return true;
                }
                switch (i10) {
                    case 33554433:
                    case 33554434:
                    case 33554435:
                    case 33554436:
                    case 33554437:
                    case 33554438:
                    case 33554439:
                    case 33554440:
                        dVar.e(16777225, 5);
                        dVar.g(bVar);
                        return true;
                    default:
                        return false;
                }
            }
            p337w8.a aVar2 = (p337w8.a) message.obj;
            if (!d.j(dVar, aVar2, 33554439)) {
                Q8.a.m("UpgradeStateMachine", "Receive CMD_UPGRADE_IS_VALIDATION_DONE_CFM twice!!");
                return true;
            }
            byte[] bArr2 = aVar2.f33774d;
            if (bArr2.length < 3) {
                p093g0.c.d(new StringBuilder("Validation done cfm data length is "), bArr2.length, "UpgradeStateMachine");
                dVar.e(16777225, 2);
                dVar.g(bVar);
                return true;
            }
            byte b10 = bArr2[0];
            if (b10 == 0) {
                int i12 = dVar.f34702s + 1;
                dVar.f34702s = i12;
                if (i12 < dVar.f34698o.b()) {
                    Q8.a.c("UpgradeStateMachine", new p327vb.b(this, 6));
                    dVar.e(16777219, 0);
                    dVar.g(c0363d);
                    return true;
                }
                Q8.a.a("UpgradeStateMachine", "Validation is success, goto upgrade");
                dVar.d(16777224);
                dVar.g(fVar);
                return true;
            }
            if (b10 != 2) {
                J.b(b10, "Validation failed validationDoneCfmStatus=", "UpgradeStateMachine");
                dVar.e(16777225, 1);
                dVar.g(bVar);
                return true;
            }
            int iD = p206n7.d.d(bArr2, 1, 2, true);
            Q8.a.m("UpgradeStateMachine", "Validation is processing, delay time = " + iD);
            long j4 = (long) iD;
            P8.c.HandlerC0055c handlerC0055c = dVar.f4819b;
            if (handlerC0055c == null) {
                return true;
            }
            handlerC0055c.sendMessageDelayed(Message.obtain(handlerC0055c, 16777223), j4);
            return true;
        }

        @Override // P8.b
        public final void a() {
        }
    }
}
