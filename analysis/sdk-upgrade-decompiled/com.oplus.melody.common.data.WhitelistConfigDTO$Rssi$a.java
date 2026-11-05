package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Rssi$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p8)
    {
        kotlin.jvm.internal.i.e(p8, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Rssi(p8.readInt(), p8.readInt(), p8.readInt(), p8.readInt(), p8.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Rssi[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$Rssi[p1];
        return v1_1;
    }
}
