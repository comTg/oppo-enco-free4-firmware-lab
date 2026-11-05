package p326va;

import U8.ExecutorC0553p;
import U8.u;
import U8.w;
import android.os.Bundle;
import androidx.appcompat.widget.a;
import androidx.lifecycle.AbstractC0621s;
import com.oplus.melody.btsdk.api.data.UpgradeStateInfo;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.model.repository.earphone.EarphoneDTO;
import com.oplus.melody.model.repository.firmware.FirmwareDTO;
import com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import p059dd.x;
import p298ta.d;

/* JADX INFO: compiled from: FirmwareRepositoryClientImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f33437p = 0;

    @Override // p326va.a
    public final void a(String str) {
        Bundle bundleE = a.e("arg1", str);
        ExecutorC0553p executorC0553p = u.f6145a;
        u.d(16015, bundleE, null);
    }

    @Override // p326va.a
    public final AbstractC0621s<FirmwareDTO> c(String str) {
        return new w(16001, a.e("arg1", str), FirmwareDTO.class);
    }

    @Override // p326va.a
    public final AbstractC0621s<FirmwareUpgradeStateDTO> d(String str) {
        return new w(16002, a.e("arg1", str), FirmwareUpgradeStateDTO.class);
    }

    @Override // p326va.a
    public final int f(String str) {
        androidx.collection.a aVar = new androidx.collection.a();
        aVar.put("arg1", str);
        ExecutorC0553p executorC0553p = u.f6145a;
        Integer num = (Integer) u.f(C0885k.f22410a, 16008, aVar, new p207n8.a(6));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // p326va.a
    public final int g(String str) {
        androidx.collection.a aVar = new androidx.collection.a();
        aVar.put("arg1", str);
        ExecutorC0553p executorC0553p = u.f6145a;
        Integer num = (Integer) u.f(C0885k.f22410a, 16011, aVar, new p249q4.a(6));
        if (num != null) {
            return num.intValue();
        }
        return 255;
    }

    @Override // p326va.a
    public final boolean h(String str) {
        androidx.collection.a aVar = new androidx.collection.a();
        aVar.put("arg1", str);
        ExecutorC0553p executorC0553p = u.f6145a;
        Boolean bool = (Boolean) u.f(C0885k.f22410a, 16017, aVar, new d(2));
        return bool != null && bool.booleanValue();
    }

    @Override // p326va.a
    public final boolean i(String str) {
        androidx.collection.a aVar = new androidx.collection.a();
        aVar.put("arg1", str);
        ExecutorC0553p executorC0553p = u.f6145a;
        Boolean bool = (Boolean) u.f(C0885k.f22410a, 16007, aVar, new x(14));
        return bool != null && bool.booleanValue();
    }

    @Override // p326va.a
    public final CompletableFuture<FirmwareDTO> l(String str, String str2, String str3, String str4, String str5) {
        Bundle bundleF = a.f("arg1", str, "arg2", str2);
        bundleF.putString("arg3", str3);
        bundleF.putString("arg4", str4);
        bundleF.putString("arg5", str5);
        ExecutorC0553p executorC0553p = u.f6145a;
        return u.d(16003, bundleF, null).thenApply((Function) new x(13));
    }

    @Override // p326va.a
    public final void m(String str) {
        Bundle bundleE = a.e("arg1", str);
        ExecutorC0553p executorC0553p = u.f6145a;
        u.d(16006, bundleE, null);
    }

    @Override // p326va.a
    public final void n(String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("arg1", str);
        bundle.putBoolean("arg2", z10);
        ExecutorC0553p executorC0553p = u.f6145a;
        u.d(16018, bundle, null);
    }

    @Override // p326va.a
    public final void o(EarphoneDTO earphoneDTO, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("arg1", str);
        bundle.putParcelable("arg2", earphoneDTO);
        ExecutorC0553p executorC0553p = u.f6145a;
        u.d(16012, bundle, null);
    }

    @Override // p326va.a
    public final CompletableFuture<Void> p(String str, FirmwareDTO firmwareDTO, String str2, com.oplus.melody.model.repository.zenmode.d dVar) {
        Bundle bundle = new Bundle();
        bundle.putString("arg1", str);
        bundle.putParcelable("arg2", firmwareDTO);
        bundle.putString("arg3", str2);
        ExecutorC0553p executorC0553p = u.f6145a;
        return u.d(16016, bundle, com.oplus.melody.model.repository.zenmode.d.g(dVar)).thenApply((Function) new d(3));
    }

    @Override // p326va.a
    public final void b(UpgradeStateInfo upgradeStateInfo) {
    }

    @Override // p326va.a
    public final void j(UpgradeStateInfo upgradeStateInfo) {
    }

    @Override // p326va.a
    public final void k(UpgradeStateInfo upgradeStateInfo) {
    }
}
