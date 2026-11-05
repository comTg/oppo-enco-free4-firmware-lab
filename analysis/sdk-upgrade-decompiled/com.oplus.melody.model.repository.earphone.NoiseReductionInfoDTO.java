package com.oplus.melody.model.repository.earphone;
public final class NoiseReductionInfoDTO extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO$a Companion = None;
    private static final String TAG = "NoiseReductionInfoDTO";
    private final int action;
    private final int type;
    private int value;

    static NoiseReductionInfoDTO()
    {
        com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO.Companion = new com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO$a();
        com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO.CREATOR = new com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO$b();
        return;
    }

    public NoiseReductionInfoDTO(int p1, int p2, int p3)
    {
        this.action = p1;
        this.type = p2;
        this.value = p3;
        return;
    }

    public NoiseReductionInfoDTO(com.oplus.melody.btsdk.api.data.NoiseReductionInfo p3)
    {
        kotlin.jvm.internal.i.e(p3, "info");
        this(p3.getAction(), p3.getType(), p3.getValue());
        return;
    }

    public static synthetic com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO copy$default(com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.action;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.value;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.action;
    }

    public final int component2()
    {
        return this.type;
    }

    public final int component3()
    {
        return this.value;
    }

    public final com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO copy(int p2, int p3, int p4)
    {
        return new com.oplus.melody.model.repository.earphone.NoiseReductionInfoDTO(p2, p3, p4);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getAction()
    {
        return this.action;
    }

    public final int getType()
    {
        return this.type;
    }

    public final int getValue()
    {
        return this.value;
    }

    public final boolean isNoiseReductionModeInfo()
    {
        int v0_0 = this.type;
        if ((v0_0 != 1) && ((v0_0 != 3) && (v0_0 != 4))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isSupportNoiseReductionModeValue(int p3)
    {
        if (((1 << p3) & this.value) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void setSupportNoiseReductionModeValue(int p2, boolean p3)
    {
        int v2_3;
        int v2_1 = (1 << p2);
        if (p3 == 0) {
            v2_3 = ((~ v2_1) & this.value);
        } else {
            v2_3 = (v2_1 | this.value);
        }
        this.value = v2_3;
        return;
    }

    public final void setValue(int p1)
    {
        this.value = p1;
        return;
    }

    public final com.oplus.melody.btsdk.api.data.NoiseReductionInfo toNoiseReductionInfo()
    {
        com.oplus.melody.btsdk.api.data.NoiseReductionInfo v0_1 = new com.oplus.melody.btsdk.api.data.NoiseReductionInfo();
        v0_1.setAction(this.action);
        v0_1.setType(this.type);
        v0_1.setValue(this.value);
        return v0_1;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.action);
        p1.writeInt(this.type);
        p1.writeInt(this.value);
        return;
    }
}
