package com.oplus.melody.model.net.data;
public final class FirmwareInfoDO$Content$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p8)
    {
        kotlin.jvm.internal.i.e(p8, "parcel");
        return new com.oplus.melody.model.net.data.FirmwareInfoDO$Content(p8.readString(), p8.readString(), p8.readInt(), p8.readString(), p8.readString());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.model.net.data.FirmwareInfoDO$Content[] v1_1 = new com.oplus.melody.model.net.data.FirmwareInfoDO$Content[p1];
        return v1_1;
    }
}
