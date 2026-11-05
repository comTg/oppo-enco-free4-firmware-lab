package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Child$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p5)
    {
        kotlin.jvm.internal.i.e(p5, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Child(p5.readString(), p5.readString(), p5.readString(), p5.readString());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Child[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$Child[p1];
        return v1_1;
    }
}
