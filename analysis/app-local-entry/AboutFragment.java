package com.heytap.headset.component.about;

import A9.A;
import A9.z;
import Ab.DialogInterfaceOnClickListenerC0397t;
import Ab.E;
import Ab.j0;
import B8.u;
import G9.w;
import G9.x;
import Lc.d;
import Ra.B;
import Te.l;
import U8.C0539b;
import U8.C0543f;
import U8.Q;
import Xa.h;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.f;
import androidx.lifecycle.v;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.g;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.headset.BuildConfig;
import com.heytap.headset.HeyMelodyApplication;
import com.heytap.headset.R;
import com.oplus.melody.alive.component.speechfind.SpeechFindManager;
import com.oplus.melody.common.util.C0884j;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.common.util.S;
import com.oplus.melody.model.repository.earphone.AbstractC0926b;
import com.oplus.melody.track.constant.AppConstant$FunctionType;
import com.oplus.melody.ui.component.detail.privacyprotectioncenter.PrivacyProtectionCenterItem;
import com.oplus.melody.ui.widget.MelodyLongSummaryPreference;
import com.oplus.melody.ui.widget.MelodyUiCOUIJumpPreference;
import com.platform.account.webview.constant.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import p059dd.H;
import p220o4.c;

/* JADX INFO: compiled from: AboutFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u000b*\u0001$\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001c\u0010*\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020'H\u0016J\u0018\u00106\u001a\u00020'2\u0006\u00107\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u0016H\u0002J\u0018\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020\u00162\u0006\u0010;\u001a\u00020\u0016H\u0002J\u0012\u0010<\u001a\u00020'2\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u0010\u0010?\u001a\u00020'2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020AH\u0002J\b\u0010D\u001a\u00020'H\u0002J\u0010\u0010E\u001a\u00020'2\u0006\u0010F\u001a\u00020\u0006H\u0002J\b\u0010G\u001a\u00020'H\u0002J\b\u0010H\u001a\u00020'H\u0016J\b\u0010I\u001a\u00020AH\u0002J\n\u0010J\u001a\u0004\u0018\u00010AH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b \u0010!R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%¨\u0006L"}, d2 = {"Lcom/heytap/headset/component/about/AboutFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceFragment;", "Landroidx/preference/Preference$OnPreferenceClickListener;", "<init>", "()V", "mAddress", "", "mDeviceName", "mProductId", "privacyProtectionCenter", "Lcom/oplus/melody/ui/component/detail/privacyprotectioncenter/PrivacyProtectionCenterItem;", "supportedDeviceListPreference", "Lcom/coui/appcompat/preference/COUIJumpPreference;", "appVersionPreference", "Lcom/oplus/melody/ui/widget/MelodyUiCOUIJumpPreference;", "melodyAppVersionPreference", "caseNumPreference", "Lcom/oplus/melody/ui/widget/MelodyLongSummaryPreference;", "mHonorWallPreference", "downLoadState", "", "shouldShowAlreadyNewToast", "", "appUpdateDialog", "Landroidx/appcompat/app/AlertDialog;", "aboutViewModel", "Lcom/heytap/headset/component/about/AboutViewModel;", "getAboutViewModel", "()Lcom/heytap/headset/component/about/AboutViewModel;", "aboutViewModel$delegate", "Lkotlin/Lazy;", "appUpgradeFailedDialog", "getAppUpgradeFailedDialog", "()Landroidx/appcompat/app/AlertDialog;", "appUpgradeFailedDialog$delegate", "broadcastReceiver", "com/heytap/headset/component/about/AboutFragment$broadcastReceiver$1", "Lcom/heytap/headset/component/about/AboutFragment$broadcastReceiver$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreatePreferences", "rootKey", "onViewCreated", "view", "Landroid/view/View;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onPreferenceClick", "preference", "Landroidx/preference/Preference;", Constants.JS_ACTION_ON_RESUME, "refreshNewVersionUpdateUI", "refreshHeyMelody", "refreshMelody", "showAppUpdateDialog", "isHeyMelody", "currentInstalled", "onAppUpgradeInfoChange", "appUpgradeInfo", "Lcom/heytap/headset/repository/appupgrade/AppUpgradeInfoDTO;", "refreshNoNewVersion", "version", "", "refreshHasNewVersion", "newVersion", "jumpToHonorWallActivity", "jumpToPrivacyActivity", SpeechFindManager.TYPE, "jumpToCollectionListActivity", "onDestroy", "getCurrentAppVersionName", "getMelodyAppVersionName", "Companion", "HeyMelody_ballPallDomesticAallRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AboutFragment extends g implements Preference.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public MelodyUiCOUIJumpPreference f19874A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MelodyLongSummaryPreference f19875B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public COUIJumpPreference f19876C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f19878E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public androidx.appcompat.app.g f19879F;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f19882w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f19883x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f19884y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public MelodyUiCOUIJumpPreference f19885z;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f19877D = 1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Ge.b f19880G = kotlin.a.a(new z(this, 7));
    public final Ge.b H = kotlin.a.a(new A(this, 4));

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final a f19881I = new a();

    /* JADX INFO: compiled from: AboutFragment.kt */
    public static final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Bundle extras;
            if (C0539b.f6085l) {
                String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("from");
                C0897y.b("AboutFragment", "onReceive new version found!");
                boolean zB = i.b(string, BuildConfig.APPLICATION_ID);
                AboutFragment aboutFragment = AboutFragment.this;
                if (zB) {
                    aboutFragment.w(true, false);
                } else if (i.b(string, "com.oplus.melody")) {
                    aboutFragment.w(false, true);
                } else {
                    aboutFragment.w(true, true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: AboutFragment.kt */
    public static final class b implements v, kotlin.jvm.internal.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f19887a;

        public b(l lVar) {
            this.f19887a = lVar;
        }

        @Override // kotlin.jvm.internal.g
        public final Ge.a<?> a() {
            return this.f19887a;
        }

        @Override // androidx.lifecycle.v
        public final /* synthetic */ void b(Object obj) {
            this.f19887a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof v) && (obj instanceof kotlin.jvm.internal.g)) {
                return i.b(a(), ((kotlin.jvm.internal.g) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: renamed from: com.heytap.headset.component.about.AboutFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: AboutFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l<p220o4.a, Ge.l> {
        @Override // Te.l
        public final Ge.l invoke(p220o4.a aVar) {
            p220o4.a aVar2 = aVar;
            AboutFragment aboutFragment = (AboutFragment) this.receiver;
            aboutFragment.getClass();
            C0897y.c("AboutFragment", new Ub.a(aVar2, 4));
            if (aVar2 != null) {
                p041ca.b.a().f();
                int downloadState = aVar2.getDownloadState();
                aboutFragment.f19877D = downloadState;
                if (downloadState != 2) {
                    if (!aVar2.getHasNewVersion()) {
                        String strV = aboutFragment.v();
                        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference = aboutFragment.f19885z;
                        if (melodyUiCOUIJumpPreference != null) {
                            melodyUiCOUIJumpPreference.setSummary(((Object) strV) + " (" + aboutFragment.getResources().getString(R.string.melody_common_version_already_new) + ")");
                        }
                        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference2 = aboutFragment.f19885z;
                        if (melodyUiCOUIJumpPreference2 != null) {
                            melodyUiCOUIJumpPreference2.setSummaryTextColor(ColorStateList.valueOf(aboutFragment.getResources().getColor(R.color.heymelody_app_no_newversion, null)));
                        }
                        if (aboutFragment.f19878E) {
                            aboutFragment.f19878E = false;
                            HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
                            if (heyMelodyApplication == null) {
                                i.j("context");
                                throw null;
                            }
                            Toast.makeText(heyMelodyApplication, R.string.melody_common_version_already_new, 0).show();
                        }
                    } else if (aVar2.getNewVersionName().length() > 0) {
                        String newVersionName = aVar2.getNewVersionName();
                        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference3 = aboutFragment.f19885z;
                        if (melodyUiCOUIJumpPreference3 != null) {
                            melodyUiCOUIJumpPreference3.setSummary(((Object) newVersionName) + " (" + aboutFragment.getResources().getString(R.string.melody_common_version_new_find) + ")");
                        }
                        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference4 = aboutFragment.f19885z;
                        if (melodyUiCOUIJumpPreference4 != null) {
                            melodyUiCOUIJumpPreference4.setSummaryTextColor(ColorStateList.valueOf(aboutFragment.getResources().getColor(R.color.heymelody_app_has_newversion, null)));
                        }
                    }
                }
                int i10 = aboutFragment.f19877D;
                if (i10 == 2) {
                    String str = aboutFragment.getString(R.string.melody_common_upgrade_downing) + " " + aVar2.getDownloadProcess() + "%";
                    MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference5 = aboutFragment.f19885z;
                    if (melodyUiCOUIJumpPreference5 != null) {
                        melodyUiCOUIJumpPreference5.setSummary(str);
                    }
                    MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference6 = aboutFragment.f19885z;
                    if (melodyUiCOUIJumpPreference6 != null) {
                        melodyUiCOUIJumpPreference6.setSummaryTextColor(ColorStateList.valueOf(aboutFragment.getResources().getColor(R.color.heymelody_app_no_newversion, null)));
                    }
                } else if (i10 == 4 && aVar2.getDownloadFailedCode() == 20 && !((androidx.appcompat.app.g) aboutFragment.H.getValue()).isShowing()) {
                    ((androidx.appcompat.app.g) aboutFragment.H.getValue()).show();
                }
            }
            return Ge.l.f2444a;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.preference.Preference.d
    public final boolean k(Preference preference) {
        i.f(preference, "preference");
        C0897y.c("AboutFragment", new Pb.i(preference, 2));
        String key = preference.getKey();
        if (key != null) {
            switch (key.hashCode()) {
                case -355754120:
                    if (key.equals("key_protection_policy") && !Ma.z.a(0)) {
                        Wa.a.u().getClass();
                        Ge.b<List<l<String, Class<?>>>> bVar = h.h;
                        h hVarA = h.a.a("/ui/about/privacy");
                        hVarA.f("privacy_type", "privacy");
                        hVarA.b(requireActivity());
                    }
                    break;
                case -115458264:
                    if (key.equals("key_data_collect_list")) {
                        Wa.a.u().getClass();
                        Ge.b<List<l<String, Class<?>>>> bVar2 = h.h;
                        h.a.a("/heymelody_app/collection_list").b(requireActivity());
                        return true;
                    }
                    break;
                case 206500570:
                    if (key.equals("key_app_version")) {
                        if (C0539b.f6085l) {
                            x(true, true);
                            return true;
                        }
                        p041ca.b.a().d();
                        p041ca.b.a().f();
                        if (!H.a(requireActivity())) {
                            C0897y.b("AboutFragment", "onPreferenceClick request PERMISSIONS_TYPE_NOTIFICATIONS");
                            return true;
                        }
                        if (this.f19877D != 2) {
                            this.f19878E = true;
                            c.f31129c.getClass();
                            if (!C0539b.f6085l) {
                                C0897y.b("AppUpgradeRepository", "checkUpgrade");
                                c.f31130p.m(null);
                                c.a aVar = p220o4.b.f31127a;
                                ForkJoinPool.commonPool().execute(new d(10));
                                return true;
                            }
                        }
                    }
                    break;
                case 345222390:
                    if (key.equals("key_supported_device_list")) {
                        Wa.a.u().getClass();
                        Ge.b<List<l<String, Class<?>>>> bVar3 = h.h;
                        h.a.a("/heymelody_app/about/supported_devices").b(requireActivity());
                        return true;
                    }
                    break;
                case 1082179531:
                    if (key.equals("key_melody_app_version") && C0539b.f6085l) {
                        CompletableFuture.supplyAsync(new C9.g(7)).whenCompleteAsync((BiConsumer) new x(new w(this, 6), 13), (Executor) Q.c.f6062b);
                        return true;
                    }
                    break;
                case 1146331540:
                    if (key.equals("key_demo_testing")) {
                        Ge.b<List<l<String, Class<?>>>> bVar4 = h.h;
                        h hVarA2 = h.a.a("/demo_beta/main");
                        hVarA2.f("device_mac_info", this.f19882w);
                        hVarA2.e(this);
                        return true;
                    }
                    break;
                case 1196172895:
                    if (key.equals("key_honor_wall")) {
                        Wa.a.u().getClass();
                        Ge.b<List<l<String, Class<?>>>> bVar5 = h.h;
                        h hVarA3 = h.a.a("/ui/honor_wall");
                        hVarA3.f("product_id", this.f19884y);
                        hVarA3.b(requireActivity());
                        B.j(AppConstant$FunctionType.HONOR_WALL.getFunType(), this.f19884y, this.f19882w, com.oplus.melody.model.repository.earphone.Q.x(AbstractC0926b.G().w(this.f19882w)), "");
                        return true;
                    }
                    break;
            }
        }
        return true;
    }

    @Override // androidx.preference.g, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C0897y.b("AboutFragment", "onCreate");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        androidx.appcompat.app.g gVar;
        super.onDestroy();
        androidx.appcompat.app.g gVar2 = this.f19879F;
        if (gVar2 != null && gVar2.isShowing() && (gVar = this.f19879F) != null) {
            gVar.dismiss();
        }
        this.f19879F = null;
        if (C0539b.f6085l) {
            C0884j.o(getContext(), this.f19881I);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem item) {
        i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        requireActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ForkJoinPool.commonPool().execute(new E(this, 17));
        if (C0539b.f6085l) {
            w(true, true);
        }
    }

    @Override // com.coui.appcompat.preference.g, androidx.preference.g, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        COUIToolbar cOUIToolbar;
        i.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C0897y.b("AboutFragment", "onViewCreated");
        setHasOptionsMenu(true);
        f activity = getActivity();
        androidx.appcompat.app.h hVar = activity instanceof androidx.appcompat.app.h ? (androidx.appcompat.app.h) activity : null;
        if (hVar != null) {
            if (((COUIToolbar) hVar.findViewById(R.id.toolbar)) == null && (cOUIToolbar = (COUIToolbar) hVar.findViewById(R.id.toolbar)) != null) {
                hVar.setSupportActionBar(cOUIToolbar);
            }
            androidx.appcompat.app.a supportActionBar = hVar.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.t(R.string.melody_common_device_detail_about);
            }
            androidx.appcompat.app.a supportActionBar2 = hVar.getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.o();
            }
            androidx.appcompat.app.a supportActionBar3 = hVar.getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.q(R.drawable.coui_back_arrow);
            }
            androidx.appcompat.app.a supportActionBar4 = hVar.getSupportActionBar();
            if (supportActionBar4 != null) {
                supportActionBar4.n(true);
            }
        }
        p041ca.b.a().d();
        ((AboutViewModel) this.f19880G.getValue()).getClass();
        c.f31129c.getClass();
        C0543f.b(c.f31130p).e(getViewLifecycleOwner(), new b(new AnonymousClass2(1, this, AboutFragment.class, "onAppUpgradeInfoChange", "onAppUpgradeInfoChange(Lcom/heytap/headset/repository/appupgrade/AppUpgradeInfoDTO;)V", 0)));
        C0543f.g(La.a.f().j(), new A9.i(11)).e(getViewLifecycleOwner(), new b(new Z3.a(this, 0)));
        if (C0539b.f6085l) {
            p041ca.b.a().d();
        }
    }

    @Override // com.coui.appcompat.preference.g, androidx.preference.g
    public final void r() {
        q(R.xml.heymelody_app_about);
        C0897y.b("AboutFragment", "onCreatePreferences");
        Bundle arguments = getArguments();
        this.f19882w = arguments != null ? arguments.getString("device_mac_info") : null;
        Bundle arguments2 = getArguments();
        this.f19883x = arguments2 != null ? arguments2.getString("device_name") : null;
        Bundle arguments3 = getArguments();
        this.f19884y = arguments3 != null ? arguments3.getString("product_id") : null;
        COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) a("key_honor_wall");
        this.f19876C = cOUIJumpPreference;
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(this);
        }
        COUIJumpPreference cOUIJumpPreference2 = this.f19876C;
        if (cOUIJumpPreference2 != null) {
            cOUIJumpPreference2.setVisible(false);
        }
        PrivacyProtectionCenterItem privacyProtectionCenterItem = (PrivacyProtectionCenterItem) a("key_privacy_protection_center");
        if (privacyProtectionCenterItem != null) {
            privacyProtectionCenterItem.setAddress(this.f19882w);
        }
        COUIJumpPreference cOUIJumpPreference3 = (COUIJumpPreference) a("key_supported_device_list");
        if (C0539b.f6085l) {
            if (cOUIJumpPreference3 != null) {
                cOUIJumpPreference3.setVisible(false);
            }
            COUIJumpPreference cOUIJumpPreference4 = (COUIJumpPreference) a("key_account_info");
            if (cOUIJumpPreference4 != null) {
                cOUIJumpPreference4.setVisible(false);
            }
        } else {
            if (cOUIJumpPreference3 != null) {
                cOUIJumpPreference3.setOnPreferenceClickListener(this);
            }
            p041ca.b.a().f();
        }
        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference = (MelodyUiCOUIJumpPreference) a("key_app_version");
        this.f19885z = melodyUiCOUIJumpPreference;
        if (melodyUiCOUIJumpPreference != null) {
            melodyUiCOUIJumpPreference.setOnPreferenceClickListener(this);
        }
        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference2 = this.f19885z;
        if (melodyUiCOUIJumpPreference2 != null) {
            melodyUiCOUIJumpPreference2.setSummary(v());
        }
        MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference3 = this.f19885z;
        if (melodyUiCOUIJumpPreference3 != null) {
            melodyUiCOUIJumpPreference3.hideJumpView(true);
        }
        if (C0539b.f6085l) {
            MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference4 = (MelodyUiCOUIJumpPreference) a("key_melody_app_version");
            this.f19874A = melodyUiCOUIJumpPreference4;
            if (melodyUiCOUIJumpPreference4 != null) {
                melodyUiCOUIJumpPreference4.setVisible(true);
            }
            MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference5 = this.f19874A;
            if (melodyUiCOUIJumpPreference5 != null) {
                melodyUiCOUIJumpPreference5.setOnPreferenceClickListener(this);
            }
            MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference6 = this.f19874A;
            if (melodyUiCOUIJumpPreference6 != null) {
                melodyUiCOUIJumpPreference6.hideJumpView(true);
            }
        } else {
            MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference7 = this.f19885z;
            if (melodyUiCOUIJumpPreference7 != null) {
                melodyUiCOUIJumpPreference7.setSummaryTextColor(ColorStateList.valueOf(getResources().getColor(R.color.heymelody_app_no_newversion, null)));
            }
        }
        Preference preference = (COUIJumpPreference) a("key_demo_testing");
        if (preference != null) {
            p041ca.b.a().c();
            PreferenceGroup parent = preference.getParent();
            if (parent != null) {
                parent.j(preference);
            }
        }
        MelodyLongSummaryPreference melodyLongSummaryPreference = (MelodyLongSummaryPreference) a("key_case_num");
        this.f19875B = melodyLongSummaryPreference;
        if (melodyLongSummaryPreference != null) {
            melodyLongSummaryPreference.f26419c = true;
        }
        if (melodyLongSummaryPreference != null) {
            melodyLongSummaryPreference.setBackgroundAnimationEnabled(false);
        }
        p041ca.b.a().d();
        CompletableFuture.supplyAsync(new X7.b(this, 4)).thenAcceptAsync((Consumer) new j0(new Z3.a(this, 1), 15), (Executor) Q.c.f6062b).exceptionally((Function<Throwable, ? extends Void>) new Da.f(19));
    }

    public final String v() {
        p041ca.b.a().g();
        String strO = S.o();
        i.c(strO);
        return strO;
    }

    public final void w(boolean z10, boolean z11) {
        if (z10) {
            Object obj = p181la.a.f30685c;
            if (p181la.a.C0295a.a().d(null, false)) {
                MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference = this.f19885z;
                if (melodyUiCOUIJumpPreference != null) {
                    melodyUiCOUIJumpPreference.setOnPreferenceClickListener(this);
                }
                MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference2 = this.f19885z;
                if (melodyUiCOUIJumpPreference2 != null) {
                    melodyUiCOUIJumpPreference2.setEndRedDotMode(1);
                }
                MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference3 = this.f19885z;
                if (melodyUiCOUIJumpPreference3 != null) {
                    melodyUiCOUIJumpPreference3.hideJumpView(false);
                }
            } else {
                MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference4 = this.f19885z;
                if (melodyUiCOUIJumpPreference4 != null) {
                    melodyUiCOUIJumpPreference4.setEndRedDotMode(0);
                }
                MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference5 = this.f19885z;
                if (melodyUiCOUIJumpPreference5 != null) {
                    melodyUiCOUIJumpPreference5.setOnPreferenceClickListener(null);
                }
                MelodyUiCOUIJumpPreference melodyUiCOUIJumpPreference6 = this.f19885z;
                if (melodyUiCOUIJumpPreference6 != null) {
                    melodyUiCOUIJumpPreference6.hideJumpView(true);
                }
            }
        }
        if (z11) {
            CompletableFuture.supplyAsync(new Kb.h(this, 20)).whenCompleteAsync((BiConsumer) new u(new Ic.B(this, 5), 16), (Executor) Q.c.f6062b);
        }
    }

    public final void x(boolean z10, boolean z11) {
        String str;
        String string;
        androidx.appcompat.app.g gVar = this.f19879F;
        if (gVar != null && gVar.isShowing()) {
            C0897y.y("AboutFragment", "showAppUpdateDialog appUpdateDialog is showing!");
            return;
        }
        int i10 = R.string.melody_common_goto_update;
        if (z10) {
            HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
            if (heyMelodyApplication == null) {
                i.j("context");
                throw null;
            }
            string = heyMelodyApplication.getString(R.string.melody_common_firmware_find_new_version_title);
            i.e(string, "getString(...)");
            HeyMelodyApplication heyMelodyApplication2 = C0885k.f22410a;
            if (heyMelodyApplication2 == null) {
                i.j("context");
                throw null;
            }
            String string2 = heyMelodyApplication2.getString(R.string.melody_common_remind_app_update_dialog_content);
            i.e(string2, "getString(...)");
            HeyMelodyApplication heyMelodyApplication3 = C0885k.f22410a;
            if (heyMelodyApplication3 == null) {
                i.j("context");
                throw null;
            }
            String strE = S.e(heyMelodyApplication3);
            p041ca.b.a().d();
            HeyMelodyApplication heyMelodyApplication4 = C0885k.f22410a;
            if (heyMelodyApplication4 == null) {
                i.j("context");
                throw null;
            }
            str = String.format(string2, Arrays.copyOf(new Object[]{strE, heyMelodyApplication4.getString(R.string.melody_common_oplus_app_store)}, 2));
        } else {
            HeyMelodyApplication heyMelodyApplication5 = C0885k.f22410a;
            if (heyMelodyApplication5 == null) {
                i.j("context");
                throw null;
            }
            String string3 = heyMelodyApplication5.getString(R.string.melody_common_melody_app_service);
            i.e(string3, "getString(...)");
            if (z11) {
                HeyMelodyApplication heyMelodyApplication6 = C0885k.f22410a;
                if (heyMelodyApplication6 == null) {
                    i.j("context");
                    throw null;
                }
                string = heyMelodyApplication6.getString(R.string.melody_common_firmware_find_new_version_title);
                i.e(string, "getString(...)");
                HeyMelodyApplication heyMelodyApplication7 = C0885k.f22410a;
                if (heyMelodyApplication7 == null) {
                    i.j("context");
                    throw null;
                }
                String string4 = heyMelodyApplication7.getString(R.string.melody_common_remind_app_update_dialog_content);
                i.e(string4, "getString(...)");
                p041ca.b.a().d();
                HeyMelodyApplication heyMelodyApplication8 = C0885k.f22410a;
                if (heyMelodyApplication8 == null) {
                    i.j("context");
                    throw null;
                }
                str = String.format(string4, Arrays.copyOf(new Object[]{string3, heyMelodyApplication8.getString(R.string.melody_common_oplus_app_store)}, 2));
            } else {
                HeyMelodyApplication heyMelodyApplication9 = C0885k.f22410a;
                if (heyMelodyApplication9 == null) {
                    i.j("context");
                    throw null;
                }
                String string5 = heyMelodyApplication9.getString(R.string.melody_common_melody_app_not_install_msg);
                i.e(string5, "getString(...)");
                str = String.format(string5, Arrays.copyOf(new Object[]{string3, string3}, 2));
                i10 = R.string.melody_common_goto_download;
                string = string3;
            }
        }
        f fVarRequireActivity = requireActivity();
        i.e(fVarRequireActivity, "requireActivity(...)");
        X8.b bVar = new X8.b(fVarRequireActivity);
        bVar.r(string);
        bVar.h(str);
        bVar.o(i10, new Z3.b(z10, this));
        bVar.i(R.string.dialog_cancel, new DialogInterfaceOnClickListenerC0397t(this, 12));
        this.f19879F = bVar.setOnDismissListener(new Kb.w(1)).setCancelable(false).show();
        C0897y.b("AboutFragment", "showAppUpdateDialog appUpdateDialog show!");
        androidx.appcompat.app.g gVar2 = this.f19879F;
        if (gVar2 != null) {
            gVar2.setCanceledOnTouchOutside(false);
        }
    }
}
