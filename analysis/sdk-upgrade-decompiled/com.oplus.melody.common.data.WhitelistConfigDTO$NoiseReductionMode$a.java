package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$NoiseReductionMode$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p9)
    {
        java.util.ArrayList v4_1;
        kotlin.jvm.internal.i.e(p9, "parcel");
        int v2 = p9.readInt();
        int v3 = p9.readInt();
        com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode v1_0 = 0;
        if (p9.readInt() != 0) {
            int v0_1 = p9.readInt();
            v4_1 = new java.util.ArrayList(v0_1);
            int v5_0 = 0;
            while (v5_0 != v0_1) {
                v5_0 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode.CREATOR, p9, v4_1, v5_0, 1);
            }
        } else {
            v4_1 = 0;
        }
        if (p9.readInt() != 0) {
            v1_0 = 1;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode(v2, v3, v4_1, v1_0, p9.readInt(), p9.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode[p1];
        return v1_1;
    }
}
