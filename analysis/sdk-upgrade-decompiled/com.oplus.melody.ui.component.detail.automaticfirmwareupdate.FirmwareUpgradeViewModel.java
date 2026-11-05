package com.oplus.melody.ui.component.detail.automaticfirmwareupdate;
public final class FirmwareUpgradeViewModel extends com.oplus.melody.ui.base.BaseViewModel {
    public final X8.l b;

    public FirmwareUpgradeViewModel()
    {
        this.b = new X8.l();
        return;
    }

    public static int c(String p3)
    {
        kotlin.jvm.internal.i.e(p3, "macAddress");
        int v0_2 = l9.a.e().g(p3);
        com.oplus.melody.common.util.u.c("FirmwareUpgradeViewModel", new I8.e(v0_2, p3, 1));
        return v0_2;
    }
}
