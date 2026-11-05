package com.oplus.melody.btsdk.api.data;
public class NoiseReductionInfo extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    private static final String TAG = "NoiseReductionInfo";
    private int mAction;
    private int mType;
    private int mValue;

    static NoiseReductionInfo()
    {
        com.oplus.melody.btsdk.api.data.NoiseReductionInfo.CREATOR = new com.oplus.melody.btsdk.api.data.NoiseReductionInfo$a();
        return;
    }

    public NoiseReductionInfo()
    {
        return;
    }

    public NoiseReductionInfo(int p3, byte[] p4)
    {
        int v0_0 = (p3 + 1);
        this.mAction = p4[p3];
        int v3_2 = (p3 + 2);
        this.mType = p4[v0_0];
        if (v3_2 < p4.length) {
            this.mValue = Z4.e.n(p4, v3_2, Math.min(4, (p4.length - v3_2)), 1);
        }
        return;
    }

    public NoiseReductionInfo(android.os.Parcel p2)
    {
        this.mAction = p2.readInt();
        this.mType = p2.readInt();
        this.mValue = p2.readInt();
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public int getAction()
    {
        return this.mAction;
    }

    public byte[] getData()
    {
        int v3 = 4;
        while (v3 > 1) {
            if (((255 << ((v3 - 1) * 8)) & this.mValue) == 0) {
                v3--;
            }
            int v2_0 = (v3 + 2);
            byte[] v4_1 = new byte[v2_0];
            v4_1[0] = ((byte) this.mAction);
            v4_1[1] = ((byte) this.mType);
            Z4.e.g(this.mValue, 2, v3, v4_1);
            if (com.oplus.melody.common.util.u.l()) {
                String v0_3 = new StringBuilder("getData type=");
                v0_3.append(this.mType);
                v0_3.append(" dataLength=");
                v0_3.append(v2_0);
                I8.a.a("NoiseReductionInfo", v0_3.toString());
            }
            return v4_1;
        }
        v3 = 1;
    }

    public int getType()
    {
        return this.mType;
    }

    public int getValue()
    {
        return this.mValue;
    }

    public void setAction(int p1)
    {
        this.mAction = p1;
        return;
    }

    public void setType(int p1)
    {
        this.mType = p1;
        return;
    }

    public void setValue(int p1)
    {
        this.mValue = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeInt(this.mAction);
        p1.writeInt(this.mType);
        p1.writeInt(this.mValue);
        return;
    }
}
