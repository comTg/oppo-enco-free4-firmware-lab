package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Control$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p14)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Control v10_1;
        kotlin.jvm.internal.i.e(p14, "parcel");
        int v2 = p14.readInt();
        int v3 = p14.readInt();
        int v4 = p14.readInt();
        int v5 = p14.readInt();
        int v6 = p14.readInt();
        int v7 = p14.readInt();
        int v8 = p14.readInt();
        int v9 = p14.readInt();
        if (p14.readInt() != 0) {
            int v0_2 = p14.readInt();
            com.oplus.melody.common.data.WhitelistConfigDTO$Control v1_1 = new java.util.ArrayList(v0_2);
            com.oplus.melody.common.data.WhitelistConfigDTO$Control v10_0 = 0;
            while (v10_0 != v0_2) {
                v10_0 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify.CREATOR, p14, v1_1, v10_0, 1);
            }
            v10_1 = v1_1;
        } else {
            v10_1 = 0;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Control(v2, v3, v4, v5, v6, v7, v8, v9, v10_1);
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Control[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$Control[p1];
        return v1_1;
    }
}
