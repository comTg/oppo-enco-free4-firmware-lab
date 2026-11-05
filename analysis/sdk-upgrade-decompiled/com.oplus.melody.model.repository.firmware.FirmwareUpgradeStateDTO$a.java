package com.oplus.melody.model.repository.firmware;
public final class FirmwareUpgradeStateDTO$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p8)
    {
        kotlin.jvm.internal.i.e(p8, "parcel");
        return new com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO(p8.readInt(), p8.readInt(), p8.readInt(), p8.readInt(), p8.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO[] v1_1 = new com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO[p1];
        return v1_1;
    }
}
