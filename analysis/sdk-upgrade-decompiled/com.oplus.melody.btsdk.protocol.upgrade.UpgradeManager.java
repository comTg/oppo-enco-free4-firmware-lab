package com.oplus.melody.btsdk.protocol.upgrade;
public final class UpgradeManager {
    public final Object a;
    public final java.util.concurrent.ConcurrentHashMap b;
    public final java.util.concurrent.ConcurrentHashMap c;
    public final androidx.collection.b d;
    public final androidx.collection.b e;
    public final android.content.Context f;
    public final com.oplus.melody.btsdk.multidevice.HeadsetCoreService g;
    public final com.oplus.melody.btsdk.ota.IUpgradeListener h;
    public android.os.HandlerThread i;
    public volatile com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$b j;

    public UpgradeManager(android.content.Context p3, com.oplus.melody.btsdk.multidevice.HeadsetCoreService p4)
    {
        this.a = new Object();
        this.b = new java.util.concurrent.ConcurrentHashMap();
        this.c = new java.util.concurrent.ConcurrentHashMap();
        this.d = new androidx.collection.b(0);
        this.e = new androidx.collection.b(0);
        this.f = p3;
        this.g = p4;
        this.h = new com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$Listener(this);
        return;
    }

    public final void a(int p4, String p5)
    {
        com.oplus.melody.btsdk.ota.IUpgradeListener v1_0 = this.d;
        v1_0.getClass();
        androidx.collection.b$a v2_1 = new androidx.collection.b$a(v1_0);
        while (v2_1.hasNext()) {
            ((com.oplus.melody.btsdk.ota.IUpgradeListener) v2_1.next()).q(p4, p5);
        }
        return;
    }

    public final void b(String p3)
    {
        if (p3 != null) {
            this.f(7, -1, p3);
            return;
        } else {
            I8.a.f("UpgradeManager", "Address is not valid when cancel upgrade.");
            return;
        }
    }

    public final com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a c(String p2)
    {
        return ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a) this.b.get(p2));
    }

    public final com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$b d()
    {
        if (this.j == null) {
            if (this.j == null) {
                com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$b v1_5 = new android.os.HandlerThread("UpgradeManager", 10);
                this.i = v1_5;
                v1_5.start();
                this.j = new com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$b(this.i.getLooper(), this);
            }
        }
        return this.j;
    }

    public final void e(String p3, java.util.List p4)
    {
        int v0_0 = this.e;
        if ((p4 != 0) && (!p4.isEmpty())) {
            v0_0.remove(p3);
            this.f(6, -1, android.util.Pair.create(p3, p4));
            return;
        } else {
            I8.a.g("UpgradeManager", "File information list is empty.", p3);
            this.f(0, 258, p3);
            v0_0.add(p3);
            this.a(258, p3);
            return;
        }
    }

    public final void f(int p3, int p4, Object p5)
    {
        com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$b v0 = this.d();
        if (v0 == null) {
            b8.c.l(p3, "sendMessage handler is null, what=", "UpgradeManager");
            return;
        } else {
            v0.obtainMessage(p3, p4, -1, p5).sendToTarget();
            return;
        }
    }

    public final void g(String p6, com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a p7)
    {
        com.oplus.melody.common.addon.a v0_4 = bb.c.d("startUpgradeLocked ", p6, " upgradeType=0x");
        v0_4.append(Integer.toHexString(p7.d));
        v0_4.append(" deviceType=0x");
        v0_4.append(Integer.toHexString(p7.e));
        v0_4.append(" file=");
        v0_4.append(p7.f);
        I8.a.e("UpgradeManager", v0_4.toString());
        com.oplus.melody.common.addon.a v0_2 = p7.a;
        if (v0_2 != null) {
            j8.d v2_0 = p7.d;
            v0_2.i = v2_0;
            com.oplus.melody.common.addon.a v0_3 = v0_2.c;
            if (v0_3 != null) {
                v0_3.m(v2_0);
            }
        }
        j8.d v2_1 = this.b;
        if (p7.e != 4) {
            v2_1.put(p6, p7);
            com.oplus.melody.common.addon.a v0_6 = this.d();
            if (v0_6 == null) {
                I8.a.g("UpgradeManager", "startUpgradeLocked handler is null", p6);
                return;
            } else {
                v0_6.obtainMessage(1, p7.a).sendToTarget();
                return;
            }
        } else {
            com.oplus.melody.common.addon.a v0_8 = new java.io.File(p7.f);
            if (v0_8.exists()) {
                v2_1.put(p6, p7);
                String v7_2 = p7.e;
                java.util.ArrayList v1_8 = new java.util.ArrayList(1);
                v1_8.add(new j8.d(v7_2, v0_8));
                this.e(p6, v1_8);
                return;
            } else {
                I8.a.d("UpgradeManager", new com.oplus.melody.common.addon.a(p7, 28), p6);
                return;
            }
        }
    }
}
