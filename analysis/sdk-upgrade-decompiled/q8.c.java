package q8;
public final class c extends H8.c {
    public static final android.util.SparseArray x;
    public static final byte[] y;
    public final q8.c$c c;
    public final q8.c$d d;
    public final q8.c$e e;
    public final q8.c$g f;
    public final q8.c$f g;
    public final q8.c$b h;
    public final o8.b i;
    public final String j;
    public final com.oplus.melody.btsdk.multidevice.HeadsetCoreService k;
    public final ref.WeakReference l;
    public final android.util.SparseArray m;
    public int n;
    public j8.d o;
    public boolean p;
    public int q;
    public int r;
    public int s;
    public int t;
    public Boolean u;
    public M8.N v;
    public M8.N w;

    static c()
    {
        byte[] v0_1 = new android.util.SparseArray();
        v0_1.put(768, "CMD_UPGRADE_SYNC_REQ");
        v0_1.put(33536, "CMD_UPGRADE_SYNC_CFM");
        v0_1.put(769, "CMD_UPGRADE_START_REQ");
        v0_1.put(33537, "CMD_UPGRADE_START_CFM");
        v0_1.put(770, "CMD_UPGRADE_DATA_REQ");
        v0_1.put(33538, "CMD_UPGRADE_DATA_CFM");
        v0_1.put(771, "CMD_UPGRADE_BLOCK_VERIFY_REQ");
        v0_1.put(33539, "CMD_UPGRADE_BLOCK_VERIFY_CFM");
        v0_1.put(772, "CMD_UPGRADE_IS_VALIDATION_DONE_REQ");
        v0_1.put(33540, "CMD_UPGRADE_IS_VALIDATION_DONE_CFM");
        v0_1.put(773, "CMD_UPGRADE_TRANSFER_COMPLETE_IND");
        v0_1.put(33541, "CMD_UPGRADE_TRANSFER_COMPLETE_RSP");
        v0_1.put(774, "CMD_UPGRADE_COMMIT_REQ");
        v0_1.put(33542, "CMD_UPGRADE_COMMIT_CFM");
        v0_1.put(775, "CMD_UPGRADE_ABORT_REQ");
        v0_1.put(33543, "CMD_UPGRADE_ABORT_CFM");
        v0_1.put(776, "CMD_UPGRADE_ERROR_IND");
        v0_1.put(33544, "CMD_UPGRADE_ERROR_RSP");
        v0_1.put(778, "CMD_UPGRADE_SWITCH_REQ");
        v0_1.put(33546, "CMD_UPGRADE_SWITCH_CFM");
        v0_1.put(16777217, "CMD_START_UPGRADE");
        v0_1.put(16777218, "CMD_CANCEL_UPGRADE");
        v0_1.put(16777219, "CMD_START_REQUEST");
        v0_1.put(16777220, "CMD_PREPARE_TRANSFER");
        v0_1.put(16777221, "CMD_DATA_REQUEST");
        v0_1.put(16777222, "CMD_BLOCK_VERIFY_REQUEST");
        v0_1.put(16777223, "CMD_VALIDATION_DONE_REQUEST");
        v0_1.put(16777224, "CMD_UPGRADE_REQUEST");
        v0_1.put(16777225, "CMD_UPGRADE_FINISH");
        v0_1.put(16777226, "CMD_UPGRADE_SWITCH");
        v0_1.put(33554433, "CMD_START_UPGRADE_TIMEOUT");
        v0_1.put(33554434, "CMD_CANCEL_UPGRADE_TIMEOUT");
        v0_1.put(33554435, "CMD_START_REQUEST_TIMEOUT");
        v0_1.put(33554436, "CMD_PREPARE_TRANSFER_TIMEOUT");
        v0_1.put(33554437, "CMD_DATA_REQUEST_TIMEOUT");
        v0_1.put(33554438, "CMD_BLOCK_VERIFY_REQUEST_TIMEOUT");
        v0_1.put(33554439, "CMD_VALIDATION_DONE_REQUEST_TIMEOUT");
        v0_1.put(33554440, "CMD_UPGRADE_REQUEST_TIMEOUT");
        q8.c.x = v0_1;
        byte[] v0_3 = new byte[0];
        q8.c.y = v0_3;
        return;
    }

    public c(android.os.Looper p8, String p9, com.oplus.melody.btsdk.multidevice.HeadsetCoreService p10, q8.a$a p11)
    {
        super("UpgradeStateMachine", p8);
        q8.c$c v8_2 = new q8.c$c(super);
        super.c = v8_2;
        q8.c$d v0_2 = new q8.c$d(super);
        super.d = v0_2;
        q8.c$e v1_1 = new q8.c$e(super);
        super.e = v1_1;
        q8.c$g v2_1 = new q8.c$g(super);
        super.f = v2_1;
        q8.c$f v3_1 = new q8.c$f(super);
        super.g = v3_1;
        q8.c$b v4_1 = new q8.c$b(super);
        super.h = v4_1;
        super.p = 0;
        super.q = -1;
        super.r = -1;
        super.s = 0;
        super.t = 6000;
        super.u = 0;
        super.v = 0;
        super.w = 0;
        super.i = o8.b$a.a;
        super.j = p9;
        super.k = p10;
        super.l = new ref.WeakReference(p11);
        super.m = new android.util.SparseArray();
        H8.c$c$c vtmp1 = super.b.a(v8_2, 0);
        super.a(v0_2, v8_2);
        super.a(v1_1, v8_2);
        super.a(v2_1, v8_2);
        super.a(v3_1, v8_2);
        super.a(v4_1, v8_2);
        super.b.m = v8_2;
        super.f();
        return;
    }

