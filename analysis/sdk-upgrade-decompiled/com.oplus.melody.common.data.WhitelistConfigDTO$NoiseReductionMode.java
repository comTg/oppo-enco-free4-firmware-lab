package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$NoiseReductionMode extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List childrenMode;
    private boolean decideByEarDevice;
    private int intellectNoiseReductionSummary;
    private int modeType;
    private int protocolIndex;
    private int weakNoiseReductionSummary;

    static WhitelistConfigDTO$NoiseReductionMode()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode$a();
        return;
    }

    public WhitelistConfigDTO$NoiseReductionMode()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public WhitelistConfigDTO$NoiseReductionMode(int p1, int p2, java.util.List p3, boolean p4, int p5, int p6)
    {
        this.protocolIndex = p1;
        this.modeType = p2;
        this.childrenMode = p3;
        this.decideByEarDevice = p4;
        this.weakNoiseReductionSummary = p5;
        this.intellectNoiseReductionSummary = p6;
        return;
    }

    public synthetic WhitelistConfigDTO$NoiseReductionMode(int p2, int p3, java.util.List p4, boolean p5, int p6, int p7, int p8, kotlin.jvm.internal.e p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        int v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode p0, int p1, int p2, java.util.List p3, boolean p4, int p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.protocolIndex;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.modeType;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.childrenMode;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.decideByEarDevice;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.weakNoiseReductionSummary;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.intellectNoiseReductionSummary;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.protocolIndex;
    }

    public final int component2()
    {
        return this.modeType;
    }

    public final java.util.List component3()
    {
        return this.childrenMode;
    }

    public final boolean component4()
    {
        return this.decideByEarDevice;
    }

    public final int component5()
    {
        return this.weakNoiseReductionSummary;
    }

    public final int component6()
    {
        return this.intellectNoiseReductionSummary;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode copy(int p8, int p9, java.util.List p10, boolean p11, int p12, int p13)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode(p8, p9, p10, p11, p12, p13);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final java.util.List getChildrenMode()
    {
        return this.childrenMode;
    }

    public final boolean getDecideByEarDevice()
    {
        return this.decideByEarDevice;
    }

    public final int getIntellectNoiseReductionSummary()
    {
        return this.intellectNoiseReductionSummary;
    }

    public final int getModeType()
    {
        return this.modeType;
    }

    public final int getProtocolIndex()
    {
        return this.protocolIndex;
    }

    public final int getWeakNoiseReductionSummary()
    {
        return this.weakNoiseReductionSummary;
    }

    public final void setChildrenMode(java.util.List p1)
    {
        this.childrenMode = p1;
        return;
    }

    public final void setDecideByEarDevice(boolean p1)
    {
        this.decideByEarDevice = p1;
        return;
    }

    public final void setIntellectNoiseReductionSummary(int p1)
    {
        this.intellectNoiseReductionSummary = p1;
        return;
    }

    public final void setModeType(int p1)
    {
        this.modeType = p1;
        return;
    }

    public final void setProtocolIndex(int p1)
    {
        this.protocolIndex = p1;
        return;
    }

    public final void setWeakNoiseReductionSummary(int p1)
    {
        this.weakNoiseReductionSummary = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.i.e(p3, "dest");
        p3.writeInt(this.protocolIndex);
        p3.writeInt(this.modeType);
        java.util.Iterator v0_4 = this.childrenMode;
        if (v0_4 != null) {
            java.util.Iterator v0_1 = Aa.A.g(p3, 1, v0_4);
            while (v0_1.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode) v0_1.next()).writeToParcel(p3, p4);
            }
        } else {
            p3.writeInt(0);
        }
        p3.writeInt(this.decideByEarDevice);
        p3.writeInt(this.weakNoiseReductionSummary);
        p3.writeInt(this.intellectNoiseReductionSummary);
        return;
    }
}
