package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$LeFilterFunction extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String functionType;
    private int minAppVersion;
    private int minFirmVersion;
    private Integer minVersion;
    private boolean needConnectSpp;

    static WhitelistConfigDTO$LeFilterFunction()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction$a();
        return;
    }

    public WhitelistConfigDTO$LeFilterFunction()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public WhitelistConfigDTO$LeFilterFunction(int p1, int p2, String p3, boolean p4, Integer p5)
    {
        this.minAppVersion = p1;
        this.minFirmVersion = p2;
        this.functionType = p3;
        this.needConnectSpp = p4;
        this.minVersion = p5;
        return;
    }

    public synthetic WhitelistConfigDTO$LeFilterFunction(int p3, int p4, String p5, boolean p6, Integer p7, int p8, kotlin.jvm.internal.e p9)
    {
        if ((p8 & 1) != 0) {
            p3 = 0;
        }
        if ((p8 & 2) != 0) {
            p4 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = 0;
        }
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        Integer v8_2;
        if ((p8 & 16) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p3, p4, p5, p6, v8_2);
        return;
    }

    private final Integer component5()
    {
        return this.minVersion;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction p0, int p1, int p2, String p3, boolean p4, Integer p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.minAppVersion;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.minFirmVersion;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.functionType;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.needConnectSpp;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.minVersion;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    private static synthetic void getMinVersion$annotations()
    {
        return;
    }

    public final int component1()
    {
        return this.minAppVersion;
    }

    public final int component2()
    {
        return this.minFirmVersion;
    }

    public final String component3()
    {
        return this.functionType;
    }

    public final boolean component4()
    {
        return this.needConnectSpp;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction copy(int p7, int p8, String p9, boolean p10, Integer p11)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction(p7, p8, p9, p10, p11);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final String getFunctionType()
    {
        return this.functionType;
    }

    public final int getMinAppVersion()
    {
        return this.minAppVersion;
    }

    public final int getMinFirmVersion()
    {
        return this.minFirmVersion;
    }

    public final boolean getNeedConnectSpp()
    {
        return this.needConnectSpp;
    }

    public final void setFunctionType(String p1)
    {
        this.functionType = p1;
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

    public final void setNeedConnectSpp(boolean p1)
    {
        this.needConnectSpp = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.i.e(p2, "dest");
        p2.writeInt(this.minAppVersion);
        p2.writeInt(this.minFirmVersion);
        p2.writeString(this.functionType);
        p2.writeInt(this.needConnectSpp);
        int v3_1 = this.minVersion;
        if (v3_1 != 0) {
            p2.writeInt(1);
            p2.writeInt(v3_1.intValue());
            return;
        } else {
            p2.writeInt(0);
            return;
        }
    }
}
