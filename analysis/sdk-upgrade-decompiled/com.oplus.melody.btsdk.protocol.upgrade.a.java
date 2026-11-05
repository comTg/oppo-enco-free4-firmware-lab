package com.oplus.melody.btsdk.protocol.upgrade;
public final class a implements j8.a {
    public final synthetic j8.b a;
    public final synthetic com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager b;

    public a(com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager p1, j8.b p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public final void a(String p7, java.util.List p8)
    {
        com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager v0 = this.b;
        if ((p8 != 0) && (!p8.isEmpty())) {
            com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a v4_1 = v0.c(p7);
            if (v4_1 != null) {
                int v8_5 = ((java.util.Set) p8.stream().filter(new D7.a(6)).map(new j9.d(9)).collect(java.util.stream.Collectors.toSet()));
                v4_1.c = v8_5;
                if (!v8_5.isEmpty()) {
                    v0.f(3, -1, this.a);
                    return;
                } else {
                    I8.a.l("UpgradeManager", "No device support ota.");
                    v0.f(0, 259, p7);
                    return;
                }
            } else {
                I8.a.m("UpgradeManager", "Can\'t find the item when get upgrade info for device ", p7);
                v0.f(0, 257, p7);
                return;
            }
        } else {
            I8.a.m("UpgradeManager", "Can\'t get upgrade information from the remote ", p7);
            v0.f(0, 257, p7);
            return;
        }
    }
}
