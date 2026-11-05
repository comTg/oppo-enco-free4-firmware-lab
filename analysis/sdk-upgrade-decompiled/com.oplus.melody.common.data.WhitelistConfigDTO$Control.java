package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Control extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int action;
    private int button;
    private int defaultFunction;
    private int ear;
    private java.util.List entryStrModify;
    private int group;
    private int minSelectCount;
    private int showEar;
    private int support;

    static WhitelistConfigDTO$Control()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Control.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$Control$a();
        return;
    }

    public WhitelistConfigDTO$Control()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public WhitelistConfigDTO$Control(int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, java.util.List p9)
    {
        this.action = p1;
        this.support = p2;
        this.ear = p3;
        this.showEar = p4;
        this.minSelectCount = p5;
        this.defaultFunction = p6;
        this.button = p7;
        this.group = p8;
        this.entryStrModify = p9;
        return;
    }

    public synthetic WhitelistConfigDTO$Control(int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, java.util.List p10, int p11, kotlin.jvm.internal.e p12)
    {
        if ((p11 & 1) != 0) {
            p2 = 0;
        }
        if ((p11 & 2) != 0) {
            p3 = 0;
        }
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        if ((p11 & 8) != 0) {
            p5 = 0;
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$Control copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$Control p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, java.util.List p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.action;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.support;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.ear;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.showEar;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.minSelectCount;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.defaultFunction;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.button;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.group;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.entryStrModify;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final int component1()
    {
        return this.action;
    }

    public final int component2()
    {
        return this.support;
    }

    public final int component3()
    {
        return this.ear;
    }

    public final int component4()
    {
        return this.showEar;
    }

    public final int component5()
    {
        return this.minSelectCount;
    }

    public final int component6()
    {
        return this.defaultFunction;
    }

    public final int component7()
    {
        return this.button;
    }

    public final int component8()
    {
        return this.group;
    }

    public final java.util.List component9()
    {
        return this.entryStrModify;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Control copy(int p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, java.util.List p19)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Control(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getAction()
    {
        return this.action;
    }

    public final int getButton()
    {
        return this.button;
    }

    public final int getDefaultFunction()
    {
        return this.defaultFunction;
    }

    public final int getEar()
    {
        return this.ear;
    }

    public final java.util.List getEntryStrModify()
    {
        return this.entryStrModify;
    }

    public final int getGroup()
    {
        return this.group;
    }

    public final int getMinSelectCount()
    {
        return this.minSelectCount;
    }

    public final int getShowEar()
    {
        return this.showEar;
    }

    public final int getSupport()
    {
        return this.support;
    }

    public final void setAction(int p1)
    {
        this.action = p1;
        return;
    }

    public final void setButton(int p1)
    {
        this.button = p1;
        return;
    }

    public final void setDefaultFunction(int p1)
    {
        this.defaultFunction = p1;
        return;
    }

    public final void setEar(int p1)
    {
        this.ear = p1;
        return;
    }

    public final void setEntryStrModify(java.util.List p1)
    {
        this.entryStrModify = p1;
        return;
    }

    public final void setGroup(int p1)
    {
        this.group = p1;
        return;
    }

    public final void setMinSelectCount(int p1)
    {
        this.minSelectCount = p1;
        return;
    }

    public final void setShowEar(int p1)
    {
        this.showEar = p1;
        return;
    }

    public final void setSupport(int p1)
    {
        this.support = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.i.e(p3, "dest");
        p3.writeInt(this.action);
        p3.writeInt(this.support);
        p3.writeInt(this.ear);
        p3.writeInt(this.showEar);
        p3.writeInt(this.minSelectCount);
        p3.writeInt(this.defaultFunction);
        p3.writeInt(this.button);
        p3.writeInt(this.group);
        java.util.Iterator v0_5 = this.entryStrModify;
        if (v0_5 != null) {
            java.util.Iterator v0_7 = Aa.A.g(p3, 1, v0_5);
            while (v0_7.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$EntryStrModify) v0_7.next()).writeToParcel(p3, p4);
            }
            return;
        } else {
            p3.writeInt(0);
            return;
        }
    }
}
