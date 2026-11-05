package q8;
public final class c$c extends q8.c$a {
    public final synthetic q8.c b;

    public c$c(q8.c p1)
    {
        this.b = p1;
        super("DefaultState");
        return;
    }

    public final void a()
    {
        return;
    }

    public final void b()
    {
        return;
    }

    public final boolean c(android.os.Message p15)
    {
        int v3_0 = this.b;
        q8.c.h(v3_0, p15, this);
        int v4_5 = p15.what;
        com.oplus.melody.common.helper.MelodyException v5_9 = v3_0.h;
        switch (v4_5) {
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 768:
            case 769:
            case 770:
            case 771:
            case 772:
            case 773:
            case 774:
            case 775:
                break;
            case 776:
                Integer v15_3 = ((o8.a) p15.obj);
                q8.c.k(v3_0, v15_3);
                Integer v15_5 = v15_3.d;
                if (v15_5.length >= 1) {
                    Integer v15_14 = v15_5[0];
                    b8.c.l(v15_14, "The error indication code is ", "UpgradeStateMachine");
                    v3_0.e(16777225, v15_14);
                    v3_0.g(v5_9);
                } else {
                    I8.a.f("UpgradeStateMachine", "The error indication data length is not valid");
                    v3_0.e(16777225, 1);
                    v3_0.g(v5_9);
                    return 1;
                }
            default:
                switch (v4_5) {
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    case 33543:
                        if (q8.c.j(v3_0, ((o8.a) p15.obj), 33554434)) {
                            v3_0.e(16777225, 260);
                            v3_0.g(v5_9);
                            return 1;
                        } else {
                            I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_ABORT_CFM twice!!");
                            return 1;
                        }
                    case 33536:
                    case 33537:
                    case 33538:
                    case 33539:
                    case 33540:
                    case 33541:
                    case 33542:
                    case 33544:
                        break;
                    default:
                        switch (v4_5) {
                            case 33546:
                                if (!q8.c.j(v3_0, ((o8.a) p15.obj), 0)) {
                                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_SWITCH_CFM twice!!");
                                    return 1;
                                } else {
                                    Integer v15_47 = v3_0.v;
                                    if (v15_47 == null) {
                                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_SWITCH_CFM future is null");
                                        return 1;
                                    } else {
                                        v15_47.complete(0);
                                        return 1;
                                    }
                                }
                            case 33547:
                                Integer v15_34 = ((o8.a) p15.obj);
                                if (!q8.c.j(v3_0, v15_34, 0)) {
                                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_GET_MTU_CFM twice!!");
                                    return 1;
                                } else {
                                    int v4_6 = v3_0.w;
                                    if (v4_6 == 0) {
                                        I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_GET_MTU_CFM future is null");
                                        return 1;
                                    } else {
                                        Integer v15_37 = v15_34.d;
                                        if ((v15_37 == null) || ((v15_37.length < 4) || ((v15_37[0] != null) || (v15_37[1] != v3_0.o.b)))) {
                                            byte[] v0_23 = new StringBuilder("OTA\u83b7\u53d6MTU\u5f02\u5e38, data=");
                                            v0_23.append(Zb.a.g(v15_37));
                                            v4_6.completeExceptionally(com.oplus.melody.common.helper.MelodyException.e(0, v0_23.toString()));
                                            return 1;
                                        } else {
                                            v4_6.complete(Integer.valueOf(Z4.e.n(v15_37, 2, 2, 1)));
                                            return 1;
                                        }
                                    }
                                }
                            default:
                                String v12 = v3_0.j;
                                switch (v4_5) {
                                    case 16777217:
                                        Integer v15_26;
                                        if (((Number) v3_0.o.d.getValue()).intValue() >= 1) {
                                            v15_26 = new byte[6];
                                            byte[] v0_11 = v3_0.o;
                                            v15_26[4] = ((byte) v0_11.b);
                                            v15_26[5] = ((byte) v0_11.b());
                                        } else {
                                            v15_26 = new byte[5];
                                            byte[] v0_17 = ((byte[]) v3_0.o.f.getValue());
                                            int v4_3 = Math.min(v0_17.length, 4);
                                            System.arraycopy(v0_17, (v0_17.length - v4_3), v15_26, 0, v4_3);
                                            v15_26[4] = ((byte) v3_0.o.b);
                                        }
                                        q8.c.l(v3_0, 768, v15_26, 33554433);
                                        v3_0.g(v3_0.d);
                                        return 1;
                                    case 16777218:
                                        if (q8.c.l(v3_0, 775, q8.c.y, 33554434)) {
                                        } else {
                                            I8.a.b("UpgradeStateMachine", "Failed to cancel upgrade, switch to complete state.", v12);
                                            v3_0.e(16777225, 260);
                                            v3_0.g(v5_9);
                                            return 1;
                                        }
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777219:
                                    case 16777220:
                                    case 16777221:
                                    case 16777222:
                                    case 16777223:
                                    case 16777224:
                                    case 16777225:
                                        break;
                                    case 16777226:
                                        byte[] v0_3 = v3_0.o;
                                        int v4_1 = v3_0.v;
                                        if ((v0_3 == null) || (((Number) v0_3.d.getValue()).intValue() < 1)) {
                                            if (v4_1 == 0) {
                                            } else {
                                                v4_1.complete(0);
                                                return 1;
                                            }
                                        } else {
                                            byte[] v0_8 = new byte[1];
                                            v0_8[0] = ((byte) p15.arg1);
                                            if ((q8.c.l(v3_0, 778, v0_8, 0)) || (v4_1 == 0)) {
                                            } else {
                                                v4_1.completeExceptionally(com.oplus.melody.common.helper.MelodyException.e(0, "Failed to send CMD_UPGRADE_SWITCH_REQ"));
                                                return 1;
                                            }
                                        }
                                    case 16777227:
                                        com.oplus.melody.common.helper.MelodyException v5_5;
                                        int v4_0 = v3_0.w;
                                        Integer v15_2 = p15.arg1;
                                        com.oplus.melody.common.helper.MelodyException v5_1 = h8.a$a.a.a(v12);
                                        if ((v5_1 == null) || ((v5_1.getFunction() == null) || (!com.oplus.melody.common.util.T.e(v5_1.getFunction().getUpgradeMtu(), 0)))) {
                                            v5_5 = 0;
                                        } else {
                                            v5_5 = 1;
                                        }
                                        I8.a.d("UpgradeStateMachine", new k9.a(2, v5_5), v12);
                                        if (v5_5 == null) {
                                            if (v4_0 == 0) {
                                            } else {
                                                v4_0.complete(0);
                                                return 1;
                                            }
                                        } else {
                                            byte[] v0_1 = new byte[1];
                                            v0_1[0] = ((byte) v15_2);
                                            if ((q8.c.l(v3_0, 779, v0_1, 0)) || (v4_0 == 0)) {
                                            } else {
                                                v4_0.completeExceptionally(com.oplus.melody.common.helper.MelodyException.e(0, "Failed to send CMD_UPGRADE_GET_MTU_REQ"));
                                                return 1;
                                            }
                                        }
                                    default:
                                        switch (v4_5) {
                                            case 33554433:
                                            case 33554434:
                                            case 33554435:
                                            case 33554436:
                                            case 33554437:
                                            case 33554438:
                                            case 33554439:
                                            case 33554440:
                                                v3_0.e(16777225, 5);
                                                v3_0.g(v5_9);
                                                return 1;
                                            default:
                                                return 0;
                                        }
                                }
                        }
                }
        }
        return 1;
    }
}
