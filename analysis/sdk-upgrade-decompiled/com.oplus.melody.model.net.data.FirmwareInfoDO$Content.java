package com.oplus.melody.model.net.data;
public final class FirmwareInfoDO$Content extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String firmwareSHA256;
    private final String name;
    private final int size;
    private final String updateInfo;
    private final String url;

    static FirmwareInfoDO$Content()
    {
        com.oplus.melody.model.net.data.FirmwareInfoDO$Content.CREATOR = new com.oplus.melody.model.net.data.FirmwareInfoDO$Content$a();
        return;
    }

    public FirmwareInfoDO$Content()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public FirmwareInfoDO$Content(String p1, String p2, int p3, String p4, String p5)
    {
        this.name = p1;
        this.url = p2;
        this.size = p3;
        this.updateInfo = p4;
        this.firmwareSHA256 = p5;
        return;
    }

    public synthetic FirmwareInfoDO$Content(String p2, String p3, int p4, String p5, String p6, int p7, kotlin.jvm.internal.e p8)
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
        String v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = 0;
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.oplus.melody.model.net.data.FirmwareInfoDO$Content copy$default(com.oplus.melody.model.net.data.FirmwareInfoDO$Content p0, String p1, String p2, int p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.url;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.size;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.updateInfo;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.firmwareSHA256;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.url;
    }

    public final int component3()
    {
        return this.size;
    }

    public final String component4()
    {
        return this.updateInfo;
    }

    public final String component5()
    {
        return this.firmwareSHA256;
    }

    public final com.oplus.melody.model.net.data.FirmwareInfoDO$Content copy(String p7, String p8, int p9, String p10, String p11)
    {
        return new com.oplus.melody.model.net.data.FirmwareInfoDO$Content(p7, p8, p9, p10, p11);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final String getFirmwareSHA256()
    {
        return this.firmwareSHA256;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getSize()
    {
        return this.size;
    }

    public final String getUpdateInfo()
    {
        return this.updateInfo;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeString(this.name);
        p1.writeString(this.url);
        p1.writeInt(this.size);
        p1.writeString(this.updateInfo);
        p1.writeString(this.firmwareSHA256);
        return;
    }
}
