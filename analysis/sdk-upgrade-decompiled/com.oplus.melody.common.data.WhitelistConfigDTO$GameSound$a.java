package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$GameSound$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.i.e(p4, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$GameSound(p4.readInt(), p4.readString(), p4.createStringArrayList());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$GameSound[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$GameSound[p1];
        return v1_1;
    }
}
