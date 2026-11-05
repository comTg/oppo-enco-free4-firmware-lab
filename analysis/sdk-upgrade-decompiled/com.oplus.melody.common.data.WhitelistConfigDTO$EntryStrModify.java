package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$EntryStrModify extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int categoryVersion;
    private int summaryVersion;
    private int targetFunction;

    static WhitelistConfigDTO$EntryStrModify()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify$a();
        return;
    }

    public WhitelistConfigDTO$EntryStrModify()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WhitelistConfigDTO$EntryStrModify(int p1, int p2, int p3)
    {
        this.targetFunction = p1;
        this.summaryVersion = p2;
        this.categoryVersion = p3;
        return;
    }

    public synthetic WhitelistConfigDTO$EntryStrModify(int p2, int p3, int p4, int p5, kotlin.jvm.internal.e p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.targetFunction;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.summaryVersion;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.categoryVersion;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.targetFunction;
    }

    public final int component2()
    {
        return this.summaryVersion;
    }

    public final int component3()
    {
        return this.categoryVersion;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify copy(int p2, int p3, int p4)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify(p2, p3, p4);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getCategoryVersion()
    {
        return this.categoryVersion;
    }

    public final int getSummaryVersion()
    {
        return this.summaryVersion;
    }

    public final int getTargetFunction()
    {
        return this.targetFunction;
    }

    public final void setCategoryVersion(int p1)
    {
        this.categoryVersion = p1;
        return;
    }

    public final void setSummaryVersion(int p1)
    {
        this.summaryVersion = p1;
        return;
    }

    public final void setTargetFunction(int p1)
    {
        this.targetFunction = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.targetFunction);
        p1.writeInt(this.summaryVersion);
        p1.writeInt(this.categoryVersion);
        return;
    }
}
