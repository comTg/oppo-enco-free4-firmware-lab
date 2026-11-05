package com.oplus.melody.mydevices.devicecard.noisereduction;
public class NoiseReductionCommand extends android.content.BroadcastReceiver {
    public static java.util.concurrent.CompletableFuture a;

    public NoiseReductionCommand()
    {
        return;
    }

    public static void a(android.content.Context p10, String p11, String p12, String p13, String p14, String p15)
    {
        if ((!android.text.TextUtils.isEmpty(p11)) && ((!android.text.TextUtils.isEmpty(p12)) && ((!android.text.TextUtils.isEmpty(p14)) && (!android.text.TextUtils.isEmpty(p13))))) {
            try {
                int v7 = Integer.parseInt(p11);
            } catch (Exception) {
                A.b.h("sendNoiseReductionCommand parseInt type is invalid : ", p11, "NoiseReductionCommand");
                v7 = -1;
            }
            if (v7 != -1) {
                int v4_6;
                int v4_4 = A9.c.f().c(p13, p14);
                if (v4_4 == 0) {
                    v4_6 = 0;
                } else {
                    int v4_5 = v4_4.getFunction();
                    if (v4_5 == 0) {
                    } else {
                        v4_6 = v4_5.getNoiseReductionMode();
                    }
                }
                int v4_8;
                if (v4_6 == 0) {
                    v4_8 = -1;
                } else {
                    int v4_7 = v4_6.iterator();
                    while (v4_7.hasNext()) {
                        java.util.concurrent.CompletableFuture v8_4 = ((com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode) v4_7.next());
                        if (v8_4.getModeType() == v7) {
                            v4_8 = v8_4.getProtocolIndex();
                        }
                    }
                }
                if (v4_8 != -1) {
                    if ((com.oplus.melody.common.util.K.u(p10)) && ((!com.oplus.melody.common.util.J.b()) && (!B9.H.c("melody-model-settings").getBoolean("has_request_notification_permission_from_card", 0)))) {
                        B9.H.c("melody-model-settings").edit().putBoolean("has_request_notification_permission_from_card", 1).apply();
                        android.widget.Toast v0_26 = new android.os.Bundle();
                        int v6_6 = new java.util.ArrayList();
                        v6_6.add("type_notifications");
                        v0_26.putStringArrayList("key_permissions", v6_6);
                        int v6_8 = P9.g$a.a("/app/permission");
                        v6_8.b.putExtra("route_value", v0_26);
                        v6_8.a(9);
                        v6_8.b(p10);
                    }
                    android.widget.Toast v0_29 = com.oplus.melody.model.repository.earphone.c.E().w(p12);
                    if (v0_29 == null) {
                        android.widget.Toast v0_5 = com.oplus.melody.mydevices.devicecard.noisereduction.NoiseReductionCommand.a;
                        if ((v0_5 != null) && (!v0_5.isDone())) {
                            com.oplus.melody.mydevices.devicecard.noisereduction.NoiseReductionCommand.a = com.oplus.melody.mydevices.devicecard.noisereduction.NoiseReductionCommand.a.thenCompose(new F9.a(p10, p12, v4_8, v7, p15, 0));
                        } else {
                            com.oplus.melody.mydevices.devicecard.noisereduction.NoiseReductionCommand.a = com.oplus.melody.model.repository.earphone.c.E().k0(v4_8, p12).thenAccept(new F9.b(p10, p12, p15, v7)).whenComplete(new B9.C(p10, 3));
                        }
                    } else {
                        android.widget.Toast v0_0;
                        int v6_9 = v0_29.getEarStatus();
                        android.widget.Toast v0_30 = v0_29.getEarCapability();
                        if (t4.d.t(v0_30)) {
                            v0_0 = 0;
                        } else {
                            v0_0 = com.oplus.melody.model.repository.earphone.T.j(265, v0_30);
                        }
                        if ((v0_0 == null) || (v6_9 == 0)) {
                        } else {
                            if ((!com.google.android.material.textfield.i.F(396308, p13)) || (v6_9.bothInEar())) {
                                if (!v6_9.bothNotInEar()) {
                                } else {
                                    android.widget.Toast.makeText(p10, 2131887265, 0).show();
                                }
                            } else {
                                android.widget.Toast.makeText(p10, 2131887268, 0).show();
                            }
                        }
                    }
                    return;
                } else {
                    A.b.h("sendNoiseReductionCommand getProtocolIndexByType type is invalid, type : ", p11, "NoiseReductionCommand");
                    return;
                }
            } else {
                A.b.h("sendNoiseReductionCommand parseInt type is invalid : ", p11, "NoiseReductionCommand");
                return;
            }
        } else {
            com.oplus.melody.common.util.u.h("NoiseReductionCommand", "sendNoiseReductionCommand parameter error, contain null content");
            return;
        }
    }

    public final void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        com.oplus.melody.common.util.u.c("NoiseReductionCommand", new E9.v(1, p5));
        M8.L$c.c.a().post(new E9.q(1, p5, p4));
        return;
    }
}
