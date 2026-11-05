package com.oplus.melody.model.repository.firmware;
public final class FirmwareUpgradeStateDTO extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int mUpgradeFinishStatus;
    private final int mUpgradePercent;
    private final int mUpgradeState;
    private final int melodyUpgradeStatus;
    private final int melodyUpgradeType;

    static FirmwareUpgradeStateDTO()
    {
        com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO.CREATOR = new com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO$a();
        return;
    }

    public FirmwareUpgradeStateDTO(int p1, int p2, int p3, int p4, int p5)
    {
        this.mUpgradeState = p1;
        this.mUpgradePercent = p2;
        this.mUpgradeFinishStatus = p3;
        this.melodyUpgradeStatus = p4;
        this.melodyUpgradeType = p5;
        return;
    }

    public FirmwareUpgradeStateDTO(com.oplus.melody.btsdk.api.data.UpgradeStateInfo p9, int p10, int p11)
    {
        int v3;
        int v0 = 0;
        if (p9 == null) {
            v3 = 0;
        } else {
            v3 = p9.mUpgradeState;
        }
        int v4;
        if (p9 == null) {
            v4 = 0;
        } else {
            v4 = p9.mUpgradePercent;
        }
        if (p9 != null) {
            v0 = p9.mUpgradeFinishStatus;
        }
        this(v3, v4, v0, p10, p11);
        return;
    }

    public static synthetic com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO copy$default(com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO p0, int p1, int p2, int p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.mUpgradeState;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.mUpgradePercent;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.mUpgradeFinishStatus;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.melodyUpgradeStatus;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.melodyUpgradeType;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.mUpgradeState;
    }

    public final int component2()
    {
        return this.mUpgradePercent;
    }

    public final int component3()
    {
        return this.mUpgradeFinishStatus;
    }

    public final int component4()
    {
        return this.melodyUpgradeStatus;
    }

    public final int component5()
    {
        return this.melodyUpgradeType;
    }

    public final com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO copy(int p7, int p8, int p9, int p10, int p11)
    {
        return new com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO(p7, p8, p9, p10, p11);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getMUpgradeFinishStatus()
    {
        return this.mUpgradeFinishStatus;
    }

    public final int getMUpgradePercent()
    {
        return this.mUpgradePercent;
    }

    public final int getMUpgradeState()
    {
        return this.mUpgradeState;
    }

    public final int getMelodyUpgradeStatus()
    {
        return this.melodyUpgradeStatus;
    }

    public final int getMelodyUpgradeType()
    {
        return this.melodyUpgradeType;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.mUpgradeState);
        p1.writeInt(this.mUpgradePercent);
        p1.writeInt(this.mUpgradeFinishStatus);
        p1.writeInt(this.melodyUpgradeStatus);
        p1.writeInt(this.melodyUpgradeType);
        return;
    }
}
