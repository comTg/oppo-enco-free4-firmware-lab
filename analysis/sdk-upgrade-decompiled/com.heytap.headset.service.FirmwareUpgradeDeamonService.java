package com.heytap.headset.service;
public final class FirmwareUpgradeDeamonService extends android.app.Service {
    public static final synthetic int m;
    public String a;
    public String b;
    public String c;
    public String j;
    public M8.f k;
    public boolean l;

    public FirmwareUpgradeDeamonService()
    {
        return;
    }

    public final android.app.Notification a()
    {
        com.oplus.melody.common.util.I.b(this, "headset_channel", 0);
        android.app.Notification v0_3 = new z.s(this, "headset_channel");
        v0_3.P.icon = this.getApplicationInfo().icon;
        v0_3.f = z.s.b(this.getString(2131886839));
        v0_3.c(2, 1);
        if (this.a != null) {
            int v2_8;
            android.app.PendingIntent v1_7 = new android.content.Intent(this, com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeActivity);
            v1_7.setFlags(268435456);
            v1_7.putExtra("device_mac_info", this.a);
            v1_7.putExtra("product_id", this.c);
            v1_7.putExtra("device_name", this.b);
            v1_7.putExtra("product_color", this.j);
            if (android.os.Build$VERSION.SDK_INT < 31) {
                v2_8 = 134217728;
            } else {
                v2_8 = 201326592;
            }
            v0_3.g = android.app.PendingIntent.getActivity(this, 0, v1_7, v2_8);
        }
        android.app.Notification v0_2 = v0_3.a();
        kotlin.jvm.internal.i.d(v0_2, "build(...)");
        return v0_2;
    }

    public final void b()
    {
        if (!this.l) {
            String v2_2 = this.a();
            if (android.os.Build$VERSION.SDK_INT < 34) {
                this.startForeground(10102, v2_2);
            } else {
                androidx.appcompat.widget.c.o(this, v2_2);
            }
            this.l = 1;
            com.oplus.melody.common.util.u.b("FirmwareUpgradeDeamonService", "Foreground service started successfully");
            return;
        }
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p2)
    {
        kotlin.jvm.internal.i.e(p2, "intent");
        return 0;
    }

    public final void onCreate()
    {
        super.onCreate();
        com.oplus.melody.common.util.u.b("FirmwareUpgradeDeamonService", "onCreate");
        this.b();
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        com.oplus.melody.common.util.u.b("FirmwareUpgradeDeamonService", "onDestroy");
        int v0_1 = this.k;
        if (v0_1 != 0) {
            v0_1.a();
        }
        this.l = 0;
        return;
    }

    public final int onStartCommand(android.content.Intent p5, int p6, int p7)
    {
        com.oplus.melody.common.util.u.c("FirmwareUpgradeDeamonService", new B9.Q(p7, 27));
        if (!this.l) {
            this.b();
        }
        if (p5 != 0) {
            M8.f v0_1 = p5.getBundleExtra("device_info");
            if (v0_1 != null) {
                this.a = v0_1.getString("device_mac_info");
                this.b = v0_1.getString("device_name");
                this.c = v0_1.getString("product_id");
                this.j = v0_1.getString("product_color");
                if (this.l) {
                    try {
                        M8.f v0_5 = this.a();
                        M8.d v2_9 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
                    } catch (M8.f v0_6) {
                        com.oplus.melody.common.util.u.i("FirmwareUpgradeDeamonService", "Failed to update notification", v0_6);
                    }
                    if (v2_9 != null) {
                        v2_9.notify(10102, v0_5);
                    }
                }
                M8.f v0_7 = this.k;
                if (v0_7 != null) {
                    v0_7.a();
                }
                this.k = M8.e.j(l9.a.e().d(this.a), new E9.a(this, 12), M8.e.a);
                return super.onStartCommand(p5, p6, p7);
            } else {
                com.oplus.melody.common.util.u.x("FirmwareUpgradeDeamonService", "Bundle is null, stopping service");
                this.stopSelf();
                return super.onStartCommand(p5, p6, p7);
            }
        } else {
            com.oplus.melody.common.util.u.x("FirmwareUpgradeDeamonService", "Intent is null, stopping service");
            this.stopSelf();
            return super.onStartCommand(p5, p6, p7);
        }
    }
}
