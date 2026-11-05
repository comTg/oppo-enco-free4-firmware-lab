package p222q8;

import Aa.n;
import M8.N;
import V9.S;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.material.internal.ViewUtils;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.btsdk.protocol.commands.l;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0740n;
import com.oplus.melody.common.util.C0741o;
import com.oplus.melody.common.util.E;
import com.oplus.melody.common.util.T;
import com.oplus.melody.common.util.u;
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

/* JADX INFO: compiled from: UpgradeStateMachine.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends H8.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseArray<String> f26389x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f26390y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0284c f26391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f26392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f26393e;
    public final g f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f26394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f26395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p195o8.b f26396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f26397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HeadsetCoreService f26398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WeakReference<q8.a.b> f26399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseArray<p195o8.a> f26400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f26401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p131j8.d f26402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f26405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f26406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f26407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f26408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public N f26409v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public N f26410w;

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public static class a extends H8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26411a;

        public a(String str) {
            this.f26411a = str;
        }

        @Override // H8.b, H8.a
        public final String getName() {
            return this.f26411a;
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
        f26389x = sparseArray;
        f26390y = new byte[0];
    }

    public c(Looper looper, String str, HeadsetCoreService headsetCoreService, p222q8.a.C0283a c0283a) {
        super("UpgradeStateMachine", looper);
        C0284c c0284c = new C0284c();
        this.f26391c = c0284c;
        d dVar = new d();
        this.f26392d = dVar;
        e eVar = new e();
        this.f26393e = eVar;
        g gVar = new g();
        this.f = gVar;
        f fVar = new f();
        this.f26394g = fVar;
        b bVar = new b();
        this.f26395h = bVar;
        this.f26403p = false;
        this.f26404q = -1;
        this.f26405r = -1;
        this.f26406s = 0;
        this.f26407t = 6000;
        this.f26408u = null;
        this.f26409v = null;
        this.f26410w = null;
        this.f26396i = o8.b.a.f25665a;
        this.f26397j = str;
        this.f26398k = headsetCoreService;
        this.f26399l = new WeakReference<>(c0283a);
        this.f26400m = new SparseArray<>();
        H8.c.HandlerC0023c handlerC0023c = this.f1361b;
        Object obj = H8.c.HandlerC0023c.f1371p;
        handlerC0023c.a(c0284c, null);
        a(dVar, c0284c);
        a(eVar, c0284c);
        a(gVar, c0284c);
        a(fVar, c0284c);
        a(bVar, c0284c);
        this.f1361b.f1383m = c0284c;
        f();
    }

    public static void h(c cVar, Message message, a aVar) {
        cVar.getClass();
        I8.a.c("UpgradeStateMachine", new R8.e(cVar, aVar, message, 4));
    }

    public static void i(c cVar, int i10) {
        q8.a.b bVar = cVar.f26399l.get();
        if (bVar != null) {
            for (int i11 = 0; i11 < cVar.f26406s; i11++) {
                C0741o.b bVarA = cVar.f26402o.a(i11);
                if (bVarA != null) {
                    i10 = bVarA.getSizeCompress() + i10;
                }
            }
            bVar.b(i10, cVar.f26397j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    public static boolean j(c cVar, p195o8.a aVar, int i10) {
        boolean z6;
        WhitelistConfigDTO.Function function;
        SparseArray<p195o8.a> sparseArray = cVar.f26400m;
        int iIndexOfKey = sparseArray.indexOfKey(aVar.a());
        if (iIndexOfKey < 0) {
            I8.a.l("UpgradeStateMachine", "onCfmReceivedFromDevice NOT_FOUND 0x" + Integer.toHexString(aVar.a()));
            if (cVar.f26408u == null) {
                WhitelistConfigDTO whitelistConfigDTOA = p105h8.a.C0241a.f23165a.a(cVar.f26397j);
                if (whitelistConfigDTOA == null || (function = whitelistConfigDTOA.getFunction()) == null) {
                    z6 = false;
                } else {
                    if (T.e(function.getFirmwareCheckCommandId(), whitelistConfigDTOA.getMinVersion() >= 14000000)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                cVar.f26408u = Boolean.valueOf(z6);
            }
            if (cVar.f26408u.booleanValue()) {
                return false;
            }
        } else {
            sparseArray.removeAt(iIndexOfKey);
        }
        u.a aVar2 = I8.a.f1526a;
        if (u.l()) {
            I8.a.a("UpgradeStateMachine", "onCfmReceivedFromDevice 0x" + Integer.toHexString(aVar.a()));
        }
        if (((-16777216) & i10) == 33554432) {
            cVar.c(i10);
        }
        return true;
    }

    public static void k(c cVar, p195o8.a aVar) {
        cVar.getClass();
        I8.a.c("UpgradeStateMachine", new p142k8.a(aVar, 2));
        cVar.f26396i.getClass();
        cVar.f26398k.u0(cVar.f26397j, p195o8.b.b(aVar, new byte[]{0}));
    }

    public static boolean l(c cVar, int i10, byte[] bArr, int i11) {
        p195o8.b bVar = cVar.f26396i;
        String str = cVar.f26397j;
        p195o8.a aVarA = bVar.a(str, i10, bArr);
        if (!cVar.f26398k.u0(str, aVarA)) {
            I8.a.l("UpgradeStateMachine", "sendCommandToDevice FAILURE 0x" + Integer.toHexString(aVarA.a()));
            return false;
        }
        I8.a.c("UpgradeStateMachine", new p142k8.a(aVarA, 1));
        cVar.f26400m.put(aVarA.a(), aVarA);
        if (((-16777216) & i11) != 33554432) {
            return true;
        }
        cVar.c(i11);
        Message messageObtain = Message.obtain(cVar.f1361b, i11, aVarA.a(), 0);
        H8.c.HandlerC0023c handlerC0023c = cVar.f1361b;
        if (handlerC0023c == null) {
            return true;
        }
        handlerC0023c.sendMessageDelayed(messageObtain, AcBaseConstants.TIMEOUT_REQ);
        return true;
    }

    @Override // H8.c
    public final String b(Message message) {
        StringBuilder sb2 = new StringBuilder("msg = ");
        String str = f26389x.get(message.what);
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

    public final CompletableFuture<Void> m(int i10) {
        N n10 = this.f26409v;
        this.f26409v = new N(AcBaseConstants.TIMEOUT_REQ, TimeUnit.MILLISECONDS);
        if (n10 != null) {
            n10.cancel(true);
        }
        e(16777226, i10);
        return this.f26409v.whenComplete((BiConsumer) new Ca.c(this, i10, 1));
    }

    public final void n(p131j8.d dVar, int i10) {
        this.f26402o = dVar;
        int i11 = dVar.f24413b;
        N n10 = this.f26410w;
        this.f26410w = new N(AcBaseConstants.TIMEOUT_REQ, TimeUnit.MILLISECONDS);
        if (n10 != null) {
            n10.cancel(true);
        }
        e(16777227, i11);
        N n11 = this.f26410w;
        CompletableFuture.allOf(n11, m(i10)).thenAccept((Consumer<? super Void>) new E9.b(3, this, n11)).exceptionally((Function<Throwable, ? extends Void>) new p156la.b(this, 6));
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class b extends a {
        public b() {
            super("CompleteState");
        }

        @Override // H8.b
        public final boolean c(Message message) {
            c cVar = c.this;
            c.h(cVar, message, this);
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
                        cVar.e(16777225, 5);
                        return true;
                    default:
                        return false;
                }
            }
            int i11 = message.arg1;
            q8.a.b bVar = cVar.f26399l.get();
            String str = cVar.f26397j;
            if (bVar != null) {
                bVar.a(str, cVar.f26402o, i11);
            } else {
                I8.a.a("UpgradeStateMachine", "listener is null when finish.");
            }
            cVar.c(33554433);
            cVar.c(33554434);
            cVar.c(33554436);
            cVar.c(33554437);
            cVar.c(33554436);
            cVar.c(33554438);
            cVar.c(33554439);
            cVar.c(33554440);
            SparseArray<p195o8.a> sparseArray = cVar.f26400m;
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                cVar.f26398k.r0(str, sparseArray.valueAt(i12));
            }
            sparseArray.clear();
            cVar.g(cVar.f26391c);
            return true;
        }

        @Override // H8.b
        public final void a() {
        }
    }

    /* JADX INFO: renamed from: q8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class C0284c extends a {
        public C0284c() {
            super("DefaultState");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:95:0x01c3 A[RETURN] */
        @Override // H8.b
        public final boolean c(Message message) {
            byte[] bArr;
            c cVar = c.this;
            c.h(cVar, message, this);
            int i10 = message.what;
            b bVar = cVar.f26395h;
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
                    p195o8.a aVar = (p195o8.a) message.obj;
                    c.k(cVar, aVar);
                    byte[] bArr2 = aVar.f25661d;
                    if (bArr2.length < 1) {
                        I8.a.f("UpgradeStateMachine", "The error indication data length is not valid");
                        cVar.e(16777225, 1);
                        cVar.g(bVar);
                        return true;
                    }
                    byte b3 = bArr2[0];
                    p023b8.c.l(b3, "The error indication code is ", "UpgradeStateMachine");
                    cVar.e(16777225, b3);
                    cVar.g(bVar);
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
                            if (!c.j(cVar, (p195o8.a) message.obj, 33554434)) {
                                I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_ABORT_CFM twice!!");
                                return true;
                            }
                            cVar.e(16777225, 260);
                            cVar.g(bVar);
                            return true;
                        default:
                            switch (i10) {
                                case 33546:
                                    if (!c.j(cVar, (p195o8.a) message.obj, 0)) {
                                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_SWITCH_CFM twice!!");
                                        return true;
                                    }
                                    N n10 = cVar.f26409v;
                                    if (n10 != null) {
                                        n10.complete(null);
                                        return true;
                                    }
                                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_SWITCH_CFM future is null");
                                    return true;
                                case 33547:
                                    p195o8.a aVar2 = (p195o8.a) message.obj;
                                    if (!c.j(cVar, aVar2, 0)) {
                                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_GET_MTU_CFM twice!!");
                                        return true;
                                    }
                                    N n11 = cVar.f26410w;
                                    if (n11 == null) {
                                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_GET_MTU_CFM future is null");
                                        return true;
                                    }
                                    byte[] bArr3 = aVar2.f25661d;
                                    if (bArr3 != null && bArr3.length >= 4 && bArr3[0] == 0 && bArr3[1] == cVar.f26402o.f24413b) {
                                        n11.complete(Integer.valueOf(Z4.e.n(bArr3, 2, 2, true)));
                                        return true;
                                    }
                                    n11.completeExceptionally(MelodyException.e(0, "OTA获取MTU异常, data=" + Zb.a.g(bArr3)));
                                    return true;
                                default:
                                    String str = cVar.f26397j;
                                    switch (i10) {
                                        case 16777217:
                                            if (((Number) cVar.f26402o.f24415d.getValue()).intValue() < 1) {
                                                bArr = new byte[5];
                                                byte[] bArr4 = (byte[]) cVar.f26402o.f.getValue();
                                                int iMin = Math.min(bArr4.length, 4);
                                                System.arraycopy(bArr4, bArr4.length - iMin, bArr, 0, iMin);
                                                bArr[4] = (byte) cVar.f26402o.f24413b;
                                            } else {
                                                bArr = new byte[6];
                                                p131j8.d dVar = cVar.f26402o;
                                                bArr[4] = (byte) dVar.f24413b;
                                                bArr[5] = (byte) dVar.b();
                                            }
                                            c.l(cVar, ViewUtils.EDGE_TO_EDGE_FLAGS, bArr, 33554433);
                                            cVar.g(cVar.f26392d);
                                            return true;
                                        case 16777218:
                                            if (!c.l(cVar, 775, c.f26390y, 33554434)) {
                                                I8.a.b("UpgradeStateMachine", "Failed to cancel upgrade, switch to complete state.", str);
                                                cVar.e(16777225, 260);
                                                cVar.g(bVar);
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
                                            p131j8.d dVar2 = cVar.f26402o;
                                            N n12 = cVar.f26409v;
                                            if (dVar2 == null || ((Number) dVar2.f24415d.getValue()).intValue() < 1) {
                                                if (n12 != null) {
                                                    n12.complete(null);
                                                    return true;
                                                }
                                            } else if (!c.l(cVar, 778, new byte[]{(byte) i11}, 0) && n12 != null) {
                                                n12.completeExceptionally(MelodyException.e(0, "Failed to send CMD_UPGRADE_SWITCH_REQ"));
                                                return true;
                                            }
                                            return true;
                                        case 16777227:
                                            N n13 = cVar.f26410w;
                                            int i12 = message.arg1;
                                            WhitelistConfigDTO whitelistConfigDTOA = p105h8.a.C0241a.f23165a.a(str);
                                            boolean z6 = (whitelistConfigDTOA == null || whitelistConfigDTOA.getFunction() == null || !T.e(whitelistConfigDTOA.getFunction().getUpgradeMtu(), false)) ? false : true;
                                            I8.a.d("UpgradeStateMachine", new p143k9.a(2, z6), str);
                                            if (z6) {
                                                if (!c.l(cVar, 779, new byte[]{(byte) i12}, 0) && n13 != null) {
                                                    n13.completeExceptionally(MelodyException.e(0, "Failed to send CMD_UPGRADE_GET_MTU_REQ"));
                                                    return true;
                                                }
                                            } else if (n13 != null) {
                                                n13.complete(null);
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
                                                    cVar.e(16777225, 5);
                                                    cVar.g(bVar);
                                                    return true;
                                                default:
                                                    return false;
                                            }
                                    }
                            }
                    }
            }
        }

        @Override // H8.b
        public final void a() {
        }

        @Override // H8.b
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class d extends a {
        public d() {
            super("InitialState");
        }

        @Override // H8.b
        public final void a() {
            c cVar = c.this;
            q8.a.b bVar = cVar.f26399l.get();
            if (bVar != null) {
                bVar.d(cVar.f26397j);
            }
        }

        @Override // H8.b
        public final boolean c(Message message) {
            c cVar = c.this;
            c.h(cVar, message, this);
            int i10 = message.what;
            b bVar = cVar.f26395h;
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
                            cVar.e(16777225, 5);
                            cVar.g(bVar);
                            return true;
                        default:
                            return false;
                    }
                }
                C0741o.a headerInfo = ((C0741o) cVar.f26402o.f24414c.getValue()).getHeaderInfo();
                C0741o.b bVarA = cVar.f26402o.a(cVar.f26406s);
                if (headerInfo == null || bVarA == null) {
                    I8.a.f("UpgradeStateMachine", "Unable to getTransferSectionInfo=" + bVarA + " at " + cVar.f26406s + " header=" + headerInfo);
                    cVar.e(16777225, 4);
                    cVar.g(bVar);
                    return true;
                }
                if (u.l()) {
                    I8.a.e("UpgradeStateMachine", "CMD_START_REQUEST " + bVarA.getName() + " at " + cVar.f26406s);
                }
                c.i(cVar, 0);
                int i11 = ((Number) cVar.f26402o.f24415d.getValue()).intValue() >= 1 ? 142 : 6;
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.put((byte) cVar.f26402o.f24413b);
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
                    byteBufferOrder.put(E.a(3, bVarA.getSoftVersion()));
                    byteBufferOrder.put(E.a(24, bVarA.getBuildTime()));
                    byteBufferOrder.put(E.a(32, bVarA.getName()));
                    byte[] hashCompress = bVarA.getHashCompress();
                    if (hashCompress == null || hashCompress.length == 0) {
                        hashCompress = new byte[32];
                    } else if (hashCompress.length != 32) {
                        hashCompress = Arrays.copyOf(hashCompress, 32);
                    }
                    byteBufferOrder.put(hashCompress);
                }
                c.l(cVar, 769, byteBufferOrder.array(), 33554435);
                cVar.g(cVar.f26393e);
                return true;
            }
            p195o8.a aVar = (p195o8.a) message.obj;
            if (!c.j(cVar, aVar, 33554433)) {
                I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_SYNC_CFM twice!!");
                return true;
            }
            byte[] bArr = aVar.f25661d;
            if (bArr.length == 0) {
                I8.a.f("UpgradeStateMachine", "The length of sync confirm data 0.");
                cVar.e(16777225, 2);
                cVar.g(bVar);
                return true;
            }
            byte b3 = bArr[0];
            if (b3 != 0) {
                I8.a.f("UpgradeStateMachine", "Sync confirm is not success. status=0x" + Integer.toHexString(b3));
                cVar.e(16777225, b3);
                cVar.g(bVar);
                return true;
            }
            if (bArr.length < 14) {
                I8.a.f("UpgradeStateMachine", "The length of sync confirm data is not valide.");
                cVar.e(16777225, 2);
                cVar.g(bVar);
                return true;
            }
            int i12 = bArr[1] & 255;
            int i13 = cVar.f26402o.f24413b;
            if (i12 != i13) {
                I8.a.f("UpgradeStateMachine", "Current " + i13 + " type is not same with the remote :" + i12);
                cVar.e(16777225, 2);
                cVar.g(bVar);
                return true;
            }
            byte b10 = bArr[2];
            if (b10 != 0) {
                I8.a.a("UpgradeStateMachine", "Resume point is not start, no need check the params.");
                cVar.e(16777219, b10);
                return true;
            }
            cVar.f26403p = bArr[3] == 1;
            cVar.f26404q = Z4.e.n(bArr, 4, 4, true);
            int iN = Z4.e.n(bArr, 8, 2, true);
            cVar.f26405r = iN;
            int i14 = cVar.f26407t;
            if (i13 == 3) {
                i14 = 12388;
            }
            int i15 = i14 - 15;
            int[] iArr = {cVar.f26404q, i15};
            for (int i16 = 0; i16 < 2; i16++) {
                int i17 = iArr[i16];
                if (iN > i17) {
                    iN = i17;
                }
            }
            cVar.f26405r = iN;
            if (u.l()) {
                StringBuilder sb2 = new StringBuilder("Need block check ");
                sb2.append(cVar.f26403p);
                sb2.append(", block size = ");
                sb2.append(cVar.f26404q);
                sb2.append(", transfer size = ");
                S.k(sb2, cVar.f26405r, ", size by mtu = ", i15, ", MTU = ");
                sb2.append(cVar.f26407t);
                I8.a.a("UpgradeStateMachine", sb2.toString());
            }
            if (cVar.f26405r > 0) {
                cVar.e(16777219, b10);
                return true;
            }
            I8.a.f("UpgradeStateMachine", "The transfer size is not valid with value ");
            cVar.e(16777225, 2);
            cVar.g(bVar);
            return true;
        }

        @Override // H8.b
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class e extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RandomAccessFile f26415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f26417d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f26418e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f26419g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f26420h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CRC32 f26421i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f26422j;

        public e() {
            super("TransferState");
            this.f26415b = null;
            this.f26416c = 0;
            this.f26417d = 0;
            this.f26418e = 0;
            this.f = 0;
            this.f26419g = 0;
            this.f26420h = 0;
            this.f26422j = 0;
        }

        @Override // H8.b
        public final void b() {
            c cVar = c.this;
            cVar.c(16777221);
            cVar.c(16777222);
            RandomAccessFile randomAccessFile = this.f26415b;
            int i10 = C0740n.f18658a;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (RuntimeException e5) {
                    throw e5;
                } catch (Exception unused) {
                }
            }
            this.f26415b = null;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
        @Override // H8.b
        public final boolean c(Message message) {
            int i10;
            c cVar = c.this;
            c.h(cVar, message, this);
            int i11 = message.what;
            g gVar = cVar.f;
            b bVar = cVar.f26395h;
            switch (i11) {
                case 33537:
                    p195o8.a aVar = (p195o8.a) message.obj;
                    if (!c.j(cVar, aVar, 33554435)) {
                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_START_CFM twice!!");
                        return true;
                    }
                    byte[] bArr = aVar.f25661d;
                    if (bArr.length == 0) {
                        I8.a.f("UpgradeStateMachine", "The length of start confirm data 0.");
                        cVar.e(16777225, 2);
                        cVar.g(bVar);
                        return true;
                    }
                    byte b3 = bArr[0];
                    if (b3 != 0) {
                        p023b8.c.l(b3, "The status code of start confirm is failure, code=", "UpgradeStateMachine");
                        cVar.e(16777225, 1);
                        cVar.g(bVar);
                        return true;
                    }
                    if (bArr.length < 7) {
                        I8.a.f("UpgradeStateMachine", "The data length of start confirm is not valid");
                        cVar.e(16777225, 2);
                        cVar.g(bVar);
                        return true;
                    }
                    byte b10 = bArr[1];
                    byte b11 = bArr[2];
                    if (b11 == 1) {
                        I8.a.a("UpgradeStateMachine", "Resume point PRE_VALIDATE indicate the device need to be validated");
                        cVar.d(16777223);
                        cVar.g(gVar);
                        return true;
                    }
                    f fVar = cVar.f26394g;
                    if (b11 == 2) {
                        I8.a.a("UpgradeStateMachine", "Resume point PRE_UPGRADE indicate the device need to be upgraded.");
                        cVar.d(16777224);
                        cVar.g(fVar);
                        return true;
                    }
                    if (b11 != 3) {
                        if (b11 != 0) {
                            p023b8.c.l(b11, "Could not recognize the resume point value. ", "UpgradeStateMachine");
                            cVar.e(16777225, 2);
                            cVar.g(bVar);
                            return true;
                        }
                        this.f26416c = Z4.e.n(bArr, 3, 4, true);
                        I8.a.l("UpgradeStateMachine", "Resume point START indicate that the file offset is " + this.f26416c);
                        if (this.f26416c >= 0) {
                            cVar.d(16777220);
                            return true;
                        }
                        cVar.e(16777225, 2);
                        cVar.g(bVar);
                        return true;
                    }
                    int i12 = cVar.f26406s + 1;
                    cVar.f26406s = i12;
                    if (i12 < cVar.f26402o.b()) {
                        I8.a.l("UpgradeStateMachine", "Resume point POST_UPGRADE indicate sending next file " + cVar.f26406s);
                        cVar.e(16777219, 0);
                        cVar.g(cVar.f26392d);
                        return true;
                    }
                    if (((Number) cVar.f26402o.f24415d.getValue()).intValue() >= 1) {
                        I8.a.a("UpgradeStateMachine", "Resume point POST_UPGRADE indicate that the device need to be upgraded.");
                        cVar.d(16777224);
                        cVar.g(fVar);
                        return true;
                    }
                    I8.a.a("UpgradeStateMachine", "Resume point POST_UPGRADE indicate that the device has been upgraded.");
                    cVar.e(16777225, 0);
                    cVar.g(bVar);
                    return true;
                case 33538:
                    p195o8.a aVar2 = (p195o8.a) message.obj;
                    if (!c.j(cVar, aVar2, 33554437)) {
                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_DATA_CFM twice!!");
                        return true;
                    }
                    byte[] bArr2 = aVar2.f25661d;
                    if (bArr2.length == 0) {
                        StringBuilder sb2 = new StringBuilder("The data length of data confirm is 0, offset = ");
                        sb2.append(this.f26416c);
                        sb2.append(", last size = ");
                        sb2.append(this.f26417d);
                        sb2.append(", total = ");
                        V9.T.i(sb2, this.f, "UpgradeStateMachine");
                        cVar.e(16777225, 2);
                        cVar.g(bVar);
                        return true;
                    }
                    byte b12 = bArr2[0];
                    if (b12 != 0) {
                        StringBuilder sbL = Va.b.l(b12, "Error occured when receiving data confirm. dataCfmStatus=", ", offset = ");
                        sbL.append(this.f26416c);
                        sbL.append(", last size = ");
                        sbL.append(this.f26417d);
                        sbL.append(", total = ");
                        V9.T.i(sbL, this.f, "UpgradeStateMachine");
                        cVar.e(16777225, b12);
                        cVar.g(bVar);
                        return true;
                    }
                    if (bArr2.length != 3) {
                        StringBuilder sb3 = new StringBuilder("The data length of data confirm is not valid, offset = ");
                        sb3.append(this.f26416c);
                        sb3.append(", last size = ");
                        sb3.append(this.f26417d);
                        sb3.append(", total = ");
                        V9.T.i(sb3, this.f, "UpgradeStateMachine");
                        cVar.e(16777225, 2);
                        cVar.g(bVar);
                        return true;
                    }
                    int iN = Z4.e.n(bArr2, 1, 2, true);
                    int i13 = this.f26416c + this.f26417d;
                    this.f26416c = i13;
                    this.f26417d = 0;
                    c.i(cVar, i13);
                    int i14 = this.f26416c;
                    int i15 = this.f26417d;
                    boolean z6 = i14 + i15 == this.f;
                    if (z6 && i15 == cVar.f26405r) {
                        I8.a.a("UpgradeStateMachine", "Success receive the data, need send empty request.");
                        long j10 = iN;
                        H8.c.HandlerC0023c handlerC0023c = cVar.f1361b;
                        if (handlerC0023c != null) {
                            handlerC0023c.sendMessageDelayed(Message.obtain(handlerC0023c, 16777221), j10);
                            return true;
                        }
                    } else {
                        if (cVar.f26403p && (this.f26420h == cVar.f26404q || z6)) {
                            cVar.d(16777222);
                            return true;
                        }
                        if (z6) {
                            cVar.d(16777223);
                            cVar.g(gVar);
                            return true;
                        }
                        long j11 = iN;
                        H8.c.HandlerC0023c handlerC0023c2 = cVar.f1361b;
                        if (handlerC0023c2 != null) {
                            handlerC0023c2.sendMessageDelayed(Message.obtain(handlerC0023c2, 16777221), j11);
                            return true;
                        }
                    }
                    return true;
                case 33539:
                    p195o8.a aVar3 = (p195o8.a) message.obj;
                    if (!c.j(cVar, aVar3, 33554438)) {
                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_BLOCK_VERIFY_CFM twice!!");
                        return true;
                    }
                    byte[] bArr3 = aVar3.f25661d;
                    if (bArr3.length == 0) {
                        I8.a.f("UpgradeStateMachine", "The length of block verify confirm is 0");
                        cVar.e(16777225, 2);
                        cVar.g(bVar);
                        return true;
                    }
                    byte b13 = bArr3[0];
                    I8.a.c("UpgradeStateMachine", new n(this, b13, 13));
                    if (b13 == 19 || b13 == 17) {
                        int i16 = this.f26422j;
                        this.f26422j = i16 + 1;
                        if (i16 < 3) {
                            int iN2 = b13 == 19 ? 5 <= bArr3.length ? Z4.e.n(bArr3, 1, 4, true) : -1 : this.f26416c - this.f26420h;
                            if (u.l()) {
                                I8.a.a("UpgradeStateMachine", "processMessage: 0x" + Integer.toHexString(b13) + " resend offset=" + iN2 + " total=" + this.f);
                            }
                            if (iN2 >= 0 && iN2 < this.f) {
                                try {
                                    this.f26415b.seek(this.f26418e + iN2);
                                    this.f26416c = iN2;
                                    this.f26420h = 0;
                                    CRC32 crc32 = this.f26421i;
                                    if (crc32 != null) {
                                        crc32.reset();
                                    }
                                    cVar.d(16777221);
                                    return true;
                                } catch (Exception e5) {
                                    I8.a.f("UpgradeStateMachine", "transfer msg error " + e5);
                                }
                            }
                        }
                    }
                    if (b13 != 0) {
                        I8.a.f("UpgradeStateMachine", "Block verify check failed. offset " + this.f26419g + ", status 0x" + Integer.toHexString(b13));
                        cVar.e(16777225, b13);
                        cVar.g(bVar);
                    } else {
                        this.f26419g += this.f26420h;
                        this.f26420h = 0;
                        this.f26422j = 0;
                        CRC32 crc33 = this.f26421i;
                        if (crc33 != null) {
                            crc33.reset();
                        }
                        if (this.f26416c + this.f26417d == this.f) {
                            cVar.d(16777223);
                            cVar.g(gVar);
                        } else {
                            cVar.d(16777221);
                        }
                    }
                    return true;
                default:
                    switch (i11) {
                        case 16777220:
                            try {
                                p131j8.d dVar = cVar.f26402o;
                                File file = dVar.f24412a;
                                C0741o.b bVarA = dVar.a(cVar.f26406s);
                                if (bVarA != null) {
                                    this.f26418e = bVarA.getOffset();
                                    this.f = bVarA.getSizeCompress();
                                }
                                if (this.f26416c > this.f) {
                                    I8.a.f("UpgradeStateMachine", "The offset is " + this.f26416c + " greater than that of the file " + this.f);
                                    cVar.e(16777225, 2);
                                    cVar.g(bVar);
                                    return true;
                                }
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                                this.f26415b = randomAccessFile;
                                randomAccessFile.skipBytes(this.f26418e + this.f26416c);
                                if (cVar.f26403p) {
                                    this.f26421i = new CRC32();
                                    this.f26419g = this.f26416c;
                                    this.f26420h = 0;
                                }
                                cVar.d(16777221);
                                return true;
                            } catch (IOException unused) {
                                cVar.e(16777225, 1);
                                cVar.g(bVar);
                            }
                            break;
                        case 16777221:
                            int i17 = cVar.f26405r;
                            int i18 = this.f - this.f26416c;
                            int iMin = Math.min(i17, i18);
                            if (cVar.f26403p && (iMin = Math.min(iMin, (i10 = cVar.f26404q - this.f26420h))) < 0) {
                                p023b8.c.l(i10, "block left ", "UpgradeStateMachine");
                            }
                            if (iMin < 0) {
                                I8.a.f("UpgradeStateMachine", "Read size is not valid. transferSize = " + i17 + ", file left = " + i18);
                            }
                            if (iMin < 0) {
                                cVar.e(16777225, 2);
                                cVar.g(bVar);
                                return true;
                            }
                            byte[] bArr4 = new byte[iMin + 4];
                            Z4.e.g(this.f26416c, 0, 4, bArr4);
                            int i19 = iMin;
                            int i20 = 4;
                            while (i19 > 0) {
                                try {
                                    int i21 = this.f26415b.read(bArr4, i20, i19);
                                    if (i21 < 0) {
                                        I8.a.f("UpgradeStateMachine", "Read failed. offset = " + (this.f26416c + i20) + ", left = " + i19 + ", readSize = " + iMin);
                                        if (i19 > 0) {
                                            I8.a.f("UpgradeStateMachine", "Read operation has been interrupted.");
                                            cVar.e(16777225, 1);
                                            cVar.g(bVar);
                                            return true;
                                        }
                                        c.l(cVar, 770, bArr4, 33554437);
                                        this.f26417d = iMin;
                                        if (cVar.f26403p) {
                                            this.f26421i.update(bArr4, 4, iMin);
                                            this.f26420h += iMin;
                                        }
                                        I8.a.c("UpgradeStateMachine", new l(this, 26));
                                        return true;
                                    }
                                    i19 -= i21;
                                    i20 += i21;
                                } catch (IOException unused2) {
                                    I8.a.f("UpgradeStateMachine", "Exception when read data from stream");
                                    cVar.e(16777225, 1);
                                    cVar.g(bVar);
                                }
                                break;
                            }
                            if (i19 > 0) {
                                I8.a.f("UpgradeStateMachine", "Read operation has been interrupted.");
                                cVar.e(16777225, 1);
                                cVar.g(bVar);
                                return true;
                            }
                            c.l(cVar, 770, bArr4, 33554437);
                            this.f26417d = iMin;
                            if (cVar.f26403p) {
                                this.f26421i.update(bArr4, 4, iMin);
                                this.f26420h += iMin;
                            }
                            I8.a.c("UpgradeStateMachine", new l(this, 26));
                            return true;
                        case 16777222:
                            byte[] bArr5 = new byte[8];
                            Z4.e.g(this.f26419g, 0, 4, bArr5);
                            Z4.e.g((int) this.f26421i.getValue(), 4, 4, bArr5);
                            c.l(cVar, 771, bArr5, 33554438);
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
                                    cVar.e(16777225, 5);
                                    cVar.g(bVar);
                                    return true;
                                default:
                                    return false;
                            }
                    }
                    break;
            }
        }

        @Override // H8.b
        public final void a() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class f extends a {
        public f() {
            super("UpdateState");
        }

        @Override // H8.b
        public final boolean c(Message message) {
            c cVar = c.this;
            c.h(cVar, message, this);
            int i10 = message.what;
            b bVar = cVar.f26395h;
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
                            cVar.e(16777225, 5);
                            cVar.g(bVar);
                            return true;
                        default:
                            return false;
                    }
                }
                if (cVar.f26401n != 1) {
                    c.l(cVar, 774, c.f26390y, 33554440);
                    return true;
                }
                I8.a.a("UpgradeStateMachine", "Background upgrade, just finish upgrading.");
                cVar.e(16777225, 0);
                cVar.g(bVar);
                return true;
            }
            p195o8.a aVar = (p195o8.a) message.obj;
            if (!c.j(cVar, aVar, 33554440)) {
                I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_COMMIT_CFM twice!!");
                return true;
            }
            byte[] bArr = aVar.f25661d;
            if (bArr.length != 1) {
                I8.a.f("UpgradeStateMachine", "The length of commit cfm data is not valid");
                cVar.e(16777225, 2);
                cVar.g(bVar);
                return true;
            }
            byte b3 = bArr[0];
            I8.a.c("UpgradeStateMachine", new p222q8.d(b3, 0));
            cVar.e(16777225, b3);
            cVar.g(bVar);
            return true;
        }

        @Override // H8.b
        public final void a() {
        }

        @Override // H8.b
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: UpgradeStateMachine.java */
    public class g extends a {
        public g() {
            super("ValidationState");
        }

        @Override // H8.b
        public final void b() {
            c.this.c(16777223);
        }

        @Override // H8.b
        public final boolean c(Message message) {
            c cVar = c.this;
            c.h(cVar, message, this);
            int i10 = message.what;
            f fVar = cVar.f26394g;
            d dVar = cVar.f26392d;
            b bVar = cVar.f26395h;
            if (i10 == 773) {
                p195o8.a aVar = (p195o8.a) message.obj;
                c.k(cVar, aVar);
                byte[] bArr = aVar.f25661d;
                if (bArr.length <= 0 || bArr[0] != 0) {
                    I8.a.f("UpgradeStateMachine", "The data of transfer complete ind is not valid " + E.c(bArr));
                    cVar.e(16777225, 2);
                    cVar.g(bVar);
                    return true;
                }
                int i11 = cVar.f26406s + 1;
                cVar.f26406s = i11;
                if (i11 < cVar.f26402o.b()) {
                    I8.a.c("UpgradeStateMachine", new p222q8.e(this, 0));
                    cVar.e(16777219, 0);
                    cVar.g(dVar);
                    return true;
                }
                I8.a.a("UpgradeStateMachine", "The transfer complete ind is received, goto upgrade.");
                cVar.d(16777224);
                cVar.g(fVar);
                return true;
            }
            if (i10 != 33540) {
                if (i10 == 16777223) {
                    c.l(cVar, 772, c.f26390y, 33554439);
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
                        cVar.e(16777225, 5);
                        cVar.g(bVar);
                        return true;
                    default:
                        return false;
                }
            }
            p195o8.a aVar2 = (p195o8.a) message.obj;
            if (!c.j(cVar, aVar2, 33554439)) {
                I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_IS_VALIDATION_DONE_CFM twice!!");
                return true;
            }
            byte[] bArr2 = aVar2.f25661d;
            if (bArr2.length < 3) {
                V9.T.i(new StringBuilder("Validation done cfm data length is "), bArr2.length, "UpgradeStateMachine");
                cVar.e(16777225, 2);
                cVar.g(bVar);
                return true;
            }
            byte b3 = bArr2[0];
            if (b3 == 0) {
                int i12 = cVar.f26406s + 1;
                cVar.f26406s = i12;
                if (i12 < cVar.f26402o.b()) {
                    I8.a.c("UpgradeStateMachine", new l(this, 27));
                    cVar.e(16777219, 0);
                    cVar.g(dVar);
                    return true;
                }
                I8.a.a("UpgradeStateMachine", "Validation is success, goto upgrade");
                cVar.d(16777224);
                cVar.g(fVar);
                return true;
            }
            if (b3 != 2) {
                p023b8.c.l(b3, "Validation failed validationDoneCfmStatus=", "UpgradeStateMachine");
                cVar.e(16777225, 1);
                cVar.g(bVar);
                return true;
            }
            int iN = Z4.e.n(bArr2, 1, 2, true);
            I8.a.l("UpgradeStateMachine", "Validation is processing, delay time = " + iN);
            long j10 = (long) iN;
            H8.c.HandlerC0023c handlerC0023c = cVar.f1361b;
            if (handlerC0023c == null) {
                return true;
            }
            handlerC0023c.sendMessageDelayed(Message.obtain(handlerC0023c, 16777223), j10);
            return true;
        }

        @Override // H8.b
        public final void a() {
        }
    }
}
