package q8;
public final class c$e extends q8.c$a {
    public java.io.RandomAccessFile b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public java.util.zip.CRC32 i;
    public int j;
    public final synthetic q8.c k;

    public c$e(q8.c p1)
    {
        this.k = p1;
        super("TransferState");
        super.b = 0;
        super.c = 0;
        super.d = 0;
        super.e = 0;
        super.f = 0;
        super.g = 0;
        super.h = 0;
        super.j = 0;
        return;
    }

    public final void a()
    {
        return;
    }

    public final void b()
    {
        RuntimeException v0_0 = this.k;
        v0_0.c(16777221);
        v0_0.c(16777222);
        RuntimeException v0_2 = this.b;
        try {
            if (v0_2 != null) {
                try {
                    v0_2.close();
                } catch (RuntimeException v0_3) {
                    throw v0_3;
                }
            }
        } catch (Exception) {
        }
        this.b = 0;
        return;
    }

    public final boolean c(android.os.Message p17)
    {
        q8.c v3 = this.k;
        q8.c.h(v3, p17, this);
        StringBuilder v4_23 = p17.what;
        int v5_0 = 0;
        StringBuilder v8_10 = v3.f;
        q8.c$b v9 = v3.h;
        switch (v4_23) {
            case 33537:
                String v0_26 = ((o8.a) p17.obj);
                if (q8.c.j(v3, v0_26, 33554435)) {
                    String v0_27 = v0_26.d;
                    if (v0_27.length != 0) {
                        android.os.Message v2_35 = v0_27[0];
                        if (v2_35 == null) {
                            if (v0_27.length >= 7) {
                                android.os.Message v2_38 = v0_27[2];
                                if (v2_38 != 1) {
                                    StringBuilder v4_12 = v3.g;
                                    if (v2_38 != 2) {
                                        if (v2_38 != 3) {
                                            if (v2_38 != null) {
                                                b8.c.l(v2_38, "Could not recognize the resume point value. ", "UpgradeStateMachine");
                                                v3.e(16777225, 2);
                                                v3.g(v9);
                                                return 1;
                                            } else {
                                                this.c = Z4.e.n(v0_27, 3, 4, 1);
                                                String v0_31 = new StringBuilder("Resume point START indicate that the file offset is ");
                                                v0_31.append(this.c);
                                                I8.a.l("UpgradeStateMachine", v0_31.toString());
                                                if (this.c >= 0) {
                                                    v3.d(16777220);
                                                    return 1;
                                                } else {
                                                    v3.e(16777225, 2);
                                                    v3.g(v9);
                                                    return 1;
                                                }
                                            }
                                        } else {
                                            String v0_36 = (v3.s + 1);
                                            v3.s = v0_36;
                                            if (v0_36 >= v3.o.b()) {
                                                if (((Number) v3.o.d.getValue()).intValue() < 1) {
                                                    I8.a.a("UpgradeStateMachine", "Resume point POST_UPGRADE indicate that the device has been upgraded.");
                                                    v3.e(16777225, 0);
                                                    v3.g(v9);
                                                    return 1;
                                                } else {
                                                    I8.a.a("UpgradeStateMachine", "Resume point POST_UPGRADE indicate that the device need to be upgraded.");
                                                    v3.d(16777224);
                                                    v3.g(v4_12);
                                                    return 1;
                                                }
                                            } else {
                                                String v0_45 = new StringBuilder("Resume point POST_UPGRADE indicate sending next file ");
                                                v0_45.append(v3.s);
                                                I8.a.l("UpgradeStateMachine", v0_45.toString());
                                                v3.e(16777219, 0);
                                                v3.g(v3.d);
                                                return 1;
                                            }
                                        }
                                    } else {
                                        I8.a.a("UpgradeStateMachine", "Resume point PRE_UPGRADE indicate the device need to be upgraded.");
                                        v3.d(16777224);
                                        v3.g(v4_12);
                                        return 1;
                                    }
                                } else {
                                    I8.a.a("UpgradeStateMachine", "Resume point PRE_VALIDATE indicate the device need to be validated");
                                    v3.d(16777223);
                                    v3.g(v8_10);
                                    return 1;
                                }
                            } else {
                                I8.a.f("UpgradeStateMachine", "The data length of start confirm is not valid");
                                v3.e(16777225, 2);
                                v3.g(v9);
                                return 1;
                            }
                        } else {
                            b8.c.l(v2_35, "The status code of start confirm is failure, code=", "UpgradeStateMachine");
                            v3.e(16777225, 1);
                            v3.g(v9);
                            return 1;
                        }
                    } else {
                        I8.a.f("UpgradeStateMachine", "The length of start confirm data 0.");
                        v3.e(16777225, 2);
                        v3.g(v9);
                        return 1;
                    }
                } else {
                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_START_CFM twice!!");
                    return 1;
                }
            case 33538:
                String v0_9 = ((o8.a) p17.obj);
                if (q8.c.j(v3, v0_9, 33554437)) {
                    String v0_10 = v0_9.d;
                    if (v0_10.length != 0) {
                        android.os.Message v2_6 = v0_10[0];
                        if (v2_6 == null) {
                            if (v0_10.length == 3) {
                                String v0_11 = Z4.e.n(v0_10, 1, 2, 1);
                                android.os.Message v2_9 = (this.c + this.d);
                                this.c = v2_9;
                                this.d = 0;
                                q8.c.i(v3, v2_9);
                                StringBuilder v4_6 = this.d;
                                if ((this.c + v4_6) == this.f) {
                                    v5_0 = 1;
                                }
                                if ((v5_0 == 0) || (v4_6 != v3.r)) {
                                    if ((!v3.p) || ((this.h != v3.q) && (v5_0 == 0))) {
                                        if (v5_0 == 0) {
                                            String v0_12 = v3.b;
                                            if (v0_12 != null) {
                                                v0_12.sendMessageDelayed(android.os.Message.obtain(v0_12, 16777221), ((long) v0_11));
                                                return 1;
                                            } else {
                                            }
                                        } else {
                                            v3.d(16777223);
                                            v3.g(v8_10);
                                            return 1;
                                        }
                                    } else {
                                        v3.d(16777222);
                                        return 1;
                                    }
                                } else {
                                    I8.a.a("UpgradeStateMachine", "Success receive the data, need send empty request.");
                                    String v0_16 = v3.b;
                                    if (v0_16 != null) {
                                        v0_16.sendMessageDelayed(android.os.Message.obtain(v0_16, 16777221), ((long) v0_11));
                                        return 1;
                                    } else {
                                    }
                                }
                            } else {
                                String v0_18 = new StringBuilder("The data length of data confirm is not valid, offset = ");
                                v0_18.append(this.c);
                                v0_18.append(", last size = ");
                                v0_18.append(this.d);
                                v0_18.append(", total = ");
                                V9.T.i(v0_18, this.f, "UpgradeStateMachine");
                                v3.e(16777225, 2);
                                v3.g(v9);
                                return 1;
                            }
                        } else {
                            String v0_20 = Va.b.l(v2_6, "Error occured when receiving data confirm. dataCfmStatus=", ", offset = ");
                            v0_20.append(this.c);
                            v0_20.append(", last size = ");
                            v0_20.append(this.d);
                            v0_20.append(", total = ");
                            V9.T.i(v0_20, this.f, "UpgradeStateMachine");
                            v3.e(16777225, v2_6);
                            v3.g(v9);
                            return 1;
                        }
                    } else {
                        String v0_23 = new StringBuilder("The data length of data confirm is 0, offset = ");
                        v0_23.append(this.c);
                        v0_23.append(", last size = ");
                        v0_23.append(this.d);
                        v0_23.append(", total = ");
                        V9.T.i(v0_23, this.f, "UpgradeStateMachine");
                        v3.e(16777225, 2);
                        v3.g(v9);
                        return 1;
                    }
                } else {
                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_DATA_CFM twice!!");
                    return 1;
                }
            case 33539:
                String v0_15 = ((o8.a) p17.obj);
                if (q8.c.j(v3, v0_15, 33554438)) {
                    String v0_22 = v0_15.d;
                    if (v0_22.length != 0) {
                        android.os.Message v2_37 = v0_22[0];
                        I8.a.c("UpgradeStateMachine", new Aa.n(this, v2_37, 13));
                        if ((v2_37 == 19) || (v2_37 == 17)) {
                            long v10_3 = this.j;
                            this.j = (v10_3 + 1);
                            if (v10_3 < 3) {
                                String v0_64;
                                if (v2_37 != 19) {
                                    v0_64 = (this.c - this.h);
                                } else {
                                    if (5 > v0_22.length) {
                                        v0_64 = -1;
                                    } else {
                                        v0_64 = Z4.e.n(v0_22, 1, 4, 1);
                                    }
                                }
                                if (com.oplus.melody.common.util.u.l()) {
                                    StringBuilder v4_26 = new StringBuilder("processMessage: 0x");
                                    v4_26.append(Integer.toHexString(v2_37));
                                    v4_26.append(" resend offset=");
                                    v4_26.append(v0_64);
                                    v4_26.append(" total=");
                                    v4_26.append(this.f);
                                    I8.a.a("UpgradeStateMachine", v4_26.toString());
                                }
                                if ((v0_64 >= null) && (v0_64 < this.f)) {
                                    this.b.seek(((long) (this.e + v0_64)));
                                    this.c = v0_64;
                                    this.h = 0;
                                    String v0_83 = this.i;
                                    if (v0_83 != null) {
                                        v0_83.reset();
                                    }
                                    v3.d(16777221);
                                    return 1;
                                }
                            }
                        }
                        if (v2_37 == null) {
                            this.g = (this.g + this.h);
                            this.h = 0;
                            this.j = 0;
                            String v0_88 = this.i;
                            if (v0_88 != null) {
                                v0_88.reset();
                            }
                            if ((this.c + this.d) != this.f) {
                                v3.d(16777221);
                            } else {
                                v3.d(16777223);
                                v3.g(v8_10);
                            }
                        } else {
                            String v0_4 = new StringBuilder("Block verify check failed. offset ");
                            v0_4.append(this.g);
                            v0_4.append(", status 0x");
                            v0_4.append(Integer.toHexString(v2_37));
                            I8.a.f("UpgradeStateMachine", v0_4.toString());
                            v3.e(16777225, v2_37);
                            v3.g(v9);
                        }
                    } else {
                        I8.a.f("UpgradeStateMachine", "The length of block verify confirm is 0");
                        v3.e(16777225, 2);
                        v3.g(v9);
                        return 1;
                    }
                } else {
                    I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_BLOCK_VERIFY_CFM twice!!");
                    return 1;
                }
            default:
                switch (v4_23) {
                    case 16777220:
                        try {
                            String v0_70 = v3.o;
                            StringBuilder v4_21 = v0_70.a;
                            String v0_71 = v0_70.a(v3.s);
                        } catch (java.io.IOException) {
                            v3.e(16777225, 1);
                            v3.g(v9);
                        }
                        if (v0_71 != null) {
                            this.e = v0_71.getOffset();
                            this.f = v0_71.getSizeCompress();
                        }
                        if (this.c <= this.f) {
                            String v0_75 = new java.io.RandomAccessFile(v4_21, "r");
                            this.b = v0_75;
                            v0_75.skipBytes((this.e + this.c));
                            if (v3.p) {
                                this.i = new java.util.zip.CRC32();
                                this.g = this.c;
                                this.h = 0;
                            }
                            v3.d(16777221);
                            return 1;
                        } else {
                            String v0_81 = new StringBuilder("The offset is ");
                            v0_81.append(this.c);
                            v0_81.append(" greater than that of the file ");
                            v0_81.append(this.f);
                            I8.a.f("UpgradeStateMachine", v0_81.toString());
                            v3.e(16777225, 2);
                            v3.g(v9);
                            return 1;
                        }
                    case 16777221:
                        String v0_57 = v3.r;
                        android.os.Message v2_51 = (this.f - this.c);
                        StringBuilder v4_18 = Math.min(v0_57, v2_51);
                        if (v3.p) {
                            StringBuilder v8_3 = (v3.q - this.h);
                            v4_18 = Math.min(v4_18, v8_3);
                            if (v4_18 < null) {
                                b8.c.l(v8_3, "block left ", "UpgradeStateMachine");
                            }
                        }
                        if (v4_18 < null) {
                            StringBuilder v8_5 = new StringBuilder("Read size is not valid. transferSize = ");
                            v8_5.append(v0_57);
                            v8_5.append(", file left = ");
                            v8_5.append(v2_51);
                            I8.a.f("UpgradeStateMachine", v8_5.toString());
                        }
                        if (v4_18 >= null) {
                            String v0_61 = new byte[(v4_18 + 4)];
                            Z4.e.g(this.c, 0, 4, v0_61);
                            android.os.Message v2_53 = v4_18;
                            int v5_4 = 4;
                            while (v2_53 > null) {
                                try {
                                    StringBuilder v8_7 = this.b.read(v0_61, v5_4, v2_53);
                                } catch (java.io.IOException) {
                                    I8.a.f("UpgradeStateMachine", "Exception when read data from stream");
                                    v3.e(16777225, 1);
                                    v3.g(v9);
                                }
                                if (v8_7 >= null) {
                                    v2_53 -= v8_7;
                                    v5_4 += v8_7;
                                } else {
                                    StringBuilder v8_9 = new StringBuilder();
                                    v8_9.append("Read failed. offset = ");
                                    v8_9.append((this.c + v5_4));
                                    v8_9.append(", left = ");
                                    v8_9.append(v2_53);
                                    v8_9.append(", readSize = ");
                                    v8_9.append(v4_18);
                                    I8.a.f("UpgradeStateMachine", v8_9.toString());
                                    break;
                                }
                            }
                            if (v2_53 <= null) {
                                q8.c.l(v3, 770, v0_61, 33554437);
                                this.d = v4_18;
                                if (v3.p) {
                                    this.i.update(v0_61, 4, v4_18);
                                    this.h = (this.h + v4_18);
                                }
                                I8.a.c("UpgradeStateMachine", new com.oplus.melody.btsdk.protocol.commands.l(this, 26));
                                return 1;
                            } else {
                                I8.a.f("UpgradeStateMachine", "Read operation has been interrupted.");
                                v3.e(16777225, 1);
                                v3.g(v9);
                                return 1;
                            }
                        } else {
                            v3.e(16777225, 2);
                            v3.g(v9);
                            return 1;
                        }
                    case 16777222:
                        String v0_56 = new byte[8];
                        Z4.e.g(this.g, 0, 4, v0_56);
                        Z4.e.g(((int) this.i.getValue()), 4, 4, v0_56);
                        q8.c.l(v3, 771, v0_56, 33554438);
                        return 1;
                    default:
                        switch (v4_23) {
                            case 33554433:
                            case 33554434:
                            case 33554435:
                            case 33554436:
                            case 33554437:
                            case 33554438:
                            case 33554439:
                            case 33554440:
                                v3.e(16777225, 5);
                                v3.g(v9);
                                return 1;
                            default:
                                return 0;
                        }
                }
        }
        return 1;
    }
}
