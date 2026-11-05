package com.oplus.melody.model.net.data;
public final class FirmwareInfoDO extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.List content;
    private final String name;
    private final String productId;
    private final String updateInfo;
    private final String version;

    static FirmwareInfoDO()
    {
        com.oplus.melody.model.net.data.FirmwareInfoDO.CREATOR = new com.oplus.melody.model.net.data.FirmwareInfoDO$a();
        return;
    }

    public FirmwareInfoDO()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public FirmwareInfoDO(String p1, String p2, String p3, String p4, java.util.List p5)
    {
        this.name = p1;
        this.productId = p2;
        this.updateInfo = p3;
        this.version = p4;
        this.content = p5;
        return;
    }

    public synthetic FirmwareInfoDO(String p2, String p3, String p4, String p5, java.util.List p6, int p7, kotlin.jvm.internal.e p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        java.util.List v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = 0;
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.oplus.melody.model.net.data.FirmwareInfoDO copy$default(com.oplus.melody.model.net.data.FirmwareInfoDO p0, String p1, String p2, String p3, String p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.productId;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.updateInfo;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.version;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.content;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.productId;
    }

    public final String component3()
    {
        return this.updateInfo;
    }

    public final String component4()
    {
        return this.version;
    }

    public final java.util.List component5()
    {
        return this.content;
    }

    public final com.oplus.melody.model.net.data.FirmwareInfoDO copy(String p7, String p8, String p9, String p10, java.util.List p11)
    {
        return new com.oplus.melody.model.net.data.FirmwareInfoDO(p7, p8, p9, p10, p11);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final java.util.List getContent()
    {
        return this.content;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getProductId()
    {
        return this.productId;
    }

    public final String getUpdateInfo()
    {
        return this.updateInfo;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public final void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.i.e(p3, "dest");
        p3.writeString(this.name);
        p3.writeString(this.productId);
        p3.writeString(this.updateInfo);
        p3.writeString(this.version);
        java.util.Iterator v0_1 = this.content;
        if (v0_1 != null) {
            java.util.Iterator v0_2 = Aa.A.g(p3, 1, v0_1);
            while (v0_2.hasNext()) {
                ((com.oplus.melody.model.net.data.FirmwareInfoDO$Content) v0_2.next()).writeToParcel(p3, p4);
            }
            return;
        } else {
            p3.writeInt(0);
            return;
        }
    }
}
