package M7;

import M8.N;
import android.content.Intent;
import com.heytap.headset.HeyMelodyApplication;
import com.oplus.melody.btsdk.api.data.CurrentNoiseModeInfo;
import com.oplus.melody.common.util.C0736j;
import com.oplus.melody.common.util.u;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import p016b0.C0627c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2279c;

    public /* synthetic */ a(int i10, String str, int i11) {
        this.f2277a = i11;
        this.f2279c = i10;
        this.f2278b = str;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2277a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("onWearStatusChanged INVALID status=");
                sb2.append(this.f2279c);
                sb2.append(" mac=");
                return p023b8.c.i(sb2, this.f2278b);
            case 1:
                return "requestControlSource.updateValue " + this.f2278b + " colorId=" + this.f2279c;
            case 2:
                return "getUpgradeStatus " + this.f2279c + " " + u.r(this.f2278b);
            case 3:
                return "getZipConfig(mergePopupConfig) " + this.f2278b + "_popup_" + this.f2279c;
            case 4:
                HeyMelodyApplication heyMelodyApplication = C0736j.f18650a;
                Intent intentE = C0627c.e(1068, heyMelodyApplication);
                intentE.putExtra("param_address", this.f2278b);
                intentE.putExtra("param_spatial_audio_status", this.f2279c);
                C0627c.D(heyMelodyApplication, intentE);
                return new N(5L, TimeUnit.SECONDS);
            case 5:
                C0627c.C(C0736j.f18650a, this.f2278b, 6, this.f2279c, 0);
                return new N(5L, TimeUnit.SECONDS);
            case 6:
                HeyMelodyApplication heyMelodyApplication2 = C0736j.f18650a;
                Intent intentE2 = C0627c.e(1085, heyMelodyApplication2);
                intentE2.putExtra("param_address", this.f2278b);
                intentE2.putExtra("param_volume_value_info", this.f2279c);
                C0627c.D(heyMelodyApplication2, intentE2);
                return new N(5L, TimeUnit.SECONDS);
            case 7:
                HeyMelodyApplication heyMelodyApplication3 = C0736j.f18650a;
                Intent intentE3 = C0627c.e(1093, heyMelodyApplication3);
                intentE3.putExtra("param_address", this.f2278b);
                intentE3.putExtra("param_tap_level_setting_value", this.f2279c);
                C0627c.D(heyMelodyApplication3, intentE3);
                return new N(5L, TimeUnit.SECONDS);
            case 8:
                CurrentNoiseModeInfo currentNoiseModeInfo = new CurrentNoiseModeInfo();
                currentNoiseModeInfo.setType(1);
                currentNoiseModeInfo.setCurrentNoiseReductionModeValue(this.f2279c, true);
                HeyMelodyApplication heyMelodyApplication4 = C0736j.f18650a;
                Intent intentE4 = C0627c.e(1014, heyMelodyApplication4);
                intentE4.putExtra("param_address", this.f2278b);
                intentE4.putExtra("param_current_noise_mode_info", currentNoiseModeInfo);
                C0627c.D(heyMelodyApplication4, intentE4);
                return new N(5L, TimeUnit.SECONDS);
            case 9:
                C0627c.C(C0736j.f18650a, this.f2278b, 2, this.f2279c, 0);
                return new N(5L, TimeUnit.SECONDS);
            case 10:
                return "requestControlSource end " + this.f2278b + " colorId=" + this.f2279c;
            default:
                return "downloadTheme onProgress: " + this.f2278b + ", progress: " + this.f2279c;
        }
    }

    public /* synthetic */ a(String str, int i10, int i11) {
        this.f2277a = i11;
        this.f2278b = str;
        this.f2279c = i10;
    }
}
