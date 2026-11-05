package com.oplus.melody.model.net.data;
public final class FirmwareInfoDO$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p10)
    {
        com.oplus.melody.model.net.data.FirmwareInfoDO v6_1;
        kotlin.jvm.internal.i.e(p10, "parcel");
        String v2 = p10.readString();
        String v3 = p10.readString();
        String v4 = p10.readString();
        String v5 = p10.readString();
        if (p10.readInt() != 0) {
            int v0_2 = p10.readInt();
            com.oplus.melody.model.net.data.FirmwareInfoDO v1_1 = new java.util.ArrayList(v0_2);
            com.oplus.melody.model.net.data.FirmwareInfoDO v6_0 = 0;
            while (v6_0 != v0_2) {
                v6_0 = A.b.a(com.oplus.melody.model.net.data.FirmwareInfoDO$Content.CREATOR, p10, v1_1, v6_0, 1);
            }
            v6_1 = v1_1;
        } else {
            v6_1 = 0;
        }
        return new com.oplus.melody.model.net.data.FirmwareInfoDO(v2, v3, v4, v5, v6_1);
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.model.net.data.FirmwareInfoDO[] v1_1 = new com.oplus.melody.model.net.data.FirmwareInfoDO[p1];
        return v1_1;
    }
}
