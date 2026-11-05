package com.oplus.melody.btsdk.protocol.upgrade;
public final class b implements j8.a {
    public final synthetic j8.b a;
    public final synthetic com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager b;

    public b(com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager p1, j8.b p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public final void a(String p11, java.util.List p12)
    {
        com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager v0 = this.b;
        if ((p12 != 0) && (!p12.isEmpty())) {
            com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a v4_1 = v0.c(p11);
            if (v4_1 != null) {
                int v1_4;
                int v1_2 = h8.a$a.a.a(p11);
                if (v1_2 == 0) {
                    v1_4 = 30;
                } else {
                    int v1_3 = v1_2.getFunction();
                    if (v1_3 == 0) {
                    } else {
                        v1_4 = v1_3.getMinOtaBattery();
                        if (com.oplus.melody.common.util.u.l()) {
                            String v5_2 = Va.b.l(v1_4, "minOtaBattery:", " mac=");
                            v5_2.append(com.oplus.melody.common.util.u.r(p11));
                            I8.a.a("UpgradeManager", v5_2.toString());
                        }
                    }
                }
                String v5_5 = new androidx.collection.b(v4_1.c);
                int v12_1 = p12.iterator();
                while (v12_1.hasNext()) {
                    String v6_5 = ((com.oplus.melody.btsdk.api.data.BatteryInfo) v12_1.next());
                    if (v6_5.mLevel < v1_4) {
                        int v7_2 = b0.c.u(v6_5.mDeviceType);
                        if (v5_5.remove(Integer.valueOf(v7_2))) {
                            StringBuilder v8_3 = new StringBuilder("checkBatteryLevel ");
                            v8_3.append(v6_5.mLevel);
                            v8_3.append(" remove ");
                            v8_3.append(v7_2);
                            I8.a.m("UpgradeManager", v8_3.toString(), p11);
                        }
                    }
                }
                int v12_2 = java.util.Collections.unmodifiableSet(v5_5);
                v4_1.c = v12_2;
                if (!v12_2.isEmpty()) {
                    v0.f(4, 1, this.a);
                    return;
                } else {
                    I8.a.l("UpgradeManager", "No device is valid after check battery.");
                    v0.f(0, 16, p11);
                    return;
                }
            } else {
                I8.a.m("UpgradeManager", "Can\'t find the item when check battery", p11);
                v0.f(0, 257, p11);
                return;
            }
        } else {
            I8.a.f("UpgradeManager", "No valid battery information.");
            v0.f(0, 257, p11);
            return;
        }
    }
}
