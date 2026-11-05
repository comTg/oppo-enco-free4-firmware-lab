package com.oplus.melody.model.repository.earphone;
public final class NoiseReductionInfoDTO$b implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.i.e(p4, "parcel");
        return new com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO(p4.readInt(), p4.readInt(), p4.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO[] v1_1 = new com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO[p1];
        return v1_1;
    }
}
