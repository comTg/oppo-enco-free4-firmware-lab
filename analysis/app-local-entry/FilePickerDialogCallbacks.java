package Ab;

import Ic.G0;
import Ic.c1;
import Ic.h1;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import com.heytap.headset.R;
import com.heytap.headset.component.about.AboutFragment;
import com.heytap.webview.extension.fragment.WebChromeClient;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.melody.common.util.C0876b;
import com.oplus.melody.common.util.C0879e;
import com.oplus.melody.common.util.C0884j;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.leaudio.LeFilterConstants;
import com.oplus.melody.track.constant.AppConstant$UserAction;
import com.oplus.melody.ui.component.detail.dress.custom.CustomDressActivity;
import com.oplus.melody.ui.component.detail.dress.custom.CustomDressViewModel;
import com.oplus.melody.ui.component.hearingenhance.EarScanFragmentV2;
import com.oplus.melody.ui.component.hearingenhance.HearingEnhancementActivity;
import java.util.ArrayList;

/* JADX INFO: renamed from: Ab.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0397t implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f420b;

    public /* synthetic */ DialogInterfaceOnClickListenerC0397t(Object obj, int i10) {
        this.f419a = i10;
        this.f420b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = 0;
        Object obj = this.f420b;
        switch (this.f419a) {
            case 0:
                ((Z) obj).f275Q.dismiss();
                return;
            case 1:
                ArrayList<String> arrayList = Cc.q.f1167U;
                Cc.q qVar = (Cc.q) obj;
                androidx.fragment.app.f activity = qVar.getActivity();
                if (activity == null) {
                    C0897y.h("FindDeviceFragment", "bg location request, activity is null!");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                p041ca.b.a().d();
                C0876b.d(activity, DataTypeConstants.APP_LOG, arrayList2, false);
                Ma.x.B(qVar.f1173F);
                return;
            case 2:
                dialogInterface.dismiss();
                ((G9.e) obj).t();
                return;
            case 3:
                EarScanFragmentV2 earScanFragmentV2 = (EarScanFragmentV2) obj;
                androidx.appcompat.app.g gVar = earScanFragmentV2.f26094A;
                if (gVar != null) {
                    gVar.dismiss();
                }
                earScanFragmentV2.x();
                return;
            case 4:
                G0 g10 = (G0) obj;
                if (g10.f2903C != null) {
                    g10.y();
                    return;
                }
                return;
            case 5:
                c1 c1Var = (c1) obj;
                androidx.fragment.app.f fVar = c1Var.f3102u;
                if (fVar != null) {
                    ((HearingEnhancementActivity) fVar).Y(false);
                }
                c1Var.f3092E.e(1);
                c1Var.f3092E.notifyDataSetChanged();
                return;
            case 6:
                androidx.appcompat.app.g gVar2 = ((h1) obj).f3151s;
                if (gVar2 != null) {
                    gVar2.dismiss();
                    return;
                }
                return;
            case 7:
                C0897y.b("GameSoundMutexHelper", "dealMutexNoticeDialog setNegativeButton");
                androidx.appcompat.app.g gVar3 = Kb.y.f3671e;
                if (gVar3 != null) {
                    gVar3.dismiss();
                }
                ((Kb.y.a) obj).a();
                return;
            case 8:
                ((androidx.fragment.app.f) obj).finish();
                return;
            case 9:
                Lc.o.a aVar = ((Lc.o) obj).f3898b;
                if (aVar != null) {
                    aVar.b();
                    return;
                }
                return;
            case 10:
                ((Pb.g) obj).f4864u.dismiss();
                return;
            case 11:
                com.oplus.melody.ui.component.control.a aVar2 = (com.oplus.melody.ui.component.control.a) obj;
                aVar2.getClass();
                if (Ma.z.a(0)) {
                    C0897y.h("BaseEarControlFragment", "item click too frequently, return");
                    return;
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                Intent intent = new Intent("action.oplus.accessibilityassistant.global.settings");
                intent.setPackage("com.coloros.accessibilityassistant");
                intent.putExtra("fromEar", true);
                intent.putExtra("routingType", 1);
                androidx.fragment.app.f context = aVar2.requireActivity();
                kotlin.jvm.internal.i.f(context, "context");
                C0884j.j(context, intent, null);
                return;
            case 12:
                C0897y.b("AboutFragment", "setNegativeButton");
                androidx.appcompat.app.g gVar4 = ((AboutFragment) obj).f19879F;
                if (gVar4 != null) {
                    gVar4.dismiss();
                    return;
                }
                return;
            case 13:
                Za.e eVar = (Za.e) obj;
                eVar.f7778v = true;
                eVar.d();
                eVar.f7770b.dismiss();
                Za.f.a aVar3 = eVar.f7763E;
                if (aVar3 != null) {
                    C0897y.b("MultiSelectListPreferenceDialogFragment", "onCreateDialog onCancel: start dismiss...");
                    Za.f fVar2 = aVar3.f7768a;
                    if (fVar2.isAdded()) {
                        C0897y.b("MultiSelectListPreferenceDialogFragment", "onCancel: is Added, start dismiss ...");
                        fVar2.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                int i12 = WebChromeClient.f20208b;
                JsResult result = (JsResult) obj;
                kotlin.jvm.internal.i.f(result, "$result");
                result.confirm();
                dialogInterface.dismiss();
                return;
            case 15:
                int i13 = WebChromeClient.f20208b;
                JsPromptResult result2 = (JsPromptResult) obj;
                kotlin.jvm.internal.i.f(result2, "$result");
                result2.cancel();
                dialogInterface.dismiss();
                return;
            case 16:
                com.oplus.melody.ui.component.detail.zenmode.scene.f.b bVar = (com.oplus.melody.ui.component.detail.zenmode.scene.f.b) obj;
                bVar.getClass();
                com.oplus.melody.leaudio.b.C0246b.f23939a.b(bVar.f26021a, bVar.f26022b.f26005F, LeFilterConstants.FunType.ZEN_MODE.getFunType(), new p035c3.d(bVar, 10));
                return;
            case 17:
                p072eb.r rVar = (p072eb.r) obj;
                rVar.f27811M.dismiss();
                rVar.y(false, AppConstant$UserAction.ACTION_CANCEL);
                return;
            case 18:
                int i14 = CustomDressActivity.f25364r0;
                CustomDressActivity customDressActivity = (CustomDressActivity) obj;
                if (i10 == 0) {
                    try {
                        C0897y.c("CustomDressActivity", new com.oplus.melody.btsdk.protocol.commands.u(22));
                        p047d.c<p047d.i> cVar = customDressActivity.f25402m0;
                        e.b.c cVar2 = e.b.c.f27141a;
                        int i15 = Build.VERSION.SDK_INT;
                        if (i15 >= 33 || (i15 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                            MediaStore.getPickImagesMaxLimit();
                        }
                        p062e.b.AbstractC0255b.a defaultTab = p062e.b.AbstractC0255b.a.f27139a;
                        kotlin.jvm.internal.i.f(defaultTab, "defaultTab");
                        if (i15 >= 33 || (i15 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                            MediaStore.getPickImagesMaxLimit();
                        }
                        p047d.i iVar = new p047d.i();
                        iVar.f26816a = cVar2;
                        iVar.f26817b = defaultTab;
                        cVar.a(iVar);
                    } catch (Exception e3) {
                        C0897y.i("CustomDressActivity", "pick media error: ", e3);
                        try {
                            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent2.addCategory("android.intent.category.OPENABLE");
                            intent2.setType("*/*");
                            intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                            customDressActivity.f25403n0.a(intent2);
                        } catch (Exception e10) {
                            C0897y.i("CustomDressActivity", "pick document error: ", e10);
                        }
                    }
                    CustomDressViewModel customDressViewModel = customDressActivity.f25373J;
                    if (customDressViewModel == null) {
                        kotlin.jvm.internal.i.j("mViewModel");
                        throw null;
                    }
                    Ra.B.e(13, null, customDressViewModel.f25428d, customDressViewModel.f25426b);
                    break;
                } else if (i10 == 1) {
                    if (!com.oplus.melody.common.util.S.u(customDressActivity) || C.a.a(customDressActivity, "android.permission.CAMERA") == 0) {
                        customDressActivity.M();
                    } else if (!Ma.x.c("melody-model-settings").getBoolean("camera_permission_handled", false) || customDressActivity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        customDressActivity.f25404o0.a("android.permission.CAMERA");
                    } else {
                        X8.b bVar2 = new X8.b(customDressActivity);
                        bVar2.q(R.string.melody_ui_import_eq_camera_permission_title);
                        bVar2.h(customDressActivity.getString(R.string.melody_ui_custom_dress_camera_permission_message, com.oplus.melody.common.util.S.e(customDressActivity)));
                        bVar2.i(R.string.melody_ui_common_cancel, null);
                        bVar2.o(R.string.melody_common_drop_detection_notification_permissions_dialog_setting, new p340wb.f(customDressActivity, i11));
                        bVar2.show();
                    }
                    CustomDressViewModel customDressViewModel2 = customDressActivity.f25373J;
                    if (customDressViewModel2 == null) {
                        kotlin.jvm.internal.i.j("mViewModel");
                        throw null;
                    }
                    Ra.B.e(14, null, customDressViewModel2.f25428d, customDressViewModel2.f25426b);
                }
                androidx.appcompat.app.g gVar5 = customDressActivity.f25391b0;
                if (gVar5 != null) {
                    gVar5.dismiss();
                    return;
                }
                return;
            default:
                p370yc.b bVar3 = (p370yc.b) obj;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("android.permission.READ_PHONE_STATE");
                if (C0879e.a(arrayList3)) {
                    C0897y.h("ZenModeFragment", "jumpToApplicationSettings permList is empty!");
                    return;
                }
                androidx.fragment.app.f activity2 = bVar3.getActivity();
                if (activity2 == null) {
                    C0897y.h("ZenModeFragment", "jumpToApplicationSettings activity is null!");
                    return;
                } else {
                    p041ca.b.a().d();
                    C0876b.d(activity2, DataTypeConstants.APP_LOG, arrayList3, false);
                    return;
                }
        }
    }
}
