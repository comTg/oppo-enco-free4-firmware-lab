package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$MultiConnectFunction extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String functionType;
    private int minFirmVersion;

    static WhitelistConfigDTO$MultiConnectFunction()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction$a();
        return;
    }

    public WhitelistConfigDTO$MultiConnectFunction()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WhitelistConfigDTO$MultiConnectFunction(String p1, int p2)
    {
        this.functionType = p1;
        this.minFirmVersion = p2;
        return;
    }

    public synthetic WhitelistConfigDTO$MultiConnectFunction(String p1, int p2, int p3, kotlin.jvm.internal.e p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.functionType;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.minFirmVersion;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.functionType;
    }

    public final int component2()
    {
        return this.minFirmVersion;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction copy(String p2, int p3)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction(p2, p3);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final String getFunctionType()
    {
        return this.functionType;
    }

    public final int getMinFirmVersion()
    {
        return this.minFirmVersion;
    }

    public final void setFunctionType(String p1)
    {
        this.functionType = p1;
        return;
    }

    public final void setMinFirmVersion(int p1)
    {
        this.minFirmVersion = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeString(this.functionType);
        p1.writeInt(this.minFirmVersion);
        return;
    }
}
