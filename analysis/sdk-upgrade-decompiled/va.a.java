package va;
public class a extends com.oplus.melody.common.data.a {
    private final boolean mAutoOTASwitchOn;
    private final boolean mAutoOTASwitchUnknown;
    private final boolean mConnected;
    private final java.util.List mDeviceVersionList;
    private final String mEarphoneType;
    private final java.util.List mHeadsetVersionList;
    private final boolean mIsSpp;
    private final String mMacAddress;
    private final boolean mOtaBatteryLow;
    private final String mProductId;
    private final boolean mVersionReceived;

    public a(com.oplus.melody.model.repository.earphone.EarphoneDTO p7)
    {
        int v0_0 = p7.isSupportSpp();
        this.mIsSpp = v0_0;
        this.mEarphoneType = p7.getProductType();
        this.mVersionReceived = p7.isVersionListReceived();
        boolean v1_0 = p7.getDeviceVersionList();
        if (!v1_0) {
            v1_0 = java.util.Collections.EMPTY_LIST;
        }
        this.mDeviceVersionList = v1_0;
        boolean v1_1 = p7.getHeadsetVersionList();
        if (!v1_1) {
            v1_1 = java.util.Collections.EMPTY_LIST;
        }
        boolean v1_5;
        this.mHeadsetVersionList = v1_1;
        this.mProductId = p7.getProductId();
        this.mMacAddress = p7.getMacAddress();
        int v3 = 0;
        if (p7.getConnectionState() != 2) {
            v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        boolean v1_7;
        this.mConnected = v1_5;
        if (p7.getAutoOTASwitch() != -1) {
            v1_7 = 0;
        } else {
            v1_7 = 1;
        }
        int v2_6;
        this.mAutoOTASwitchUnknown = v1_7;
        this.mAutoOTASwitchOn = com.oplus.melody.model.repository.earphone.T.o(p7);
        boolean v1_11 = A9.c.f().c(p7.getProductId(), p7.getName());
        if ((!v1_11) || ((v1_11.getFunction() == null) || (v1_11.getFunction().getMinOtaBattery() <= 0))) {
            v2_6 = 30;
        } else {
            v2_6 = v1_11.getFunction().getMinOtaBattery();
        }
        if (!com.oplus.melody.common.util.T.k(v1_11)) {
            if (v0_0 == 0) {
                if ((p7.getHeadsetLeftBattery() < v2_6) || (p7.getHeadsetRightBattery() < v2_6)) {
                    v3 = 1;
                }
                this.mOtaBatteryLow = v3;
                return;
            } else {
                if ((p7.getLeftBattery() < v2_6) || (p7.getRightBattery() < v2_6)) {
                    v3 = 1;
                }
                this.mOtaBatteryLow = v3;
                return;
            }
        } else {
            int v7_3;
            if (v0_0 == 0) {
                v7_3 = p7.getHeadsetLeftBattery();
            } else {
                v7_3 = p7.getLeftBattery();
            }
            if (v7_3 < v2_6) {
                v3 = 1;
            }
            this.mOtaBatteryLow = v3;
            return;
        }
    }

    public java.util.List getDeviceVersionList()
    {
        return this.mDeviceVersionList;
    }

    public String getEarphoneType()
    {
        return this.mEarphoneType;
    }

    public java.util.List getHeadsetVersionList()
    {
        return this.mHeadsetVersionList;
    }

    public boolean getIsSpp()
    {
        return this.mIsSpp;
    }

    public String getMacAddress()
    {
        return this.mMacAddress;
    }

    public String getProductId()
    {
        return this.mProductId;
    }

    public boolean isAutoOTASwitchUnknown()
    {
        return this.mAutoOTASwitchUnknown;
    }

    public boolean isConnected()
    {
        return this.mConnected;
    }

    public boolean isOtaAutoCheckOn()
    {
        return this.mAutoOTASwitchOn;
    }

    public boolean isOtaBatteryLow()
    {
        return this.mOtaBatteryLow;
    }

    public boolean isVersionReceived()
    {
        return this.mVersionReceived;
    }
}
