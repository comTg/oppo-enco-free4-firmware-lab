package ba;
public final class x$c implements com.oplus.melody.leaudio.a$a {
    public final synthetic ba.x a;

    public x$c(ba.x p1)
    {
        this.a = p1;
        return;
    }

    public final void a(int p14, String p15)
    {
        ba.x v3_3 = new StringBuilder("m_spp_le.directConnectSpp.onConnectResult, addr: ");
        v3_3.append(p15);
        v3_3.append(", status: ");
        v3_3.append(p14);
        com.oplus.melody.common.util.u.f("FirmwareUpgradeFragment", v3_3.toString());
        ba.x v3_1 = this.a;
        if ((!android.text.TextUtils.equals(p15, v3_1.j)) || (p14 != null)) {
            if ((p14 == 8) || ((p14 == 9) || (p14 == 18))) {
                v3_1.y(p14);
                return;
            } else {
                v3_1.B(0);
                v3_1.C(0, 0);
                return;
            }
        } else {
            String v14_17 = v3_1.j;
            if (v14_17 != null) {
                B9.w v7_12 = v3_1.m;
                if (v7_12 != null) {
                    String v8_3 = v3_1.E;
                    if ((v8_3 != null) && (v3_1.isAdded())) {
                        com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new ba.s(v3_1, 0));
                        v3_1.K = android.os.SystemClock.elapsedRealtime();
                        A9.v v9_7 = v3_1.v;
                        if (v9_7 == null) {
                            kotlin.jvm.internal.i.j("mButtonAction");
                            throw 0;
                        } else {
                            v9_7.setVisibility(4);
                            A9.v v9_8 = v3_1.y;
                            if (v9_8 == null) {
                                kotlin.jvm.internal.i.j("mUpgradeProgress");
                                throw 0;
                            } else {
                                v9_8.setVisibility(0);
                                v9_8.setEnabled(1);
                                v9_8.setText(v3_1.getString(2131886827, new Object[] {Integer.valueOf(0)})));
                                v9_8.setProgress(0);
                                v3_1.B(2);
                                v3_1.s();
                                A9.v v9_10 = v3_1.R;
                                if (v9_10 != null) {
                                    v9_10.a();
                                }
                                A9.v v9_12 = ba.A.getName();
                                l9.a v11_3 = com.oplus.melody.common.util.j.a;
                                if (v11_3 == null) {
                                    kotlin.jvm.internal.i.j("context");
                                    throw 0;
                                } else {
                                    if ("com.heytap.headset".equals(v11_3.getPackageName())) {
                                        v9_12 = "";
                                    }
                                    com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new A9.G(20, v8_3, v14_17));
                                    String v8_0 = l9.a.e().p(v14_17, v8_3, v9_12, new ba.z(v7_12, 0));
                                    kotlin.jvm.internal.i.d(v8_0, "startForegroundUpgrade(...)");
                                    v8_0.thenAccept(new A9.z(new A9.v(v3_1, v7_12, v14_17, 3), 19)).exceptionally(new A9.K(v3_1, 12));
                                    String v14_4 = v3_1.D;
                                    if ((v14_4 != null) && (!v14_4.isOtaAutoCheckOn())) {
                                        String v14_6 = v3_1.D;
                                        if ((v14_6 != null) && (v14_6.isAutoOTASwitchUnknown() == 1)) {
                                            String v14_8 = v3_1.B;
                                            if (v14_8 == null) {
                                                kotlin.jvm.internal.i.j("mCardItemAutoSwitch");
                                                throw 0;
                                            } else {
                                                if (v14_8.getVisibility() == 0) {
                                                    String v14_11 = v3_1.D;
                                                    if ((v14_11 != null) && (v3_1.isAdded())) {
                                                        com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new ba.t(v14_11, 0));
                                                        B9.w v7_6 = v3_1.requireActivity();
                                                        kotlin.jvm.internal.i.d(v7_6, "requireActivity(...)");
                                                        String v4_2 = new P8.b(v7_6);
                                                        v4_2.n(2131887190);
                                                        v4_2.setOnCancelListener(new ba.u(v3_1, v14_11)).setNegativeButton(2131887326, new B9.w(v14_11, 9)).setPositiveButton(2131887900, new Mb.c(3, v3_1, v14_11)).show().setCanceledOnTouchOutside(0);
                                                        Z4.e.J(com.oplus.melody.track.constant.AppConstant$FunctionType.Q.a(), v14_11.getProductId(), v14_11.getMacAddress(), ba.x.v(v14_11), "0");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            String v14_13 = com.oplus.melody.common.util.j.a;
            if (v14_13 == null) {
                kotlin.jvm.internal.i.j("context");
                throw 0;
            } else {
                if ("com.heytap.headset".equals(v14_13.getPackageName())) {
                    Ob.D.a(v3_1.getActivity());
                }
                return;
            }
        }
    }

    public final void b()
    {
        this.a.x(0);
        return;
    }
}
