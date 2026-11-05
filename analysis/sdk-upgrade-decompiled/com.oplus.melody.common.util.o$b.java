package com.oplus.melody.common.util;
public final class o$b extends com.oplus.melody.common.data.a {
    private String buildTime;
    private byte[] hash;
    private byte[] hashCompress;
    private int id;
    private String name;
    private int offset;
    private int sizeCompress;
    private int sizeRaw;
    private String softVersion;

    public o$b()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public o$b(int p1, String p2, String p3, String p4, int p5, int p6, byte[] p7, int p8, byte[] p9)
    {
        this.id = p1;
        this.name = p2;
        this.softVersion = p3;
        this.buildTime = p4;
        this.sizeCompress = p5;
        this.sizeRaw = p6;
        this.hash = p7;
        this.offset = p8;
        this.hashCompress = p9;
        return;
    }

    public synthetic o$b(int p3, String p4, String p5, String p6, int p7, int p8, byte[] p9, int p10, byte[] p11, int p12, kotlin.jvm.internal.e p13)
    {
        if ((p12 & 1) != 0) {
            p3 = 0;
        }
        if ((p12 & 2) != 0) {
            p4 = 0;
        }
        if ((p12 & 4) != 0) {
            p5 = 0;
        }
        if ((p12 & 8) != 0) {
            p6 = 0;
        }
        if ((p12 & 16) != 0) {
            p7 = 0;
        }
        if ((p12 & 32) != 0) {
            p8 = 0;
        }
        if ((p12 & 64) != 0) {
            p9 = 0;
        }
        if ((p12 & 128) != 0) {
            p10 = 0;
        }
        byte[] v12_2;
        if ((p12 & 256) == 0) {
            v12_2 = p11;
        } else {
            v12_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, v12_2);
        return;
    }

    public static synthetic com.oplus.melody.common.util.o$b copy$default(com.oplus.melody.common.util.o$b p0, int p1, String p2, String p3, String p4, int p5, int p6, byte[] p7, int p8, byte[] p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.softVersion;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.buildTime;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.sizeCompress;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.sizeRaw;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.hash;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.offset;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.hashCompress;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.softVersion;
    }

    public final String component4()
    {
        return this.buildTime;
    }

    public final int component5()
    {
        return this.sizeCompress;
    }

    public final int component6()
    {
        return this.sizeRaw;
    }

    public final byte[] component7()
    {
        return this.hash;
    }

    public final int component8()
    {
        return this.offset;
    }

    public final byte[] component9()
    {
        return this.hashCompress;
    }

    public final com.oplus.melody.common.util.o$b copy(int p11, String p12, String p13, String p14, int p15, int p16, byte[] p17, int p18, byte[] p19)
    {
        return new com.oplus.melody.common.util.o$b(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public final String getBuildTime()
    {
        return this.buildTime;
    }

    public final byte[] getHash()
    {
        return this.hash;
    }

    public final byte[] getHashCompress()
    {
        return this.hashCompress;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getOffset()
    {
        return this.offset;
    }

    public final int getSizeCompress()
    {
        return this.sizeCompress;
    }

    public final int getSizeRaw()
    {
        return this.sizeRaw;
    }

    public final String getSoftVersion()
    {
        return this.softVersion;
    }

    public final void setBuildTime(String p1)
    {
        this.buildTime = p1;
        return;
    }

    public final void setHash(byte[] p1)
    {
        this.hash = p1;
        return;
    }

    public final void setHashCompress(byte[] p1)
    {
        this.hashCompress = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public final void setOffset(int p1)
    {
        this.offset = p1;
        return;
    }

    public final void setSizeCompress(int p1)
    {
        this.sizeCompress = p1;
        return;
    }

    public final void setSizeRaw(int p1)
    {
        this.sizeRaw = p1;
        return;
    }

    public final void setSoftVersion(String p1)
    {
        this.softVersion = p1;
        return;
    }
}
