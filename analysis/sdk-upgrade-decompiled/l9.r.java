package l9;
public final class r {
    public final androidx.lifecycle.u a;
    public final androidx.lifecycle.u b;
    public final java.util.concurrent.atomic.AtomicInteger c;
    public final String d;
    public l9.s e;
    public boolean f;
    public int g;
    public Runnable h;

    public r(String p3)
    {
        this.a = new androidx.lifecycle.u();
        this.b = new androidx.lifecycle.u();
        this.c = new java.util.concurrent.atomic.AtomicInteger(0);
        this.d = p3;
        return;
    }

    public final boolean a(int p6, int p7)
    {
        int v0_0 = this.c;
        if (!v0_0.compareAndSet(p6, p7)) {
            int v6_5 = Va.b.k(p7, p6, "compareAndSetStatus failed ", ", expect old status ", " but ");
            v6_5.append(v0_0);
            v6_5.append(" address=");
            com.heytap.mspsdk.a.g(v6_5, this.d, "FirmwareRepositoryValueHolder");
            return 0;
        } else {
            com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new A9.E(this, p7, 9));
            return 1;
        }
    }

    public final void b(Runnable p3, long p4)
    {
        com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new A9.t(this, p4, 2));
        android.os.Handler v0_3 = M8.L$c.c.a();
        Runnable v1_2 = this.h;
        if (v1_2 != null) {
            v0_3.removeCallbacks(v1_2);
        }
        this.h = p3;
        if (p3 != null) {
            v0_3.postDelayed(p3, p4);
        }
        return;
    }
}
