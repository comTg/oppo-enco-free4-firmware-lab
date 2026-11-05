package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$ControlList extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List control;
    private int version;

    static WhitelistConfigDTO$ControlList()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$ControlList.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$ControlList$a();
        return;
    }

    public WhitelistConfigDTO$ControlList()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WhitelistConfigDTO$ControlList(int p1, java.util.List p2)
    {
        this.version = p1;
        this.control = p2;
        return;
    }

    public synthetic WhitelistConfigDTO$ControlList(int p1, java.util.List p2, int p3, kotlin.jvm.internal.e p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$ControlList copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$ControlList p0, int p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.version;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.control;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.version;
    }

    public final java.util.List component2()
    {
        return this.control;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$ControlList copy(int p2, java.util.List p3)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$ControlList(p2, p3);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final java.util.List getControl()
    {
        return this.control;
    }

    public final int getVersion()
    {
        return this.version;
    }

    public final void setControl(java.util.List p1)
    {
        this.control = p1;
        return;
    }

    public final void setVersion(int p1)
    {
        this.version = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.i.e(p3, "dest");
        p3.writeInt(this.version);
        java.util.Iterator v0_2 = this.control;
        if (v0_2 != null) {
            java.util.Iterator v0_3 = Aa.A.g(p3, 1, v0_2);
            while (v0_3.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$Control) v0_3.next()).writeToParcel(p3, p4);
            }
            return;
        } else {
            p3.writeInt(0);
            return;
        }
    }
}
