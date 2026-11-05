package com.oplus.melody.btsdk.protocol.commands;

import Ab.A0;
import Ab.C0378c0;
import B8.C0419a;
import U8.C0539b;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.oplus.melody.btsdk.api.data.EarphoneIdentity;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.util.C0879e;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.common.util.S;
import com.oplus.melody.common.util.Y;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import p072eb.J;

/* JADX INFO: compiled from: PollCommandManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HeadsetCoreService f22236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p337w8.b f22237b = w8.b.a.f33778a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p280s8.c f22238c = s8.c.a.f32710a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f22239d;

    public m(HeadsetCoreService headsetCoreService, Handler handler) {
        this.f22236a = headsetCoreService;
        this.f22239d = handler;
    }

    public static void F(p337w8.a aVar) {
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            J.b(iL, "Get remote protocol version failed. error code ", "PollCommandManager");
        } else if (bArr.length <= 1) {
            Q8.a.f("PollCommandManager", "The length of data is 1, not valid when receive protocol version.");
        } else {
            new String(bArr, 1, bArr.length - 1, Charset.defaultCharset());
        }
    }

    public static void J(p337w8.a aVar) {
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            J.b(iL, "Get remote Vendor ID failed. error code ", "PollCommandManager");
        } else if (bArr.length != 3) {
            Q8.a.f("PollCommandManager", "The length is not valid when receive remote vendor id.");
        } else {
            Q8.a.c("PollCommandManager", new j(p206n7.d.d(bArr, 1, 2, true), 1));
        }
    }

    public static String N(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        int length = bArr.length;
        while (length > 0 && bArr[length - 1] == 0) {
            length--;
        }
        return length == 0 ? "" : new String(bArr, 0, length, StandardCharsets.UTF_8);
    }

    public static void a(EarphoneIdentity earphoneIdentity, int i10, byte[] bArr) {
        switch (i10) {
            case 1:
                if (bArr.length >= 1) {
                    earphoneIdentity.setBrand(bArr[0] & 255);
                }
                break;
            case 2:
                earphoneIdentity.setLeftSn(N(bArr));
                break;
            case 3:
                earphoneIdentity.setRightSn(N(bArr));
                break;
            case 4:
                earphoneIdentity.setBoxSn(N(bArr));
                break;
            case 5:
                earphoneIdentity.setModel(N(bArr));
                break;
            case 6:
                earphoneIdentity.setProductDate(N(bArr));
                break;
            default:
                StringBuilder sbK = A0.k(i10, "fillEarphoneIdentityItem, unknown type=", ", length=");
                sbK.append(bArr.length);
                Q8.a.m("PollCommandManager", sbK.toString());
                break;
        }
    }

    public final boolean A(String str) {
        if (!this.f22238c.c(261, str)) {
            Q8.a.d("PollCommandManager", new F8.d(14), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 261, p337w8.b.f33776b));
        return true;
    }

    public final void B(String str) {
        if (!this.f22238c.c(297, str)) {
            Q8.a.d("PollCommandManager", new C9.g(19), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 297, p337w8.b.f33776b));
    }

    public final void C(String str) {
        if (!this.f22238c.c(268, str)) {
            Q8.a.d("PollCommandManager", new C0419a(17), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 268, new byte[]{3, 1}));
    }

    public final void D(String str) {
        if (!this.f22238c.c(284, str)) {
            Q8.a.d("PollCommandManager", new C0419a(21), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 284, p337w8.b.f33776b));
    }

    public final boolean E(String str) {
        if (!this.f22238c.c(263, str)) {
            Q8.a.d("PollCommandManager", new F8.d(20), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 263, p337w8.b.f33776b));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean G(String str, p337w8.a aVar) {
        int i10 = 1;
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            String strG = androidx.appcompat.widget.a.g(iL, "Get capability error code ");
            C0897y.a aVar2 = Q8.a.f5077a;
            C0897y.x("PollCommandManager", strG, null);
            return false;
        }
        if (bArr.length <= 1) {
            Q8.a.f("PollCommandManager", "The length of data is 1, not valid when receive remote capability.");
            return false;
        }
        androidx.collection.b bVar = new androidx.collection.b(0);
        int length = (bArr.length - 1) * 8;
        int[][] iArr = p133i8.a.f28901a;
        int iMin = Math.min(length, 69);
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < iMin) {
            int i14 = i12 + 1;
            if ((bArr[i14] & 255 & (i10 << i13)) != 0) {
                int[] iArr2 = p133i8.a.f28901a[i11];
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
        boolean z10 = i10;
        p280s8.c cVar = this.f22238c;
        Set<Integer> setPut = cVar.f32709a.put(str, Collections.unmodifiableSet(bVar));
        C0897y.a aVar3 = Q8.a.f5077a;
        if (C0897y.l()) {
            Q8.a.d("PollCommandManager", new C0378c0(13, setPut, bVar), str);
        }
        boolean zC = cVar.c(274, str);
        Handler handler = this.f22239d;
        handler.obtainMessage(37, zC ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(40, cVar.c(1032, str) ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(55, cVar.c(1048, str) ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(58, cVar.c(1052, str) ? 1 : 0, -1, str).sendToTarget();
        handler.obtainMessage(60, cVar.c(284, str) ? 1 : 0, -1, str).sendToTarget();
        return z10;
    }

    public final void H(String str, p337w8.a aVar) {
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            J.b(iL, "Get remote MTU failed. error code ", "PollCommandManager");
        } else {
            if (bArr.length != 3) {
                Q8.a.f("PollCommandManager", "The length is not valid when receive remote MTU.");
                return;
            }
            int iD = p206n7.d.d(bArr, 1, 2, true);
            Q8.a.d("PollCommandManager", new j(iD, 2), str);
            this.f22239d.obtainMessage(14, iD, -1, str).sendToTarget();
        }
    }

    public final void I(String str, p337w8.a aVar) {
        int i10;
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            J.b(iL, "Get remote product ID failed. error code ", "PollCommandManager");
            return;
        }
        if (bArr.length != 4) {
            Q8.a.f("PollCommandManager", "The length is not valid when receive remote product id.");
            return;
        }
        int iD = p206n7.d.d(bArr, 1, 3, true);
        switch (iD) {
            case 1048832:
            case 1048833:
            case 1048834:
                i10 = 394260;
                break;
            case 1049088:
            case 1049089:
            case 1049090:
                i10 = 395284;
                break;
            case 1081600:
            case 1081601:
            case 1081602:
                i10 = 427028;
                break;
            case 1081856:
            case 1081857:
            case 1081858:
                i10 = 428052;
                break;
            default:
                i10 = iD;
                break;
        }
        Handler handler = this.f22239d;
        handler.obtainMessage(22, i10, -1, str).sendToTarget();
        if (i10 != iD) {
            handler.obtainMessage(17, (iD & 255) + 1, -1, str).sendToTarget();
        }
    }

    public final void K(String str, p337w8.a aVar) {
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            J.b(iL, "Status is failed when receive remote version command. status = ", "PollCommandManager");
            return;
        }
        ArrayList arrayListM = e.m(1, bArr);
        if (arrayListM != null) {
            this.f22239d.obtainMessage(9, Pair.create(str, arrayListM)).sendToTarget();
        } else {
            Q8.a.f("PollCommandManager", "handleRecvRemoteVersion " + com.oplus.melody.common.util.J.c(bArr));
        }
    }

    public final void L(String str, p337w8.a aVar) {
        byte[] bArr = aVar.f33774d;
        int iL = e.l(bArr);
        if (iL != 0) {
            J.b(iL, "Status is not success when receive upgrade capability. status ", "PollCommandManager");
            return;
        }
        if (bArr.length <= 1) {
            Q8.a.f("PollCommandManager", "The length is not valid when receive upgrade capability.");
            return;
        }
        int i10 = bArr[1] & 255;
        if (i10 == 0 || bArr.length < (i10 * 2) + 2) {
            Q8.a.f("PollCommandManager", "Length is not valid when receive upgrade capability. data length = " + bArr.length + ", number = " + i10);
            return;
        }
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        int i12 = 2;
        for (int i13 = 0; i13 < i10; i13++) {
            arrayList.add(new p266r8.e(i12, bArr));
            i12 += 2;
        }
        Q8.a.a("PollCommandManager", "Receive upgrade information. ");
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            Q8.a.c("PollCommandManager", new p042cb.f((p266r8.e) obj, 4));
        }
        this.f22239d.obtainMessage(13, new Pair(str, arrayList)).sendToTarget();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 33181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void M(java.lang.String r28, p337w8.a r29) {
        /*
            Method dump skipped, instruction units count: 3318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.melody.btsdk.protocol.commands.m.M(java.lang.String, w8.a):void");
    }

    public final void O(String str) {
        String str2 = Build.MODEL;
        if (!this.f22238c.c(1055, str)) {
            Q8.a.d("PollCommandManager", new C0419a(23), str);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            Q8.a.f("PollCommandManager", "setDeviceBuildModel return false, model is empty!");
            return;
        }
        try {
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            byte[] bArr = new byte[length + 1];
            bArr[0] = (byte) length;
            System.arraycopy(bytes, 0, bArr, 1, length);
            this.f22236a.z0(str, this.f22237b.a(str, 1055, bArr));
        } catch (Exception e3) {
            Q8.a.h("PollCommandManager", "setDeviceBuildModel", e3);
        }
    }

    public final void b(String str) {
        if (!this.f22238c.c(302, str)) {
            Q8.a.d("PollCommandManager", new G8.a(7), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 302, p337w8.b.f33776b));
    }

    public final void c(String str) {
        if (!this.f22238c.c(293, str)) {
            Q8.a.d("PollCommandManager", new C0419a(15), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 293, p337w8.b.f33776b));
    }

    public final boolean d(String str) {
        if (!this.f22238c.c(290, str)) {
            Q8.a.d("PollCommandManager", new C0419a(18), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 290, p337w8.b.f33776b));
        return true;
    }

    public final boolean e(String str) {
        if (!this.f22238c.c(262, str)) {
            Q8.a.d("PollCommandManager", new C0419a(19), str);
            return false;
        }
        Q8.a.d("PollCommandManager", new C9.g(18), str);
        this.f22236a.z0(str, this.f22237b.a(str, 262, p337w8.b.f33776b));
        return true;
    }

    public final boolean f(String str) {
        if (!this.f22238c.c(276, str)) {
            Q8.a.d("PollCommandManager", new C9.g(10), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 276, p337w8.b.f33776b));
        return true;
    }

    public final boolean g(String str) {
        if (!this.f22238c.c(271, str)) {
            Q8.a.d("PollCommandManager", new G8.a(11), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 271, p337w8.b.f33776b));
        return true;
    }

    public final void h(String str) {
        if (!this.f22238c.c(268, str)) {
            Q8.a.d("PollCommandManager", new G8.a(12), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 268, new byte[]{1, 1}));
    }

    public final void i(String str) {
        if (!this.f22238c.c(267, str)) {
            Q8.a.d("PollCommandManager", new C9.g(20), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 267, p337w8.b.f33776b));
    }

    public final void j(String str, byte[] bArr) {
        if (!this.f22238c.c(280, str)) {
            Q8.a.d("PollCommandManager", new F8.d(21), str);
            return;
        }
        if (bArr.length == 0) {
            Q8.a.g("PollCommandManager", "getEarRestoreData, dataIds is null or 0, Command " + Integer.toHexString(280), str);
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 1);
        byteBufferAllocate.put((byte) bArr.length);
        for (byte b10 : bArr) {
            byteBufferAllocate.put(b10);
        }
        this.f22236a.z0(str, this.f22237b.a(str, 280, byteBufferAllocate.array()));
    }

    public final boolean k(String str) {
        if (!this.f22238c.c(286, str)) {
            Q8.a.d("PollCommandManager", new C9.g(22), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 286, p337w8.b.f33776b));
        return true;
    }

    public final boolean l(String str) {
        if (!this.f22238c.c(289, str)) {
            Q8.a.d("PollCommandManager", new G8.a(8), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 289, p337w8.b.f33776b));
        return true;
    }

    public final void m(String str) {
        WhitelistConfigDTO.Function function;
        IntBuffer intBufferAllocate = IntBuffer.allocate(32);
        intBufferAllocate.put(5);
        WhitelistConfigDTO whitelistConfigDTOA = p236p8.a.C0313a.f31524a.a(str);
        p280s8.c cVar = this.f22238c;
        if (whitelistConfigDTOA != null && (function = whitelistConfigDTOA.getFunction()) != null) {
            if (Y.i(whitelistConfigDTOA)) {
                intBufferAllocate.put(4);
            }
            if (Y.e(function.getHearingEnhancement(), false) || Y.e(function.getHearingEnhancementNew(), false)) {
                intBufferAllocate.put(11);
            }
            if (Y.e(function.getPersonalNoise(), false) || (function.getPersonalNoiseCompat() != null && Y.e(function.getPersonalNoiseCompat().getPersonalNoise(), false))) {
                intBufferAllocate.put(12);
            }
            if (Y.e(function.getClickTakePic(), false) || Y.e(function.getClickTakePicNew(), false)) {
                intBufferAllocate.put(13);
            }
            if (function.getZenMode() > 0) {
                intBufferAllocate.put(15);
            }
            int multiDevicesConnect = function.getMultiDevicesConnect();
            if (multiDevicesConnect == 1 || multiDevicesConnect == 2) {
                intBufferAllocate.put(17);
            }
            if (Y.e(function.getVocalEnhance(), false)) {
                intBufferAllocate.put(9);
            }
            if (Y.e(function.getHeadSetSoundRecord(), false)) {
                intBufferAllocate.put(19);
            }
            int highToneQuality = function.getHighToneQuality();
            if (highToneQuality == 1 || highToneQuality == 2) {
                intBufferAllocate.put(24);
            }
            if (Y.e(function.getLongPowerMode(), false)) {
                intBufferAllocate.put(23);
            }
            if (Y.e(function.getSmartCall(), false)) {
                intBufferAllocate.put(21);
            }
            if (Y.e(function.getDeviceLostRemind(), false)) {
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
            if (Y.e(function.getGameMode(), false) || function.getGameModeList() != null) {
                intBufferAllocate.put(6);
            }
            if (function.getSpatialTypes() != null) {
                intBufferAllocate.put(27);
            }
            if (Y.e(function.getBassEngineSupport(), false)) {
                intBufferAllocate.put(29);
            }
            if (Y.e(function.getControlAutoVolumeSupport(), false)) {
                intBufferAllocate.put(28);
            }
            if (Y.e(function.getCollectLogs(), false)) {
                intBufferAllocate.put(30);
            }
            if (!C0879e.a(function.getGameEqPkgList())) {
                intBufferAllocate.put(33);
            }
            if (C0539b.f()) {
                intBufferAllocate.put(31);
            }
            int spineHealth = whitelistConfigDTOA.getFunction().getSpineHealth();
            if (spineHealth == 1 || spineHealth == 2) {
                intBufferAllocate.put(34);
                intBufferAllocate.put(35);
                intBufferAllocate.put(36);
                if (whitelistConfigDTOA.getFunction().getSpineHealth() == 2) {
                    intBufferAllocate.put(60);
                }
            }
            if (!C0879e.a(function.getGameSoundList()) || cVar.c(1059, str)) {
                intBufferAllocate.put(39);
                intBufferAllocate.put(40);
            }
            if (Y.e(function.getAdaptiveVolume(), false)) {
                intBufferAllocate.put(48);
            }
            if (Y.e(function.getAdaptiveEar(), false)) {
                intBufferAllocate.put(49);
            }
            if (Y.e(function.getSpeechPerception(), false)) {
                intBufferAllocate.put(50);
            }
            if (Y.e(function.getMeetingAssistant(), false)) {
                intBufferAllocate.put(52);
            }
            if (Y.e(function.getLongPressVolume(), false)) {
                intBufferAllocate.put(53);
            }
            if (Y.e(function.getSwiftPair(), false)) {
                intBufferAllocate.put(55);
            }
            if (Y.e(function.getHearingOptimize(), false)) {
                intBufferAllocate.put(56);
            }
            if (Y.e(function.getIncomingCallControl(), false)) {
                intBufferAllocate.put(57);
            }
            if (Y.e(function.getHeadMotion(), false)) {
                intBufferAllocate.put(59);
            }
            int gmnVoiceAssist = function.getGmnVoiceAssist();
            if (gmnVoiceAssist == 1 || gmnVoiceAssist == 2) {
                intBufferAllocate.put(61);
            }
            if (Y.e(function.getSleepDetection(), false)) {
                intBufferAllocate.put(58);
            }
        }
        intBufferAllocate.flip();
        int iLimit = intBufferAllocate.limit();
        int[] iArr = new int[iLimit];
        intBufferAllocate.get(iArr);
        Q8.a.c("PollCommandManager", new C0378c0(12, iArr, str));
        if (!cVar.c(269, str)) {
            Q8.a.d("PollCommandManager", new G8.a(14), str);
            return;
        }
        if (iLimit == 0) {
            Q8.a.b("PollCommandManager", "request feature is null", str);
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit + 1);
        byteBufferAllocate.put((byte) (iLimit & 255));
        for (int i10 = 0; i10 < iLimit; i10++) {
            byteBufferAllocate.put((byte) (iArr[i10] & 255));
        }
        this.f22236a.z0(str, this.f22237b.a(str, 269, byteBufferAllocate.array()));
    }

    public final boolean n(String str) {
        if (!this.f22238c.c(285, str)) {
            Q8.a.d("PollCommandManager", new C9.g(14), str);
            return false;
        }
        Q8.a.c("PollCommandManager", new F8.d(17));
        this.f22236a.z0(str, this.f22237b.a(str, 285, p337w8.b.f33776b));
        return true;
    }

    public final boolean o(String str) {
        if (!this.f22238c.c(299, str)) {
            Q8.a.d("PollCommandManager", new C0419a(14), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 299, p337w8.b.f33776b));
        return true;
    }

    public final void p(String str) {
        if (!this.f22238c.c(298, str)) {
            Q8.a.d("PollCommandManager", new C0419a(22), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 298, p337w8.b.f33776b));
    }

    public final boolean q(String str) {
        if (!this.f22238c.c(277, str)) {
            Q8.a.d("PollCommandManager", new C9.g(16), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 277, p337w8.b.f33776b));
        return true;
    }

    public final boolean r(String str) {
        if (!this.f22238c.c(291, str)) {
            Q8.a.d("PollCommandManager", new G8.a(10), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 291, p337w8.b.f33776b));
        return true;
    }

    public final void s(String str) {
        if (!this.f22238c.c(268, str)) {
            Q8.a.d("PollCommandManager", new G8.a(16), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 268, new byte[]{4, 1}));
    }

    public final boolean t(int i10, String str) {
        if (!this.f22238c.c(i10, str)) {
            Q8.a.d("PollCommandManager", new A9.l(i10, 20), str);
            return false;
        }
        p337w8.b bVar = this.f22237b;
        ArrayList arrayList = new ArrayList();
        if (!S.u(C0885k.f22410a)) {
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
        Q8.a.c("PollCommandManager", new C0873a(bArr, 1));
        this.f22236a.z0(str, bVar.a(str, i10, bArr));
        return true;
    }

    public final boolean u(String str) {
        if (!this.f22238c.c(310, str)) {
            Q8.a.d("PollCommandManager", new G8.a(18), str);
            return false;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 310, p337w8.b.f33776b));
        Q8.a.d("PollCommandManager", new C9.g(23), str);
        return true;
    }

    public final void v(String str) {
        int longPressType;
        if (!this.f22238c.c(268, str)) {
            Q8.a.d("PollCommandManager", new F8.d(22), str);
            return;
        }
        WhitelistConfigDTO whitelistConfigDTOA = p236p8.a.C0313a.f31524a.a(str);
        if (whitelistConfigDTOA == null || whitelistConfigDTOA.getFunction() == null) {
            C0897y.h("PollCommandManager", "onRecvPacket config or funtion is null!");
            longPressType = 0;
        } else {
            longPressType = whitelistConfigDTOA.getFunction().getLongPressType();
        }
        HeadsetCoreService headsetCoreService = this.f22236a;
        p337w8.b bVar = this.f22237b;
        if (longPressType == 0) {
            headsetCoreService.z0(str, bVar.a(str, 268, new byte[]{2, 1}));
            return;
        }
        p337w8.a aVarA = bVar.a(str, 268, new byte[]{2, 3});
        p337w8.a aVarA2 = bVar.a(str, 268, new byte[]{2, 4});
        headsetCoreService.z0(str, aVarA);
        headsetCoreService.z0(str, aVarA2);
    }

    public final void w(String str) {
        if (!this.f22238c.c(256, str)) {
            Q8.a.d("PollCommandManager", new C9.g(17), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 256, p337w8.b.f33776b));
    }

    public final void x(String str) {
        if (!this.f22238c.c(257, str)) {
            Q8.a.d("PollCommandManager", new C9.g(21), str);
            return;
        }
        byte[] bArr = new byte[2];
        p206n7.d.b(512, 0, 2, bArr);
        this.f22236a.z0(str, this.f22237b.a(str, 257, bArr));
    }

    public final void y(String str) {
        if (!this.f22238c.c(259, str)) {
            Q8.a.d("PollCommandManager", new G8.a(17), str);
            return;
        }
        this.f22236a.z0(str, this.f22237b.a(str, 259, p337w8.b.f33776b));
    }

    public final void z(String str) {
        if (!this.f22238c.c(258, str)) {
            Q8.a.n("PollCommandManager", "getRemoteVID UNSUPPORTED cmd=0x" + Integer.toHexString(258), str);
            return;
        }
        byte[] bArr = new byte[2];
        int i10 = S.u(C0885k.f22410a) ? 65535 : 1946;
        C0897y.a aVar = Q8.a.f5077a;
        if (C0897y.l()) {
            Q8.a.a("PollCommandManager", "getRemoteVID my vid:" + Integer.toHexString(i10));
        }
        p206n7.d.b(i10, 0, 2, bArr);
        this.f22236a.z0(str, this.f22237b.a(str, 258, bArr));
    }
}
