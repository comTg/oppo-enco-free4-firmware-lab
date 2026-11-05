package com.oplus.melody.btsdk.protocol.commands;

import B9.D;
import V9.T;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.widget.ListPopupWindow;
import com.oplus.melody.app.discovery.J;
import com.oplus.melody.btsdk.api.data.CompactnessDetectionInfo;
import com.oplus.melody.btsdk.api.data.CurrentNoiseModeInfo;
import com.oplus.melody.btsdk.api.data.DeviceInfo;
import com.oplus.melody.btsdk.api.data.DiagnosisJsonDataInfo;
import com.oplus.melody.btsdk.api.data.HandheldDeviceInfo;
import com.oplus.melody.btsdk.api.data.HeadMotionTryResult;
import com.oplus.melody.btsdk.api.data.HearingEnhancementEarScanResult;
import com.oplus.melody.btsdk.api.data.IntelligentNoiseModeInfo;
import com.oplus.melody.btsdk.api.data.MultiConnectInformations;
import com.oplus.melody.btsdk.api.data.NoiseReductionInfo;
import com.oplus.melody.btsdk.api.data.OneshotStateInfo;
import com.oplus.melody.btsdk.api.data.PersonalizedNoiseReductionResult;
import com.oplus.melody.btsdk.api.data.TriangleInfo;
import com.oplus.melody.btsdk.api.manager.DeviceInfoManager;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.btsdk.protocol.commands.history.ConnectDevice;
import com.oplus.melody.btsdk.protocol.commands.history.ConnectDevicesInfo;
import com.oplus.melody.common.util.C0744s;
import com.oplus.melody.common.util.E;
import com.oplus.melody.common.util.u;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: NotificationCommandManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f18478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HeadsetCoreService f18479b;
    public long f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p195o8.b f18480c = o8.b.a.f25665a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p142k8.c f18481d = k8.c.a.f24495a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap<String, Set<Integer>> f18482e = new ConcurrentHashMap<>();

    public f(HeadsetCoreService headsetCoreService, Handler handler) {
        this.f18479b = headsetCoreService;
        this.f18478a = handler;
    }

    public final void a(String str) {
        this.f18479b.u0(str, this.f18480c.a(str, 512, p195o8.b.f25663b));
        this.f = System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0413  */
    /* JADX WARN: Code duplicated, block: B:247:0x0593  */
    /* JADX WARN: Code duplicated, block: B:248:0x059a  */
    /* JADX WARN: Code duplicated, block: B:260:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:262:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.oplus.melody.btsdk.protocol.commands.f] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29 */
    @SuppressLint({"SwitchIntDef"})
    public final void b(String str, int i10, byte[] bArr, p195o8.a aVar) {
        UserInteractionEventInfo userInteractionEventInfo;
        byte b3;
        int i11;
        ConnectDevicesInfo connectDevicesInfo;
        int i12;
        ?? r10;
        byte[] bArr2;
        byte[] bytes;
        HeadMotionTryResult headMotionTryResult;
        ArrayList arrayList;
        byte b10;
        byte b11;
        PersonalizedNoiseReductionResult personalizedNoiseReductionResult;
        byte b12 = bArr[i10];
        int i13 = i10 + 1;
        I8.a.c("NotificationCommandManager", new p026bb.j(b12, 6));
        boolean z6 = true;
        int i14 = 6;
        int iN = -1;
        Handler handler = this.f18478a;
        switch (b12) {
            case -15:
                if (bArr.length > i13) {
                    if (bArr.length < i10 + 6) {
                        T.i(new StringBuilder("Length is not valid when receive user interaction event info, length = "), bArr.length, "CommandUtil");
                    } else {
                        userInteractionEventInfo = new UserInteractionEventInfo(i13, bArr);
                    }
                    if (userInteractionEventInfo == null) {
                        handler.obtainMessage(19, new Pair(str, userInteractionEventInfo)).sendToTarget();
                    } else {
                        I8.a.f("NotificationCommandManager", "parse user interaction event info error. eventInfo is null");
                    }
                } else {
                    I8.a.a("CommandUtil", "The length of data is not valid when parse user interaction info");
                }
                userInteractionEventInfo = null;
                if (userInteractionEventInfo == null) {
                    handler.obtainMessage(19, new Pair(str, userInteractionEventInfo)).sendToTarget();
                } else {
                    I8.a.f("NotificationCommandManager", "parse user interaction event info error. eventInfo is null");
                }
                break;
            case -14:
                if (bArr.length > i13) {
                    int i15 = i10 + 2;
                    int i16 = bArr[i13] & 255;
                    if (i16 > 0) {
                        ArrayList arrayList2 = new ArrayList(i16);
                        int i17 = 0;
                        while (true) {
                            if (i17 >= i16) {
                                b3 = b12;
                                i11 = 0;
                                ConnectDevicesInfo connectDevicesInfo2 = new ConnectDevicesInfo();
                                try {
                                    connectDevicesInfo2.setList(arrayList2);
                                    connectDevicesInfo2.setAddress(str);
                                    connectDevicesInfo = connectDevicesInfo2;
                                } catch (Exception e5) {
                                    e = e5;
                                    connectDevicesInfo = connectDevicesInfo2;
                                    I8.a.f("CommandUtil", "parseConnectDevicesInfo throws Exception: " + e);
                                }
                                if (connectDevicesInfo == null) {
                                    I8.a.f("NotificationCommandManager", "parse earphone connect devices info event error. status value is -1");
                                    i12 = 1;
                                } else {
                                    handler.obtainMessage(39, connectDevicesInfo).sendToTarget();
                                    i12 = i11;
                                }
                                d(i12, b3, null, str, aVar);
                            } else {
                                int i18 = i15 + 6;
                                try {
                                    if (i18 > bArr.length) {
                                        I8.a.f("CommandUtil", "parseConnectDevicesInfo addr error i:" + i17 + " offset:" + i15 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                    } else {
                                        try {
                                            int i19 = i16;
                                            String strD = E.d(bArr, i15, i14, true, ":");
                                            int i20 = i15 + 8;
                                            int i21 = i14;
                                            if (i20 <= bArr.length) {
                                                int iN2 = Z4.e.n(bArr, i18, 2, true);
                                                int i22 = i15 + 9;
                                                if (i22 > bArr.length) {
                                                    I8.a.f("CommandUtil", "parseConnectDevicesInfo nameLen error i:" + i17 + " offset:" + i20 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                                } else {
                                                    int iN3 = Z4.e.n(bArr, i20, 1, true);
                                                    i15 = i22 + iN3;
                                                    b3 = b12;
                                                    try {
                                                        if (i15 > bArr.length) {
                                                            I8.a.f("CommandUtil", "parseConnectDevicesInfo name error i:" + i17 + " offset:" + i22 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                                            break;
                                                        } else {
                                                            byte[] bArr3 = new byte[iN3];
                                                            i11 = 0;
                                                            try {
                                                                System.arraycopy(bArr, i22, bArr3, 0, iN3);
                                                                arrayList2.add(new ConnectDevice(strD, iN2, bArr3, iN3));
                                                                i17++;
                                                                i16 = i19;
                                                                i14 = i21;
                                                                b12 = b3;
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                            }
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        i11 = 0;
                                                        connectDevicesInfo = null;
                                                        I8.a.f("CommandUtil", "parseConnectDevicesInfo throws Exception: " + e);
                                                    }
                                                }
                                                i11 = 0;
                                                connectDevicesInfo = null;
                                                if (connectDevicesInfo == null) {
                                                    I8.a.f("NotificationCommandManager", "parse earphone connect devices info event error. status value is -1");
                                                    i12 = 1;
                                                } else {
                                                    handler.obtainMessage(39, connectDevicesInfo).sendToTarget();
                                                    i12 = i11;
                                                }
                                                d(i12, b3, null, str, aVar);
                                            } else {
                                                I8.a.f("CommandUtil", "parseConnectDevicesInfo connect times error i:" + i17 + " offset:" + i18 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            b3 = b12;
                                        }
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    b3 = b12;
                                }
                            }
                            e = e10;
                            connectDevicesInfo = null;
                            I8.a.f("CommandUtil", "parseConnectDevicesInfo throws Exception: " + e);
                            if (connectDevicesInfo == null) {
                                I8.a.f("NotificationCommandManager", "parse earphone connect devices info event error. status value is -1");
                                i12 = 1;
                            } else {
                                handler.obtainMessage(39, connectDevicesInfo).sendToTarget();
                                i12 = i11;
                            }
                            d(i12, b3, null, str, aVar);
                        }
                    } else {
                        T.i(Va.b.l(i16, "parseConnectDevicesInfo error number: ", ", length = "), bArr.length, "CommandUtil");
                    }
                } else {
                    I8.a.c("CommandUtil", new a(bArr, 0));
                }
                b3 = b12;
                i11 = 0;
                connectDevicesInfo = null;
                if (connectDevicesInfo == null) {
                    I8.a.f("NotificationCommandManager", "parse earphone connect devices info event error. status value is -1");
                    i12 = 1;
                } else {
                    handler.obtainMessage(39, connectDevicesInfo).sendToTarget();
                    i12 = i11;
                }
                d(i12, b3, null, str, aVar);
                break;
            case -13:
            case -9:
            case -8:
            case -7:
            case -6:
            case -5:
            case -4:
            case -3:
            case ListPopupWindow.WRAP_CONTENT /* -2 */:
            case -1:
            case 0:
            case 7:
            case 12:
            default:
                I8.a.c("NotificationCommandManager", new D3.i(b12, 28));
                break;
            case -12:
                try {
                    int length = bArr.length - i13;
                    Charset charset = StandardCharsets.UTF_8;
                    String str2 = new String(bArr, i13, length, charset);
                    DiagnosisJsonDataInfo diagnosisJsonDataInfo = new DiagnosisJsonDataInfo();
                    diagnosisJsonDataInfo.setAddress(str);
                    diagnosisJsonDataInfo.setJsonData(str2);
                    handler.obtainMessage(49, diagnosisJsonDataInfo).sendToTarget();
                    try {
                        if (u.l()) {
                            I8.a.e("NotificationCommandManager", "DEVICES_BURIED_POINT_EVENT, len: " + bArr.length + ", jsonData: " + str2);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            bytes = null;
                        } else {
                            String strM = C0744s.m((DiagnosisJsonDataInfo.BaseReq) C0744s.e(DiagnosisJsonDataInfo.BaseReq.class, str2));
                            if (!TextUtils.isEmpty(strM)) {
                                bytes = strM.getBytes(charset);
                            } else {
                                bytes = null;
                            }
                        }
                        bArr2 = bytes;
                        r10 = 0;
                    } catch (Exception e14) {
                        e = e14;
                        z6 = false;
                        u.o(5, I8.a.j("NotificationCommandManager"), "DEVICES_BURIED_POINT_EVENT", e);
                        r10 = z6;
                        bArr2 = null;
                    }
                } catch (Exception e15) {
                    e = e15;
                }
                d(r10, b12, bArr2, str, aVar);
                break;
            case -11:
                I8.a.a("NotificationCommandManager", "HEAD_MOTION_TYPE_EVENT");
                if (bArr.length <= i13) {
                    I8.a.a("CommandUtil", "The length of data is not valid when parse head motion type");
                } else {
                    iN = Z4.e.n(bArr, i13, 1, true);
                }
                handler.obtainMessage(89, new Pair(str, Integer.valueOf(iN))).sendToTarget();
                break;
            case -10:
                I8.a.a("NotificationCommandManager", "HEAD_MOTION_TRY_RESULT_EVENT");
                if (str == null) {
                    headMotionTryResult = null;
                } else if (bArr.length <= i13) {
                    I8.a.l("CommandUtil", "The length of data is not valid when parse head motion try result code!");
                    headMotionTryResult = null;
                } else {
                    headMotionTryResult = new HeadMotionTryResult(str, Z4.e.n(bArr, i13, 1, true));
                }
                if (headMotionTryResult != null) {
                    handler.obtainMessage(90, new Pair(str, headMotionTryResult)).sendToTarget();
                } else {
                    I8.a.f("NotificationCommandManager", "HEAD_MOTION_TRY_RESULT_EVENT headMotionTryResult is null!");
                }
                break;
            case 1:
                ArrayList arrayListD = c.d(i13, bArr);
                if (arrayListD != null) {
                    if (u.l()) {
                        I8.a.d("NotificationCommandManager", new H7.a(arrayListD, 4), str);
                    }
                    handler.obtainMessage(10, new Pair(str, arrayListD)).sendToTarget();
                } else {
                    I8.a.f("NotificationCommandManager", "Error, when receive battery information.");
                }
                break;
            case 2:
                ArrayList arrayListE = c.e(i13, bArr);
                if (arrayListE != null) {
                    arrayListE.toString();
                    Message messageObtainMessage = handler.obtainMessage(12, new Pair(str, arrayListE));
                    messageObtainMessage.arg1 = 33282;
                    messageObtainMessage.sendToTarget();
                } else {
                    I8.a.f("NotificationCommandManager", "Error, when receive ear bud status change notification.");
                }
                break;
            case 3:
                try {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    byteBufferWrap.position(i13);
                    byte b13 = byteBufferWrap.get();
                    if (b13 == 2) {
                        NoiseReductionInfo noiseReductionInfo = new NoiseReductionInfo(i13, bArr);
                        if (u.l()) {
                            I8.a.c("NotificationCommandManager", new R7.b(noiseReductionInfo, 25));
                        }
                        handler.obtainMessage(20, new Pair(str, noiseReductionInfo)).sendToTarget();
                    } else if (b13 == 1) {
                        CurrentNoiseModeInfo currentNoiseModeInfo = new CurrentNoiseModeInfo(i10 + 2, bArr);
                        if (u.l()) {
                            I8.a.c("NotificationCommandManager", new p009a9.a(currentNoiseModeInfo, 10));
                        }
                        handler.obtainMessage(23, new Pair(str, currentNoiseModeInfo)).sendToTarget();
                    } else if (b13 == 4) {
                        IntelligentNoiseModeInfo intelligentNoiseModeInfo = new IntelligentNoiseModeInfo(i10 + 2, bArr);
                        if (u.l()) {
                            I8.a.c("NotificationCommandManager", new e(intelligentNoiseModeInfo, 0));
                        }
                        handler.obtainMessage(44, new Pair(str, intelligentNoiseModeInfo)).sendToTarget();
                    }
                } catch (Exception e16) {
                    I8.a.h("NotificationCommandManager", "parser action", e16);
                    return;
                }
                break;
            case 4:
                if (bArr.length > i13) {
                    if (bArr.length < i10 + 5) {
                        T.i(new StringBuilder("Length is not valid when receive compactness detection event info, length = "), bArr.length, "CommandUtil");
                    } else {
                        arrayList = new ArrayList(2);
                        CompactnessDetectionInfo compactnessDetectionInfo = new CompactnessDetectionInfo(i13, bArr);
                        CompactnessDetectionInfo compactnessDetectionInfo2 = new CompactnessDetectionInfo(i10 + 3, bArr);
                        arrayList.add(compactnessDetectionInfo);
                        arrayList.add(compactnessDetectionInfo2);
                    }
                    if (arrayList == null && !arrayList.isEmpty()) {
                        handler.obtainMessage(21, new Pair(str, arrayList)).sendToTarget();
                        break;
                    }
                } else {
                    I8.a.a("CommandUtil", "The length of data is not valid when parse Compactness detection info");
                }
                arrayList = null;
                if (arrayList == null) {
                }
                break;
            case 5:
                DeviceInfoManager.a.f18457a.getClass();
                int iA = com.google.android.material.textfield.i.A(str);
                if (402448 != iA && 403472 != iA && 406544 != iA && 405520 != iA) {
                    z6 = false;
                }
                if (bArr.length <= i13) {
                    I8.a.a("CommandUtil", "The length of data is not valid when parse game mode info");
                } else if (bArr.length >= i10 + 2) {
                    if (z6) {
                        int i23 = i10 + 3;
                        if (bArr.length < i10 + 4) {
                            T.i(new StringBuilder("shouldOffset2 Length is not valid when receive game mode  event info, length = "), bArr.length, "CommandUtil");
                        } else {
                            b10 = bArr[i23];
                        }
                    } else {
                        b10 = bArr[i13];
                    }
                    I8.a.c("NotificationCommandManager", new Fa.k(b10, 2, z6));
                    handler.obtainMessage(51, new Pair(str, Integer.valueOf(b10))).sendToTarget();
                } else {
                    T.i(new StringBuilder("Length is not valid when receive game mode  event info, length = "), bArr.length, "CommandUtil");
                }
                b10 = 0;
                I8.a.c("NotificationCommandManager", new Fa.k(b10, 2, z6));
                handler.obtainMessage(51, new Pair(str, Integer.valueOf(b10))).sendToTarget();
                break;
            case 6:
                MultiConnectInformations multiConnectInformationsH = c.h(str, i13, bArr);
                if (multiConnectInformationsH != null) {
                    handler.obtainMessage(34, multiConnectInformationsH).sendToTarget();
                } else {
                    I8.a.f("NotificationCommandManager", "parse earphone multi connect status event info error. status value is -1");
                }
                break;
            case 8:
                int i24 = i10 + 2;
                try {
                    byte b14 = bArr[i13];
                    byte b15 = bArr[i24];
                    if (b14 == 2 && b15 != 0) {
                        handler.obtainMessage(25, b14, -1, new Pair(str, Integer.valueOf(b15))).sendToTarget();
                    } else if (b14 == 4) {
                        handler.obtainMessage(45, b14, -1, new Pair(str, Integer.valueOf(b15))).sendToTarget();
                    }
                } catch (Exception e17) {
                    I8.a.h("NotificationCommandManager", "HEARING_ENHANCE_DETECTION_STATUS_CHANGED", e17);
                    return;
                }
                break;
            case 9:
                ArrayList arrayListA = p167m8.a.C0266a.f25201a.a(str, aVar, bArr);
                if (!arrayListA.isEmpty()) {
                    handler.obtainMessage(26, new Pair(str, arrayListA)).sendToTarget();
                }
                break;
            case 10:
                if (bArr.length <= i13) {
                    I8.a.f("CommandUtil", "The length of data is not valid when parse zenmode switch status");
                    b11 = -1;
                } else {
                    b11 = bArr[i13];
                }
                if (b11 != -1) {
                    handler.obtainMessage(35, new Pair(str, Integer.valueOf(b11))).sendToTarget();
                } else {
                    I8.a.f("NotificationCommandManager", "parse earphone zenmode status event info error. status value is -1");
                }
                break;
            case 11:
                if (bArr.length > i13) {
                    if (bArr.length < i10 + 2) {
                        I8.a.c("CommandUtil", new b(bArr, 0));
                    } else {
                        personalizedNoiseReductionResult = new PersonalizedNoiseReductionResult(i13, bArr);
                    }
                    if (personalizedNoiseReductionResult == null) {
                        handler.obtainMessage(29, new Pair(str, personalizedNoiseReductionResult)).sendToTarget();
                        break;
                    }
                } else {
                    I8.a.a("CommandUtil", "parseNoiseReductionResult: The length of data is not valid when parseNoiseReductionResult");
                }
                personalizedNoiseReductionResult = null;
                if (personalizedNoiseReductionResult == null) {
                    handler.obtainMessage(29, new Pair(str, personalizedNoiseReductionResult)).sendToTarget();
                    break;
                }
                break;
            case 13:
                I8.a.a("NotificationCommandManager", "TRIANGLE_INFO_CHANGED");
                handler.obtainMessage(61, new Pair(str, new TriangleInfo(i13, bArr))).sendToTarget();
                break;
            case 14:
                HearingEnhancementEarScanResult hearingEnhancementEarScanResultF = c.f(i13, bArr);
                if (hearingEnhancementEarScanResultF != null) {
                    hearingEnhancementEarScanResultF.setAddress(str);
                    handler.obtainMessage(46, new Pair(str, hearingEnhancementEarScanResultF)).sendToTarget();
                }
                break;
            case 15:
                int i25 = i10 + 3;
                if (bArr.length <= i25) {
                    T.i(new StringBuilder("handlePublicEvent Length is not valid! length = "), bArr.length, "NotificationCommandManager");
                    break;
                } else {
                    int iN4 = Z4.e.n(bArr, i13, 2, true);
                    if ((iN4 & 1) != 0) {
                        handler.obtainMessage(78, new Pair(str, Integer.valueOf(bArr[i25]))).sendToTarget();
                        break;
                    } else if ((iN4 & 2) == 0) {
                        if ((iN4 & 4) != 0) {
                            handler.obtainMessage(79, new Pair(str, new HandheldDeviceInfo(str, i25, bArr, true))).sendToTarget();
                        } else if ((iN4 & 16) != 0) {
                            handler.obtainMessage(86, new Pair(str, new TapLevelSettingInfo(i25, bArr, true))).sendToTarget();
                        }
                        break;
                    }
                }
                break;
            case 16:
                I8.a.a("NotificationCommandManager", "ONESHOT_EVENT");
                OneshotStateInfo oneshotStateInfo = new OneshotStateInfo();
                oneshotStateInfo.initEventData(str, i13, bArr);
                handler.obtainMessage(81, new Pair(str, oneshotStateInfo)).sendToTarget();
                break;
            case 17:
                I8.a.a("NotificationCommandManager", "TONE_CHANGE_EVENT");
                if (i13 < bArr.length) {
                    ArrayList arrayListG = c.g(i13, bArr);
                    if (arrayListG != null) {
                        handler.obtainMessage(52, new Pair(str, arrayListG)).sendToTarget();
                    } else {
                        I8.a.f("NotificationCommandManager", "TONE_CHANGE_EVENT: parseEarToneResult failed");
                    }
                } else {
                    I8.a.f("NotificationCommandManager", "TONE_CHANGE_EVENT: empty payload");
                }
                break;
        }
    }

    public final void c(String str, p195o8.a aVar) {
        byte b3 = 0;
        if (str == null) {
            return;
        }
        u.a aVar2 = I8.a.f1526a;
        if (u.l()) {
            I8.a.a("NotificationCommandManager", "onReceivePacket key=0x" + Integer.toHexString(aVar.a()));
        }
        int i10 = aVar.f25658a;
        byte[] bArr = aVar.f25661d;
        if (i10 == 516) {
            if (bArr.length == 0) {
                I8.a.f("NotificationCommandManager", "The length of data is 0 when receive notification event");
                return;
            } else {
                b(str, 0, bArr, aVar);
                return;
            }
        }
        if (i10 == 33285) {
            I8.a.m("NotificationCommandManager", "onReceivePacket.CMD_REGISTER_NOTIFICATION_MULTI_RSP ok, init cost time: " + (System.currentTimeMillis() - this.f), str);
            this.f = System.currentTimeMillis();
            DeviceInfo deviceInfoF = DeviceInfoManager.a.f18457a.f(str);
            if (deviceInfoF == null || !p077f8.b.j(str)) {
                return;
            }
            deviceInfoF.setInitCmdCompleted(true);
            this.f18478a.obtainMessage(76, str).sendToTarget();
            return;
        }
        switch (i10) {
            case 33280:
                I8.a.m("NotificationCommandManager", "onReceivePacket.CMD_GET_NOTIFICATION_CAPABILITY_RSP", str);
                int iJ = c.j(bArr);
                ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = this.f18482e;
                if (iJ != 0) {
                    p023b8.c.l(iJ, "handleReceiveNotificationCapabilities error. status = ", "NotificationCommandManager");
                } else if (bArr.length <= 1) {
                    I8.a.f("NotificationCommandManager", "handleReceiveNotificationCapabilities error, the length of data is less than 1");
                } else {
                    int i11 = bArr[1] & 255;
                    if (bArr.length < 2 + i11) {
                        I8.a.f("NotificationCommandManager", "handleReceiveNotificationCapabilities error, the length of data is less than ");
                    } else {
                        androidx.collection.b bVar = new androidx.collection.b(i11);
                        for (int i12 = 0; i12 < i11; i12++) {
                            bVar.add(Integer.valueOf(bArr[i12 + 2]));
                        }
                        concurrentHashMap.put(str, bVar);
                        u.a aVar3 = I8.a.f1526a;
                        if (u.l()) {
                            I8.a.a("NotificationCommandManager", "handleReceiveNotificationCapabilities: capability=" + c.a(bVar) + ", mac=" + u.r(str));
                        }
                    }
                }
                Set<Integer> set = concurrentHashMap.get(str);
                if (set == null) {
                    I8.a.d("NotificationCommandManager", new Ab.c(17), str);
                } else {
                    Integer.toHexString(i10);
                    set.toString();
                    p142k8.c cVar = this.f18481d;
                    boolean zC = cVar.c(517, str);
                    HeadsetCoreService headsetCoreService = this.f18479b;
                    p195o8.b bVar2 = this.f18480c;
                    if (!zC) {
                        Iterator<Integer> it = set.iterator();
                        while (it.hasNext()) {
                            headsetCoreService.u0(str, bVar2.a(str, 513, new byte[]{(byte) it.next().intValue()}));
                        }
                    } else if (!cVar.c(517, str)) {
                        I8.a.d("NotificationCommandManager", new D(19), str);
                    } else if (set.isEmpty()) {
                        I8.a.g("NotificationCommandManager", "registerMultiNotification support event set is null, cmd: 0x" + Integer.toHexString(517), str);
                    } else {
                        int size = set.size();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1 + size);
                        byteBufferAllocate.put((byte) size);
                        for (Integer num : set) {
                            if (num != null) {
                                byteBufferAllocate.put((byte) num.intValue());
                            }
                        }
                        Integer.toHexString(517);
                        Zb.a.g(byteBufferAllocate.array());
                        headsetCoreService.u0(str, bVar2.a(str, 517, byteBufferAllocate.array()));
                    }
                    if (cVar.c(265, str)) {
                        headsetCoreService.u0(str, bVar2.a(str, 265, p195o8.b.f25663b));
                    } else {
                        I8.a.d("NotificationCommandManager", new Ab.a(15), str);
                    }
                }
                break;
            case 33281:
                int iJ2 = c.j(bArr);
                if (bArr != null && 1 < bArr.length) {
                    b3 = bArr[1];
                }
                if (iJ2 != 0) {
                    I8.a.g("NotificationCommandManager", p083g0.c.d("Failed when receive register notification event response status=", iJ2, b3, " event="), str);
                } else if (u.l()) {
                    StringBuilder sbL = Va.b.l(b3, "handleReceiveRegisterEventRsp SUCCESS event=", ", mac=");
                    sbL.append(u.r(str));
                    I8.a.a("NotificationCommandManager", sbL.toString());
                }
                break;
            case 33282:
                int iJ3 = c.j(bArr);
                if (iJ3 != 0) {
                    p023b8.c.l(iJ3, "Failed when receive registered notification. ", "NotificationCommandManager");
                } else {
                    b(str, 1, bArr, aVar);
                }
                break;
            case 33283:
                int iJ4 = c.j(bArr);
                if (iJ4 != 0) {
                    p023b8.c.l(iJ4, "Failed when receive cancel registered notification status = ", "NotificationCommandManager");
                } else if (bArr.length <= 1) {
                    I8.a.f("NotificationCommandManager", "Error, the length of canceling registered notification is not valid");
                } else {
                    I8.a.c("NotificationCommandManager", new J(bArr[1], 2));
                }
                break;
            default:
                I8.a.f("NotificationCommandManager", "Error, Receive unsupported packet " + Integer.toHexString(i10));
                break;
        }
    }

    public final void d(int i10, int i11, byte[] bArr, String str, p195o8.a aVar) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr != null ? 2 + bArr.length : 2);
        byteBufferAllocate.put((byte) i10);
        byteBufferAllocate.put((byte) i11);
        if (bArr != null) {
            byteBufferAllocate.put(bArr);
        }
        I8.a.c("NotificationCommandManager", new Z8.k(bArr, i10, i11, 3));
        byte[] bArrArray = byteBufferAllocate.array();
        this.f18480c.getClass();
        this.f18479b.u0(str, p195o8.b.b(aVar, bArrArray));
    }
}
