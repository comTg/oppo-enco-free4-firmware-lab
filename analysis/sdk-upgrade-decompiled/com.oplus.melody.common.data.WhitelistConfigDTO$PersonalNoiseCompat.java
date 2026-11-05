package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$PersonalNoiseCompat extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int minFirmVersion;
    private int personalNoise;

    static WhitelistConfigDTO$PersonalNoiseCompat()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat$a();
        return;
    }

    public WhitelistConfigDTO$PersonalNoiseCompat()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WhitelistConfigDTO$PersonalNoiseCompat(int p1, int p2)
    {
        this.personalNoise = p1;
        this.minFirmVersion = p2;
        return;
    }

    public synthetic WhitelistConfigDTO$PersonalNoiseCompat(int p2, int p3, int p4, kotlin.jvm.internal.e p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.personalNoise;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.minFirmVersion;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.personalNoise;
    }

    public final int component2()
    {
        return this.minFirmVersion;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat copy(int p2, int p3)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat(p2, p3);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getMinFirmVersion()
    {
        return this.minFirmVersion;
    }

    public final int getPersonalNoise()
    {
        return this.personalNoise;
    }

    public final void setMinFirmVersion(int p1)
    {
        this.minFirmVersion = p1;
        return;
    }

    public final void setPersonalNoise(int p1)
    {
        this.personalNoise = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.personalNoise);
        p1.writeInt(this.minFirmVersion);
        return;
    }
}
