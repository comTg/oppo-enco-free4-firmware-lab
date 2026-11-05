package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$ControlList$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p7)
    {
        java.util.ArrayList v7_1;
        kotlin.jvm.internal.i.e(p7, "parcel");
        int v0_1 = p7.readInt();
        if (p7.readInt() != 0) {
            com.oplus.melody.common.data.WhitelistConfigDTO$ControlList v1_3 = p7.readInt();
            java.util.ArrayList v2_0 = new java.util.ArrayList(v1_3);
            int v3 = 0;
            while (v3 != v1_3) {
                v3 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$Control.CREATOR, p7, v2_0, v3, 1);
            }
            v7_1 = v2_0;
        } else {
            v7_1 = 0;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO$ControlList(v0_1, v7_1);
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$ControlList[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO$ControlList[p1];
        return v1_1;
    }
}
