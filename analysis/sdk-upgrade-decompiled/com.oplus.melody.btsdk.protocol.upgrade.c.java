package com.oplus.melody.btsdk.protocol.upgrade;
public final class c implements j8.a {
    public final synthetic int a;
    public final synthetic com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager b;

    public c(com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public final void a(String p10, java.util.List p11)
    {
        com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager v0 = this.b;
        if ((p11 != 0) && (!p11.isEmpty())) {
            com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a v3_1 = v0.c(p10);
            if (v3_1 != null) {
                java.util.ArrayList v5_1 = new java.util.ArrayList();
                int v11_1 = p11.iterator();
                while (v11_1.hasNext()) {
                    com.oplus.melody.btsdk.api.data.VersionInfo v6_2 = ((com.oplus.melody.btsdk.api.data.VersionInfo) v11_1.next());
                    if (v3_1.c.contains(Integer.valueOf(b0.c.u(v6_2.getDeviceType())))) {
                        v5_1.add(v6_2);
                    }
                }
                if (!v5_1.isEmpty()) {
                    I8.a.d("UpgradeManager", new Aa.o(v5_1, 7), p10);
                    v0.f(5, this.a, android.util.Pair.create(p10, v5_1));
                    return;
                } else {
                    I8.a.m("UpgradeManager", "No valid version for device ", p10);
                    v0.f(0, 257, p10);
                    return;
                }
            } else {
                I8.a.m("UpgradeManager", "Can\'t find the item when filter version for ", p10);
                v0.f(0, 257, p10);
                return;
            }
        } else {
            I8.a.f("UpgradeManager", "Can\'t get protocol version information from the remote.");
            v0.f(0, 259, p10);
            return;
        }
    }
}
