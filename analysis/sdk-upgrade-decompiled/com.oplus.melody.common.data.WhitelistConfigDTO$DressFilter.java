package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$DressFilter extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List dressList;
    private java.util.List modelList;

    static WhitelistConfigDTO$DressFilter()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter$a();
        return;
    }

    public WhitelistConfigDTO$DressFilter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WhitelistConfigDTO$DressFilter(java.util.List p1, java.util.List p2)
    {
        this.dressList = p1;
        this.modelList = p2;
        return;
    }

    public synthetic WhitelistConfigDTO$DressFilter(java.util.List p2, java.util.List p3, int p4, kotlin.jvm.internal.e p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.dressList;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.modelList;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.dressList;
    }

    public final java.util.List component2()
    {
        return this.modelList;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter copy(java.util.List p2, java.util.List p3)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter(p2, p3);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final java.util.List getDressList()
    {
        return this.dressList;
    }

    public final java.util.List getModelList()
    {
        return this.modelList;
    }

    public final void setDressList(java.util.List p1)
    {
        this.dressList = p1;
        return;
    }

    public final void setModelList(java.util.List p1)
    {
        this.modelList = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeStringList(this.dressList);
        p1.writeStringList(this.modelList);
        return;
    }
}
