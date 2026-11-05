package q8;
public final class c$d extends q8.c$a {
    public final synthetic q8.c b;

    public c$d(q8.c p1)
    {
        this.b = p1;
        super("InitialState");
        return;
    }

    public final void a()
    {
        String v0_0 = this.b;
        q8.a$b v1_2 = ((q8.a$b) v0_0.l.get());
        if (v1_2 != null) {
            v1_2.d(v0_0.j);
        }
        return;
    }

    public final void b()
    {
        return;
    }

    public final boolean c(android.os.Message p14)
    {
        q8.c v0 = this.b;
        q8.c.h(v0, p14, this);
        int v1_7 = p14.what;
        int v3_16 = v0.h;
        String v8_1 = 0;
        if (v1_7 == 33536) {
            String v14_9 = ((o8.a) p14.obj);
            if (q8.c.j(v0, v14_9, 33554433)) {
                String v14_13 = v14_9.d;
                if (v14_13.length != 0) {
                    int v1_10 = v14_13[0];
                    if (v1_10 == 0) {
                        if (v14_13.length >= 14) {
                            int v1_14 = (v14_13[1] & 255);
                            String v11_2 = v0.o.b;
                            if (v1_14 == v11_2) {
                                int v1_15 = v14_13[2];
                                if (v1_15 == 0) {
                                    int v12_1;
                                    if (v14_13[3] != 1) {
                                        v12_1 = 0;
                                    } else {
                                        v12_1 = 1;
                                    }
                                    v0.p = v12_1;
                                    v0.q = Z4.e.n(v14_13, 4, 4, 1);
                                    String v14_34 = Z4.e.n(v14_13, 8, 2, 1);
                                    v0.r = v14_34;
                                    int v5_8 = v0.t;
                                    if (v11_2 == 3) {
                                        v5_8 = 12388;
                                    }
                                    int v5_9 = (v5_8 - 15);
                                    while (v8_1 < 2) {
                                        String v11_4 = new int[] {v0.q, v5_9})[v8_1];
                                        if (v14_34 > v11_4) {
                                            v14_34 = v11_4;
                                        }
                                        v8_1++;
                                    }
                                    v0.r = v14_34;
                                    if (com.oplus.melody.common.util.u.l()) {
                                        String v14_37 = new StringBuilder("Need block check ");
                                        v14_37.append(v0.p);
                                        v14_37.append(", block size = ");
                                        v14_37.append(v0.q);
                                        v14_37.append(", transfer size = ");
                                        V9.S.k(v14_37, v0.r, ", size by mtu = ", v5_9, ", MTU = ");
                                        v14_37.append(v0.t);
                                        I8.a.a("UpgradeStateMachine", v14_37.toString());
                                    }
                                    if (v0.r > 0) {
                                        v0.e(16777219, v1_15);
                                        return 1;
                                    } else {
                                        I8.a.f("UpgradeStateMachine", "The transfer size is not valid with value ");
                                        v0.e(16777225, 2);
                                        v0.g(v3_16);
                                        return 1;
                                    }
                                } else {
                                    I8.a.a("UpgradeStateMachine", "Resume point is not start, no need check the params.");
                                    v0.e(16777219, v1_15);
                                    return 1;
                                }
                            } else {
                                String v14_43 = new StringBuilder("Current ");
                                v14_43.append(v11_2);
                                v14_43.append(" type is not same with the remote :");
                                v14_43.append(v1_14);
                                I8.a.f("UpgradeStateMachine", v14_43.toString());
                                v0.e(16777225, 2);
                                v0.g(v3_16);
                                return 1;
                            }
                        } else {
                            I8.a.f("UpgradeStateMachine", "The length of sync confirm data is not valide.");
                            v0.e(16777225, 2);
                            v0.g(v3_16);
                            return 1;
                        }
                    } else {
                        String v14_4 = new StringBuilder("Sync confirm is not success. status=0x");
                        v14_4.append(Integer.toHexString(v1_10));
                        I8.a.f("UpgradeStateMachine", v14_4.toString());
                        v0.e(16777225, v1_10);
                        v0.g(v3_16);
                        return 1;
                    }
                } else {
                    I8.a.f("UpgradeStateMachine", "The length of sync confirm data 0.");
                    v0.e(16777225, 2);
                    v0.g(v3_16);
                    return 1;
                }
            } else {
                I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_SYNC_CFM twice!!");
                return 1;
            }
        } else {
            if (v1_7 == 16777219) {
                int v1_4 = ((com.oplus.melody.common.util.o) v0.o.c.getValue()).getHeaderInfo();
                String v4_3 = v0.o.a(v0.s);
                if ((v1_4 == 0) || (v4_3 == null)) {
                    String v14_11 = new StringBuilder("Unable to getTransferSectionInfo=");
                    v14_11.append(v4_3);
                    v14_11.append(" at ");
                    v14_11.append(v0.s);
                    v14_11.append(" header=");
                    v14_11.append(v1_4);
                    I8.a.f("UpgradeStateMachine", v14_11.toString());
                    v0.e(16777225, 4);
                    v0.g(v3_16);
                    return 1;
                } else {
                    if (com.oplus.melody.common.util.u.l()) {
                        int v3_2 = new StringBuilder("CMD_START_REQUEST ");
                        v3_2.append(v4_3.getName());
                        v3_2.append(" at ");
                        v3_2.append(v0.s);
                        I8.a.e("UpgradeStateMachine", v3_2.toString());
                    }
                    int v3_9;
                    q8.c.i(v0, 0);
                    if (((Number) v0.o.d.getValue()).intValue() < 1) {
                        v3_9 = 6;
                    } else {
                        v3_9 = 142;
                    }
                    int v5_5 = java.nio.ByteBuffer.allocate(v3_9).order(java.nio.ByteOrder.LITTLE_ENDIAN);
                    v5_5.put(((byte) v0.o.b));
                    v5_5.put(((byte) p14.arg1));
                    v5_5.putInt(v4_3.getSizeCompress());
                    if (v3_9 > v5_5.position()) {
                        v5_5.put(((byte) v1_4.getPkgType()));
                        v5_5.putInt(v4_3.getSizeRaw());
                        v5_5.putInt(v4_3.getId());
                        v5_5.putInt(v1_4.getHashId());
                        String v14_23 = v4_3.getHash();
                        if ((v14_23 != null) && (v14_23.length != 0)) {
                            if (v14_23.length != 32) {
                                v14_23 = java.util.Arrays.copyOf(v14_23, 32);
                            }
                        } else {
                            v14_23 = new byte[32];
                        }
                        v5_5.put(v14_23);
                        v5_5.put(com.oplus.melody.common.util.E.a(3, v4_3.getSoftVersion()));
                        v5_5.put(com.oplus.melody.common.util.E.a(24, v4_3.getBuildTime()));
                        v5_5.put(com.oplus.melody.common.util.E.a(32, v4_3.getName()));
                        String v14_30 = v4_3.getHashCompress();
                        if ((v14_30 != null) && (v14_30.length != 0)) {
                            if (v14_30.length != 32) {
                                v14_30 = java.util.Arrays.copyOf(v14_30, 32);
                            }
                        } else {
                            v14_30 = new byte[32];
                        }
                        v5_5.put(v14_30);
                    }
                    q8.c.l(v0, 769, v5_5.array(), 33554435);
                    v0.g(v0.e);
                    return 1;
                }
            } else {
                switch (v1_7) {
                    case 33554433:
                    case 33554434:
                    case 33554435:
                    case 33554436:
                    case 33554437:
                    case 33554438:
                    case 33554439:
                    case 33554440:
                        v0.e(16777225, 5);
                        v0.g(v3_16);
                        return 1;
                    default:
                        return 0;
                }
            }
        }
    }
}
