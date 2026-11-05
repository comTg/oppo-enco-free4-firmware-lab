package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$GameMode$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.i.e(p3, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$GameMode(p3.readInt(), p3.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$GameMode[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$GameMode[p1];
        return v1_1;
    }
}
