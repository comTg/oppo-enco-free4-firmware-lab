package p222q8;

import com.oplus.melody.ui.component.detail.equalizer.EqualizerItem;
import com.oplus.melody.ui.component.finddevice.preference.FindDevicePreference;
import java.util.function.Supplier;
import p083g0.f;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26427b;

    public /* synthetic */ d(int i10, int i11) {
        this.f26426a = i11;
        this.f26427b = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i10 = this.f26427b;
        switch (this.f26426a) {
            case 0:
                return "The status of commit confirm is " + i10;
            case 1:
                return EqualizerItem.lambda$onSelectItemClick$6(i10);
            case 2:
                return "m_bt_le.handleBondStateChanged, unbound: preState:" + i10;
            case 3:
                FindDevicePreference.a aVar = FindDevicePreference.f20682o;
                return "setViewState newState = " + FindDevicePreference.f20682o.get(i10);
            case 4:
                return "onAudioFocusChange focusChange = " + i10;
            case 5:
                return "EnterFindModeState setFindMode setCommandStatus = " + i10;
            case 6:
                return "ExitFindModeState setFindMode setCommandStatus = " + i10;
            case 7:
                return "onServiceDisconnected " + i10;
            case 8:
                return "onDeviceBondStateChanged bondState = " + i10;
            case 9:
                return "onServiceConnected " + i10;
            case 10:
                return "onServiceDisconnected " + i10;
            case 11:
                return "closeProfileProxy: " + i10;
            case 12:
                return f.d(new StringBuilder("closeConnect(), mState = "), i10, ", ignore");
            case 13:
                return "onPlayerCommandRequest:" + i10;
            default:
                return "setServiceTimerValue timeValue: " + i10;
        }
    }
}
