package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$EntryStrModify$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.i.e(p4, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify(p4.readInt(), p4.readInt(), p4.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify[p1];
        return v1_1;
    }
}
