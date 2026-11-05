package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$LeFilterFunction$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p8)
    {
        int v0_2;
        kotlin.jvm.internal.i.e(p8, "parcel");
        int v2 = p8.readInt();
        int v3 = p8.readInt();
        String v4 = p8.readString();
        if (p8.readInt() == 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        int v5 = v0_2;
        Integer v8_2;
        if (p8.readInt() != 0) {
            v8_2 = Integer.valueOf(p8.readInt());
        } else {
            v8_2 = 0;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction(v2, v3, v4, v5, v8_2);
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction[p1];
        return v1_1;
    }
}
