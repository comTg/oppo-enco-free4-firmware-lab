package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p25)
    {
        String v6_2;
        kotlin.jvm.internal.i.e(p25, "parcel");
        String v3 = p25.readString();
        String v4 = p25.readString();
        if (p25.readInt() != 0) {
            String v1_2 = p25.readInt();
            v6_2 = new java.util.ArrayList(v1_2);
            int v7_0 = 0;
            while (v7_0 != v1_2) {
                v7_0 = A.b.a(com.oplus.melody.common.data.WhitelistConfigDTO$Child.CREATOR, p25, v6_2, v7_0, 1);
            }
        } else {
            v6_2 = 0;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Rssi v9_3;
        String v1_1 = p25.readString();
        int v7_1 = p25.readString();
        android.os.Parcelable$Creator v8_1 = p25.readString();
        if (p25.readInt() != 0) {
            v9_3 = com.oplus.melody.common.data.WhitelistConfigDTO$Rssi.CREATOR.createFromParcel(p25);
        } else {
            v9_3 = 0;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v15_2;
        com.oplus.melody.common.data.WhitelistConfigDTO$Rssi v9_4 = ((com.oplus.melody.common.data.WhitelistConfigDTO$Rssi) v9_3);
        int v10 = p25.readInt();
        int v11 = p25.readInt();
        int v12 = p25.readInt();
        int v13 = p25.readInt();
        int v14 = p25.readInt();
        if (p25.readInt() != 0) {
            v15_2 = com.oplus.melody.common.data.WhitelistConfigDTO$Function.CREATOR.createFromParcel(p25);
        } else {
            v15_2 = 0;
        }
        int v16_1;
        com.oplus.melody.common.data.WhitelistConfigDTO$Function v15_3 = ((com.oplus.melody.common.data.WhitelistConfigDTO$Function) v15_2);
        int v17 = 1;
        if (p25.readInt() == 0) {
            v16_1 = 0;
        } else {
            v16_1 = 1;
        }
        int v18_1;
        if (p25.readInt() == 0) {
            v18_1 = 1;
            v17 = 0;
        } else {
            v18_1 = 1;
        }
        int v19_1;
        int v18_2;
        int v19_0 = p25.readInt();
        if (p25.readInt() == 0) {
            v18_2 = v19_0;
            v19_1 = 0;
        } else {
            v19_1 = v18_1;
            v18_2 = v19_0;
        }
        Integer v20_3;
        if (p25.readInt() != 0) {
            v20_3 = Integer.valueOf(p25.readInt());
        } else {
            v20_3 = 0;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO v21_0;
        if (p25.readInt() != 0) {
            java.util.ArrayList v5_1 = p25.readInt();
            com.oplus.melody.common.data.WhitelistConfigDTO v2_3 = new java.util.LinkedHashMap(v5_1);
            int v0_1 = 0;
            while (v0_1 != v5_1) {
                com.oplus.melody.common.data.WhitelistConfigDTO v21_2 = v0_1;
                String v22_1 = v1_1;
                v2_3.put(p25.readString(), p25.readString());
                v0_1 = (v21_2 + 1);
                v1_1 = v22_1;
            }
            v21_0 = v2_3;
        } else {
            v21_0 = 0;
        }
        return new com.oplus.melody.common.data.WhitelistConfigDTO(v3, v4, v6_2, v1_1, v7_1, v8_1, v9_4, v10, v11, v12, v13, v14, v15_3, v16_1, v17, v18_2, v19_1, v20_3, v21_0);
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.common.data.WhitelistConfigDTO[] v1_1 = new com.oplus.melody.common.data.WhitelistConfigDTO[p1];
        return v1_1;
    }
}
