package com.oplus.melody.ui.component.detail.automaticfirmwareupdate;
public class AutoFirmwareUpdateItem extends com.oplus.melody.ui.widget.MelodyUiCOUIJumpPreference implements V9.e0 {
    private static final String FIRMWARE_UPDATE_GUIDE_CANCEL_CLICK = "2";
    private static final String FIRMWARE_UPDATE_GUIDE_EXPOSURE = "0";
    private static final String FIRMWARE_UPDATE_GUIDE_UPDATE_CLICK = "1";
    public static final String ITEM_NAME = "AutoFirmwareUpdateItem";
    private static final int NECK_VERSION_LENGTH = 1;
    private static final int TWS_VERSION_LENGTH = 3;
    private android.content.Context mContext;
    private va.a mDeviceVersion;
    private Runnable mDialogDelayRunnable;
    private M8.f mDialogFlagsLiveDataRecord;
    private com.oplus.melody.model.repository.firmware.FirmwareDTO mFirmwareVersion;
    private androidx.lifecycle.m mLifecycleOwner;
    private androidx.appcompat.app.g mNewVersionDialog;
    private com.oplus.melody.ui.component.detail.DetailMainViewModel mViewModel;

    public AutoFirmwareUpdateItem(android.content.Context p2, com.oplus.melody.ui.component.detail.DetailMainViewModel p3, androidx.lifecycle.m p4)
    {
        super(p2);
        super.mContext = p2;
        super.mViewModel = p3;
        super.mLifecycleOwner = p4;
        super.setTitle(2131886849);
        super.setOnPreferenceClickListener(new androidx.media3.session.d0(super, 4));
        androidx.lifecycle.s v2_1 = super.mViewModel;
        v2_1.m(v2_1.b).e(super.mLifecycleOwner, new E9.a(super, 11));
        M8.e.b(l9.a.e().c(super.mViewModel.b)).e(super.mLifecycleOwner, new A9.e(super, 17));
        androidx.lifecycle.s v2_7 = super.mViewModel;
        com.oplus.melody.model.repository.earphone.c.E().P(super.mContext, v2_7.b, v2_7.c);
        com.oplus.melody.model.repository.earphone.c.E().U(super.mViewModel.b);
        if (M8.c.d()) {
            super.mViewModel.j().e(super.mLifecycleOwner, new A9.y(super, 13));
        }
        return;
    }

    private void addUpgradeTips(String p5)
    {
        M8.L$c.a.postDelayed(new E9.q(28, this, p5), 500);
        return;
    }

    private void doDetailFunction()
    {
        O9.a.s().getClass();
        String v0_4 = P9.g$a.a("/ui/firmware_upgrade");
        v0_4.f("device_mac_info", this.mViewModel.b);
        v0_4.f("product_id", this.mViewModel.e);
        v0_4.f("device_name", this.mViewModel.c);
        v0_4.f("product_color", String.valueOf(this.mViewModel.f));
        v0_4.b(this.mContext);
        String v0_1 = this.mDeviceVersion;
        if (v0_1 != null) {
            String v1_8 = this.mViewModel;
            Z4.e.J(com.oplus.melody.track.constant.AppConstant$FunctionType.x.a(), v1_8.e, v1_8.b, this.getVersionStr(v0_1), String.valueOf(this.mDeviceVersion.isOtaAutoCheckOn()));
        }
        return;
    }

    public static synthetic void e(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, android.content.DialogInterface p1)
    {
        p0.lambda$showNewVersionDialog$10(p1);
        return;
    }

    public static synthetic void f(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0)
    {
        p0.lambda$removeUpgradeTips$15();
        return;
    }

    private String getVersionStr(va.a p3)
    {
        p3.getIsSpp();
        return com.oplus.melody.model.repository.earphone.T.t(p3.getEarphoneType(), p3.getDeviceVersionList(), p3.getHeadsetVersionList());
    }

    public static synthetic com.oplus.melody.model.repository.earphone.EarphoneDTO h(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1)
    {
        return p0.lambda$new$1(p1);
    }

    private boolean hasNewVersion()
    {
        int v1 = 0;
        if (this.mFirmwareVersion != null) {
            String v0_4 = this.mDeviceVersion;
            if ((v0_4 != null) && ((v0_4.isConnected()) && (this.mDeviceVersion.isVersionReceived()))) {
                G7.c v3_2;
                String v0_3 = this.mFirmwareVersion.getSoftwareVersion();
                String v2_2 = com.oplus.melody.model.repository.earphone.T.g(this.mDeviceVersion.getMacAddress(), this.mDeviceVersion.getDeviceVersionList());
                if (v2_2 != null) {
                    v3_2 = v2_2;
                } else {
                    v3_2 = "";
                }
                if (com.oplus.melody.common.util.p.b(v0_3, v3_2) > 0) {
                    v1 = 1;
                }
                com.oplus.melody.common.util.u.c("AutoFirmwareUpdateItem", new G7.c(3, v2_2, v0_3, v1));
            }
        }
        return v1;
    }

