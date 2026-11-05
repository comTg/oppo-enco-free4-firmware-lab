package com.oplus.melody.common.util;
public final class o extends com.oplus.melody.common.data.a {
    private com.oplus.melody.common.util.o$a headerInfo;
    private int protocolVersion;
    private java.util.List sectionList;

    public o()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public o(int p1, com.oplus.melody.common.util.o$a p2, java.util.List p3)
    {
        this.protocolVersion = p1;
        this.headerInfo = p2;
        this.sectionList = p3;
        return;
    }

    public synthetic o(int p2, com.oplus.melody.common.util.o$a p3, java.util.List p4, int p5, kotlin.jvm.internal.e p6)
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

    public static synthetic com.oplus.melody.common.util.o copy$default(com.oplus.melody.common.util.o p0, int p1, com.oplus.melody.common.util.o$a p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.protocolVersion;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.headerInfo;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.sectionList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.protocolVersion;
    }

    public final com.oplus.melody.common.util.o$a component2()
    {
        return this.headerInfo;
    }

    public final java.util.List component3()
    {
        return this.sectionList;
    }

    public final com.oplus.melody.common.util.o copy(int p2, com.oplus.melody.common.util.o$a p3, java.util.List p4)
    {
        return new com.oplus.melody.common.util.o(p2, p3, p4);
    }

    public final com.oplus.melody.common.util.o$a getHeaderInfo()
    {
        return this.headerInfo;
    }

    public final int getProtocolVersion()
    {
        return this.protocolVersion;
    }

    public final java.util.List getSectionList()
    {
        return this.sectionList;
    }

    public final void setHeaderInfo(com.oplus.melody.common.util.o$a p1)
    {
        this.headerInfo = p1;
        return;
    }

    public final void setProtocolVersion(int p1)
    {
        this.protocolVersion = p1;
        return;
    }

    public final void setSectionList(java.util.List p1)
    {
        this.sectionList = p1;
        return;
    }
}
