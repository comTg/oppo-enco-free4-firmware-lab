package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Rssi extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int firstRssi;
    private int flattenOffset;
    private int leftOffset;
    private int rightOffset;
    private int secondRssi;

    static WhitelistConfigDTO$Rssi()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Rssi.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$Rssi$a();
        return;
    }

    public WhitelistConfigDTO$Rssi()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public WhitelistConfigDTO$Rssi(int p1, int p2, int p3, int p4, int p5)
    {
        this.firstRssi = p1;
        this.secondRssi = p2;
        this.leftOffset = p3;
        this.rightOffset = p4;
        this.flattenOffset = p5;
        return;
    }

    public synthetic WhitelistConfigDTO$Rssi(int p2, int p3, int p4, int p5, int p6, int p7, kotlin.jvm.internal.e p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        int v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = 0;
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$Rssi copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$Rssi p0, int p1, int p2, int p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.firstRssi;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.secondRssi;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.leftOffset;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.rightOffset;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.flattenOffset;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.firstRssi;
    }

    public final int component2()
    {
        return this.secondRssi;
    }

    public final int component3()
    {
        return this.leftOffset;
    }

    public final int component4()
    {
        return this.rightOffset;
    }

    public final int component5()
    {
        return this.flattenOffset;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Rssi copy(int p7, int p8, int p9, int p10, int p11)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Rssi(p7, p8, p9, p10, p11);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getFirstRssi()
    {
        return this.firstRssi;
    }

    public final int getFlattenOffset()
    {
        return this.flattenOffset;
    }

    public final int getLeftOffset()
    {
        return this.leftOffset;
    }

    public final int getRightOffset()
    {
        return this.rightOffset;
    }

    public final int getSecondRssi()
    {
        return this.secondRssi;
    }

    public final void setFirstRssi(int p1)
    {
        this.firstRssi = p1;
        return;
    }

    public final void setFlattenOffset(int p1)
    {
        this.flattenOffset = p1;
        return;
    }

    public final void setLeftOffset(int p1)
    {
        this.leftOffset = p1;
        return;
    }

    public final void setRightOffset(int p1)
    {
        this.rightOffset = p1;
        return;
    }

    public final void setSecondRssi(int p1)
    {
        this.secondRssi = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.firstRssi);
        p1.writeInt(this.secondRssi);
        p1.writeInt(this.leftOffset);
        p1.writeInt(this.rightOffset);
        p1.writeInt(this.flattenOffset);
        return;
    }
}
