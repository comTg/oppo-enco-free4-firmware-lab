package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$DressFilter$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.i.e(p3, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter(p3.createStringArrayList(), p3.createStringArrayList());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter[p1];
        return v1_1;
    }
}
