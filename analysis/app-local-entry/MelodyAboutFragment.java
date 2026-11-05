package p089fb;

import G9.z;
import Ra.B;
import Te.l;
import Xa.b;
import Xa.h;
import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.f;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.util.C0876b;
import com.oplus.melody.common.util.C0891s;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.model.repository.earphone.AbstractC0926b;
import com.oplus.melody.model.repository.earphone.Q;
import com.oplus.melody.track.constant.AppConstant$FunctionType;
import com.oplus.melody.ui.widget.MelodyCompatToolbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

/* JADX INFO: compiled from: MelodyAboutFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oplus/melody/ui/component/detail/about/MelodyAboutFragment;", "Lcom/oplus/melody/ui/base/BaseCOUIPreferenceFragment;", "Landroidx/preference/Preference$OnPreferenceClickListener;", "<init>", "()V", "toolbar", "Lcom/oplus/melody/ui/widget/MelodyCompatToolbar;", "mHonorWallPreference", "Lcom/coui/appcompat/preference/COUIJumpPreference;", "address", "", "productId", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreatePreferences", "rootKey", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onPreferenceClick", "preference", "Landroidx/preference/Preference;", "Companion", "ui_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a extends b implements Preference.d {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public MelodyCompatToolbar f28122C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public COUIJumpPreference f28123D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f28124E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f28125F;

    @Override // androidx.preference.Preference.d
    public final boolean k(Preference preference) {
        i.f(preference, "preference");
        C0897y.c("MelodyAboutFragment", new Xb.a(preference, 4));
        if (!i.b(preference.getKey(), "pref_honor_wall_key")) {
            return true;
        }
        Wa.a.u().getClass();
        Ge.b<List<l<String, Class<?>>>> bVar = h.h;
        h hVarA = h.a.a("/ui/honor_wall");
        hVarA.f("product_id", this.f28125F);
        hVarA.b(requireActivity());
        B.j(AppConstant$FunctionType.HONOR_WALL.getFunType(), this.f28125F, this.f28124E, Q.x(AbstractC0926b.G().w(this.f28124E)), "");
        return true;
    }

    @Override // androidx.preference.g, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f6682z = false;
        setHasOptionsMenu(true);
    }

    @Override // com.coui.appcompat.preference.j, com.coui.appcompat.preference.g, androidx.preference.g, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        i.f(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        RecyclerView recyclerView = this.f12938c;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
        if (C0876b.b(requireActivity()) || C0876b.c(requireActivity())) {
            FrameLayout frameLayout = (FrameLayout) viewOnCreateView.findViewById(R.id.list_container);
            ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
            CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
            if (fVar != null) {
                fVar.setMarginStart((int) getResources().getDimension(com.heytap.headset.R.dimen.melody_ui_layout_margin_left_in_magic));
                fVar.setMarginEnd((int) getResources().getDimension(com.heytap.headset.R.dimen.melody_ui_layout_margin_left_in_magic));
            }
        }
        this.f28122C = (MelodyCompatToolbar) viewOnCreateView.findViewById(com.heytap.headset.R.id.toolbar);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem item) {
        i.f(item, "item");
        if (item.getItemId() == 16908332) {
            C0897y.b("MelodyAboutFragment", "onOptionsItemSelected home");
            requireActivity().finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // Xa.b, com.coui.appcompat.preference.j, com.coui.appcompat.preference.g, androidx.preference.g, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        i.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C0897y.c("MelodyAboutFragment", new z(25, this, view));
        f activity = getActivity();
        androidx.appcompat.app.h hVar = activity instanceof androidx.appcompat.app.h ? (androidx.appcompat.app.h) activity : null;
        if (hVar != null) {
            MelodyCompatToolbar melodyCompatToolbar = this.f28122C;
            if (melodyCompatToolbar != null) {
                hVar.setSupportActionBar(melodyCompatToolbar);
            }
            androidx.appcompat.app.a supportActionBar = hVar.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.t(com.heytap.headset.R.string.melody_common_device_detail_about);
            }
            androidx.appcompat.app.a supportActionBar2 = hVar.getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.o();
            }
            androidx.appcompat.app.a supportActionBar3 = hVar.getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.n(true);
            }
        }
        f activity2 = getActivity();
        this.f28124E = C0891s.h(activity2 != null ? activity2.getIntent() : null, "device_mac_info");
    }

    @Override // com.coui.appcompat.preference.g, androidx.preference.g
    public final void r() {
        WhitelistConfigDTO.Function function;
        COUIJumpPreference cOUIJumpPreference;
        q(com.heytap.headset.R.xml.melody_ui_about_preference);
        COUIJumpPreference cOUIJumpPreference2 = (COUIJumpPreference) a("pref_honor_wall_key");
        this.f28123D = cOUIJumpPreference2;
        if (cOUIJumpPreference2 != null) {
            cOUIJumpPreference2.setOnPreferenceClickListener(this);
        }
        f activity = getActivity();
        this.f28125F = C0891s.h(activity != null ? activity.getIntent() : null, "product_id");
        WhitelistConfigDTO whitelistConfigDTOC = La.a.f().c(this.f28125F, null);
        if (whitelistConfigDTOC != null && (function = whitelistConfigDTOC.getFunction()) != null && function.getHonorWall() == 1 && (cOUIJumpPreference = this.f28123D) != null) {
            cOUIJumpPreference.setVisible(true);
        }
        Preference preference = (COUIJumpPreference) a("pref_demo_testing_key");
        if (preference != null) {
            p041ca.b.a().c();
            PreferenceGroup parent = preference.getParent();
            if (parent != null) {
                parent.j(preference);
            }
        }
        Preference preference2 = (COUIPreference) a("pref_demo_version_key");
        if (preference2 != null) {
            p041ca.b.a().e();
            PreferenceGroup parent2 = preference2.getParent();
            if (parent2 != null) {
                parent2.j(preference2);
            }
        }
    }
}
