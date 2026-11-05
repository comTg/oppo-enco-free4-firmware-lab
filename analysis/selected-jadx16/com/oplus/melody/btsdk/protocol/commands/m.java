package com.oplus.melody.btsdk.protocol.commands;

import A9.C0348a;
import android.os.Build;
import android.os.ParcelUuid;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18493a;

    public /* synthetic */ m(int i10) {
        this.f18493a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18493a) {
            case 0:
                return C0348a.b(268, new StringBuilder("getNoiseReductionSwitchMode UNSUPPORTED cmd=0x"));
            case 1:
                return C0348a.b(1060, new StringBuilder("setLeAudioAction UNSUPPORTED cmd=0x"));
            case 2:
                return C0348a.b(1069, new StringBuilder("setTapLevelSettingValue UNSUPPORTED cmd=0x"));
            case 3:
                return C0348a.b(1042, new StringBuilder("setPersonalizedNoiseReduction UNSUPPORTED cmd=0x"));
            case 4:
                return C0348a.b(1050, new StringBuilder("setHighAudioCodecType UNSUPPORTED cmd=0x"));
            case 5:
                return C0348a.b(1039, new StringBuilder("setSystemCameraStatus UNSUPPORTED cmd=0x"));
            case 6:
                return C0348a.b(1041, new StringBuilder("setEarRestoreData UNSUPPORTED cmd=0x"));
            case 7:
                return C0348a.b(1059, new StringBuilder("setGameSoundTypeEnable UNSUPPORTED cmd=0x"));
            case 8:
                return C0348a.b(1040, new StringBuilder("setZenModeCheckInformation UNSUPPORTED cmd=0x"));
            case 9:
                return C0348a.b(1062, new StringBuilder("syncAIPromptSound UNSUPPORTED cmd=0x"));
            case 10:
                return C0348a.b(1024, new StringBuilder("setFindMode UNSUPPORTED cmd=0x"));
            case 11:
                return C0348a.b(1030, new StringBuilder("setEqMode UNSUPPORTED cmd=0x"));
            case 12:
                return C0348a.b(1029, new StringBuilder("switchCompactnessDetectionStatus UNSUPPORTED cmd=0x"));
            case 13:
                return "getLocalCompatibleType: is not support brand:" + Build.BRAND;
            case 14:
                return "m_bt_le.isLeAudioOpen true, isLeAudioConnected = true, ";
            case 15:
                int i10 = HeadsetCoreService.e.f18468d;
                return "m_spp_le.MSG_DIRECT_CONNECT_TO_SPP, not melody app or le close";
            case 16:
                return C0348a.b(3843, new StringBuilder("sendDiagnosticCommand UNSUPPORTED cmd=0x"));
            case 17:
                p195o8.b bVar = p181n8.a.f25394a;
                return "doMultiSppCmdInfo.getMultiSppCmdInfo";
            case 18:
                int i11 = p237r8.a.f26669a;
                return "m_bt_le.m_bt_bat.handleConnectionStateChanged.getBatteryInfo ";
            case 19:
                ParcelUuid[] parcelUuidArr = p265t8.e.f27514e;
                return "getConnectionStatus: A2DPProfile mService == null: return BluetoothProfile.STATE_DISCONNECTED";
            case 20:
                return "sendRetryMsg isNeedDelay false";
            case 21:
                return "handleSocketConnectException(), socket connect timeout, dont to reconnect and sendConnectionLost() reason is timeout";
            case 22:
                return "m_spp_le.prepareSocketConnect(), device is not bonded, abort to connect";
            case 23:
                return "m_spp_le.startSocketConnect, mSocket == null";
            default:
                return "m_spp_le.closeSocket, socketClose success";
        }
    }
}
