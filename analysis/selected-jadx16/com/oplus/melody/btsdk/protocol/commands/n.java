package com.oplus.melody.btsdk.protocol.commands;

import A9.A;
import B9.D;
import M8.C0403c;
import V9.S;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.oplus.melody.app.discovery.J;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.util.C0736j;
import com.oplus.melody.common.util.K;
import com.oplus.melody.common.util.T;
import com.oplus.melody.common.util.u;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: PollCommandManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HeadsetCoreService f18494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p195o8.b f18495b = o8.b.a.f25665a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p142k8.c f18496c = k8.c.a.f24495a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f18497d;

    public n(HeadsetCoreService headsetCoreService, Handler handler) {
        this.f18494a = headsetCoreService;
        this.f18497d = handler;
    }

    public final void A(String str) {
        if (!this.f18496c.c(284, str)) {
            I8.a.d("PollCommandManager", new h(0), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 284, p195o8.b.f25663b));
    }

    public final boolean B(String str) {
        if (!this.f18496c.c(263, str)) {
            I8.a.d("PollCommandManager", new Ab.c(26), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 263, p195o8.b.f25663b));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(String str, p195o8.a aVar) {
        int i10 = 1;
        byte[] bArr = aVar.f25661d;
        int iJ = c.j(bArr);
        if (iJ != 0) {
            String strD = S.d(iJ, "Get capability error code ");
            u.a aVar2 = I8.a.f1526a;
            u.w("PollCommandManager", strD, null);
            return false;
        }
        if (bArr.length <= 1) {
            I8.a.f("PollCommandManager", "The length of data is 1, not valid when receive remote capability.");
            return false;
        }
        androidx.collection.b bVar = new androidx.collection.b(0);
        int length = (bArr.length - 1) * 8;
        int[][] iArr = p008a8.a.f6466a;
        int iMin = Math.min(length, 67);
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < iMin) {
            int i14 = i12 + 1;
            if ((bArr[i14] & 255 & (i10 << i13)) != 0) {
                int[] iArr2 = p008a8.a.f6466a[i11];
                int length2 = iArr2.length;
                int i15 = 0;
                while (i15 < length2) {
                    int i16 = iArr2[i15];
                    Integer.toHexString(i16);
                    bVar.add(Integer.valueOf(i16));
                    i15++;
                    i10 = i10;
                }
            }
            int i17 = i10;
            i13++;
            if (i13 == 8) {
                i13 = 0;
                i12 = i14;
            }
            i11++;
            i10 = i17;
        }
        boolean z6 = i10;
        p142k8.c cVar = this.f18496c;
        Set<Integer> setPut = cVar.f24494a.put(str, Collections.unmodifiableSet(bVar));
        u.a aVar3 = I8.a.f1526a;
        if (u.l()) {
            I8.a.d("PollCommandManager", new A(15, setPut, bVar), str);
        }
        boolean zC = cVar.c(274, str);
        Handler handler = this.f18497d;
        handler.obtainMessage(37, zC ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(40, cVar.c(1032, str) ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(55, cVar.c(1048, str) ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(58, cVar.c(1052, str) ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(60, cVar.c(284, str) ? 1 : 0, -1, str).sendToTarget();
        return z6;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void D(java.lang.String r29, p195o8.a r30) {
        /*
            Method dump skipped, instruction units count: 3466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.melody.btsdk.protocol.commands.n.D(java.lang.String, o8.a):void");
    }

    public final void E(String str) {
        String str2 = Build.MODEL;
        if (!this.f18496c.c(1055, str)) {
            I8.a.d("PollCommandManager", new h(2), str);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            I8.a.f("PollCommandManager", "setDeviceBuildModel return false, model is empty!");
            return;
        }
        try {
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            byte[] bArr = new byte[length + 1];
            bArr[0] = (byte) length;
            System.arraycopy(bytes, 0, bArr, 1, length);
            this.f18494a.u0(str, this.f18495b.a(str, 1055, bArr));
        } catch (Exception e5) {
            I8.a.h("PollCommandManager", "setDeviceBuildModel", e5);
        }
    }

    public final void a(String str) {
        if (!this.f18496c.c(302, str)) {
            I8.a.d("PollCommandManager", new j(1), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 302, p195o8.b.f25663b));
    }

    public final void b(String str) {
        if (!this.f18496c.c(293, str)) {
            I8.a.d("PollCommandManager", new D(20), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 293, p195o8.b.f25663b));
    }

    public final boolean c(String str) {
        if (!this.f18496c.c(290, str)) {
            I8.a.d("PollCommandManager", new Ab.c(24), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 290, p195o8.b.f25663b));
        return true;
    }

    public final boolean d(String str) {
        if (!this.f18496c.c(262, str)) {
            I8.a.d("PollCommandManager", new Ab.c(25), str);
            return false;
        }
        I8.a.d("PollCommandManager", new Ab.a(25), str);
        this.f18494a.u0(str, this.f18495b.a(str, 262, p195o8.b.f25663b));
        return true;
    }

    public final boolean e(String str) {
        if (!this.f18496c.c(276, str)) {
            I8.a.d("PollCommandManager", new h(3), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 276, p195o8.b.f25663b));
        return true;
    }

    public final boolean f(String str) {
        if (!this.f18496c.c(271, str)) {
            I8.a.d("PollCommandManager", new Ab.c(22), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 271, p195o8.b.f25663b));
        return true;
    }

    public final void g(String str) {
        if (!this.f18496c.c(268, str)) {
            I8.a.d("PollCommandManager", new Ab.a(22), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 268, new byte[]{1, 1}));
    }

    public final void h(String str, byte[] bArr) {
        if (!this.f18496c.c(280, str)) {
            I8.a.d("PollCommandManager", new h(1), str);
            return;
        }
        if (bArr.length == 0) {
            I8.a.g("PollCommandManager", "getEarRestoreData, dataIds is null or 0, Command " + Integer.toHexString(280), str);
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 1);
        byteBufferAllocate.put((byte) bArr.length);
        for (byte b3 : bArr) {
            byteBufferAllocate.put(b3);
        }
        this.f18494a.u0(str, this.f18495b.a(str, 280, byteBufferAllocate.array()));
    }

    public final boolean i(String str) {
        if (!this.f18496c.c(286, str)) {
            I8.a.d("PollCommandManager", new Ab.c(29), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 286, p195o8.b.f25663b));
        return true;
    }

    public final boolean j(String str) {
        if (!this.f18496c.c(289, str)) {
            I8.a.d("PollCommandManager", new Ab.c(19), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 289, p195o8.b.f25663b));
        return true;
    }

    public final void k(String str) {
        WhitelistConfigDTO.Function function;
        IntBuffer intBufferAllocate = IntBuffer.allocate(32);
        intBufferAllocate.put(5);
        WhitelistConfigDTO whitelistConfigDTOA = p105h8.a.C0241a.f23165a.a(str);
        p142k8.c cVar = this.f18496c;
        if (whitelistConfigDTOA != null && (function = whitelistConfigDTOA.getFunction()) != null) {
            if (T.h(whitelistConfigDTOA)) {
                intBufferAllocate.put(4);
            }
            if (T.e(function.getHearingEnhancement(), false) || T.e(function.getHearingEnhancementNew(), false)) {
                intBufferAllocate.put(11);
            }
            if (T.e(function.getPersonalNoise(), false) || (function.getPersonalNoiseCompat() != null && T.e(function.getPersonalNoiseCompat().getPersonalNoise(), false))) {
                intBufferAllocate.put(12);
            }
            if (T.e(function.getClickTakePic(), false) || T.e(function.getClickTakePicNew(), false)) {
                intBufferAllocate.put(13);
            }
            if (function.getZenMode() > 0) {
                intBufferAllocate.put(15);
            }
            int multiDevicesConnect = function.getMultiDevicesConnect();
            if (multiDevicesConnect == 1 || multiDevicesConnect == 2) {
                intBufferAllocate.put(17);
            }
            if (T.e(function.getVocalEnhance(), false)) {
                intBufferAllocate.put(9);
            }
            if (T.e(function.getHeadSetSoundRecord(), false)) {
                intBufferAllocate.put(19);
            }
            int highToneQuality = function.getHighToneQuality();
            if (highToneQuality == 1 || highToneQuality == 2) {
                intBufferAllocate.put(24);
            }
            if (T.e(function.getLongPowerMode(), false)) {
                intBufferAllocate.put(23);
            }
            if (T.e(function.getSmartCall(), false)) {
                intBufferAllocate.put(21);
            }
            if (T.e(function.getDeviceLostRemind(), false)) {
                intBufferAllocate.put(22);
            }
            int voiceWake = function.getVoiceWake();
            if (voiceWake == 1 || voiceWake == 3) {
                intBufferAllocate.put(20);
            }
            int voiceCommand = function.getVoiceCommand();
            if (voiceCommand == 1 || voiceCommand == 2) {
                intBufferAllocate.put(25);
            }
            if (T.e(function.getGameMode(), false) || function.getGameModeList() != null) {
                intBufferAllocate.put(6);
            }
            if (function.getSpatialTypes() != null) {
                intBufferAllocate.put(27);
            }
            if (T.e(function.getBassEngineSupport(), false)) {
                intBufferAllocate.put(29);
            }
            if (T.e(function.getControlAutoVolumeSupport(), false)) {
                intBufferAllocate.put(28);
            }
            if (T.e(function.getCollectLogs(), false)) {
                intBufferAllocate.put(30);
            }
            if (!p262t4.d.t(function.getGameEqPkgList())) {
                intBufferAllocate.put(33);
            }
            if (C0403c.d()) {
                intBufferAllocate.put(31);
            }
            if (T.e(function.getSpineHealth(), false)) {
                intBufferAllocate.put(34);
                intBufferAllocate.put(35);
                intBufferAllocate.put(36);
            }
            if (!p262t4.d.t(function.getGameSoundList()) || cVar.c(1059, str)) {
                intBufferAllocate.put(39);
                intBufferAllocate.put(40);
            }
            if (T.e(function.getAdaptiveVolume(), false)) {
                intBufferAllocate.put(48);
            }
            if (T.e(function.getAdaptiveEar(), false)) {
                intBufferAllocate.put(49);
            }
            if (T.e(function.getSpeechPerception(), false)) {
                intBufferAllocate.put(50);
            }
            if (T.e(function.getMeetingAssistant(), false)) {
                intBufferAllocate.put(52);
            }
            if (T.e(function.getLongPressVolume(), false)) {
                intBufferAllocate.put(53);
            }
            if (T.e(function.getSwiftPair(), false)) {
                intBufferAllocate.put(55);
            }
            if (T.e(function.getHearingOptimize(), false)) {
                intBufferAllocate.put(56);
            }
            if (T.e(function.getIncomingCallControl(), false)) {
                intBufferAllocate.put(57);
            }
            if (T.e(function.getHeadMotion(), false)) {
                intBufferAllocate.put(59);
            }
            if (T.e(function.getSleepDetection(), false)) {
                intBufferAllocate.put(58);
            }
        }
        intBufferAllocate.flip();
        int iLimit = intBufferAllocate.limit();
        int[] iArr = new int[iLimit];
        intBufferAllocate.get(iArr);
        I8.a.c("PollCommandManager", new A(14, iArr, str));
        if (!cVar.c(269, str)) {
            I8.a.d("PollCommandManager", new Ab.a(24), str);
            return;
        }
        if (iLimit == 0) {
            I8.a.b("PollCommandManager", "request feature is null", str);
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit + 1);
        byteBufferAllocate.put((byte) (iLimit & 255));
        for (int i10 = 0; i10 < iLimit; i10++) {
            byteBufferAllocate.put((byte) (iArr[i10] & 255));
        }
        this.f18494a.u0(str, this.f18495b.a(str, 269, byteBufferAllocate.array()));
    }

    public final boolean l(String str) {
        if (!this.f18496c.c(285, str)) {
            I8.a.d("PollCommandManager", new Ab.a(21), str);
            return false;
        }
        I8.a.c("PollCommandManager", new D(25));
        this.f18494a.u0(str, this.f18495b.a(str, 285, p195o8.b.f25663b));
        return true;
    }

    public final boolean m(String str) {
        if (!this.f18496c.c(299, str)) {
            I8.a.d("PollCommandManager", new Ab.c(18), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 299, p195o8.b.f25663b));
        return true;
    }

    public final void n(String str) {
        if (!this.f18496c.c(298, str)) {
            I8.a.d("PollCommandManager", new Ab.a(29), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 298, p195o8.b.f25663b));
    }

    public final boolean o(String str) {
        if (!this.f18496c.c(277, str)) {
            I8.a.d("PollCommandManager", new Ab.c(23), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 277, p195o8.b.f25663b));
        return true;
    }

    public final boolean p(String str) {
        if (!this.f18496c.c(291, str)) {
            I8.a.d("PollCommandManager", new Ab.a(19), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 291, p195o8.b.f25663b));
        return true;
    }

    public final void q(String str) {
        if (!this.f18496c.c(268, str)) {
            I8.a.d("PollCommandManager", new Ab.c(28), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 268, new byte[]{4, 1}));
    }

    public final boolean r(int i10, String str) {
        if (!this.f18496c.c(i10, str)) {
            I8.a.d("PollCommandManager", new J(i10, 3), str);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (!K.t(C0736j.f18650a)) {
            arrayList.add(Byte.valueOf((byte) 2));
        }
        arrayList.add(Byte.valueOf((byte) 3));
        arrayList.add(Byte.valueOf((byte) 1));
        int size = arrayList.size();
        int i11 = size + 1;
        byte[] bArr = new byte[i11];
        bArr[0] = (byte) (size & 255);
        for (int i12 = 1; i12 < i11; i12++) {
            bArr[i12] = ((Byte) arrayList.get(i12 - 1)).byteValue();
        }
        I8.a.c("PollCommandManager", new a(bArr, 1));
        this.f18494a.u0(str, this.f18495b.a(str, i10, bArr));
        return true;
    }

    public final void s(String str) {
        int longPressType = 0;
        if (!this.f18496c.c(268, str)) {
            I8.a.d("PollCommandManager", new m(0), str);
            return;
        }
        WhitelistConfigDTO whitelistConfigDTOA = p105h8.a.C0241a.f23165a.a(str);
        if (whitelistConfigDTOA == null || whitelistConfigDTOA.getFunction() == null) {
            u.h("PollCommandManager", "onRecvPacket config or funtion is null!");
        } else {
            longPressType = whitelistConfigDTOA.getFunction().getLongPressType();
        }
        HeadsetCoreService headsetCoreService = this.f18494a;
        p195o8.b bVar = this.f18495b;
        if (longPressType == 0) {
            headsetCoreService.u0(str, bVar.a(str, 268, new byte[]{2, 1}));
            return;
        }
        p195o8.a aVarA = bVar.a(str, 268, new byte[]{2, 3});
        p195o8.a aVarA2 = bVar.a(str, 268, new byte[]{2, 4});
        headsetCoreService.u0(str, aVarA);
        headsetCoreService.u0(str, aVarA2);
    }

    public final void t(String str) {
        if (!this.f18496c.c(256, str)) {
            I8.a.d("PollCommandManager", new D(28), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 256, p195o8.b.f25663b));
    }

    public final void u(String str) {
        if (!this.f18496c.c(257, str)) {
            I8.a.d("PollCommandManager", new Ab.a(28), str);
            return;
        }
        byte[] bArr = new byte[2];
        Z4.e.g(512, 0, 2, bArr);
        this.f18494a.u0(str, this.f18495b.a(str, 257, bArr));
    }

    public final void v(String str) {
        if (!this.f18496c.c(259, str)) {
            I8.a.d("PollCommandManager", new j(0), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 259, p195o8.b.f25663b));
    }

    public final void w(String str) {
        int i10;
        if (!this.f18496c.c(258, str)) {
            I8.a.m("PollCommandManager", "getRemoteVID UNSUPPORTED cmd=0x" + Integer.toHexString(258), str);
            return;
        }
        byte[] bArr = new byte[2];
        if (K.w(C0736j.f18650a)) {
            i10 = 2047;
        } else {
            i10 = K.t(C0736j.f18650a) ? 65535 : 1946;
        }
        u.a aVar = I8.a.f1526a;
        if (u.l()) {
            I8.a.a("PollCommandManager", "getRemoteVID my vid:" + Integer.toHexString(i10));
        }
        Z4.e.g(i10, 0, 2, bArr);
        this.f18494a.u0(str, this.f18495b.a(str, 258, bArr));
    }

    public final boolean x(String str) {
        if (!this.f18496c.c(261, str)) {
            I8.a.d("PollCommandManager", new D(21), str);
            return false;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 261, p195o8.b.f25663b));
        return true;
    }

    public final void y(String str) {
        if (!this.f18496c.c(297, str)) {
            I8.a.d("PollCommandManager", new Ab.a(26), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 297, p195o8.b.f25663b));
    }

    public final void z(String str) {
        if (!this.f18496c.c(268, str)) {
            I8.a.d("PollCommandManager", new D(24), str);
            return;
        }
        this.f18494a.u0(str, this.f18495b.a(str, 268, new byte[]{3, 1}));
    }
}
