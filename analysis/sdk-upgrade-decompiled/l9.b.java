package l9;
public final class b extends l9.a {
    public static final synthetic int j;

    public final void a(String p3)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p3);
        M8.v.d(16015, v0_1, 0);
        return;
    }

    public final void b(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p1)
    {
        return;
    }

    public final androidx.lifecycle.s c(String p4)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p4);
        return new M8.x(16001, v0_1, com.oplus.melody.model.repository.firmware.FirmwareDTO);
    }

    public final androidx.lifecycle.s d(String p4)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p4);
        return new M8.x(16002, v0_1, com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO);
    }

    public final int f(String p4)
    {
        androidx.collection.a v0_1 = new androidx.collection.a();
        v0_1.put("arg1", p4);
        int v4_2 = ((Integer) M8.v.f(com.oplus.melody.common.util.j.a, 16008, v0_1, new f8.a(4)));
        if (v4_2 == 0) {
            return 0;
        } else {
            return v4_2.intValue();
        }
    }

    public final int g(String p4)
    {
        androidx.collection.a v0_1 = new androidx.collection.a();
        v0_1.put("arg1", p4);
        int v4_2 = ((Integer) M8.v.f(com.oplus.melody.common.util.j.a, 16011, v0_1, new com.oplus.melody.model.repository.hearingenhance.b(17)));
        if (v4_2 == 0) {
            return 255;
        } else {
            return v4_2.intValue();
        }
    }

    public final boolean h(String p4)
    {
        androidx.collection.a v0_1 = new androidx.collection.a();
        v0_1.put("arg1", p4);
        int v4_2 = ((Boolean) M8.v.f(com.oplus.melody.common.util.j.a, 16017, v0_1, new j9.d(3)));
        if ((v4_2 == 0) || (!v4_2.booleanValue())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean i(String p4)
    {
        androidx.collection.a v0_1 = new androidx.collection.a();
        v0_1.put("arg1", p4);
        int v4_2 = ((Boolean) M8.v.f(com.oplus.melody.common.util.j.a, 16007, v0_1, new j9.d(4)));
        if ((v4_2 == 0) || (!v4_2.booleanValue())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void j(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p1)
    {
        return;
    }

    public final void k(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p1)
    {
        return;
    }

    public final java.util.concurrent.CompletableFuture l(String p3, String p4, String p5, String p6, String p7)
    {
        java.util.concurrent.CompletableFuture v3_3 = b8.c.h("arg1", p3, "arg2", p4);
        v3_3.putString("arg3", p5);
        v3_3.putString("arg4", p6);
        v3_3.putString("arg5", p7);
        return M8.v.d(16003, v3_3, 0).thenApply(new com.oplus.melody.model.repository.hearingenhance.b(16));
    }

    public final void m(String p3)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p3);
        M8.v.d(16006, v0_1, 0);
        return;
    }

    public final void n(String p3, boolean p4)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p3);
        v0_1.putBoolean("arg2", p4);
        M8.v.d(16018, v0_1, 0);
        return;
    }

    public final void o(com.oplus.melody.model.repository.earphone.EarphoneDTO p3, String p4)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p4);
        v0_1.putParcelable("arg2", p3);
        M8.v.d(16012, v0_1, 0);
        return;
    }

    public final java.util.concurrent.CompletableFuture p(String p3, com.oplus.melody.model.repository.firmware.FirmwareDTO p4, String p5, com.oplus.melody.model.repository.zenmode.c p6)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("arg1", p3);
        v0_1.putParcelable("arg2", p4);
        v0_1.putString("arg3", p5);
        return M8.v.d(16016, v0_1, com.oplus.melody.model.repository.zenmode.c.g(p6)).thenApply(new f8.a(5));
    }
}
