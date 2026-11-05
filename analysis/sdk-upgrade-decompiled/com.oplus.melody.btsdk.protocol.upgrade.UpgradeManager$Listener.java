package com.oplus.melody.btsdk.protocol.upgrade;
final class UpgradeManager$Listener implements com.oplus.melody.btsdk.ota.IUpgradeListener {
    private final ref.WeakReference mUpgradeManagerRef;

    public UpgradeManager$Listener(com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager p2)
    {
        this.mUpgradeManagerRef = new ref.WeakReference(p2);
        return;
    }

    public final void b(int p4, String p5)
    {
        com.oplus.melody.btsdk.ota.IUpgradeListener v0_7 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager) this.mUpgradeManagerRef.get());
        if (v0_7 != null) {
            androidx.collection.b v1_0 = v0_7.c(p5);
            if (v1_0 != null) {
                v1_0.b.b(p4, p5);
                com.oplus.melody.btsdk.ota.IUpgradeListener v0_1 = v0_7.d;
                v0_1.getClass();
                androidx.collection.b$a v2_1 = new androidx.collection.b$a(v0_1);
                while (v2_1.hasNext()) {
                    ((com.oplus.melody.btsdk.ota.IUpgradeListener) v2_1.next()).b(p4, p5);
                }
                return;
            } else {
                I8.a.b("UpgradeManager", "Item is null when process going for device", p5);
                return;
            }
        } else {
            I8.a.f("UpgradeManager", "Instance is null when process going");
            return;
        }
    }

    public final void d(String p4)
    {
        com.oplus.melody.btsdk.ota.IUpgradeListener v0_7 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager) this.mUpgradeManagerRef.get());
        if (v0_7 != null) {
            androidx.collection.b v1_0 = v0_7.c(p4);
            if (v1_0 != null) {
                v1_0.b.d(p4);
                com.oplus.melody.btsdk.ota.IUpgradeListener v0_1 = v0_7.d;
                v0_1.getClass();
                androidx.collection.b$a v2_1 = new androidx.collection.b$a(v0_1);
                while (v2_1.hasNext()) {
                    ((com.oplus.melody.btsdk.ota.IUpgradeListener) v2_1.next()).d(p4);
                }
                return;
            } else {
                I8.a.a("UpgradeManager", "Item is null when upgrade started for device ");
                return;
            }
        } else {
            I8.a.f("UpgradeManager", "Instance is null when upgrade started.");
            return;
        }
    }

    public final void q(int p3, String p4)
    {
        com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager v0_2 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager) this.mUpgradeManagerRef.get());
        if (v0_2 != null) {
            v0_2.f(0, p3, p4);
            v0_2.a(p3, p4);
            return;
        } else {
            I8.a.f("UpgradeManager", "Instance is null when upgrade finished.");
            return;
        }
    }
}
