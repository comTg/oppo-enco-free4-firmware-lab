package ba;
public final class x extends P9.c implements android.view.View$OnClickListener {
    public com.coui.appcompat.cardlist.COUICardListSelectedItemLayout A;
    public com.coui.appcompat.cardlist.COUICardListSelectedItemLayout B;
    public androidx.appcompat.app.g C;
    public va.a D;
    public com.oplus.melody.model.repository.firmware.FirmwareDTO E;
    public com.oplus.melody.model.repository.firmware.FirmwareDTO F;
    public android.os.Handler G;
    public boolean H;
    public int I;
    public String J;
    public long K;
    public Boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public M8.f P;
    public M8.f Q;
    public M8.f R;
    public String j;
    public String k;
    public String l;
    public com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel m;
    public com.oplus.melody.ui.widget.MelodySwitchPreference n;
    public android.view.View o;
    public android.view.View p;
    public android.widget.ImageView q;
    public android.widget.TextView r;
    public android.widget.TextView s;
    public android.widget.TextView t;
    public android.widget.TextView u;
    public android.widget.Button v;
    public android.widget.LinearLayout w;
    public android.widget.TextView x;
    public com.coui.appcompat.progressbar.COUIInstallLoadProgress y;
    public com.coui.appcompat.cardlist.COUICardListSelectedItemLayout z;

    public x()
    {
        this.M = 30;
        this.N = 1;
        return;
    }

    public static String v(va.a p2)
    {
        if (p2 != null) {
            p2.getIsSpp();
            return com.oplus.melody.model.repository.earphone.T.t(p2.getEarphoneType(), p2.getDeviceVersionList(), p2.getHeadsetVersionList());
        } else {
            return 0;
        }
    }

