package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$AiTranslateCompat extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private boolean needCheckLeSupport;

    static WhitelistConfigDTO$AiTranslateCompat()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat$a();
        return;
    }

    public WhitelistConfigDTO$AiTranslateCompat()
    {
        this(0, 1, 0);
        return;
    }

    public WhitelistConfigDTO$AiTranslateCompat(boolean p1)
    {
        this.needCheckLeSupport = p1;
        return;
    }

    public synthetic WhitelistConfigDTO$AiTranslateCompat(boolean p1, int p2, kotlin.jvm.internal.e p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.needCheckLeSupport;
        }
        return p0.copy(p1);
    }

    public final boolean component1()
    {
        return this.needCheckLeSupport;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat copy(boolean p2)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat(p2);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final boolean getNeedCheckLeSupport()
    {
        return this.needCheckLeSupport;
    }

    public final void setNeedCheckLeSupport(boolean p1)
    {
        this.needCheckLeSupport = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.needCheckLeSupport);
        return;
    }
}