    private void hideNewVersionDialog()
    {
        com.oplus.melody.common.util.u.b("AutoFirmwareUpdateItem", "hideNewVersionDialog");
        androidx.appcompat.app.g v0_2 = this.mDialogFlagsLiveDataRecord;
        if (v0_2 != null) {
            v0_2.a();
            this.mDialogFlagsLiveDataRecord = 0;
        }
        androidx.appcompat.app.g v0_3 = this.mDialogDelayRunnable;
        this.mDialogDelayRunnable = 0;
        if (v0_3 != null) {
            M8.L$c.a.removeCallbacks(v0_3);
        }
        androidx.appcompat.app.g v0_1 = this.mNewVersionDialog;
        this.mNewVersionDialog = 0;
        if ((v0_1 != null) && (v0_1.isShowing())) {
            v0_1.dismiss();
        }
        return;
    }

    public static synthetic void i(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1, String p2, android.content.DialogInterface p3)
    {
        p0.lambda$showNewVersionDialog$11(p1, p2, p3);
        return;
    }

    public static synthetic void j(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0)
    {
        p0.doDetailFunction();
        return;
    }

    public static synthetic void k(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, com.oplus.melody.model.repository.earphone.EarphoneDTO p1, Throwable p2)
    {
        p0.lambda$new$3(p1, p2);
        return;
    }

    public static synthetic boolean l(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, androidx.preference.Preference p1)
    {
        return p0.lambda$new$0(p1);
    }

