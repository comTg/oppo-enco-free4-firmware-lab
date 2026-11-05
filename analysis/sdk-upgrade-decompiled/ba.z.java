package ba;
public final class z extends com.oplus.melody.model.repository.zenmode.c {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic z(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public void a(String p4, String p5)
    {
        switch (this.a) {
            case 1:
                android.os.Bundle v0_2 = new android.os.Bundle();
                v0_2.putInt("event", 5);
                v0_2.putString("arg1", p4);
                v0_2.putString("arg2", p5);
                M8.F.g(((android.os.Message) this.b), v0_2);
                return;
            default:
                return;
        }
    }

    public void b(String p4, int p5, String p6)
    {
        switch (this.a) {
            case 1:
                android.os.Bundle v0_2 = new android.os.Bundle();
                v0_2.putInt("event", 4);
                v0_2.putString("arg1", p4);
                v0_2.putInt("arg2", p5);
                v0_2.putString("arg3", p6);
                M8.F.g(((android.os.Message) this.b), v0_2);
                return;
            default:
                return;
        }
    }

    public void c(String p4)
    {
        switch (this.a) {
            case 1:
                android.os.Bundle v0_2 = new android.os.Bundle();
                v0_2.putInt("event", 3);
                v0_2.putString("arg1", p4);
                M8.F.g(((android.os.Message) this.b), v0_2);
                return;
            default:
                return;
        }
    }

    public final void d(int p5, String p6)
    {
        com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel v0_0 = this.b;
        switch (this.a) {
            case 0:
                ((com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel) v0_0).b.m(Integer.valueOf(p5));
                return;
            default:
                android.os.Bundle v1_1 = new android.os.Bundle();
                v1_1.putInt("event", 1);
                v1_1.putString("arg1", p6);
                v1_1.putInt("arg2", p5);
                M8.F.g(((android.os.Message) v0_0), v1_1);
                return;
        }
    }

    public void e(int p4)
    {
        switch (this.a) {
            case 1:
                android.os.Bundle v0_2 = new android.os.Bundle();
                v0_2.putInt("event", 2);
                v0_2.putInt("arg1", p4);
                M8.F.g(((android.os.Message) this.b), v0_2);
                return;
            default:
                return;
        }
    }

    public void f(String p4)
    {
        switch (this.a) {
            case 1:
                android.os.Bundle v0_2 = new android.os.Bundle();
                v0_2.putInt("event", 0);
                v0_2.putString("arg1", p4);
                M8.F.g(((android.os.Message) this.b), v0_2);
                return;
            default:
                return;
        }
    }
}
