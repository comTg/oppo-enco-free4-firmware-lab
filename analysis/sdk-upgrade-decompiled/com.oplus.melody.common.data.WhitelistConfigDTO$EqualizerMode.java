package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$EqualizerMode extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int colorId;
    private int minAppVersion;
    private int minFirmVersion;
    private int modeType;
    private int order;
    private int protocolIndex;
    private int summaryId;
    private int tag;

    static WhitelistConfigDTO$EqualizerMode()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode$a();
        return;
    }

    public WhitelistConfigDTO$EqualizerMode()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public WhitelistConfigDTO$EqualizerMode(int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8)
    {
        this.protocolIndex = p1;
        this.modeType = p2;
        this.minFirmVersion = p3;
        this.minAppVersion = p4;
        this.tag = p5;
        this.order = p6;
        this.summaryId = p7;
        this.colorId = p8;
        return;
    }

    public synthetic WhitelistConfigDTO$EqualizerMode(int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, kotlin.jvm.internal.e p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 2) != 0) {
            p3 = 0;
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 1;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        int v10_2;
        if ((p10 & 128) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.protocolIndex;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.modeType;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.minFirmVersion;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.minAppVersion;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.tag;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.order;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.summaryId;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.colorId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final int component1()
    {
        return this.protocolIndex;
    }

    public final int component2()
    {
        return this.modeType;
    }

    public final int component3()
    {
        return this.minFirmVersion;
    }

    public final int component4()
    {
        return this.minAppVersion;
    }

    public final int component5()
    {
        return this.tag;
    }

    public final int component6()
    {
        return this.order;
    }

    public final int component7()
    {
        return this.summaryId;
    }

    public final int component8()
    {
        return this.colorId;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode copy(int p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getColorId()
    {
        return this.colorId;
    }

    public final int getMinAppVersion()
    {
        return this.minAppVersion;
    }

    public final int getMinFirmVersion()
    {
        return this.minFirmVersion;
    }

    public final int getModeType()
    {
        return this.modeType;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final int getProtocolIndex()
    {
        return this.protocolIndex;
    }

    public final int getSummaryId()
    {
        return this.summaryId;
    }

    public final int getTag()
    {
        return this.tag;
    }

    public final void setColorId(int p1)
    {
        this.colorId = p1;
        return;
    }

    public final void setMinAppVersion(int p1)
    {
        this.minAppVersion = p1;
        return;
    }

    public final void setMinFirmVersion(int p1)
    {
        this.minFirmVersion = p1;
        return;
    }

    public final void setModeType(int p1)
    {
        this.modeType = p1;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setProtocolIndex(int p1)
    {
        this.protocolIndex = p1;
        return;
    }

    public final void setSummaryId(int p1)
    {
        this.summaryId = p1;
        return;
    }

    public final void setTag(int p1)
    {
        this.tag = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.protocolIndex);
        p1.writeInt(this.modeType);
        p1.writeInt(this.minFirmVersion);
        p1.writeInt(this.minAppVersion);
        p1.writeInt(this.tag);
        p1.writeInt(this.order);
        p1.writeInt(this.summaryId);
        p1.writeInt(this.colorId);
        return;
    }
}