    public final void A(com.oplus.melody.model.repository.firmware.FirmwareDTO p16, boolean p17)
    {
        if ((p16 != null) && (this.isAdded())) {
            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new a9.a(p16, 1));
            this.F = p16;
            int v2_3 = this.I;
            if ((v2_3 != 3) && (v2_3 != 2)) {
                int v10_0 = this.D;
                if (v10_0 != 0) {
                    if (v10_0.isConnected()) {
                        if (v10_0.isVersionReceived()) {
                            if ((this.I == 5) && (!android.text.TextUtils.isEmpty(this.J))) {
                                int v2_24 = this.J;
                            } else {
                                v2_24 = ba.x.v(v10_0);
                            }
                            int v4_3 = v2_24;
                            String v6_1 = com.oplus.melody.model.repository.earphone.T.g(v10_0.getMacAddress(), v10_0.getDeviceVersionList());
                            String v12_2 = new StringBuilder();
                            int v5_15 = String.format(java.util.Locale.ENGLISH, "%03d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p16.getSoftwareVersion())}), 1));
                            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new ba.i(0, v4_3, v5_15, v6_1, p17));
                            if ((!android.text.TextUtils.isEmpty(v4_3)) && ((!android.text.TextUtils.isEmpty(v5_15)) && (!android.text.TextUtils.isEmpty(v6_1)))) {
                                int v2_34 = com.oplus.melody.common.util.p.b(v5_15, v6_1);
                                if (((this.I != 5) || (android.text.TextUtils.isEmpty(this.J))) && (v2_34 != 0)) {
                                    if (v2_34 >= 0) {
                                        int v2_36;
                                        if (v4_3 == 0) {
                                            v2_36 = 0;
                                        } else {
                                            v2_36 = new kotlin.text.Regex("\\.").f(v4_3);
                                        }
                                        if (!com.oplus.melody.common.util.T.l(v10_0.getEarphoneType())) {
                                            int v2_0;
                                            Va.b.p(v12_2, v5_15, ".", v5_15, ".");
                                            if (v2_36 == 0) {
                                                v2_0 = 0;
                                            } else {
                                                v2_0 = ((String) v2_36.get(2));
                                            }
                                            v12_2.append(v2_0);
                                        } else {
                                            v12_2.append(com.oplus.melody.model.repository.earphone.T.c(v5_15));
                                        }
                                        int v2_2 = v12_2.toString();
                                        if ((!android.text.TextUtils.isEmpty(v2_2)) && (this.isAdded())) {
                                            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new A9.G(19, v2_2, this));
                                            this.J = v2_2;
                                            this.E = p16;
                                            int v5_5 = this.getString(2131886831);
                                            kotlin.jvm.internal.i.d(v5_5, "getString(...)");
                                            this.H(v5_5);
                                            int v5_6 = this.r;
                                            if (v5_6 == 0) {
                                                kotlin.jvm.internal.i.j("mNewVersion");
                                                throw 0;
                                            } else {
                                                v5_6.setText(v2_2);
                                                int v2_4 = this.s;
                                                if (v2_4 == 0) {
                                                    kotlin.jvm.internal.i.j("mCurrentVersion");
                                                    throw 0;
                                                } else {
                                                    v2_4.setText(this.getString(2131886825, new Object[] {v4_3})));
                                                    this.F(p16.getUpdateInfo());
                                                    String v1_3 = this.v;
                                                    if (v1_3 == null) {
                                                        kotlin.jvm.internal.i.j("mButtonAction");
                                                        throw 0;
                                                    } else {
                                                        if (!android.text.TextUtils.equals(v1_3.getText(), this.getString(2131887152))) {
                                                            String v1_6 = this.v;
                                                            if (v1_6 == null) {
                                                                kotlin.jvm.internal.i.j("mButtonAction");
                                                                throw 0;
                                                            } else {
                                                                v1_6.setText(this.getString(2131886826));
                                                            }
                                                        }
                                                        String v1_7 = this.r;
                                                        if (v1_7 == null) {
                                                            kotlin.jvm.internal.i.j("mNewVersion");
                                                            throw 0;
                                                        } else {
                                                            v1_7.setVisibility(0);
                                                            String v1_8 = this.v;
                                                            if (v1_8 == null) {
                                                                kotlin.jvm.internal.i.j("mButtonAction");
                                                                throw 0;
                                                            } else {
                                                                v1_8.setVisibility(0);
                                                                String v1_9 = this.y;
                                                                if (v1_9 == null) {
                                                                    kotlin.jvm.internal.i.j("mUpgradeProgress");
                                                                    throw 0;
                                                                } else {
                                                                    v1_9.setVisibility(4);
                                                                    String v1_11 = this.x;
                                                                    if (v1_11 == null) {
                                                                        kotlin.jvm.internal.i.j("mVersionTips");
                                                                        throw 0;
                                                                    } else {
                                                                        v1_11.setVisibility(8);
                                                                        String v1_13 = this.D;
                                                                        if (v1_13 != null) {
                                                                            Z4.e.I(v1_13.getProductId(), v1_13.getMacAddress(), 2, com.oplus.melody.track.constant.AppConstant$OtaState.b.a(), ba.x.v(v1_13), "");
                                                                        }
                                                                        int v2_12 = Boolean.TRUE;
                                                                        if (!kotlin.jvm.internal.i.a(this.L, v2_12)) {
                                                                            this.L = v2_12;
                                                                            String v1_17 = this.A;
                                                                            if (v1_17 == null) {
                                                                                kotlin.jvm.internal.i.j("mCardItemAttention");
                                                                                throw 0;
                                                                            } else {
                                                                                v1_17.setVisibility(0);
                                                                                v1_17.post(new X8.e(v1_17, 22));
                                                                                String v1_19 = this.q;
                                                                                if (v1_19 == null) {
                                                                                    kotlin.jvm.internal.i.j("mUpdateView");
                                                                                    throw 0;
                                                                                } else {
                                                                                    v1_19.setImageResource(2131232116);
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
                                        if (this.N) {
                                            String v1_22 = this.getArguments();
                                            if (v1_22 != null) {
                                                String v1_23 = v1_22.getString("auto_firmware_update");
                                                if ((v1_23 != null) && (Boolean.parseBoolean(v1_23) == 1)) {
                                                    String v1_25 = this.getActivity();
                                                    if (v1_25 != null) {
                                                        String v1_26 = v1_25.getIntent();
                                                        if (v1_26 != null) {
                                                            v1_26.removeExtra("auto_firmware_update");
                                                        }
                                                    }
                                                    this.N = 0;
                                                    String v1_27 = this.v;
                                                    if (v1_27 == null) {
                                                        kotlin.jvm.internal.i.j("mButtonAction");
                                                        throw 0;
                                                    } else {
                                                        this.onClick(v1_27);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "onFirmwareNewVersionFound new version is less than current version.");
                                        this.J = 0;
                                        this.B(0);
                                        this.w(this.K, 1500, new ba.k(this, p17));
                                        return;
                                    }
                                } else {
                                    com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "onFirmwareNewVersionFound version is equals current version.");
                                    this.J = 0;
                                    this.B(0);
                                    this.w(this.K, 1500, new ba.j(this, p16, p17));
                                    return;
                                }
                            } else {
                                com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "onFirmwareNewVersionFound versionStr is null , showCheckNoNewVersion.");
                                this.J = 0;
                                this.B(0);
                                this.w(this.K, 1500, new androidx.room.coroutines.d(this, p17, 1));
                                return;
                            }
                        } else {
                            com.oplus.melody.common.util.u.x("FirmwareUpgradeFragment", "onFirmwareVersionFound, IGNORE noVersionReceived");
                            return;
                        }
                    } else {
                        com.oplus.melody.common.util.u.x("FirmwareUpgradeFragment", "onFirmwareVersionFound, IGNORE disconnected");
                        return;
                    }
                }
                return;
            } else {
                ba.x v0_4 = new StringBuilder("onFirmwareVersionFound, IGNORE mState=");
                v0_4.append(v2_3);
                com.oplus.melody.common.util.u.x("FirmwareUpgradeFragment", v0_4.toString());
                return;
            }
        } else {
            ba.x v0_7 = new StringBuilder("onFirmwareVersionFound: ignore ");
            v0_7.append(p16);
            com.oplus.melody.common.util.u.x("FirmwareUpgradeFragment", v0_7.toString());
            return;
        }
    }

    public final void B(int p4)
    {
        int v0 = this.I;
        this.I = p4;
        if (v0 != p4) {
            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new J3.j(p4, v0, 3));
            return;
        } else {
            return;
        }
    }

    public final void C(com.oplus.melody.model.repository.firmware.FirmwareDTO p13, boolean p14)
    {
        if (this.isAdded()) {
            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new E7.b(p14, this, 6));
            kotlin.jvm.internal.Ref$IntRef v3_0 = this.C;
            if (v3_0 != null) {
                v3_0.dismiss();
            }
            kotlin.jvm.internal.Ref$IntRef v3_1 = this.x;
            if (v3_1 == null) {
                kotlin.jvm.internal.i.j("mVersionTips");
                throw 0;
            } else {
                int v14_4;
                if (p14 == 0) {
                    v14_4 = 8;
                } else {
                    v14_4 = 0;
                }
                v3_1.setVisibility(v14_4);
                v3_1.setText(this.getString(2131886840));
                int v14_7 = this.y;
                if (v14_7 == 0) {
                    kotlin.jvm.internal.i.j("mUpgradeProgress");
                    throw 0;
                } else {
                    v14_7.setVisibility(4);
                    int v14_8 = this.v;
                    if (v14_8 == 0) {
                        kotlin.jvm.internal.i.j("mButtonAction");
                        throw 0;
                    } else {
                        String v13_7;
                        v14_8.setVisibility(0);
                        v14_8.setText(this.getString(2131886823));
                        if (p13 == null) {
                            v13_7 = 0;
                        } else {
                            v13_7 = p13.getUpdateInfo();
                        }
                        this.F(v13_7);
                        String v13_9 = this.getString(2131886822);
                        kotlin.jvm.internal.i.d(v13_9, "getString(...)");
                        this.H(v13_9);
                        String v13_10 = this.r;
                        if (v13_10 == null) {
                            kotlin.jvm.internal.i.j("mNewVersion");
                            throw 0;
                        } else {
                            v13_10.setVisibility(8);
                            int v14_10 = Boolean.FALSE;
                            if (!kotlin.jvm.internal.i.a(this.L, v14_10)) {
                                this.L = v14_10;
                                String v13_14 = this.A;
                                if (v13_14 == null) {
                                    kotlin.jvm.internal.i.j("mCardItemAttention");
                                    throw 0;
                                } else {
                                    if (v13_14.getVisibility() != 8) {
                                        int v14_12 = v13_14.getMeasuredHeight();
                                        kotlin.jvm.internal.Ref$IntRef v3_9 = new kotlin.jvm.internal.Ref$IntRef();
                                        android.animation.ObjectAnimator v5_1 = v13_14.getLayoutParams();
                                        kotlin.jvm.internal.i.c(v5_1, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                        v3_9.element = ((android.widget.LinearLayout$LayoutParams) v5_1).topMargin;
                                        android.animation.ValueAnimator v8_3 = new float[2];
                                        v8_3 = {1065353216, 0};
                                        android.animation.ObjectAnimator v5_5 = android.animation.ObjectAnimator.ofFloat(v13_14, android.view.View.ALPHA, v8_3);
                                        v5_5.setDuration(133);
                                        v5_5.setInterpolator(new android.view.animation.PathInterpolator(1043207291, 1043207291, 1062501089, 1062501089));
                                        android.view.animation.PathInterpolator v9_0 = new float[2];
                                        v9_0[0] = ((float) v14_12);
                                        v9_0[1] = 0;
                                        android.animation.ValueAnimator v8_2 = android.animation.ValueAnimator.ofFloat(v9_0);
                                        v8_2.setDuration(400);
                                        v8_2.setInterpolator(new android.view.animation.PathInterpolator(1050253722, 0, 1036831949, 1065353216));
                                        v8_2.addUpdateListener(new ba.d(v13_14, v3_9, v14_12, 0));
                                        int v14_2 = new android.animation.AnimatorSet();
                                        v8_2.addListener(new ba.f(v13_14, v3_9));
                                        String v13_1 = new android.animation.Animator[2];
                                        v13_1[0] = v8_2;
                                        v13_1[1] = v5_5;
                                        v14_2.playTogether(v13_1);
                                        v14_2.start();
                                    }
                                    String v13_2 = this.q;
                                    if (v13_2 == null) {
                                        kotlin.jvm.internal.i.j("mUpdateView");
                                        throw 0;
                                    } else {
                                        v13_2.setImageResource(2131232115);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final void D(int p2)
    {
        if (!this.isAdded()) {
            com.oplus.melody.common.util.u.h("FirmwareUpgradeFragment", "showErrorTips: fragment not attached");
            return;
        } else {
            String v2_2 = this.getString(p2);
            kotlin.jvm.internal.i.d(v2_2, "getString(...)");
            this.E(v2_2);
            return;
        }
    }

    public final void E(String p6)
    {
        if (this.isAdded()) {
            if (this.I != 5) {
                com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new ba.m(this, 1));
                int v0_2 = this.v;
                if (v0_2 == 0) {
                    kotlin.jvm.internal.i.j("mButtonAction");
                    throw 0;
                } else {
                    v0_2.setVisibility(0);
                    if (this.I > 1) {
                        v0_2.setText(this.getString(2131887152));
                    }
                    int v0_3 = this.y;
                    if (v0_3 == 0) {
                        kotlin.jvm.internal.i.j("mUpgradeProgress");
                        throw 0;
                    } else {
                        v0_3.setVisibility(4);
                    }
                }
            }
            if (android.text.TextUtils.isEmpty(p6)) {
                String v6_3 = this.x;
                if (v6_3 == null) {
                    kotlin.jvm.internal.i.j("mVersionTips");
                    throw 0;
                } else {
                    v6_3.setVisibility(8);
                    return;
                }
            } else {
                int v0_7 = this.x;
                if (v0_7 == 0) {
                    kotlin.jvm.internal.i.j("mVersionTips");
                    throw 0;
                } else {
                    v0_7.setVisibility(0);
                    v0_7.setText(p6);
                    return;
                }
            }
        } else {
            com.oplus.melody.common.util.u.h("FirmwareUpgradeFragment", "showErrorTips: fragment not attached");
            return;
        }
    }

    public final void F(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            android.widget.TextView v0_3 = this.z;
            if (v0_3 == null) {
                kotlin.jvm.internal.i.j("mCardItemDescribe");
                throw 0;
            } else {
                v0_3.setVisibility(0);
                android.widget.TextView v0_1 = this.u;
                if (v0_1 == null) {
                    kotlin.jvm.internal.i.j("mUpgradeDescribe");
                    throw 0;
                } else {
                    v0_1.setText(p4);
                    return;
                }
            }
        } else {
            String v4_2 = this.z;
            if (v4_2 == null) {
                kotlin.jvm.internal.i.j("mCardItemDescribe");
                throw 0;
            } else {
                v4_2.setVisibility(8);
                return;
            }
        }
    }

    public final void G()
    {
        int v0_0 = this.D;
        if (v0_0 != 0) {
            if (v0_0.isConnected()) {
                int v2_4 = this.requireActivity();
                kotlin.jvm.internal.i.d(v2_4, "requireActivity(...)");
                P8.b v1_0 = new P8.b(v2_4);
                if (!"N".equals(v0_0.getEarphoneType())) {
                    v1_0.n(2131886845);
                } else {
                    v1_0.n(2131886846);
                }
                v1_0.l(2131887327, new Aa.F(this, 10));
                v1_0.h(2131887326, 0);
                v1_0.setCancelable(0);
                v1_0.show();
                return;
            } else {
                com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "mConnected is false when startDownloadFirmware, return.");
                this.D(2131886833);
                return;
            }
        } else {
            return;
        }
    }

    public final void H(String p10)
    {
        android.widget.TextView v1_0 = this.t;
        if (v1_0 == null) {
            kotlin.jvm.internal.i.j("mUpgradeTitle");
            throw 0;
        } else {
            android.widget.TextView v1_3 = v1_0.getText();
            if ((android.text.TextUtils.isEmpty(v1_3)) || (android.text.TextUtils.equals(v1_3, p10))) {
                return;
            } else {
                android.widget.TextView v1_2 = this.t;
                if (v1_2 == null) {
                    kotlin.jvm.internal.i.j("mUpgradeTitle");
                    throw 0;
                } else {
                    android.animation.ObjectAnimator v2_1 = android.view.View.ALPHA;
                    android.animation.ObjectAnimator v3_0 = new float[2];
                    v3_0 = {1065353216, 0};
                    android.animation.ObjectAnimator v3_1 = android.animation.ObjectAnimator.ofFloat(v1_2, v2_1, v3_0);
                    v3_1.setDuration(140);
                    v3_1.setInterpolator(new android.view.animation.PathInterpolator(1043207291, 1043207291, 1062501089, 1062501089));
                    android.animation.AnimatorSet v4_4 = new float[2];
                    v4_4 = {0, 1065353216};
                    android.animation.ObjectAnimator v2_2 = android.animation.ObjectAnimator.ofFloat(v1_2, v2_1, v4_4);
                    v2_2.setDuration(270);
                    v2_2.setInterpolator(new android.view.animation.PathInterpolator(1043207291, 1043207291, 1062501089, 1062501089));
                    android.animation.AnimatorSet v4_8 = new android.animation.AnimatorSet();
                    v2_2.addListener(new S7.f(v1_2, p10, 2));
                    android.animation.Animator[] v10_1 = new android.animation.Animator[2];
                    v10_1[0] = v3_1;
                    v10_1[1] = v2_2;
                    v4_8.playSequentially(v10_1);
                    v4_8.start();
                    return;
                }
            }
        }
    }

    public final void onClick(android.view.View p4)
    {
        if (!B9.K.a(0)) {
            if ((p4 != 0) && (p4.getId() == 2131296448)) {
                com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "resetTips");
                int v4_2 = this.x;
                if (v4_2 == 0) {
                    kotlin.jvm.internal.i.j("mVersionTips");
                    throw 0;
                } else {
                    v4_2.setVisibility(8);
                    v4_2.setText("");
                    int v4_4 = this.v;
                    if (v4_4 == 0) {
                        kotlin.jvm.internal.i.j("mButtonAction");
                        throw 0;
                    } else {
                        int v4_6 = v4_4.getText();
                        if (!kotlin.jvm.internal.i.a(v4_6, this.getString(2131886823))) {
                            if (!kotlin.jvm.internal.i.a(v4_6, this.getString(2131886826))) {
                                if (kotlin.jvm.internal.i.a(v4_6, this.getString(2131887152))) {
                                    if (this.I >= 2) {
                                        this.G();
                                        return;
                                    } else {
                                        this.t();
                                        return;
                                    }
                                }
                            } else {
                                this.G();
                                return;
                            }
                        } else {
                            this.t();
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new Ab.e(2, p4));
            return;
        }
    }

    public final void onConfigurationChanged(android.content.res.Configuration p2)
    {
        kotlin.jvm.internal.i.e(p2, "newConfig");
        super.onConfigurationChanged(p2);
        this.o(this.w);
        return;
    }

    public final android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.i.e(p2, "inflater");
        int v2_6 = p2.inflate(2131493212, p3, 0);
        kotlin.jvm.internal.i.d(v2_6, "inflate(...)");
        this.o = v2_6;
        kotlin.jvm.internal.i.b(p3);
        int v2_2 = p3.getRootView().findViewById(2131296733);
        kotlin.jvm.internal.i.d(v2_2, "findViewById(...)");
        this.p = v2_2;
        int v2_3 = this.o;
        if (v2_3 == 0) {
            kotlin.jvm.internal.i.j("mRootView");
            throw 0;
        } else {
            return v2_3;
        }
    }

    public final void onDestroy()
    {
        super.onDestroy();
        String v0_0 = this.P;
        if (v0_0 != null) {
            v0_0.a();
        }
        String v0_6 = this.Q;
        if (v0_6 != null) {
            v0_6.a();
        }
        String v0_8 = this.R;
        if (v0_8 != null) {
            v0_8.a();
        }
        String v0_1 = this.G;
        if (v0_1 != null) {
            v0_1.removeCallbacksAndMessages(0);
        }
        String v0_2 = this.j;
        if (v0_2 != null) {
            if (this.m != null) {
                java.util.concurrent.ForkJoinPool v1_3 = l9.a.e().f(v0_2);
                com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new M7.a(v1_3, v0_2, 2));
                if (v1_3 == 2) {
                    return;
                }
            }
            String v0_5 = this.j;
            if (M8.c.f()) {
                java.util.concurrent.ForkJoinPool.commonPool().execute(new Aa.I(v0_5, 2));
            } else {
                A9.a.h("directDisconnectSpp.isSppOverLeSupport=false, addr: ", com.oplus.melody.common.util.u.r(v0_5), "m_spp_le.LeAudioConnectSppManager");
                return;
            }
        }
        return;
    }

    public final void onPause()
    {
        super.onPause();
        com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new ba.s(this, 1));
        if (com.oplus.melody.common.util.K.t(this.requireContext())) {
            android.content.Intent v0_1 = this.I;
            if (((v0_1 == 2) || (v0_1 == 3)) && (com.oplus.melody.common.util.J.b())) {
                android.content.Intent v0_4 = new android.content.Intent();
                v0_4.setClassName(this.requireContext(), "com.heytap.headset.service.FirmwareUpgradeDeamonService");
                v0_4.putExtra("device_info", this.getArguments());
                com.oplus.melody.common.util.ServiceUtils.startForegroundService(this.getContext(), v0_4);
            }
        }
        return;
    }

    public final void onStart()
    {
        super.onStart();
        java.util.concurrent.CompletableFuture v0_0 = this.j;
        if (v0_0 != null) {
            l9.a.e().n(v0_0, 0);
            java.util.concurrent.CompletableFuture.supplyAsync(new B9.O(v0_0, 15)).whenCompleteAsync(new A9.J(new A9.I(this, 6), 15), M8.L$c.b);
        }
        return;
    }

    public final void onStop()
    {
        String v0 = this.j;
        if (v0 != null) {
            l9.a.e().n(v0, 1);
        }
        super.onStop();
        return;
    }

    public final void onViewCreated(android.view.View p7, android.os.Bundle p8)
    {
        M8.f v7_101;
        kotlin.jvm.internal.i.e(p7, "view");
        super.onViewCreated(p7, p8);
        M8.f v7_79 = this.getActivity();
        if (!(v7_79 instanceof androidx.appcompat.app.h)) {
            v7_101 = 0;
        } else {
            v7_101 = ((androidx.appcompat.app.h) v7_79);
        }
        if (v7_101 != null) {
            M8.f v7_6 = v7_101.getSupportActionBar();
            if (v7_6 != null) {
                v7_6.n(1);
            }
            if (v7_6 != null) {
                v7_6.r(1);
            }
            if (v7_6 != null) {
                v7_6.t(2131886849);
            }
            this.G = new android.os.Handler(android.os.Looper.getMainLooper());
            M8.f v7_49 = this.getArguments();
            if (v7_49 != null) {
                this.j = v7_49.getString("device_mac_info");
                this.k = v7_49.getString("device_name");
                this.l = v7_49.getString("product_id");
                v7_49.getString("product_color");
                if (!android.text.TextUtils.isEmpty(this.j)) {
                    M8.f v7_94 = this.getViewModelStore();
                    M7.a v1_28 = this.getDefaultViewModelProviderFactory();
                    M8.d v2_9 = this.getDefaultViewModelCreationExtras();
                    kotlin.jvm.internal.i.e(v7_94, "store");
                    kotlin.jvm.internal.i.e(v1_28, "factory");
                    M8.f v7_95 = A.b.b(v2_9, "defaultCreationExtras", v7_94, v1_28, v2_9);
                    M7.a v1_30 = kotlin.jvm.internal.k.a(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel);
                    M8.d v2_10 = v1_30.a();
                    if (v2_10 == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    } else {
                        this.m = ((com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel) v7_95.i(v1_30, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(v2_10)));
                        M8.f v7_102 = A9.c.f().c(this.l, this.k);
                        if (v7_102 != null) {
                            M8.f v7_103 = v7_102.getFunction();
                            if (v7_103 != null) {
                                this.M = v7_103.getMinOtaBattery();
                            }
                        }
                        M8.f v7_105 = this.o;
                        if (v7_105 == null) {
                            kotlin.jvm.internal.i.j("mRootView");
                            throw 0;
                        } else {
                            M8.f v7_106 = v7_105.findViewById(2131296821);
                            kotlin.jvm.internal.i.d(v7_106, "findViewById(...)");
                            M8.f v7_1 = ((com.coui.appcompat.cardlist.COUICardListSelectedItemLayout) v7_106);
                            this.z = v7_1;
                            O9.a.G(4, v7_1);
                            this.F(0);
                            M8.f v7_2 = this.o;
                            if (v7_2 == null) {
                                kotlin.jvm.internal.i.j("mRootView");
                                throw 0;
                            } else {
                                M8.f v7_3 = v7_2.findViewById(2131296819);
                                kotlin.jvm.internal.i.d(v7_3, "findViewById(...)");
                                M8.f v7_4 = ((com.coui.appcompat.cardlist.COUICardListSelectedItemLayout) v7_3);
                                this.A = v7_4;
                                O9.a.G(4, v7_4);
                                M8.f v7_5 = this.o;
                                if (v7_5 == null) {
                                    kotlin.jvm.internal.i.j("mRootView");
                                    throw 0;
                                } else {
                                    M8.f v7_7 = v7_5.findViewById(2131297928);
                                    kotlin.jvm.internal.i.d(v7_7, "findViewById(...)");
                                    ((android.widget.TextView) v7_7).setText(this.getString(2131886838, new Object[] {java.text.NumberFormat.getInstance(java.util.Locale.getDefault()).format(Integer.valueOf(this.M))})));
                                    M8.f v7_9 = this.o;
                                    if (v7_9 == null) {
                                        kotlin.jvm.internal.i.j("mRootView");
                                        throw 0;
                                    } else {
                                        M8.f v7_10 = v7_9.findViewById(2131296820);
                                        kotlin.jvm.internal.i.d(v7_10, "findViewById(...)");
                                        M8.f v7_11 = ((com.coui.appcompat.cardlist.COUICardListSelectedItemLayout) v7_10);
                                        this.B = v7_11;
                                        O9.a.G(4, v7_11);
                                        M8.f v7_12 = this.o;
                                        if (v7_12 == null) {
                                            kotlin.jvm.internal.i.j("mRootView");
                                            throw 0;
                                        } else {
                                            M8.f v7_13 = v7_12.findViewById(2131296394);
                                            kotlin.jvm.internal.i.d(v7_13, "findViewById(...)");
                                            M8.f v7_14 = ((com.oplus.melody.ui.widget.MelodySwitchPreference) v7_13);
                                            this.n = v7_14;
                                            v7_14.setTitle(2131887302);
                                            if (com.oplus.melody.common.util.K.t(this.requireContext())) {
                                                M8.f v7_17 = this.o;
                                                if (v7_17 == null) {
                                                    kotlin.jvm.internal.i.j("mRootView");
                                                    throw 0;
                                                } else {
                                                    M8.f v7_18 = v7_17.findViewById(2131296732);
                                                    if (v7_18 != null) {
                                                        v7_18.setVisibility(8);
                                                    }
                                                    M8.f v7_19 = this.B;
                                                    if (v7_19 == null) {
                                                        kotlin.jvm.internal.i.j("mCardItemAutoSwitch");
                                                        throw 0;
                                                    } else {
                                                        v7_19.setVisibility(8);
                                                    }
                                                }
                                            }
                                            M8.f v7_21 = this.o;
                                            if (v7_21 == null) {
                                                kotlin.jvm.internal.i.j("mRootView");
                                                throw 0;
                                            } else {
                                                M8.f v7_22 = v7_21.findViewById(2131297932);
                                                kotlin.jvm.internal.i.d(v7_22, "findViewById(...)");
                                                this.q = ((android.widget.ImageView) v7_22);
                                                M8.f v7_24 = this.o;
                                                if (v7_24 == null) {
                                                    kotlin.jvm.internal.i.j("mRootView");
                                                    throw 0;
                                                } else {
                                                    M8.f v7_25 = v7_24.findViewById(2131297347);
                                                    kotlin.jvm.internal.i.d(v7_25, "findViewById(...)");
                                                    this.r = ((android.widget.TextView) v7_25);
                                                    M8.f v7_27 = this.o;
                                                    if (v7_27 == null) {
                                                        kotlin.jvm.internal.i.j("mRootView");
                                                        throw 0;
                                                    } else {
                                                        M8.f v7_29 = v7_27.findViewById(2131296639);
                                                        kotlin.jvm.internal.i.d(v7_29, "findViewById(...)");
                                                        this.s = ((android.widget.TextView) v7_29);
                                                        M8.f v7_31 = this.o;
                                                        if (v7_31 == null) {
                                                            kotlin.jvm.internal.i.j("mRootView");
                                                            throw 0;
                                                        } else {
                                                            M8.f v7_32 = v7_31.findViewById(2131297934);
                                                            kotlin.jvm.internal.i.d(v7_32, "findViewById(...)");
                                                            this.t = ((android.widget.TextView) v7_32);
                                                            M8.f v7_34 = this.o;
                                                            if (v7_34 == null) {
                                                                kotlin.jvm.internal.i.j("mRootView");
                                                                throw 0;
                                                            } else {
                                                                kotlin.jvm.internal.i.d(v7_34.findViewById(2131297931), "findViewById(...)");
                                                                M8.f v7_36 = this.o;
                                                                if (v7_36 == null) {
                                                                    kotlin.jvm.internal.i.j("mRootView");
                                                                    throw 0;
                                                                } else {
                                                                    M8.f v7_37 = v7_36.findViewById(2131297930);
                                                                    kotlin.jvm.internal.i.d(v7_37, "findViewById(...)");
                                                                    this.u = ((android.widget.TextView) v7_37);
                                                                    M8.f v7_40 = this.o;
                                                                    if (v7_40 == null) {
                                                                        kotlin.jvm.internal.i.j("mRootView");
                                                                        throw 0;
                                                                    } else {
                                                                        M8.f v7_41 = v7_40.findViewById(2131296448);
                                                                        kotlin.jvm.internal.i.d(v7_41, "findViewById(...)");
                                                                        this.v = ((android.widget.Button) v7_41);
                                                                        if ((!com.oplus.melody.common.util.c.b(this.requireActivity())) || (!com.oplus.melody.common.util.c.c(this.requireActivity()))) {
                                                                            M8.f v7_47 = this.o;
                                                                            if (v7_47 == null) {
                                                                                kotlin.jvm.internal.i.j("mRootView");
                                                                                throw 0;
                                                                            } else {
                                                                                M8.f v7_50 = ((android.widget.LinearLayout) v7_47.findViewById(2131296818));
                                                                                this.w = v7_50;
                                                                                this.p(v7_50);
                                                                            }
                                                                        }
                                                                        M8.f v7_51 = this.v;
                                                                        if (v7_51 == null) {
                                                                            kotlin.jvm.internal.i.j("mButtonAction");
                                                                            throw 0;
                                                                        } else {
                                                                            v7_51.setOnClickListener(this);
                                                                            M8.f v7_53 = this.o;
                                                                            if (v7_53 == null) {
                                                                                kotlin.jvm.internal.i.j("mRootView");
                                                                                throw 0;
                                                                            } else {
                                                                                M8.f v7_54 = v7_53.findViewById(2131297937);
                                                                                kotlin.jvm.internal.i.d(v7_54, "findViewById(...)");
                                                                                this.x = ((android.widget.TextView) v7_54);
                                                                                M8.f v7_56 = this.o;
                                                                                if (v7_56 == null) {
                                                                                    kotlin.jvm.internal.i.j("mRootView");
                                                                                    throw 0;
                                                                                } else {
                                                                                    M8.f v7_57 = v7_56.findViewById(2131297933);
                                                                                    kotlin.jvm.internal.i.d(v7_57, "findViewById(...)");
                                                                                    M8.f v7_58 = ((com.coui.appcompat.progressbar.COUIInstallLoadProgress) v7_57);
                                                                                    this.y = v7_58;
                                                                                    v7_58.addOnLayoutChangeListener(new ba.h(this));
                                                                                    M8.f v7_59 = this.q;
                                                                                    if (v7_59 == null) {
                                                                                        kotlin.jvm.internal.i.j("mUpdateView");
                                                                                        throw 0;
                                                                                    } else {
                                                                                        v7_59.setOnClickListener(this);
                                                                                        M8.f v7_61 = this.t;
                                                                                        if (v7_61 == null) {
                                                                                            kotlin.jvm.internal.i.j("mUpgradeTitle");
                                                                                            throw 0;
                                                                                        } else {
                                                                                            v7_61.setOnClickListener(this);
                                                                                            M8.f v7_63 = this.o;
                                                                                            if (v7_63 == null) {
                                                                                                kotlin.jvm.internal.i.j("mRootView");
                                                                                                throw 0;
                                                                                            } else {
                                                                                                M8.f v7_65 = ((androidx.core.widget.NestedScrollView) v7_63.findViewById(2131297205));
                                                                                                kotlin.jvm.internal.i.b(v7_65);
                                                                                                M7.a v1_6 = new Ob.c(v7_65);
                                                                                                M8.f v7_66 = this.p;
                                                                                                if (v7_66 == null) {
                                                                                                    kotlin.jvm.internal.i.j("mDividerLine");
                                                                                                    throw 0;
                                                                                                } else {
                                                                                                    v1_6.a(v7_66);
                                                                                                    M8.f v7_68 = this.n;
                                                                                                    if (v7_68 == null) {
                                                                                                        kotlin.jvm.internal.i.j("mSwitchView");
                                                                                                        throw 0;
                                                                                                    } else {
                                                                                                        v7_68.setBackground(0);
                                                                                                        M8.f v7_69 = this.n;
                                                                                                        if (v7_69 == null) {
                                                                                                            kotlin.jvm.internal.i.j("mSwitchView");
                                                                                                            throw 0;
                                                                                                        } else {
                                                                                                            v7_69.setOnSwitchChangeListener(new Q9.m(this, 1));
                                                                                                            M8.f v7_70 = this.m;
                                                                                                            if (v7_70 != null) {
                                                                                                                int v0_3 = this.j;
                                                                                                                kotlin.jvm.internal.i.b(v0_3);
                                                                                                                M7.a v1_11 = this.requireActivity();
                                                                                                                M8.d v2_2 = this.k;
                                                                                                                com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new B9.O(v0_3, 25));
                                                                                                                com.oplus.melody.model.repository.earphone.c.E().P(v1_11, v0_3, v2_2);
                                                                                                                com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new A9.B(v0_3, 15));
                                                                                                                com.oplus.melody.model.repository.earphone.c.E().U(v0_3);
                                                                                                                v7_70.b.e(this.getViewLifecycleOwner(), new ba.x$b(new Aa.y(this, 21)));
                                                                                                                M8.f v7_72 = this.P;
                                                                                                                if (v7_72 != null) {
                                                                                                                    v7_72.a();
                                                                                                                }
                                                                                                                M8.d v2_8 = M8.e.a;
                                                                                                                this.P = M8.e.j(M8.e.b(M8.e.h(com.oplus.melody.model.repository.earphone.c.E().v(v0_3), new V9.T(28))), new A9.y(this, 14), v2_8);
                                                                                                                M8.f v7_78 = this.Q;
                                                                                                                if (v7_78 != null) {
                                                                                                                    v7_78.a();
                                                                                                                }
                                                                                                                M8.f v7_81 = l9.a.e().c(v0_3);
                                                                                                                kotlin.jvm.internal.i.d(v7_81, "getFirmwareUpgradeLiveData(...)");
                                                                                                                this.Q = M8.e.j(M8.e.b(v7_81), new A9.e(this, 18), v2_8);
                                                                                                                if (com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeViewModel.c(v0_3) == 0) {
                                                                                                                    M8.f v7_86 = l9.a.e().f(v0_3);
                                                                                                                    com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new M7.a(v7_86, v0_3, 2));
                                                                                                                    if ((v7_86 == 1) || (v7_86 == 2)) {
                                                                                                                        M8.f v7_87 = this.R;
                                                                                                                        if (v7_87 != null) {
                                                                                                                            v7_87.a();
                                                                                                                        }
                                                                                                                        this.R = M8.e.j(l9.a.e().d(v0_3), new ba.v(this, 1), v2_8);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            P9.f.a(this);
                                                                                                            return;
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
                } else {
                    com.oplus.melody.common.util.u.h("FirmwareUpgradeFragment", "mAddress is null, finish activity !");
                    return;
                }
            }
        }
        return;
    }

    public final void s()
    {
        X8.e v0_0 = com.oplus.melody.common.util.j.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.i.j("context");
            throw 0;
        } else {
            if ("com.heytap.headset".equals(v0_0.getPackageName())) {
                com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "addKeepScreenOnFlag");
                M8.L.d(new X8.e(this, 21));
            }
            return;
        }
    }

    public final void t()
    {
        com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new R7.b(this, 19));
        java.util.concurrent.CompletableFuture v0_13 = this.D;
        if (v0_13 != null) {
            if (v0_13.isConnected()) {
                String v2_9;
                this.H = 0;
                this.K = android.os.SystemClock.elapsedRealtime();
                if (!v0_13.getIsSpp()) {
                    v2_9 = v0_13.getHeadsetVersionList();
                } else {
                    v2_9 = v0_13.getDeviceVersionList();
                }
                java.util.concurrent.CompletableFuture v0_2;
                if (this.m == null) {
                    v0_2 = 0;
                } else {
                    String v5_0 = v0_13.getMacAddress();
                    kotlin.jvm.internal.i.d(v5_0, "getMacAddress(...)");
                    l9.a v4_3 = v0_13.getProductId();
                    kotlin.jvm.internal.i.d(v4_3, "getProductId(...)");
                    java.util.concurrent.CompletableFuture v0_12 = ba.x.v(this.D);
                    String v3_12 = "";
                    if (v0_12 == null) {
                        v0_12 = "";
                    }
                    java.util.concurrent.CompletableFuture v0_14;
                    if (!t4.d.t(((java.util.Collection) v2_9))) {
                        String v2_10 = com.oplus.melody.model.repository.earphone.T.h(v5_0, v2_9);
                        if (v2_10 != null) {
                            int v7_1;
                            int v6_3 = v2_10.getRunning();
                            if (v6_3 != 0) {
                                v7_1 = v6_3;
                            } else {
                                v7_1 = "";
                            }
                            int v6_4 = v2_10.getHardware();
                            if (v6_4 == 0) {
                                v6_4 = "";
                            }
                            String v2_11 = v2_10.getVendorCode();
                            if (v2_11 != null) {
                                v3_12 = v2_11;
                            }
                            String v8_0 = v5_0;
                            String v5_1 = v4_3;
                            int v10 = v6_4;
                            String v2_12 = v7_1;
                            l9.a v4_6 = v5_1;
                            String v5_2 = v8_0;
                            com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new ba.y(v5_1, v6_4, v7_1, v8_0, 0));
                            Z4.e.I(v4_6, v5_2, 2, com.oplus.melody.track.constant.AppConstant$OtaState.a.a(), v0_12, "");
                            v0_14 = l9.a.e().l(v5_2, v4_6, v10, v2_12, v3_12);
                            kotlin.jvm.internal.i.d(v0_14, "requestFirmwareInfo(...)");
                        } else {
                            v0_14 = M8.N.b(com.oplus.melody.common.helper.MelodyException.e(304, "startCheckUpgrade: mainVersion is null"));
                        }
                    } else {
                        v0_14 = M8.N.b(com.oplus.melody.common.helper.MelodyException.e(304, "startCheckUpgrade: versionList is empty"));
                    }
                    java.util.concurrent.CompletableFuture v0_1 = v0_14.thenAccept(new A2.a(new aa.a(this, 1), 17));
                    if (v0_1 == null) {
                    } else {
                        v0_2 = v0_1.exceptionally(new Aa.B(this, 16));
                    }
                }
                String v2_3 = this.requireActivity();
                kotlin.jvm.internal.i.d(v2_3, "requireActivity(...)");
                String v3_6 = this.getString(2131886824);
                l9.a v4_2 = new ba.n(v0_2, this);
                java.util.concurrent.CompletableFuture v0_4 = new S1.k(v2_3, v3_6);
                v0_4.h = 1;
                java.util.concurrent.CompletableFuture v0_5 = v0_4.a();
                v0_5.setCancelable(1);
                v0_5.setOnCancelListener(v4_2);
                v0_5.setCanceledOnTouchOutside(0);
                androidx.activity.OnBackPressedDispatcher v1_2 = v0_5.getOnBackPressedDispatcher();
                String v2_6 = this.getViewLifecycleOwner();
                kotlin.jvm.internal.i.d(v2_6, "getViewLifecycleOwner(...)");
                v1_2.a(v2_6, new ba.x$a(v0_5));
                this.C = v0_5;
                return;
            } else {
                com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new ba.m(this, 0));
                this.D(2131886833);
                return;
            }
        } else {
            return;
        }
    }

    public final void u()
    {
        androidx.window.area.b v0_0 = com.oplus.melody.common.util.j.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.i.j("context");
            throw 0;
        } else {
            if ("com.heytap.headset".equals(v0_0.getPackageName())) {
                com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "clearKeepScreenOnFlag");
                M8.L.d(new androidx.window.area.b(this, 2));
            }
            return;
        }
    }

    public final void w(long p4, long p6, Fd.a p8)
    {
        long v0_1 = (android.os.SystemClock.elapsedRealtime() - p4);
        if (v0_1 >= p6) {
            android.os.Handler v4_3 = this.G;
            if (v4_3 != null) {
                v4_3.post(new ba.o(0, p8));
            }
        } else {
            android.os.Handler v4_1 = this.G;
            if (v4_1 != null) {
                v4_1.postDelayed(new X8.e(p8, 20), (p6 - v0_1));
                return;
            }
        }
        return;
    }

    public final void x(int p4)
    {
        com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new B9.J(p4, 27));
        com.coui.appcompat.progressbar.COUIInstallLoadProgress v0_2 = this.y;
        if (v0_2 == null) {
            kotlin.jvm.internal.i.j("mUpgradeProgress");
            throw 0;
        } else {
            v0_2.setVisibility(0);
            v0_2.setEnabled(1);
            int v4_2 = ((p4 * 2) / 100);
            v0_2.setText(this.getString(2131886827, new Object[] {Integer.valueOf(v4_2)})));
            v0_2.setProgress(v4_2);
            return;
        }
    }

    public final void y(int p7)
    {
        com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new M8.D(p7, this, 3));
        String v3_0 = 0;
        if ((p7 == 8) || (p7 == 9)) {
            this.D(2131886834);
        } else {
            if (p7 == 16) {
                int v0_8 = this.getString(2131886836, new Object[] {java.text.NumberFormat.getInstance(java.util.Locale.getDefault()).format(Integer.valueOf(this.M))}));
                kotlin.jvm.internal.i.d(v0_8, "getString(...)");
                this.E(v0_8);
            } else {
                if (p7 == 18) {
                } else {
                    if (p7 == 21) {
                        this.D(2131886842);
                    } else {
                        if (p7 == 258) {
                            this.C(0, 0);
                        } else {
                            if ((!"OPPO Enco Air".equals(this.k)) && (!"OPPO Enco Play".equals(this.k))) {
                                this.D(2131886833);
                            } else {
                                this.D(2131886850);
                            }
                        }
                    }
                }
            }
        }
        int v0_20;
        if (p7 != 258) {
            v0_20 = 4;
        } else {
            v0_20 = 0;
        }
        int v0_22;
        this.B(v0_20);
        this.u();
        int v0_21 = this.D;
        if (v0_21 == 0) {
            v0_22 = 0;
        } else {
            v0_22 = v0_21.getProductId();
        }
        String v1_4 = ba.x.v(this.D);
        StringBuilder v4_6 = this.D;
        if (v4_6 != null) {
            v3_0 = v4_6.getMacAddress();
        }
        String v3_1 = L9.a.c(v3_0);
        StringBuilder v4_8 = new StringBuilder("firmware manual update error, status:");
        v4_8.append(p7);
        v4_8.append(", product_id: ");
        v4_8.append(v0_22);
        v4_8.append(", version: ");
        v4_8.append(v1_4);
        v4_8.append(", addr_id: ");
        v4_8.append(v3_1);
        Z4.e.H(0, v4_8.toString());
        return;
    }

    public final void z(com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO p11)
    {
        if ((p11 != null) && (p11.getMelodyUpgradeType() == 0)) {
            if (this.isAdded()) {
                com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new R7.f(p11, 20));
                switch (p11.getMUpgradeState()) {
                    case 1048582:
                        this.B(3);
                        this.s();
                        return;
                    case 1048583:
                        if (p11.getMelodyUpgradeStatus() == 2) {
                            String v0_11 = this.v;
                            if (v0_11 == null) {
                                kotlin.jvm.internal.i.j("mButtonAction");
                                throw 0;
                            } else {
                                v0_11.setVisibility(4);
                                String v0_1 = this.y;
                                if (v0_1 == null) {
                                    kotlin.jvm.internal.i.j("mUpgradeProgress");
                                    throw 0;
                                } else {
                                    v0_1.setVisibility(0);
                                }
                            }
                        }
                        String v11_4 = (((p11.getMUpgradePercent() * 98) / 100) + 2);
                        String v0_2 = this.y;
                        if (v0_2 == null) {
                            kotlin.jvm.internal.i.j("mUpgradeProgress");
                            throw 0;
                        } else {
                            v0_2.setText(this.getString(2131886827, new Object[] {Integer.valueOf(v11_4)})));
                            Aa.I v2_3 = v0_2.getProgress();
                            if ((v11_4 <= 2) || (v2_3 != null)) {
                                v0_2.setProgress(v11_4);
                            } else {
                                v0_2.a(v11_4, 1);
                            }
                            if (this.I == 3) {
                            } else {
                                this.B(3);
                                this.s();
                            }
                        }
                        break;
                    case 1048584:
                        ba.x v1_10;
                        if (this.I != 0) {
                            String v11_7 = p11.getMUpgradeFinishStatus();
                            if (v11_7 != null) {
                                ba.x v1_6 = new StringBuilder("onFirmwareUpgradeStateChanged upgrade error, status = ");
                                v1_6.append(v11_7);
                                com.oplus.melody.common.util.u.h("FirmwareUpgradeFragment", v1_6.toString());
                                if (v11_7 != 260) {
                                    v1_10 = this;
                                    this.w(this.K, 700, new ba.r(this, v11_7));
                                } else {
                                    com.oplus.melody.common.util.u.b("FirmwareUpgradeFragment", "user canceled , ignore..");
                                    v1_10 = this;
                                }
                            } else {
                                this.O = 1;
                                String v11_9 = this.y;
                                if (v11_9 == null) {
                                    kotlin.jvm.internal.i.j("mUpgradeProgress");
                                    throw 0;
                                } else {
                                    v11_9.setProgress(100);
                                    v11_9.setEnabled(0);
                                    v11_9.setText(this.getString(2131886832));
                                    String v11_10 = this.x;
                                    if (v11_10 == null) {
                                        kotlin.jvm.internal.i.j("mVersionTips");
                                        throw 0;
                                    } else {
                                        v11_10.setVisibility(0);
                                        v11_10.setText(this.getString(2131886847));
                                        this.B(5);
                                        this.u();
                                    }
                                }
                            }
                        } else {
                            ba.x v1_13 = new StringBuilder("onEventUpgradeFinish IGNORE ");
                            v1_13.append(p11);
                            com.oplus.melody.common.util.u.x("FirmwareUpgradeFragment", v1_13.toString());
                        }
                        String v11_14 = v1_10.j;
                        if (M8.c.f()) {
                            java.util.concurrent.ForkJoinPool.commonPool().execute(new Aa.I(v11_14, 2));
                            return;
                        } else {
                            A9.a.h("directDisconnectSpp.isSppOverLeSupport=false, addr: ", com.oplus.melody.common.util.u.r(v11_14), "m_spp_le.LeAudioConnectSppManager");
                            return;
                        }
                    default:
                }
                return;
            } else {
                ba.x v1_3 = new StringBuilder("onFirmwareUpgradeStateChanged: fragment not added, ignore ");
                v1_3.append(p11);
                com.oplus.melody.common.util.u.x("FirmwareUpgradeFragment", v1_3.toString());
                return;
            }
        } else {
            com.oplus.melody.common.util.u.c("FirmwareUpgradeFragment", new a9.a(p11, 2));
            return;
        }
    }
}
