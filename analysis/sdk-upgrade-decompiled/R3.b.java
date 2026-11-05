package R3;
public final class b {
    public static R3.c$a a;
    public static R3.c$b b;

    static b()
    {
        com.oplus.melody.common.util.u.b("AppUpgradeManager", "init...");
        S8.b.a().g();
        com.heytap.headset.HeyMelodyApplication v1_5 = com.heytap.upgrade.enums.ServerType.a;
        G4.e v2_1 = new G4.e();
        v2_1.a = 0;
        v2_1.b = v1_5;
        v2_1.c = 0;
        S8.b.a().g();
        v2_1.a = 0;
        v2_1.b = v1_5;
        java.io.File v3_1 = com.oplus.melody.common.util.j.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.i.j("context");
            throw 0;
        } else {
            v2_1.c = new java.io.File(v3_1.getFilesDir(), "heymelody-upgrade-download");
            com.heytap.headset.HeyMelodyApplication v1_3 = com.oplus.melody.common.util.j.a;
            if (v1_3 == null) {
                kotlin.jvm.internal.i.j("context");
                throw 0;
            } else {
                com.heytap.upgrade.UpgradeSDK.a.f(v1_3, v2_1);
                return;
            }
        }
    }

    public static void a()
    {
        int v0_0 = com.oplus.melody.common.util.j.a;
        if (v0_0 == 0) {
            kotlin.jvm.internal.i.j("context");
            throw 0;
        } else {
            com.oplus.melody.common.util.I.a(10101, v0_0);
            return;
        }
    }
}
