package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$GameSound extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String packageName;
    private java.util.List packageNameList;
    private int type;

    static WhitelistConfigDTO$GameSound()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$GameSound.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$GameSound$a();
        return;
    }

    public WhitelistConfigDTO$GameSound()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WhitelistConfigDTO$GameSound(int p1, String p2, java.util.List p3)
    {
        this.type = p1;
        this.packageName = p2;
        this.packageNameList = p3;
        return;
    }

    public synthetic WhitelistConfigDTO$GameSound(int p2, String p3, java.util.List p4, int p5, kotlin.jvm.internal.e p6)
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

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$GameSound copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$GameSound p0, int p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.packageName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.packageNameList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.packageName;
    }

    public final java.util.List component3()
    {
        return this.packageNameList;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$GameSound copy(int p2, String p3, java.util.List p4)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$GameSound(p2, p3, p4);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final java.util.List getPackageNameList()
    {
        return this.packageNameList;
    }

    public final int getType()
    {
        return this.type;
    }

    public final boolean isPackagesEmpty()
    {
        int v0_0 = this.packageName;
        if ((v0_0 == 0) || (v0_0.length() == 0)) {
            int v0_5 = ((java.util.Collection) this.packageNameList);
            if ((v0_5 == 0) || (v0_5.isEmpty())) {
                return 1;
            }
        }
        return 0;
    }

    public final void setPackageName(String p1)
    {
        this.packageName = p1;
        return;
    }

    public final void setPackageNameList(java.util.List p1)
    {
        this.packageNameList = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.type);
        p1.writeString(this.packageName);
        p1.writeStringList(this.packageNameList);
        return;
    }
}
