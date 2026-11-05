package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$AiTranslateCompat$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p2)
    {
        int v2_2;
        kotlin.jvm.internal.i.e(p2, "parcel");
        if (p2.readInt() == 0) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat(v2_2);
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat[p1];
        return v1_1;
    }
}
