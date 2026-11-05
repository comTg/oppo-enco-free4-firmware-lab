package com.oplus.melody.btsdk.protocol.commands;

import A9.C0348a;
import B9.H;
import M8.C0410j;
import android.bluetooth.BluetoothAdapter;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import com.oplus.melody.common.addon.MelodyBluetoothAdapter;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0739m;
import com.oplus.melody.model.db.C0755j;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18485a;

    public /* synthetic */ h(int i10) {
        this.f18485a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18485a) {
            case 0:
                return C0348a.b(284, new StringBuilder("getTriangleInfo UNSUPPORTED cmd=0x"));
            case 1:
                return C0348a.b(280, new StringBuilder("getEarRestoreData UNSUPPORTED cmd=0x"));
            case 2:
                return C0348a.b(1055, new StringBuilder("setDeviceBuildModel UNSUPPORTED cmd=0x"));
            case 3:
                return C0348a.b(276, new StringBuilder("getCurrentCodecType UNSUPPORTED cmd=0x"));
            case 4:
                return C0348a.b(1054, new StringBuilder("setSpatialAudioType UNSUPPORTED cmd=0x"));
            case 5:
                return C0348a.b(1061, new StringBuilder("setAISummaryType UNSUPPORTED cmd=0x"));
            case 6:
                return C0348a.b(1064, new StringBuilder("setTranslationAppStatus UNSUPPORTED cmd=0x"));
            case 7:
                return C0348a.b(1057, new StringBuilder("setSpineRangeDetection UNSUPPORTED cmd=0x"));
            case 8:
                return C0348a.b(1032, new StringBuilder("setRelatedDeviceInfo UNSUPPORTED cmd=0x"));
            case 9:
                return C0348a.b(1063, new StringBuilder("setVolumeValueInfo UNSUPPORTED cmd=0x"));
            case 10:
                return C0348a.b(1056, new StringBuilder("setGameStatus UNSUPPORTED cmd=0x"));
            case 11:
                return C0348a.b(1028, new StringBuilder("setSupportNoiseReduction UNSUPPORTED cmd=0x"));
            case 12:
                return C0348a.b(1048, new StringBuilder("setEqInfo UNSUPPORTED cmd=0x"));
            case 13:
                return C0348a.b(1027, new StringBuilder("setSwitchFeature UNSUPPORTED cmd=0x"));
            case 14:
                return C0348a.b(1058, new StringBuilder("setHeadsetSpatialType UNSUPPORTED cmd=0x"));
            case 15:
                return C0348a.b(1070, new StringBuilder("setVoiceMultiConversationStatus UNSUPPORTED cmd=0x"));
            case 16:
                return MelodyBluetoothAdapter.unregisterOplusBluetoothRssiDetectCallback$lambda$1$0();
            case 17:
                return "isSupportResolutionSwitch " + C0739m.f18657a;
            case 18:
                if (C0410j.f2371c.l() && H.j()) {
                    return (Set) ((Set) Optional.ofNullable(BluetoothAdapter.getDefaultAdapter()).map(new C0755j(20)).orElse(Collections.EMPTY_SET)).stream().map(new p026bb.s(28)).collect(Collectors.toSet());
                }
                throw MelodyException.e(0, "refreshBondDevices no permission");
            case 19:
                return "m_bt_le.isLeOnlyDevice = true, from BluetoothDevice.isLeOnlyDevice ";
            case 20:
                return "m_spp_le.tone onUpgradeStart: ";
            case 21:
                int i10 = HeadsetCoreService.e.f18468d;
                return "m_spp_le.MSG_DIRECT_CONNECT_TO_SPP, not support spp, return ";
            case 22:
                return C0348a.b(3844, new StringBuilder("setDebugFeatureInfo UNSUPPORTED cmd=0x"));
            case 23:
                return C0348a.b(3840, new StringBuilder("switchDebugStatus UNSUPPORTED cmd=0x"));
            case 24:
                return p083g0.e.c("startCollectMultiSppCmd UNSUPPORTED cmd=0x", Integer.toHexString(303));
            case 25:
                return "stopConnectGattTimeout, timeoutTime = 30000";
            case 26:
                return "m_spp_le.prepareSocketConnect(), state connected, ignore";
            default:
                return "m_spp_le.createSocket.createRfcommSocketToServiceRecord ok";
        }
    }
}
