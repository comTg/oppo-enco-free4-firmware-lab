package l9;
public final class q extends l9.a {
    public static final java.util.regex.Pattern l;
    public final M8.l j;
    public final java.util.concurrent.ConcurrentHashMap k;

    static q()
    {
        l9.q.l = java.util.regex.Pattern.compile("^(\\d+)_([\\da-zA-Z]+)_(\\d+)(?:_(\\d+))?");
        return;
    }

    public q()
    {
        this.j = new M8.l(1);
        this.k = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public final void a(String p4)
    {
        com.oplus.melody.common.util.u.b("FirmwareRepository", "start cancel Upgrade -----");
        bb.c.g(com.oplus.melody.common.util.j.a, 1009, "param_address", p4, com.oplus.melody.common.util.j.a);
        return;
    }

    public final void b(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p10)
    {
        long v1_0 = p10.mAddress;
        l9.r v6 = this.r(v1_0);
        if (com.oplus.melody.common.util.u.l()) {
            long v0_16 = new StringBuilder("finishUpgrade oldStatus=");
            v0_16.append(v6.c.get());
            v0_16.append(", upgradeStatus=");
            v0_16.append(p10.mUpgradeFinishStatus);
            v0_16.append(", address=");
            v0_16.append(com.oplus.melody.common.util.u.r(v1_0));
            v0_16.append(", upgradeType=");
            v0_16.append(v6.g);
            com.oplus.melody.common.util.u.b("FirmwareRepository", v0_16.toString());
        }
        if (this.i(v1_0)) {
            int v7;
            M8.e.l(v6.a, p10);
            int v2_8 = 1;
            if (p10.mUpgradeFinishStatus != 0) {
                v7 = 0;
            } else {
                v7 = 1;
            }
            com.oplus.melody.model.repository.earphone.EarphoneDTO v8 = com.oplus.melody.model.repository.earphone.c.E().w(v1_0);
            if (v8 != null) {
                long v0_8;
                long v0_7 = v6.b;
                if (v0_7.d() == null) {
                    v0_8 = "";
                } else {
                    v0_8 = ((com.oplus.melody.model.repository.firmware.FirmwareDTO) v0_7.d()).getSoftwareVersion();
                }
                String v5 = v0_8;
                long v0_11 = v8.getProductId();
                String v4 = com.oplus.melody.model.repository.earphone.T.s(v8);
                if (v6.g == 0) {
                    v2_8 = 2;
                }
                Z4.e.I(v0_11, v1_0, v2_8, (com.oplus.melody.track.constant.AppConstant$OtaState.l.a() + p10.mUpgradeFinishStatus), v4, v5);
            }
            l9.j v10_2;
            if (v7 == 0) {
                v10_2 = 4;
            } else {
                v10_2 = 3;
            }
            com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new Aa.n(v6, v10_2, 10));
            v6.c.set(v10_2);
            if ((v7 != 0) || (!com.oplus.melody.model.repository.earphone.T.o(v8))) {
                v6.b(0, 0);
                return;
            } else {
                v6.b(new l9.j(this, v1_0, 0), java.util.concurrent.TimeUnit.MINUTES.toMillis(10));
                return;
            }
        } else {
            return;
        }
    }

    public final androidx.lifecycle.s c(String p1)
    {
        return this.r(p1).b;
    }

    public final androidx.lifecycle.s d(String p4)
    {
        androidx.lifecycle.t v4_1 = this.r(p4);
        return M8.e.h(v4_1.a, new androidx.media3.exoplayer.w(v4_1, 24));
    }

    public final int f(String p1)
    {
        return this.r(p1).c.get();
    }

    public final int g(String p1)
    {
        return this.r(p1).g;
    }

    public final boolean h(String p1)
    {
        return this.r(p1).f;
    }

