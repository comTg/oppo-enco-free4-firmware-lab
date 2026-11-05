package com.oplus.melody.btsdk.protocol.commands;

import A9.C0348a;
import B9.C0373b;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import com.heytap.headset.HeyMelodyApplication;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.common.addon.MelodyBluetoothAdapter;
import com.oplus.melody.common.util.C0736j;
import com.oplus.melody.common.util.K;
import com.oplus.melody.common.util.u;
import com.oplus.melody.ui.component.detail.dress.custom.CustomDressActivity;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18488a;

    public /* synthetic */ j(int i10) {
        this.f18488a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        Bundle bundleE;
        boolean z6 = false;
        switch (this.f18488a) {
            case 0:
                return C0348a.b(259, new StringBuilder("getRemotePID UNSUPPORTED cmd=0x"));
            case 1:
                return C0348a.b(302, new StringBuilder("getAISummaryType UNSUPPORTED cmd=0x"));
            case 2:
                return C0348a.b(1051, new StringBuilder("setBassEngineValue UNSUPPORTED cmd=0x"));
            case 3:
                return C0348a.b(1038, new StringBuilder("sendProcessHearingDetectionData UNSUPPORTED cmd=0x"));
            case 4:
                return C0348a.b(1043, new StringBuilder("setHostTriangleInfo UNSUPPORTED cmd=0x"));
            case 5:
                return C0348a.b(1037, new StringBuilder("processHearingEnhancementDetection UNSUPPORTED cmd=0x"));
            case 6:
                return C0348a.b(1065, new StringBuilder("operateMultiConnectHandheldDevice UNSUPPORTED cmd=0x"));
            case 7:
                return C0348a.b(1045, new StringBuilder("sendProcessEarScanData UNSUPPORTED cmd=0x"));
            case 8:
                return C0348a.b(1047, new StringBuilder("setTone UNSUPPORTED cmd=0x"));
            case 9:
                return C0348a.b(1038, new StringBuilder("switchProcessHearingDetectionParams UNSUPPORTED cmd=0x"));
            case 10:
                return C0348a.b(1044, new StringBuilder("setFreeDialogRecoveryTime UNSUPPORTED cmd=0x"));
            case 11:
                return C0348a.b(1028, new StringBuilder("setCurrentNoiseReduction UNSUPPORTED cmd=0x"));
            case 12:
                return MelodyBluetoothAdapter.registerOplusBluetoothRssiDetectCallback$lambda$1$0();
            case 13:
                HeyMelodyApplication heyMelodyApplication = C0736j.f18650a;
                if (C0373b.c(heyMelodyApplication) && (((bundleE = K.e(heyMelodyApplication, "com.coloros.accessibilityassistant")) != null && bundleE.getInt("global_summary_support", 0) == 1) || (bundleE != null && bundleE.getBoolean("support_summary")))) {
                    return Boolean.TRUE;
                }
                u.h("EarphoneRepository", "checkTriplePinch callSummary not support any summary");
                return Boolean.FALSE;
            case 14:
                return "m_bt_le.isLeOnlyDevice = true, from BluetoothDevice.uuids ";
            case 15:
                return "m_spp_le.onUpgradeStart: ";
            case 16:
                int i10 = HeadsetCoreService.e.f18468d;
                return "m_spp_le.MSG_DIRECT_CONNECT_TO_SPP, deviceInfo is null";
            case 17:
                int i11 = CustomDressActivity.f20005i0;
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 33 || (i12 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    z6 = true;
                }
                return C0348a.e("isPhotoPickerAvailable:", z6);
            case 18:
                return p083g0.e.c("sendMultiSppCmdInfo UNSUPPORTED cmd=0x", Integer.toHexString(303));
            case 19:
                return "startConnectGattTimeout, timeoutTime: 30000";
            case 20:
                return "m_spp_le.startSocketConnect, mSocketConState is not success";
            case 21:
                return "m_spp_le.createSocket, mSocket != null";
            default:
                return "m_spp_le.startSocketConnect, mSocket.connect success!";
        }
    }
}
