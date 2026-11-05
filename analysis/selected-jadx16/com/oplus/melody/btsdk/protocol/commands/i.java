package com.oplus.melody.btsdk.protocol.commands;

import com.oplus.melody.ui.component.detail.dress.PersonalDressDetailFragment;
import com.oplus.melody.ui.component.detail.dress.custom.CustomDressActivity;
import com.oplus.melody.ui.component.finddevice.FindDeviceActivity;
import com.oplus.melody.ui.component.hearingenhance.HearingEnhancementActivity;
import com.oplus.melody.ui.component.multidevicesconnnect.MultipleDevicesConnectionActivity;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18487b;

    public /* synthetic */ i(int i10, int i11) {
        this.f18486a = i11;
        this.f18487b = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i10 = this.f18487b;
        switch (this.f18486a) {
            case 0:
                return "handleRecvHeadSetSpatialType type = " + i10;
            case 1:
                return "Received, mtu " + i10;
            case 2:
                return "onReceiveOneshotEncodeState ,encodeState =" + i10;
            case 3:
                return "onRequestOperation ,action =" + i10;
            case 4:
                return "onReceiveHeadSetSpatialType type = " + i10;
            case 5:
                return "setTapLevelSettingValue = " + i10;
            case 6:
                return "setSpeechAssistDialogStatus, status = " + i10;
            case 7:
                return "sendSystemCameraStatus  complete, status = " + i10;
            case 8:
                return "Receive set account key response status = " + i10;
            case 9:
                return "Receive set noise reduction response status = " + i10;
            case 10:
                return "showNotification run " + i10;
            case 11:
                return "getLocalCompatibleType: opoPods exist version=" + i10;
            case 12:
                return "onConnectionStateChanged, state: " + i10;
            case 13:
                return "Fast pairing value is not for pairing broadcast. " + i10;
            case 14:
                return "getFeatureSwitchStatus CMD_SWITCH_FEATURE_RSP status=" + i10;
            case 15:
                int i11 = PersonalDressDetailFragment.f19827L;
                return "dealErrorState " + i10;
            case 16:
                int i12 = PersonalDressDetailFragment.f19827L;
                return "onApplyProgressChange progress=" + i10;
            case 17:
                return p083g0.f.d(new StringBuilder("deleteCarouselDress id:"), i10, " success");
            case 18:
                return "triggerEarPhoneToZenMode: " + i10;
            case 19:
                int i13 = CustomDressActivity.f20005i0;
                return "updateVideoPlayMode recordPosition:" + i10;
            case 20:
                int i14 = FindDeviceActivity.f20674l;
                return "onResume notificationId:" + i10;
            case 21:
                return "onTrackChanged " + i10;
            case 22:
                return "setBassEngineValue " + i10;
            case 23:
                return "onCallStateChanged state = " + i10;
            case 24:
                return "BondStateChanged bondState = " + i10;
            case 25:
                return "onServiceDisconnected " + i10;
            case 26:
                return "onServiceConnected " + i10;
            case 27:
                int i15 = HearingEnhancementActivity.F;
                return "onBluetoothStateChanged, state: " + i10;
            case 28:
                return "handleSocketConnectException(), mSocketConState " + i10;
            default:
                int i16 = MultipleDevicesConnectionActivity.f20800m;
                return "openFragment firmWareVersion = " + i10;
        }
    }
}
