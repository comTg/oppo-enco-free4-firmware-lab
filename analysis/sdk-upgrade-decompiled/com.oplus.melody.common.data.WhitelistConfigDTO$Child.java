package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Child extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String brand;
    private String id;
    private String name;
    private String uuid;

    static WhitelistConfigDTO$Child()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Child.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$Child$a();
        return;
    }

    public WhitelistConfigDTO$Child()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public WhitelistConfigDTO$Child(String p1, String p2, String p3, String p4)
    {
        this.id = p1;
        this.name = p2;
        this.brand = p3;
        this.uuid = p4;
        return;
    }

    public synthetic WhitelistConfigDTO$Child(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.e p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$Child copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$Child p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.brand;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.uuid;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.brand;
    }

    public final String component4()
    {
        return this.uuid;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Child copy(String p2, String p3, String p4, String p5)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Child(p2, p3, p4, p5);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final String getBrand()
    {
        return this.brand;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getUuid()
    {
        return this.uuid;
    }

    public final void setBrand(String p1)
    {
        this.brand = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public final void setUuid(String p1)
    {
        this.uuid = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeString(this.id);
        p1.writeString(this.name);
        p1.writeString(this.brand);
        p1.writeString(this.uuid);
        return;
    }
}
