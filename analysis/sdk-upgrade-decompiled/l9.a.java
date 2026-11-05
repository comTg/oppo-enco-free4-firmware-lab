package l9;
public abstract class a extends T8.b {
    public static volatile l9.a c;

    public a()
    {
        super(16000);
        return;
    }

    public static l9.a e()
    {
        if (l9.a.c == null) {
            if (l9.a.c == null) {
                if (!N8.a.d(com.oplus.melody.common.util.j.a)) {
                    l9.a.c = new l9.b();
                } else {
                    l9.a.c = new l9.q();
                }
            }
        }
        return l9.a.c;
    }

    public abstract void a(String p0);

    public abstract void b(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p0);

    public abstract androidx.lifecycle.s c(String p0);

    public abstract androidx.lifecycle.s d(String p0);

    public abstract int f(String p0);

    public abstract int g(String p0);

    public abstract boolean h(String p0);

    public abstract boolean i(String p0);

    public abstract void j(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p0);

    public abstract void k(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p0);

    public abstract java.util.concurrent.CompletableFuture l(String p0, String p1, String p2, String p3, String p4);

    public abstract void m(String p0);

    public abstract void n(String p0, boolean p1);

    public abstract void o(com.oplus.melody.model.repository.earphone.EarphoneDTO p0, String p1);

    public abstract java.util.concurrent.CompletableFuture p(String p0, com.oplus.melody.model.repository.firmware.FirmwareDTO p1, String p2, com.oplus.melody.model.repository.zenmode.c p3);
}
