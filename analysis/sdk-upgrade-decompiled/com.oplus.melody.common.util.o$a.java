package com.oplus.melody.common.util;
public final class o$a extends com.oplus.melody.common.data.a {
    private String hardVersion;
    private int hashId;
    private int manufacturer;
    private byte[] pkgHash;
    private int pkgLen;
    private int pkgType;
    private int productId;
    private int sectionCount;

    public o$a()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public o$a(int p1, byte[] p2, int p3, int p4, int p5, int p6, String p7, int p8)
    {
        this.hashId = p1;
        this.pkgHash = p2;
        this.pkgLen = p3;
        this.pkgType = p4;
        this.productId = p5;
        this.manufacturer = p6;
        this.hardVersion = p7;
        this.sectionCount = p8;
        return;
    }

    public synthetic o$a(int p3, byte[] p4, int p5, int p6, int p7, int p8, String p9, int p10, int p11, kotlin.jvm.internal.e p12)
    {
        if ((p11 & 1) != 0) {
            p3 = 0;
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = 0;
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = 0;
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        int v11_2;
        if ((p11 & 128) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.oplus.melody.common.util.o$a copy$default(com.oplus.melody.common.util.o$a p0, int p1, byte[] p2, int p3, int p4, int p5, int p6, String p7, int p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.hashId;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.pkgHash;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.pkgLen;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.pkgType;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.productId;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.manufacturer;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.hardVersion;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.sectionCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final int component1()
    {
        return this.hashId;
    }

    public final byte[] component2()
    {
        return this.pkgHash;
    }

    public final int component3()
    {
        return this.pkgLen;
    }

    public final int component4()
    {
        return this.pkgType;
    }

    public final int component5()
    {
        return this.productId;
    }

    public final int component6()
    {
        return this.manufacturer;
    }

    public final String component7()
    {
        return this.hardVersion;
    }

    public final int component8()
    {
        return this.sectionCount;
    }

    public final com.oplus.melody.common.util.o$a copy(int p10, byte[] p11, int p12, int p13, int p14, int p15, String p16, int p17)
    {
        return new com.oplus.melody.common.util.o$a(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public final String getHardVersion()
    {
        return this.hardVersion;
    }

    public final int getHashId()
    {
        return this.hashId;
    }

    public final int getManufacturer()
    {
        return this.manufacturer;
    }

    public final byte[] getPkgHash()
    {
        return this.pkgHash;
    }

    public final int getPkgLen()
    {
        return this.pkgLen;
    }

    public final int getPkgType()
    {
        return this.pkgType;
    }

    public final int getProductId()
    {
        return this.productId;
    }

    public final int getSectionCount()
    {
        return this.sectionCount;
    }

    public final void setHardVersion(String p1)
    {
        this.hardVersion = p1;
        return;
    }

    public final void setHashId(int p1)
    {
        this.hashId = p1;
        return;
    }

    public final void setManufacturer(int p1)
    {
        this.manufacturer = p1;
        return;
    }

    public final void setPkgHash(byte[] p1)
    {
        this.pkgHash = p1;
        return;
    }

    public final void setPkgLen(int p1)
    {
        this.pkgLen = p1;
        return;
    }

    public final void setPkgType(int p1)
    {
        this.pkgType = p1;
        return;
    }

    public final void setProductId(int p1)
    {
        this.productId = p1;
        return;
    }

    public final void setSectionCount(int p1)
    {
        this.sectionCount = p1;
        return;
    }
}
