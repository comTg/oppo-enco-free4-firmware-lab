package com.oplus.melody.mydevices.devicecard.noisereduction;

import A.b;
import A9.AbstractC0350c;
import B9.C;
import B9.H;
import E9.q;
import E9.v;
import F9.a;
import Fd.l;
import M8.L;
import P9.g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.material.textfield.i;
import com.heytap.headset.R;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.util.J;
import com.oplus.melody.common.util.K;
import com.oplus.melody.common.util.u;
import com.oplus.melody.model.repository.earphone.AbstractC0764c;
import com.oplus.melody.model.repository.earphone.EarStatusDTO;
import com.oplus.melody.model.repository.earphone.EarphoneDTO;
import com.oplus.melody.model.repository.earphone.T;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import p262t4.d;

/* JADX INFO: loaded from: classes3.dex */
public class NoiseReductionCommand extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static CompletableFuture<Void> f19410a;

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        int i10;
        int protocolIndex;
        WhitelistConfigDTO.Function function;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            u.h("NoiseReductionCommand", "sendNoiseReductionCommand parameter error, contain null content");
            return;
        }
        try {
            i10 = Integer.parseInt(str);
        } catch (Exception unused) {
            b.h("sendNoiseReductionCommand parseInt type is invalid : ", str, "NoiseReductionCommand");
            i10 = -1;
        }
        if (i10 == -1) {
            b.h("sendNoiseReductionCommand parseInt type is invalid : ", str, "NoiseReductionCommand");
            return;
        }
        WhitelistConfigDTO whitelistConfigDTOC = AbstractC0350c.f().c(str3, str4);
        List<WhitelistConfigDTO.NoiseReductionMode> noiseReductionMode = (whitelistConfigDTOC == null || (function = whitelistConfigDTOC.getFunction()) == null) ? null : function.getNoiseReductionMode();
        if (noiseReductionMode == null) {
            protocolIndex = -1;
            break;
        }
        Iterator<WhitelistConfigDTO.NoiseReductionMode> it = noiseReductionMode.iterator();
        while (true) {
            if (!it.hasNext()) {
                protocolIndex = -1;
                break;
            }
            WhitelistConfigDTO.NoiseReductionMode next = it.next();
            if (next.getModeType() == i10) {
                protocolIndex = next.getProtocolIndex();
                break;
            }
        }
        if (protocolIndex == -1) {
            b.h("sendNoiseReductionCommand getProtocolIndexByType type is invalid, type : ", str, "NoiseReductionCommand");
            return;
        }
        if (K.u(context) && !J.b() && !H.c("melody-model-settings").getBoolean("has_request_notification_permission_from_card", false)) {
            H.c("melody-model-settings").edit().putBoolean("has_request_notification_permission_from_card", true).apply();
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add("type_notifications");
            bundle.putStringArrayList("key_permissions", arrayList);
            p256sd.b<List<l<String, Class<?>>>> bVar = g.f3188g;
            g gVarA = g.a.a("/app/permission");
            gVarA.f3190b.putExtra("route_value", (Parcelable) bundle);
            gVarA.a(9);
            gVarA.b(context);
        }
        EarphoneDTO earphoneDTOW = AbstractC0764c.E().w(str2);
        if (earphoneDTOW != null) {
            EarStatusDTO earStatus = earphoneDTOW.getEarStatus();
            List<Integer> earCapability = earphoneDTOW.getEarCapability();
            if ((!d.t(earCapability) ? T.j(265, earCapability) : false) && earStatus != null) {
                if (i.F(396308, str3) && !earStatus.bothInEar()) {
                    Toast.makeText(context, R.string.melody_mydevices_fit_detection_no_device, 0).show();
                    return;
                } else if (earStatus.bothNotInEar()) {
                    Toast.makeText(context, R.string.melody_mydevices_detail_main_need_wear_earphone, 0).show();
                    return;
                }
            }
        }
        CompletableFuture<Void> completableFuture = f19410a;
        if (completableFuture == null || completableFuture.isDone()) {
            f19410a = AbstractC0764c.E().k0(protocolIndex, str2).thenAccept((Consumer) new F9.b(context, str2, str5, i10)).whenComplete((BiConsumer<? super Void, ? super Throwable>) new C(context, 3));
        } else {
            f19410a = f19410a.thenCompose((Function<? super Void, ? extends CompletionStage<U>>) new a(context, str2, protocolIndex, i10, str5, 0));
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        u.c("NoiseReductionCommand", new v(1, intent));
        L.c.f2328c.a().post(new q(1, intent, context));
    }
}
