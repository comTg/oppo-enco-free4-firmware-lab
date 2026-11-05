package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$EqualizerMode$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p11)
    {
        kotlin.jvm.internal.i.e(p11, "parcel");
        return new com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode(p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode[p1];
        return v1_1;
    }
}
