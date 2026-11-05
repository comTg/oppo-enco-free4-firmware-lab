package com.oplus.melody.ui.component.detail.automaticfirmwareupdate;

import L9.d;
import Ma.x;
import Te.l;
import Xa.h;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.j;
import com.heytap.headset.HeyMelodyApplication;
import com.heytap.headset.R;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.model.repository.earphone.AbstractC0926b;
import com.oplus.melody.model.repository.earphone.EarphoneDTO;
import com.oplus.melody.ui.widget.MelodyCompatToolbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import p041ca.b;
import p047d.c;
import p062e.e;

/* JADX INFO: compiled from: FirmwareUpgradeActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/oplus/melody/ui/component/detail/automaticfirmwareupdate/FirmwareUpgradeActivity;", "Lcom/oplus/melody/ui/base/BaseActivity;", "<init>", "()V", "mStatementResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onStart", "openFragment", "Companion", "ui_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FirmwareUpgradeActivity extends Xa.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f25099s = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c<Intent> f25100r = registerForActivityResult(new e(), new d(this, 1));

    public final void I() {
        j jVarI = getSupportFragmentManager().I();
        getClassLoader();
        Fragment fragmentA = jVarI.a(FirmwareUpgradeFragment.class.getName());
        i.e(fragmentA, "instantiate(...)");
        fragmentA.setArguments(getIntent().getExtras());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0.c.d(supportFragmentManager, R.id.melody_ui_fragment_container, fragmentA, "FirmwareUpgradeFragment").j(true, true);
    }

    @Override // Xa.a, androidx.fragment.app.f, p016b.k, B.ActivityC0411h, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.melody_ui_activity_standard_with_blur_appbar);
        B(R.id.activity_standard_layout_main, false);
        MelodyCompatToolbar melodyCompatToolbar = (MelodyCompatToolbar) findViewById(R.id.toolbar);
        if (melodyCompatToolbar != null) {
            melodyCompatToolbar.k();
        }
        if (melodyCompatToolbar != null) {
            melodyCompatToolbar.l();
        }
        setSupportActionBar(melodyCompatToolbar);
        b.a().d();
        HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
        if (heyMelodyApplication == null) {
            i.j("context");
            throw null;
        }
        if (!"com.oplus.melody".equals(heyMelodyApplication.getPackageName()) || x.q()) {
            I();
            return;
        }
        Wa.a.u().getClass();
        Ge.b<List<l<String, Class<?>>>> bVar = h.h;
        h hVarA = h.a.a("/app/statement");
        hVarA.f("route_from", "FirmwareUpgradeActivity");
        hVarA.c(this, this.f25100r, -1);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // Xa.a, androidx.appcompat.app.h, androidx.fragment.app.f, android.app.Activity
    public final void onStart() {
        FirmwareUpgradeFragment firmwareUpgradeFragment;
        String str;
        int i10;
        EarphoneDTO earphoneDTOW;
        Fragment fragmentD = getSupportFragmentManager().D("FirmwareUpgradeFragment");
        if (fragmentD != null && (str = (firmwareUpgradeFragment = (FirmwareUpgradeFragment) fragmentD).f25131p) != null && (((i10 = firmwareUpgradeFragment.f25116Q) == 3 || i10 == 2) && ((firmwareUpgradeFragment.f25134s == null || FirmwareUpgradeViewModel.e(str) != 0) && (earphoneDTOW = AbstractC0926b.G().w(str)) != null && earphoneDTOW.getConnectionState() == 2))) {
            I();
        }
        super.onStart();
    }
}