    public static void h(q8.c p2, android.os.Message p3, q8.c$a p4)
    {
        p2.getClass();
        I8.a.c("UpgradeStateMachine", new R8.e(p2, p4, p3, 4));
        return;
    }

    public static void i(q8.c p3, int p4)
    {
        q8.a$b v0_2 = ((q8.a$b) p3.l.get());
        if (v0_2 != null) {
            int v1 = 0;
            while (v1 < p3.s) {
                int v2_1 = p3.o.a(v1);
                if (v2_1 != 0) {
                    p4 = (v2_1.getSizeCompress() + p4);
                }
                v1++;
            }
            v0_2.b(p4, p3.j);
        }
        return;
    }

    public static boolean j(q8.c p6, o8.a p7, int p8)
    {
        int v0_0 = p6.m;
        String v1_5 = v0_0.indexOfKey(p7.a());
        if (v1_5 >= null) {
            v0_0.removeAt(v1_5);
        } else {
            int v0_1 = new StringBuilder("onCfmReceivedFromDevice NOT_FOUND 0x");
            v0_1.append(Integer.toHexString(p7.a()));
            I8.a.l("UpgradeStateMachine", v0_1.toString());
            if (p6.u == null) {
                int v0_9;
                int v0_5 = h8.a$a.a.a(p6.j);
                if (v0_5 == 0) {
                    v0_9 = 0;
                } else {
                    int v4_1 = v0_5.getFunction();
                    if (v4_1 == 0) {
                    } else {
                        int v0_7;
                        int v4_2 = v4_1.getFirmwareCheckCommandId();
                        if (v0_5.getMinVersion() < 14000000) {
                            v0_7 = 0;
                        } else {
                            v0_7 = 1;
                        }
                        if (!com.oplus.melody.common.util.T.e(v4_2, v0_7)) {
                        } else {
                            v0_9 = 1;
                        }
                    }
                }
                p6.u = Boolean.valueOf(v0_9);
            }
            if (p6.u.booleanValue()) {
                return 0;
            }
        }
        if (com.oplus.melody.common.util.u.l()) {
            int v0_15 = new StringBuilder("onCfmReceivedFromDevice 0x");
            v0_15.append(Integer.toHexString(p7.a()));
            I8.a.a("UpgradeStateMachine", v0_15.toString());
        }
        if ((-16777216 & p8) == 33554432) {
            p6.c(p8);
        }
        return 1;
    }

    public static void k(q8.c p3, o8.a p4)
    {
        p3.getClass();
        I8.a.c("UpgradeStateMachine", new k8.a(p4, 2));
        byte[] v1_3 = new byte[1];
        v1_3[0] = 0;
        p3.i.getClass();
        p3.k.u0(p3.j, o8.b.b(p4, v1_3));
        return;
    }

    public static boolean l(q8.c p3, int p4, byte[] p5, int p6)
    {
        int v1_0 = p3.j;
        android.os.Message v4_3 = p3.i.a(v1_0, p4, p5);
        if (!p3.k.u0(v1_0, v4_3)) {
            int v3_2 = new StringBuilder("sendCommandToDevice FAILURE 0x");
            v3_2.append(Integer.toHexString(v4_3.a()));
            I8.a.l("UpgradeStateMachine", v3_2.toString());
            return 0;
        } else {
            I8.a.c("UpgradeStateMachine", new k8.a(v4_3, 1));
            p3.m.put(v4_3.a(), v4_3);
            if ((-16777216 & p6) == 33554432) {
                p3.c(p6);
                android.os.Message vtmp9 = android.os.Message.obtain(p3.b, p6, v4_3.a(), 0);
                int v3_4 = p3.b;
                if (v3_4 != 0) {
                    v3_4.sendMessageDelayed(vtmp9, 5000);
                }
            }
            return 1;
        }
    }

    public final String b(android.os.Message p4)
    {
        StringBuilder v0_1 = new StringBuilder("msg = ");
        String v1_12 = ((String) q8.c.x.get(p4.what));
        if (!android.text.TextUtils.isEmpty(v1_12)) {
            v0_1.append(v1_12);
        } else {
            v0_1.append("0x");
            v0_1.append(Integer.toHexString(p4.what));
        }
        if (p4.obj != null) {
            v0_1.append(", obj = ");
            v0_1.append(p4.obj);
        }
        v0_1.append(", arg1 = ");
        v0_1.append(p4.arg1);
        v0_1.append(", arg2 = ");
        v0_1.append(p4.arg2);
        return v0_1.toString();
    }

    public final java.util.concurrent.CompletableFuture m(int p6)
    {
        M8.N v0_0 = this.v;
        this.v = new M8.N(5000, java.util.concurrent.TimeUnit.MILLISECONDS);
        if (v0_0 != null) {
            v0_0.cancel(1);
        }
        this.e(16777226, p6);
        return this.v.whenComplete(new Ca.c(this, p6, 1));
    }

    public final void n(j8.d p7, int p8)
    {
        this.o = p7;
        java.util.concurrent.CompletableFuture v7_2 = p7.b;
        int v1_4 = this.w;
        this.w = new M8.N(5000, java.util.concurrent.TimeUnit.MILLISECONDS);
        if (v1_4 != 0) {
            v1_4.cancel(1);
        }
        this.e(16777227, v7_2);
        java.util.concurrent.CompletableFuture v7_1 = this.w;
        la.b v8_1 = this.m(p8);
        int v1_2 = new java.util.concurrent.CompletableFuture[2];
        v1_2[0] = v7_1;
        v1_2[1] = v8_1;
        java.util.concurrent.CompletableFuture.allOf(v1_2).thenAccept(new E9.b(3, this, v7_1)).exceptionally(new la.b(this, 6));
        return;
    }
}
