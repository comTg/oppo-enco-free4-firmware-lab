package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$GameMode extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int gameMode;
    private int version;

    static WhitelistConfigDTO$GameMode()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$GameMode.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$GameMode$a();
        return;
    }

    public WhitelistConfigDTO$GameMode()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WhitelistConfigDTO$GameMode(int p1, int p2)
    {
        this.version = p1;
        this.gameMode = p2;
        return;
    }

    public synthetic WhitelistConfigDTO$GameMode(int p2, int p3, int p4, kotlin.jvm.internal.e p5)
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

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$GameMode copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$GameMode p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.version;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.gameMode;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.version;
    }

    public final int component2()
    {
        return this.gameMode;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$GameMode copy(int p2, int p3)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$GameMode(p2, p3);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getGameMode()
    {
        return this.gameMode;
    }

    public final int getVersion()
    {
        return this.version;
    }

    public final void setGameMode(int p1)
    {
        this.gameMode = p1;
        return;
    }

    public final void setVersion(int p1)
    {
        this.version = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.version);
        p1.writeInt(this.gameMode);
        return;
    }
}
