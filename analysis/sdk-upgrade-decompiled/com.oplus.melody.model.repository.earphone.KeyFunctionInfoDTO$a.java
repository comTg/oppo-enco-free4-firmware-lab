package com.oplus.melody.model.repository.earphone;
public final class KeyFunctionInfoDTO$a implements android.os.Parcelable$Creator {

    public final Object createFromParcel(android.os.Parcel p5)
    {
        kotlin.jvm.internal.i.e(p5, "parcel");
        return new com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO(p5.readInt(), p5.readInt(), p5.readInt(), p5.readInt());
    }

    public final Object[] newArray(int p1)
    {
        com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO[] v1_1 = new com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO[p1];
        return v1_1;
    }
}