    public final boolean handleMessage(android.os.Message p11)
    {
        boolean v2_4 = p11.getData();
        switch (p11.what) {
            case 16001:
                M8.F.h(p11, this.r(v2_4.getString("arg1")).b);
                return 1;
            case 16002:
                M8.F.h(p11, this.d(v2_4.getString("arg1")));
                return 1;
            case 16003:
                M8.F.c(p11, this.l(v2_4.getString("arg1"), v2_4.getString("arg2"), v2_4.getString("arg3"), v2_4.getString("arg4"), v2_4.getString("arg5")));
                return 1;
            case 16004:
                java.util.concurrent.CompletableFuture v1_1 = ((com.oplus.melody.model.repository.firmware.FirmwareDTO) com.oplus.melody.common.util.r.g(v2_4, "arg2", com.oplus.melody.model.repository.firmware.FirmwareDTO));
                boolean v2_0 = v2_4.getString("arg1");
                if ((!v2_0) || (v1_1 == null)) {
                } else {
                    M8.F.c(p11, this.q(v2_0, v1_1, new ba.z(p11, 1)));
                    return 1;
                }
            case 16005:
            case 16007:
            case 16008:
            case 16011:
            case 16014:
            case 16017:
            default:
                break;
            case 16006:
                this.m(v2_4.getString("arg1"));
                break;
            case 16009:
                ba.z v3_10 = v2_4.getString("arg1");
                boolean v2_13 = v2_4.getInt("arg2");
                ba.z v3_11 = this.r(v3_10);
                v3_11.getClass();
                com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new Aa.n(v3_11, v2_13, 10));
                v3_11.c.set(v2_13);
                break;
            case 16010:
                java.util.concurrent.CompletableFuture v1_20 = v2_4.getString("arg1");
                boolean v2_12 = v2_4.getInt("arg2");
                java.util.concurrent.CompletableFuture v1_21 = this.r(v1_20);
                v1_21.getClass();
                com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new M8.D(v1_21, v2_12, 7));
                v1_21.g = v2_12;
                break;
            case 16012:
                this.o(((com.oplus.melody.model.repository.earphone.EarphoneDTO) com.oplus.melody.common.util.r.g(v2_4, "arg2", com.oplus.melody.model.repository.earphone.EarphoneDTO)), v2_4.getString("arg1"));
                break;
            case 16013:
                ba.z v3_7 = v2_4.getInt("arg1");
                String v5_3 = v2_4.getString("arg2");
                java.io.File v8_1 = new java.io.File(v2_4.getString("arg3"));
                boolean v2_8 = b8.c.j(v3_7, "startLocalUpgrade ", v5_3, " type=", " file=");
                v2_8.append(v8_1);
                com.oplus.melody.common.util.u.f("FirmwareRepository", v2_8.toString());
                boolean v2_10 = this.r(v5_3);
                v2_10.getClass();
                com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new Aa.n(v2_10, 2, 10));
                v2_10.c.set(2);
                this.v(v8_1, v5_3, v3_7);
                break;
            case 16015:
                this.a(v2_4.getString("arg1"));
                break;
            case 16016:
                java.util.concurrent.CompletableFuture v1_13 = ((com.oplus.melody.model.repository.firmware.FirmwareDTO) com.oplus.melody.common.util.r.g(v2_4, "arg2", com.oplus.melody.model.repository.firmware.FirmwareDTO));
                ba.z v3_5 = v2_4.getString("arg3");
                boolean v2_5 = v2_4.getString("arg1");
                if ((!v2_5) || (v1_13 == null)) {
                } else {
                    M8.F.c(p11, this.p(v2_5, v1_13, v3_5, new ba.z(p11, 1)));
                    return 1;
                }
            case 16018:
                this.n(v2_4.getString("arg1"), v2_4.getBoolean("arg2", 0));
                break;
        }
        M8.F.g(p11, 0);
        return 1;
    }

    public final boolean i(String p3)
    {
        int v3_3 = this.r(p3).c.get();
        if ((v3_3 != 1) && (v3_3 != 2)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void j(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p4)
    {
        androidx.lifecycle.u v0_1 = this.r(p4.mAddress);
        if (com.oplus.melody.common.util.u.l()) {
            String v1_3 = new StringBuilder("onUpgradeProgress percent=");
            v1_3.append(p4.mUpgradePercent);
            v1_3.append(", address=");
            v1_3.append(com.oplus.melody.common.util.u.r(p4.mAddress));
            v1_3.append(", upgradeType=");
            v1_3.append(v0_1.g);
            com.oplus.melody.common.util.u.b("FirmwareRepository", v1_3.toString());
        }
        M8.e.l(v0_1.a, p4);
        return;
    }

    public final void k(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p9)
    {
        l9.r v0_1 = this.r(p9.mAddress);
        if (com.oplus.melody.common.util.u.l()) {
            com.oplus.melody.model.repository.earphone.EarphoneDTO v1_6 = new StringBuilder("onUpgradeStart upgradeType=");
            v1_6.append(v0_1.g);
            v1_6.append(", address=");
            v1_6.append(com.oplus.melody.common.util.u.r(p9.mAddress));
            com.oplus.melody.common.util.u.b("FirmwareRepository", v1_6.toString());
        }
        M8.e.l(v0_1.a, p9);
        com.oplus.melody.model.repository.earphone.EarphoneDTO v1_3 = com.oplus.melody.model.repository.earphone.c.E().w(p9.mAddress);
        if (v1_3 != null) {
            com.oplus.melody.track.constant.AppConstant$OtaState v9_2;
            String v2_5 = v1_3.getProductId();
            String v3 = p9.mAddress;
            String v6 = com.oplus.melody.model.repository.earphone.T.s(v1_3);
            if (v0_1.g != 0) {
                v9_2 = 1;
            } else {
                v9_2 = 2;
            }
            Z4.e.I(v2_5, v3, v9_2, com.oplus.melody.track.constant.AppConstant$OtaState.k.a(), v6, "");
        }
        return;
    }

    public final java.util.concurrent.CompletableFuture l(String p11, String p12, String p13, String p14, String p15)
    {
        String v7_1 = com.oplus.melody.common.util.j.a.getString(2131887012);
        String v8 = v7_1;
        String v2_0 = android.text.TextUtils.join(",", java.util.Arrays.asList(new String[] {p11, v7_1})));
        java.util.concurrent.CompletableFuture v11_4 = new StringBuilder("requestFirmwareInfo(");
        v11_4.append(v2_0);
        v11_4.append(41);
        String v9 = v2_0;
        return this.j.a(v11_4.toString(), 0, new l9.o(p11, p12, p13, p14, p15, v8, v9)).thenApply(new l9.p(this, v9, p11, p13, p15));
    }

    public final void m(String p6)
    {
        com.oplus.melody.common.util.u.c("FirmwareRepository", new A9.B(p6, 29));
        l9.r v6_1 = this.r(p6);
        M8.e.l(v6_1.a, 0);
        com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new M8.D(v6_1, 255, 7));
        v6_1.g = 255;
        com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new Aa.n(v6_1, 0, 10));
        v6_1.c.set(0);
        com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new com.oplus.melody.common.addon.a(v6_1, 23));
        l9.s v0_9 = v6_1.e;
        if (v0_9 != null) {
            v0_9.a();
        }
        v6_1.e = 0;
        v6_1.b(0, 0);
        return;
    }

    public final void n(String p3, boolean p4)
    {
        l9.r v3_1 = this.r(p3);
        v3_1.getClass();
        com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new Fa.l(v3_1, p4, 5));
        v3_1.f = p4;
        return;
    }

    public final void o(com.oplus.melody.model.repository.earphone.EarphoneDTO p5, String p6)
    {
        l9.j v1_10 = A9.c.f().c(p5.getProductId(), p5.getName());
        if ((v1_10 != null) && ((v1_10.getFunction() != null) && (com.oplus.melody.common.util.T.e(v1_10.getFunction().getAutoFirmwareUpdate(), 0)))) {
            com.oplus.melody.common.util.u.c("FirmwareRepository", new l9.e(p5, p6, 1));
            l9.j v1_6 = this.s(p5);
            if (!com.oplus.melody.model.repository.earphone.T.o(p5)) {
                this.r(p6).b(0, 0);
                com.heytap.headset.HeyMelodyApplication v6_2 = com.oplus.melody.common.util.j.a;
                if ((!com.oplus.melody.common.util.K.t(v6_2)) && (com.oplus.melody.common.util.I.c(v6_2, "headset_channel"))) {
                    v1_6.thenAccept(new E9.b(2, p5, v6_2));
                }
                return;
            } else {
                this.r(p6).b(new l9.j(this, p6, 1), java.util.concurrent.TimeUnit.SECONDS.toMillis(30));
                return;
            }
        } else {
            E9.b v0_8 = new StringBuilder("startAutoUpgrade NOT_SUPPORT ");
            v0_8.append(p5.getProductId());
            v0_8.append(" for ");
            v0_8.append(com.oplus.melody.common.util.u.r(p6));
            com.oplus.melody.common.util.u.x("FirmwareRepository", v0_8.toString());
            return;
        }
    }

    public final java.util.concurrent.CompletableFuture p(String p3, com.oplus.melody.model.repository.firmware.FirmwareDTO p4, String p5, com.oplus.melody.model.repository.zenmode.c p6)
    {
        l9.r v0 = this.r(p3);
        return this.q(p3, p4, p6).thenAccept(new Q9.f(this, v0, p3, 1)).whenCompleteAsync(new l9.d(this, v0, p3, p5), M8.L$c.b);
    }

    public final java.util.concurrent.CompletableFuture q(String p14, com.oplus.melody.model.repository.firmware.FirmwareDTO p15, com.oplus.melody.model.repository.zenmode.c p16)
    {
        l9.q v2_0 = ((long) p15.getDownloadSize());
        String v0_1 = p15.getDownloadUrl();
        com.oplus.melody.model.repository.zenmode.c v5_1 = p15.getName();
        String v4_2 = p15.getDownloadSha256();
        long v6_1 = com.oplus.melody.common.util.j.a.getFilesDir();
        int v7_1 = new StringBuilder("melody-model-firmware");
        v7_1.append(java.io.File.separator);
        v7_1.append(p15.getProductId());
        java.io.File v9_1 = new java.io.File(new java.io.File(v6_1, v7_1.toString()), v5_1);
        long v6_2 = v4_2;
        return java.util.concurrent.CompletableFuture.supplyAsync(new l9.c(v2_0, v9_1, v5_1, v6_2)).exceptionally(new i9.h(1, v9_1)).thenCompose(new l9.m(this, v0_1, v6_2, p16, v2_0, p15, v9_1, v5_1, p14));
    }

    public final l9.r r(String p4)
    {
        return ((l9.r) this.k.computeIfAbsent(p4, new com.oplus.melody.model.repository.hearingenhance.b(18)));
    }

    public final java.util.concurrent.CompletableFuture s(com.oplus.melody.model.repository.earphone.EarphoneDTO p7)
    {
        String v1 = p7.getMacAddress();
        l9.q v0_1 = p7.getDeviceVersionList();
        if (v0_1 == null) {
            v0_1 = java.util.Collections.EMPTY_LIST;
        }
        l9.q v0_6 = com.oplus.melody.model.repository.earphone.T.h(v1, v0_1);
        if (v0_6 != null) {
            String v4;
            com.oplus.melody.common.util.u.c("FirmwareRepository", new l9.e(p7, v1, 0));
            String v2_1 = v0_6.getRunning();
            if (v2_1 != null) {
                v4 = v2_1;
            } else {
                v4 = "";
            }
            String v2_2 = v0_6.getHardware();
            if (v2_2 == null) {
                v2_2 = "";
            }
            String v5;
            l9.q v0_0 = v0_6.getVendorCode();
            if (v0_0 != null) {
                v5 = v0_0;
            } else {
                v5 = "";
            }
            return this.l(v1, p7.getProductId(), v2_2, v4, v5);
        } else {
            java.util.concurrent.CompletableFuture v7_4 = new StringBuilder("The main device not found ");
            v7_4.append(com.oplus.melody.common.util.u.r(v1));
            return M8.N.b(com.oplus.melody.common.helper.MelodyException.e(0, v7_4.toString()));
        }
    }

    public final void t(java.io.File p7, String p8)
    {
        l9.l v0_0 = this.r(p8);
        int v1_5 = com.oplus.melody.model.repository.earphone.c.E().w(p8);
        if ((!com.oplus.melody.model.repository.earphone.T.o(v1_5)) || ((v1_5.getConnectionState() != 2) || (!v0_0.a(1, 2)))) {
            if (v1_5 != 0) {
                StringBuilder v2_3 = new StringBuilder("startAutoUpgradeAfterLoading ERROR status=");
                v2_3.append(v0_0.c.get());
                v2_3.append(" autoOtaSwitch=");
                v2_3.append(v1_5.getAutoOTASwitch());
                v2_3.append(" connectionState=");
                v2_3.append(v1_5.getConnectionState());
                v2_3.append(" address=");
                v2_3.append(com.oplus.melody.common.util.u.r(p8));
                com.oplus.melody.common.util.u.x("FirmwareRepository", v2_3.toString());
                v0_0.a(1, 4);
                return;
            } else {
                com.heytap.mspsdk.a.g(new StringBuilder("startAutoUpgradeAfterLoading IGNORE earphone is null, address="), p8, "FirmwareRepository");
                v0_0.a(1, 4);
                return;
            }
        } else {
            com.oplus.melody.common.util.u.c("FirmwareRepository", new l9.l(p8, 0));
            this.v(p7, p8, 1);
            return;
        }
    }

    public final void u(String p8)
    {
        com.oplus.melody.model.repository.earphone.EarphoneDTO v4 = com.oplus.melody.model.repository.earphone.c.E().w(p8);
        if (com.oplus.melody.model.repository.earphone.T.o(v4)) {
            l9.r v5 = this.r(p8);
            int v6 = v5.c.get();
            if ((v6 == 0) || (v6 == 4)) {
                com.oplus.melody.common.util.u.c("FirmwareRepository", new R7.j(v4, p8));
                this.s(v4).thenComposeAsync(new l9.h(this, p8, v4, v5, v6)).thenAccept(new l9.i(this, p8, v5, v4)).exceptionally(new B9.A(9, p8, v5));
                return;
            } else {
                com.heytap.mspsdk.a.g(Va.b.l(v6, "startAutoUpgradeInner oldStatus=", " address="), p8, "FirmwareRepository");
                return;
            }
        } else {
            com.heytap.mspsdk.a.g(new StringBuilder("startAutoUpgradeInner OFF "), p8, "FirmwareRepository");
            return;
        }
    }

    public final void v(java.io.File p4, String p5, int p6)
    {
        com.heytap.headset.HeyMelodyApplication v0_0 = this.r(p5);
        v0_0.getClass();
        com.oplus.melody.common.util.u.c("FirmwareRepositoryValueHolder", new M8.D(v0_0, p6, 7));
        v0_0.g = p6;
        v0_0.a.i(0);
        b0.c.I(com.oplus.melody.common.util.j.a, p6, 1, p5, p4.getAbsolutePath());
        return;
    }
}
