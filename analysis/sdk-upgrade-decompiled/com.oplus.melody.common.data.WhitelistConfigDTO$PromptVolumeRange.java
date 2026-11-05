package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$PromptVolumeRange extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int max;
    private int min;

    static WhitelistConfigDTO$PromptVolumeRange()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange$a();
        return;
    }

    public WhitelistConfigDTO$PromptVolumeRange()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WhitelistConfigDTO$PromptVolumeRange(int p1, int p2)
    {
        this.min = p1;
        this.max = p2;
        return;
    }

    public synthetic WhitelistConfigDTO$PromptVolumeRange(int p2, int p3, int p4, kotlin.jvm.internal.e p5)
    {
        if ((p4 & 1) != 0) {
            p2 = -1;
        }
        if ((p4 & 2) != 0) {
            p3 = -1;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.min;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.max;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.min;
    }

    public final int component2()
    {
        return this.max;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange copy(int p2, int p3)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange(p2, p3);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getMax()
    {
        return this.max;
    }

    public final int getMin()
    {
        return this.min;
    }

    public final void setMax(int p1)
    {
        this.max = p1;
        return;
    }

    public final void setMin(int p1)
    {
        this.min = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.min);
        p1.writeInt(this.max);
        return;
    }
}