    private synthetic void lambda$addUpgradeTips$14(String p3)
    {
        this.setSummary(this.mContext.getString(2131886830, new Object[] {p3})));
        this.setEndRedDotMode(1);
        return;
    }

    private static synthetic String lambda$hasNewVersion$16(boolean p2, String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder("hasNewVersion: ");
        v0_1.append(p2);
        v0_1.append(" deviceVersion=");
        v0_1.append(p3);
        v0_1.append(" newVersion=");
        v0_1.append(p4);
        return v0_1.toString();
    }

    private boolean lambda$new$0(androidx.preference.Preference p6)
    {
        int v6_0 = this.mDeviceVersion;
        if ((v6_0 == 0) || (!v6_0.isVersionReceived())) {
            return 0;
        } else {
            com.oplus.melody.leaudio.b$b.a.b(this.mContext, this.mViewModel.b, com.oplus.melody.leaudio.LeFilterConstants$FunType.r.c(), new A9.u(this, 28));
            return 1;
        }
    }

    private synthetic com.oplus.melody.model.repository.earphone.EarphoneDTO lambda$new$1(String p2)
    {
        return this.mViewModel.h(p2);
    }

    private synthetic void lambda$new$2()
    {
        this.onEarphoneDataChanged(this.mDeviceVersion);
        return;
    }

    private void lambda$new$3(com.oplus.melody.model.repository.earphone.EarphoneDTO p2, Throwable p3)
    {
        if (p2 != null) {
            M8.L$c.b.execute(new androidx.fragment.app.b(this, 6));
        }
        return;
    }

    private void lambda$new$4(String p4)
    {
        A.b.i(bb.c.d("getLeAudioSwitchStatusChanged, addr: ", p4, ", vm.addr: "), this.mViewModel.b, "AutoFirmwareUpdateItem");
        if (android.text.TextUtils.equals(p4, this.mViewModel.b)) {
            java.util.concurrent.CompletableFuture.supplyAsync(new Ca.e(13, this, p4)).whenComplete(new A9.J(this, 24));
            return;
        } else {
            com.oplus.melody.common.util.u.x("AutoFirmwareUpdateItem", "getLeAudioSwitchStatusChanged addr not same");
            return;
        }
    }

    private synthetic void lambda$onEarphoneDataChanged$5(boolean p1)
    {
        if (p1) {
            this.setDisabled(1);
            this.setAllowClickWhenDisabled(this.mDeviceVersion.isConnected());
        }
        return;
    }

    private synthetic void lambda$onFirmwareNewVersion$6(String p1, boolean p2)
    {
        this.showNewVersionDialogDelayed(p1, p2);
        return;
    }

    private void lambda$onFirmwareNewVersion$7(String p6)
    {
        com.oplus.melody.leaudio.b$b.a.a(this.mViewModel.b, com.oplus.melody.leaudio.LeFilterConstants$FunType.r.c(), new A9.b(10, p6, this));
        return;
    }

    private synthetic void lambda$removeUpgradeTips$15()
    {
        this.setEndRedDotMode(0);
        return;
    }

    private synthetic void lambda$showNewVersionDialog$10(android.content.DialogInterface p3)
    {
        com.oplus.melody.common.util.u.b("AutoFirmwareUpdateItem", "showNewVersionDialog onDismiss");
        this.mViewModel.p(32, 0);
        return;
    }

    private void lambda$showNewVersionDialog$11(String p5, String p6, android.content.DialogInterface p7)
    {
        com.oplus.melody.common.util.u.b("AutoFirmwareUpdateItem", "showNewVersionDialog onCancel");
        android.content.SharedPreferences$Editor v7_5 = this.mViewModel;
        Z4.e.J(com.oplus.melody.track.constant.AppConstant$FunctionType.N.a(), v7_5.e, v7_5.b, this.getVersionStr(this.mDeviceVersion), g0.e.c("2", p5));
        android.content.SharedPreferences$Editor v5_2 = this.mViewModel;
        v5_2.getClass();
        android.content.SharedPreferences$Editor v7_2 = new StringBuilder("setFirmwareVersionIgnored ");
        v7_2.append(p6);
        com.oplus.melody.common.util.u.x("DetailMainViewModel", v7_2.toString());
        com.oplus.melody.common.helper.MelodyAlivePreferencesHelper.e().edit().putString(com.oplus.melody.common.helper.MelodyAlivePreferencesHelper.g(14, v5_2.b), p6).apply();
        this.hideNewVersionDialog();
        return;
    }

    private static synthetic void lambda$showNewVersionDialog$12(android.content.DialogInterface p1, int p2)
    {
        com.oplus.melody.common.util.u.b("AutoFirmwareUpdateItem", "showNewVersionDialog onCancelClick");
        p1.cancel();
        return;
    }

    private void lambda$showNewVersionDialog$13(String p4, android.content.DialogInterface p5, int p6)
    {
        com.oplus.melody.common.util.u.b("AutoFirmwareUpdateItem", "showNewVersionDialog onUpdateClick");
        android.content.Context v5_5 = this.mViewModel;
        Z4.e.J(com.oplus.melody.track.constant.AppConstant$FunctionType.N.a(), v5_5.e, v5_5.b, this.getVersionStr(this.mDeviceVersion), g0.e.c("1", p4));
        O9.a.s().getClass();
        P9.g v4_4 = P9.g$a.a("/ui/firmware_upgrade");
        v4_4.f("device_mac_info", this.mViewModel.b);
        v4_4.f("product_id", this.mViewModel.e);
        v4_4.f("device_name", this.mViewModel.c);
        v4_4.f("product_color", String.valueOf(this.mViewModel.f));
        v4_4.f("auto_firmware_update", Boolean.toString(1));
        v4_4.b(this.mContext);
        this.hideNewVersionDialog();
        return;
    }

    private static synthetic String lambda$showNewVersionDialog$9(String p1)
    {
        return g0.e.c("showNewVersionDialog version=", p1);
    }

    private synthetic void lambda$showNewVersionDialogDelayed$8(String p1, boolean p2, Integer p3)
    {
        if (p3.intValue() == 0) {
            this.showNewVersionDialog(p1, p2);
        }
        return;
    }

    public static synthetic void m(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0)
    {
        p0.lambda$new$2();
        return;
    }

    public static synthetic void n(android.content.DialogInterface p0, int p1)
    {
        com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem.lambda$showNewVersionDialog$12(p0, p1);
        return;
    }

    public static synthetic void o(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1)
    {
        p0.lambda$addUpgradeTips$14(p1);
        return;
    }

    private void onFirmwareNewVersion(com.oplus.melody.model.repository.firmware.FirmwareDTO p5)
    {
        if ((p5 != null) && (this.mDeviceVersion != null)) {
            this.mFirmwareVersion = p5;
            if (this.hasNewVersion()) {
                Aa.i v0_7 = this.getVersionStr(this.mDeviceVersion);
                long v1_1 = new StringBuilder();
                String vtmp4 = com.oplus.melody.model.repository.earphone.T.g(this.mViewModel.b, this.mDeviceVersion.getDeviceVersionList());
                if ((!android.text.TextUtils.isEmpty(v0_7)) && (vtmp4 != null)) {
                    android.os.Handler v5_1 = p5.getSoftwareVersion();
                    if (!com.oplus.melody.common.util.T.l(this.mDeviceVersion.getEarphoneType())) {
                        Aa.i v0_1 = v0_7.split("\\.");
                        v1_1.append(v5_1);
                        v1_1.append(".");
                        v1_1.append(v5_1);
                        v1_1.append(".");
                        v1_1.append(v0_1[2]);
                    } else {
                        v1_1.append(com.oplus.melody.model.repository.earphone.T.c(v5_1));
                    }
                }
                if (v1_1.length() > 0) {
                    android.os.Handler v5_6 = v1_1.toString();
                    this.addUpgradeTips(v5_6);
                    Aa.i v0_3 = this.mDialogDelayRunnable;
                    if (v0_3 != null) {
                        M8.L$c.a.removeCallbacks(v0_3);
                    }
                    Aa.i v0_5 = new Aa.i(24, this, v5_6);
                    this.mDialogDelayRunnable = v0_5;
                    M8.L$c.a.postDelayed(v0_5, 500);
                }
            } else {
                this.removeUpgradeTips();
                this.showCurrentVersion();
                this.hideNewVersionDialog();
                return;
            }
        }
        return;
    }

    public static synthetic void p(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1)
    {
        p0.lambda$new$4(p1);
        return;
    }

    public static synthetic void q(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, com.oplus.melody.model.repository.firmware.FirmwareDTO p1)
    {
        p0.onFirmwareNewVersion(p1);
        return;
    }

    public static synthetic void r(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, boolean p1)
    {
        p0.lambda$onEarphoneDataChanged$5(p1);
        return;
    }

    private void removeUpgradeTips()
    {
        M8.L$c.a.postDelayed(new androidx.window.area.b(this, 1), 500);
        return;
    }

    private void requestFirmwareInfo()
    {
        String v0_0 = this.mDeviceVersion;
        if (v0_0 != null) {
            String v0_1;
            String v1_0 = this.mViewModel;
            v1_0.getClass();
            if (!v0_0.getIsSpp()) {
                v0_1 = v0_0.getHeadsetVersionList();
            } else {
                v0_1 = v0_0.getDeviceVersionList();
            }
            String v0_2 = com.oplus.melody.model.repository.earphone.T.h(v1_0.b, v0_1);
            if (v0_2 != null) {
                String v8;
                String v2_1 = v0_2.getRunning();
                if (v2_1 != null) {
                    v8 = v2_1;
                } else {
                    v8 = "";
                }
                String v7;
                String v2_2 = v0_2.getHardware();
                if (v2_2 != null) {
                    v7 = v2_2;
                } else {
                    v7 = "";
                }
                String v9;
                String v0_3 = v0_2.getVendorCode();
                if (v0_3 != null) {
                    v9 = v0_3;
                } else {
                    v9 = "";
                }
                l9.a.e().l(v1_0.b, v1_0.e, v7, v8, v9);
                return;
            } else {
                M8.N.b(com.oplus.melody.common.helper.MelodyException.e(0, "mainVersion NOT_FOUND"));
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic String s(String p0, String p1, boolean p2)
    {
        return com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem.lambda$hasNewVersion$16(p2, p0, p1);
    }

    private void showCurrentVersion()
    {
        String v0_0 = this.mDeviceVersion;
        if (v0_0 != null) {
            String v0_3 = this.getVersionStr(v0_0);
            if (!android.text.TextUtils.isEmpty(v0_3)) {
                this.setSummary(this.mContext.getString(2131886825, new Object[] {v0_3})));
            }
        }
        return;
    }

    private void showNewVersionDialog(String p5, boolean p6)
    {
        String v0_0 = this.mDeviceVersion;
        if ((v0_0 != null) && (!v0_0.isOtaBatteryLow())) {
            if (!this.mDeviceVersion.isOtaAutoCheckOn()) {
                String v0_1 = this.mNewVersionDialog;
                if ((v0_1 == null) || (!v0_1.isShowing())) {
                    if (!l9.a.e().i(this.mViewModel.b)) {
                        if (p6 == null) {
                            if (!android.text.TextUtils.equals(p5, com.oplus.melody.common.helper.MelodyAlivePreferencesHelper.e().getString(com.oplus.melody.common.helper.MelodyAlivePreferencesHelper.g(14, this.mDeviceVersion.getMacAddress()), 0))) {
                                com.oplus.melody.common.util.u.c("AutoFirmwareUpdateItem", new A9.r(p5, 24));
                                String v6_16 = new StringBuilder(":");
                                v6_16.append(this.mFirmwareVersion.getSoftwareVersion());
                                String v6_17 = v6_16.toString();
                                String v0_15 = new StringBuilder();
                                v0_15.append(this.mContext.getString(2131886831));
                                v0_15.append(32);
                                v0_15.append(p5);
                                v0_15.append(10);
                                v0_15.append(this.mContext.getString(2131886828));
                                String v0_17 = v0_15.toString();
                                this.mViewModel.p(32, 32);
                                String v1_7 = new P8.b(this.mContext);
                                v1_7.n(2131886849);
                                v1_7.g(v0_17);
                                String v5_6 = v1_7.setOnDismissListener(new B9.x(this, 4)).setOnCancelListener(new ba.b(this, v6_17, p5)).setNegativeButton(2131887326, new Ab.b(2)).setPositiveButton(2131886829, new Mb.c(2, this, v6_17)).show();
                                this.mNewVersionDialog = v5_6;
                                v5_6.setCanceledOnTouchOutside(0);
                                String v5_1 = this.mViewModel;
                                Z4.e.J(com.oplus.melody.track.constant.AppConstant$FunctionType.N.a(), v5_1.e, v5_1.b, this.getVersionStr(this.mDeviceVersion), g0.e.c("0", v6_17));
                                return;
                            } else {
                                A9.a.h("showNewVersionDialog versionIgnored ", p5, "AutoFirmwareUpdateItem");
                                return;
                            }
                        } else {
                            A9.a.h("showNewVersionDialog LEA disabled ", p5, "AutoFirmwareUpdateItem");
                            return;
                        }
                    } else {
                        A9.a.h("showNewVersionDialog isUpgradeOrLoading ", p5, "AutoFirmwareUpdateItem");
                        return;
                    }
                } else {
                    A9.a.h("showNewVersionDialog isShowing ", p5, "AutoFirmwareUpdateItem");
                    return;
                }
            } else {
                A9.a.h("showNewVersionDialog isOtaAutoCheckOn ", p5, "AutoFirmwareUpdateItem");
                return;
            }
        } else {
            A9.a.h("showNewVersionDialog isOtaBatteryLow ", p5, "AutoFirmwareUpdateItem");
            return;
        }
    }

    private void showNewVersionDialogDelayed(String p4, boolean p5)
    {
        if (this.mViewModel.g() == 0) {
            this.showNewVersionDialog(p4, p5);
            return;
        } else {
            this.hideNewVersionDialog();
            com.oplus.melody.common.util.u.b("AutoFirmwareUpdateItem", "showNewVersionDialog wait for DialogFlags");
            this.mDialogFlagsLiveDataRecord = M8.e.k(this.mViewModel.j, this.mLifecycleOwner, new ba.a(this, p4, p5));
            return;
        }
    }

    public static synthetic void t(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1, android.content.DialogInterface p2, int p3)
    {
        p0.lambda$showNewVersionDialog$13(p1, p2, p3);
        return;
    }

    public static synthetic void u(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1, boolean p2)
    {
        p0.lambda$onFirmwareNewVersion$6(p1, p2);
        return;
    }

    public static synthetic void v(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1, boolean p2, Integer p3)
    {
        p0.lambda$showNewVersionDialogDelayed$8(p1, p2, p3);
        return;
    }

    public static synthetic void w(com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem p0, String p1)
    {
        p0.lambda$onFirmwareNewVersion$7(p1);
        return;
    }

    public static synthetic String x(String p0)
    {
        return com.oplus.melody.ui.component.detail.automaticfirmwareupdate.AutoFirmwareUpdateItem.lambda$showNewVersionDialog$9(p0);
    }

    public void onDestroy()
    {
        this.hideNewVersionDialog();
        return;
    }

    public void onEarphoneDataChanged(va.a p5)
    {
        this.mDeviceVersion = p5;
        if (!this.hasNewVersion()) {
            if (this.mDeviceVersion.isConnected()) {
                this.requestFirmwareInfo();
            }
            this.removeUpgradeTips();
            this.showCurrentVersion();
            this.hideNewVersionDialog();
        } else {
            this.onFirmwareNewVersion(this.mFirmwareVersion);
        }
        this.setDisabled((this.mDeviceVersion.isConnected() ^ 1));
        com.oplus.melody.leaudio.b$b.a.a(this.mViewModel.b, com.oplus.melody.leaudio.LeFilterConstants$FunType.r.c(), new androidx.media3.exoplayer.w(this, 12));
        return;
    }

    public bridge synthetic void onHiddenChanged(boolean p1)
    {
        return;
    }
}
