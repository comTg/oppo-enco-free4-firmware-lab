package com.oplus.melody.ui.component.detail.firmwareversion;
public class FirmwareVersionItem extends com.coui.appcompat.preference.COUIPreference {
    public static final String ITEM_NAME = "firmwareVersion";
    private android.content.Context mContext;
    private androidx.lifecycle.m mLifecycleOwner;
    private com.oplus.melody.ui.component.detail.DetailMainViewModel mViewModel;

    public FirmwareVersionItem(android.content.Context p2, com.oplus.melody.ui.component.detail.DetailMainViewModel p3, androidx.lifecycle.m p4)
    {
        super(p2);
        super.mContext = p2;
        super.mViewModel = p3;
        super.mLifecycleOwner = p4;
        super.setTitle(2131887573);
        if (!"OPPO O-Free".equals(p3.c)) {
            super.setSummary(" ");
        } else {
            super.setSummary("O-Free_11_327");
        }
        String v2_3 = super.mViewModel;
        v2_3.m(v2_3.b).e(super.mLifecycleOwner, new ob.c(super, 9));
        String v2_5 = super.mViewModel;
        com.oplus.melody.model.repository.earphone.c.E().P(super.mContext, v2_5.b, v2_5.c);
        com.oplus.melody.model.repository.earphone.c.E().U(super.mViewModel.b);
        return;
    }

    public void onEarphoneDataChanged(va.a p3)
    {
        p3.getIsSpp();
        String v3_2 = com.oplus.melody.model.repository.earphone.T.t(p3.getEarphoneType(), p3.getDeviceVersionList(), p3.getHeadsetVersionList());
        if (!android.text.TextUtils.isEmpty(v3_2)) {
            this.setSummary(v3_2);
        }
        return;
    }
}
