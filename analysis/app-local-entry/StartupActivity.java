package com.heytap.headset.component.startup;

import Te.l;
import U8.C0539b;
import W.d;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Q;
import androidx.lifecycle.S;
import androidx.lifecycle.v;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.headset.R;
import com.heytap.headset.component.mydevicelist.MyDeviceCardListViewModel;
import com.heytap.headset.component.mydevicelist.MyDeviceListViewModel;
import com.oplus.melody.common.util.C0888n;
import com.oplus.melody.common.util.C0897y;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ForkJoinPool;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;
import p082f4.b;
import p112h4.h;
import p129i4.c;

/* JADX INFO: compiled from: StartupActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\u001c\u0010\u0017\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J \u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0002J0\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0007H\u0002J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0002J\b\u0010.\u001a\u00020\u0013H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/heytap/headset/component/startup/StartupActivity;", "Lcom/oplus/melody/ui/base/BaseActivity;", "<init>", "()V", "mainHandler", "Landroid/os/Handler;", "hasRouteAway", "", "mStatementDialog", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "mUseBasicFunctionsDialog", "deviceItemMap", "", "", "Lcom/heytap/headset/component/mydevicelist/MyDeviceItemVO;", "hasOplusDevice", "mRuntimePermissionAlert", "Lcom/heytap/headset/widget/RuntimePermissionAlert;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setCustomTheme", "onDeviceItemListChange", "itemMap", "checkConnectDevice", "delay", "", "goStartScanPage", "checkAgreeStatement", "showUseBasicFunctionsOnlyDialog", "hasPrivacyStatementAcceptedRecord", "getStatementInfo", "", "hasStatementAcceptedRecord", "isPrivacyStatementVersionChanged", "isUserAgreementStatementVersionChanged", "getStatementSpannableString", "Landroid/text/SpannableStringBuilder;", "statementContent", "privacyStatement", "userAgreement", "hasPrivacySpan", "hasUserAgreementSpan", "getUseBasicFunctionsOnlyInfo", "getFunctionLimitedInfo", "onDestroy", "Companion", "HeyMelody_ballPallDomesticAallRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StartupActivity extends Xa.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f20086y = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f20088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public COUIBottomSheetDialog f20089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public COUIBottomSheetDialog f20090u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f20092w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p335w4.a f20093x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f20087r = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<String, p082f4.a> f20091v = kotlin.collections.a.l0();

    /* JADX INFO: compiled from: StartupActivity.kt */
    public static final class a implements v, g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FunctionReferenceImpl f20094a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(l lVar) {
            this.f20094a = (FunctionReferenceImpl) lVar;
        }

        @Override // kotlin.jvm.internal.g
        public final Ge.a<?> a() {
            return this.f20094a;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [Te.l, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // androidx.lifecycle.v
        public final /* synthetic */ void b(Object obj) {
            this.f20094a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof v) && (obj instanceof g)) {
                return i.b(a(), ((g) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: renamed from: com.heytap.headset.component.startup.StartupActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: StartupActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<Map<String, ? extends p082f4.a>, Ge.l> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Te.l
        public final Ge.l invoke(Map<String, ? extends p082f4.a> map) {
            Map<String, ? extends p082f4.a> p10 = map;
            i.f(p10, "p0");
            StartupActivity startupActivity = (StartupActivity) this.receiver;
            int i10 = StartupActivity.f20086y;
            startupActivity.getClass();
            C0897y.c("StartupActivity", new c(p10, 0));
            startupActivity.f20091v = p10;
            return Ge.l.f2444a;
        }
    }

    /* JADX INFO: renamed from: com.heytap.headset.component.startup.StartupActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: StartupActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l<Map<String, ? extends p082f4.a>, Ge.l> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Te.l
        public final Ge.l invoke(Map<String, ? extends p082f4.a> map) {
            Map<String, ? extends p082f4.a> p10 = map;
            i.f(p10, "p0");
            StartupActivity startupActivity = (StartupActivity) this.receiver;
            int i10 = StartupActivity.f20086y;
            startupActivity.getClass();
            C0897y.c("StartupActivity", new c(p10, 0));
            startupActivity.f20091v = p10;
            return Ge.l.f2444a;
        }
    }

    @Override // Xa.a
    public final void C() {
        if (C0539b.f6085l) {
            setTheme(R.style.combine_heymelody_app_start);
        }
    }

    public final void I() {
        if (C0539b.f6085l) {
            ForkJoinPool.commonPool().execute(new com.google.android.material.textfield.g(this, 25));
        }
        this.f20087r.postDelayed(new p120hc.a(this, 2), 500L);
    }

    public final void J() {
        C0897y.b("StartupActivity", "goStartScanPage");
        this.f20087r.postDelayed(new h(this, 3), 500L);
    }

    @Override // Xa.a, androidx.fragment.app.f, p016b.k, B.ActivityC0411h, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        StartupActivity startupActivity;
        if (Build.VERSION.SDK_INT >= 28) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        super.onCreate(savedInstanceState);
        C0888n.l(this, false, false);
        setContentView(R.layout.heymelody_app_activity_startup);
        B(R.id.startup_layout, true);
        if (C0539b.f6085l) {
            S store = getViewModelStore();
            Q.b factory = getDefaultViewModelProviderFactory();
            V.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
            i.f(store, "store");
            i.f(factory, "factory");
            d dVarC = C0.c.c(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            kotlin.jvm.internal.c cVarA = k.a(MyDeviceCardListViewModel.class);
            String strA = cVarA.a();
            if (strA == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            startupActivity = this;
            ((MyDeviceCardListViewModel) dVarC.a(cVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA))).e(this).e(this, new a(new AnonymousClass1(1, this, StartupActivity.class, "onDeviceItemListChange", "onDeviceItemListChange(Ljava/util/Map;)V", 0)));
        } else {
            startupActivity = this;
            S store2 = getViewModelStore();
            Q.b factory2 = getDefaultViewModelProviderFactory();
            V.a defaultViewModelCreationExtras2 = getDefaultViewModelCreationExtras();
            i.f(store2, "store");
            i.f(factory2, "factory");
            d dVarC2 = C0.c.c(defaultViewModelCreationExtras2, "defaultCreationExtras", store2, factory2, defaultViewModelCreationExtras2);
            kotlin.jvm.internal.c cVarA2 = k.a(MyDeviceListViewModel.class);
            String strA2 = cVarA2.a();
            if (strA2 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((MyDeviceListViewModel) dVarC2.a(cVarA2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA2))).e(this).e(this, new a(new AnonymousClass2(1, startupActivity, StartupActivity.class, "onDeviceItemListChange", "onDeviceItemListChange(Ljava/util/Map;)V", 0)));
        }
        WeakHashMap<Activity, p335w4.a> weakHashMap = p335w4.a.f33736s;
        startupActivity.f20093x = p335w4.a.C0348a.a(this);
        startupActivity.f20087r.postDelayed(new b(this, 8), 500L);
        p041ca.b.a().d();
    }

    @Override // Xa.a, androidx.appcompat.app.h, androidx.fragment.app.f, android.app.Activity
    public final void onDestroy() {
        COUIBottomSheetDialog cOUIBottomSheetDialog;
        COUIBottomSheetDialog cOUIBottomSheetDialog2;
        super.onDestroy();
        COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.f20089t;
        if (cOUIBottomSheetDialog3 != null && cOUIBottomSheetDialog3.isShowing() && (cOUIBottomSheetDialog2 = this.f20089t) != null) {
            cOUIBottomSheetDialog2.dismiss();
        }
        this.f20089t = null;
        COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.f20090u;
        if (cOUIBottomSheetDialog4 != null && cOUIBottomSheetDialog4.isShowing() && (cOUIBottomSheetDialog = this.f20090u) != null) {
            cOUIBottomSheetDialog.dismiss();
        }
        this.f20090u = null;
    }
}
