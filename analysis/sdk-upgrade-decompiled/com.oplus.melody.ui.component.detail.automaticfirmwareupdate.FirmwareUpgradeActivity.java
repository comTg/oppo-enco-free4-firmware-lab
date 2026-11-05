package com.oplus.melody.ui.component.detail.automaticfirmwareupdate;
public final class FirmwareUpgradeActivity extends P9.a {
    public static final synthetic int m;
    public final c.b l;

    public FirmwareUpgradeActivity()
    {
        this.l = this.registerForActivityResult(new d.e(), new androidx.media3.exoplayer.w(this, 13));
        return;
    }

    public final void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.setContentView(2131493162);
        this.u(2131296336, 1);
        this.setSupportActionBar(((com.oplus.melody.ui.widget.MelodyCompatToolbar) this.findViewById(2131297818)));
        S8.b.a().d();
        P9.g v3_3 = com.oplus.melody.common.util.j.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.i.j("context");
            throw 0;
        } else {
            if ((!"com.oplus.melody".equals(v3_3.getPackageName())) || (B9.H.m())) {
                this.z();
                return;
            } else {
                O9.a.s().getClass();
                P9.g v3_12 = P9.g$a.a("/app/statement");
                v3_12.f("route_from", "FirmwareUpgradeActivity");
                v3_12.c(this, this.l, -1);
                return;
            }
        }
    }

    public final boolean onOptionsItemSelected(android.view.MenuItem p3)
    {
        kotlin.jvm.internal.i.e(p3, "item");
        if (p3.getItemId() != 16908332) {
            return super.onOptionsItemSelected(p3);
        } else {
            this.onBackPressed();
            return 1;
        }
    }

    public final void onStart()
    {
        int v0_6 = this.getSupportFragmentManager().D("FirmwareUpgradeFragment");
        if (v0_6 != 0) {
            int v0_7 = ((ba.x) v0_6);
            String v1_1 = v0_7.j;
            if (v1_1 != null) {
                int v2 = v0_7.I;
                if (((v2 == 3) || (v2 == 2)) && ((v0_7.m == null) || (com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel.c(v1_1) != 0))) {
                    int v0_4 = com.oplus.melody.model.repository.earphone.c.E().w(v1_1);
                    if ((v0_4 != 0) && (v0_4.getConnectionState() == 2)) {
                        this.z();
                    }
                }
            }
        }
        super.onStart();
        return;
    }

    public final void z()
    {
        androidx.fragment.app.a v0_2 = this.getSupportFragmentManager().I();
        this.getClassLoader();
        androidx.fragment.app.a v0_3 = v0_2.a(ba.x.getName());
        kotlin.jvm.internal.i.d(v0_3, "instantiate(...)");
        v0_3.setArguments(this.getIntent().getExtras());
        int v1_3 = this.getSupportFragmentManager();
        v1_3.getClass();
        Aa.A.d(v1_3, 2131297213, v0_3, "FirmwareUpgradeFragment").j(1, 1);
        return;
    }
}
