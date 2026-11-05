package p222q8;

import A9.C0348a;
import I8.a;
import M8.C0410j;
import Y.v;
import androidx.fragment.app.Fragment;
import com.oplus.melody.btsdk.settinglib.LeDevice;
import com.oplus.melody.common.util.u;
import com.oplus.melody.model.repository.earphone.EarStatusDTO;
import com.oplus.melody.model.repository.hearingenhance.EarScanStatusDTO;
import com.oplus.melody.ui.component.fitdetection.FitDetectionFragment;
import com.oplus.melody.ui.component.hearingenhance.HearingEnhancementActivity;
import java.util.function.Supplier;
import p083g0.f;
import p224qa.j;
import p254sb.d;
import p265t8.l;
import p293vb.C0;
import p293vb.C0896s;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26429b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f26428a = i10;
        this.f26429b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f26428a) {
            case 0:
                return "The transfer complete ind is received, send next file " + c.this.f26406s;
            case 1:
                return "mGameModeMainEnable changed:" + ((j) this.f26429b).f26487d0;
            case 2:
                return "transitionToState =" + ((Z4.e) this.f26429b).p();
            case 3:
                return "isIdle = " + ((d) this.f26429b).f27345p;
            case 4:
                l lVar = (l) this.f26429b;
                lVar.getClass();
                StringBuilder sb2 = new StringBuilder(" Clearing all connection state for dev:");
                String strF = C0410j.f2371c.f(lVar.f27568c);
                u.a aVar = a.f1526a;
                sb2.append(u.q(strF));
                return sb2.toString();
            case 5:
                return "connectWithoutResettingTimer.connectInt profile = " + ((p265t8.u) this.f26429b);
            case 6:
                return "checkAndGetDevice " + ((LeDevice) this.f26429b);
            case 7:
                return FitDetectionFragment.v((FitDetectionFragment) this.f26429b);
            case 8:
                return "onEarScanStatus called, " + ((EarScanStatusDTO) this.f26429b);
            case 9:
                return "getCurrentChildFragment, mCurrentFragment = " + ((C0896s) this.f26429b).f28404p;
            case 10:
                int i10 = HearingEnhancementActivity.F;
                return "onViewCreated, mNoneRecord: " + ((HearingEnhancementActivity) this.f26429b).f20725r;
            case 11:
                int i11 = HearingEnhancementActivity.F;
                return "turnBack, currentFragment=" + ((Fragment) this.f26429b);
            case 12:
                return "onViewCreated.onHomeClick mCurrentFragment: " + HearingEnhancementActivity.this.f20726s;
            case 13:
                StringBuilder sb3 = new StringBuilder("onEarStatusInfoChanged, bothInEar: ");
                EarStatusDTO earStatusDTO = (EarStatusDTO) this.f26429b;
                sb3.append(earStatusDTO.bothInEar());
                sb3.append(", statusInfo: ");
                sb3.append(earStatusDTO);
                return sb3.toString();
            case 14:
                return "onClick.startHearingEnhancementDetection, mClickable: " + ((C0) this.f26429b).f28098j;
            case 15:
                return p083g0.e.c("onActive ", ((x9.e.a) this.f26429b).f29079l);
            case 16:
                return f.d(new StringBuilder("startConnect, mState is : "), ((p328y8.a) this.f26429b).f29487e, ", return it");
            case 17:
                return C0348a.e("onSetRating:", ((v) this.f26429b).b());
            case 18:
                return "onCapabilityChanged: mNoNeedReboot = " + ((p330yb.l) this.f26429b).f29179B;
            default:
                return "sendConnectionLost, mConnectionListener " + ((p341z8.a) this.f26429b).f + ", " + Thread.currentThread().getId();
        }
    }
}
