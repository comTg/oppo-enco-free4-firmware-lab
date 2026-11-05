package q8;
public final class c$g extends q8.c$a {
    public final synthetic q8.c b;

    public c$g(q8.c p1)
    {
        this.b = p1;
        super("ValidationState");
        return;
    }

    public final void a()
    {
        return;
    }

    public final void b()
    {
        this.b.c(16777223);
        return;
    }

    public final boolean c(android.os.Message p18)
    {
        android.os.Message v2_0 = this.b;
        q8.c.h(v2_0, p18, this);
        String v3_10 = p18.what;
        int v4_2 = v2_0.g;
        long v5_0 = v2_0.d;
        q8.c$b v6 = v2_0.h;
        if (v3_10 == 773) {
            String v1_11 = ((o8.a) p18.obj);
            q8.c.k(v2_0, v1_11);
            String v1_12 = v1_11.d;
            if ((v1_12.length <= 0) || (v1_12[0] != null)) {
                String v3_9 = new StringBuilder("The data of transfer complete ind is not valid ");
                v3_9.append(com.oplus.melody.common.util.E.c(v1_12));
                I8.a.f("UpgradeStateMachine", v3_9.toString());
                v2_0.e(16777225, 2);
                v2_0.g(v6);
                return 1;
            } else {
                String v1_16 = (v2_0.s + 1);
                v2_0.s = v1_16;
                if (v1_16 >= v2_0.o.b()) {
                    I8.a.a("UpgradeStateMachine", "The transfer complete ind is received, goto upgrade.");
                    v2_0.d(16777224);
                    v2_0.g(v4_2);
                    return 1;
                } else {
                    I8.a.c("UpgradeStateMachine", new q8.e(this, 0));
                    v2_0.e(16777219, 0);
                    v2_0.g(v5_0);
                    return 1;
                }
            }
        } else {
            if (v3_10 == 33540) {
                String v1_21 = ((o8.a) p18.obj);
                if (q8.c.j(v2_0, v1_21, 33554439)) {
                    String v1_22 = v1_21.d;
                    if (v1_22.length >= 3) {
                        String v3_16 = v1_22[0];
                        if (v3_16 != null) {
                            if (v3_16 != 2) {
                                b8.c.l(v3_16, "Validation failed validationDoneCfmStatus=", "UpgradeStateMachine");
                                v2_0.e(16777225, 1);
                                v2_0.g(v6);
                                return 1;
                            } else {
                                String v1_24 = Z4.e.n(v1_22, 1, 2, 1);
                                String v3_18 = new StringBuilder("Validation is processing, delay time = ");
                                v3_18.append(v1_24);
                                I8.a.l("UpgradeStateMachine", v3_18.toString());
                                String v1_25 = v2_0.b;
                                if (v1_25 != null) {
                                    v1_25.sendMessageDelayed(android.os.Message.obtain(v1_25, 16777223), ((long) v1_24));
                                    return 1;
                                } else {
                                    return 1;
                                }
                            }
                        } else {
                            String v1_2 = (v2_0.s + 1);
                            v2_0.s = v1_2;
                            if (v1_2 >= v2_0.o.b()) {
                                I8.a.a("UpgradeStateMachine", "Validation is success, goto upgrade");
                                v2_0.d(16777224);
                                v2_0.g(v4_2);
                                return 1;
                            } else {
                                I8.a.c("UpgradeStateMachine", new com.oplus.melody.btsdk.protocol.commands.l(this, 27));
                                v2_0.e(16777219, 0);
                                v2_0.g(v5_0);
                                return 1;
                            }
                        }
                    } else {
                        V9.T.i(new StringBuilder("Validation done cfm data length is "), v1_22.length, "UpgradeStateMachine");
                        v2_0.e(16777225, 2);
                        v2_0.g(v6);
                        return 1;
                    }
                } else {
                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_IS_VALIDATION_DONE_CFM twice!!");
                    return 1;
                }
            } else {
                if (v3_10 == 16777223) {
                    q8.c.l(v2_0, 772, q8.c.y, 33554439);
                    return 1;
                } else {
                    switch (v3_10) {
                        case 33554433:
                        case 33554434:
                        case 33554435:
                        case 33554436:
                        case 33554437:
                        case 33554438:
                        case 33554439:
                        case 33554440:
                            v2_0.e(16777225, 5);
                            v2_0.g(v6);
                            return 1;
                        default:
                            return 0;
                    }
                }
            }
        }
    }
}
