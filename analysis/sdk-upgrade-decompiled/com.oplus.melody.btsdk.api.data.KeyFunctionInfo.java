package com.oplus.melody.btsdk.api.data;
public class KeyFunctionInfo extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final int LENGTH_KEY_FUNCTION_ITEM = 4;
    private static final int OFFSET_BUTTON = 1;
    private static final int OFFSET_BUTTON_ACTION = 2;
    private static final int OFFSET_DEVICE_TYPE = 0;
    private static final int OFFSET_FUNCTION = 3;
    private static final String TAG = "KeyFunctionInfo";
    private int mButton;
    private int mButtonAction;
    private int mDeviceType;
    private int mFunction;

    static KeyFunctionInfo()
    {
        com.oplus.melody.btsdk.api.data.KeyFunctionInfo.CREATOR = new com.oplus.melody.btsdk.api.data.KeyFunctionInfo$a();
        return;
    }

    public KeyFunctionInfo(int p1, int p2, int p3, int p4)
    {
        this.mDeviceType = p1;
        this.mButton = p2;
        this.mButtonAction = p3;
        this.mFunction = p4;
        return;
    }

    public KeyFunctionInfo(int p2, byte[] p3)
    {
        this.mDeviceType = p3[p2];
        this.mButton = p3[(p2 + 1)];
        this.mButtonAction = p3[(p2 + 2)];
        this.mFunction = p3[(p2 + 3)];
        return;
    }

    public KeyFunctionInfo(android.os.Parcel p2)
    {
        this.mDeviceType = p2.readInt();
        this.mButton = p2.readInt();
        this.mButtonAction = p2.readInt();
        this.mFunction = p2.readInt();
        return;
    }

    public byte[] convertToData()
    {
        byte v1_1 = ((byte) this.mButton);
        byte v2_1 = ((byte) this.mButtonAction);
        byte v3_1 = ((byte) this.mFunction);
        byte[] v4_1 = new byte[4];
        v4_1[0] = ((byte) this.mDeviceType);
        v4_1[1] = v1_1;
        v4_1[2] = v2_1;
        v4_1[3] = v3_1;
        return v4_1;
    }

    public boolean copyIntoData(byte[] p3, int p4)
    {
        if ((p4 + 4) <= p3.length) {
            p3[p4] = ((byte) this.mDeviceType);
            p3[(p4 + 1)] = ((byte) this.mButton);
            p3[(p4 + 2)] = ((byte) this.mButtonAction);
            p3[(p4 + 3)] = ((byte) this.mFunction);
            return 1;
        } else {
            V9.T.i(Va.b.l(p4, "The length of data is not valid. offset = ", ", len = "), p3.length, "KeyFunctionInfo");
            return 0;
        }
    }

    public int describeContents()
    {
        return 0;
    }

    public int getButtonAction()
    {
        return this.mButtonAction;
    }

    public int getDeviceButton()
    {
        return this.mButton;
    }

    public int getDeviceType()
    {
        return this.mDeviceType;
    }

    public int getFunction()
    {
        return this.mFunction;
    }

    public void setFunction(int p1)
    {
        this.mFunction = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeInt(this.mDeviceType);
        p1.writeInt(this.mButton);
        p1.writeInt(this.mButtonAction);
        p1.writeInt(this.mFunction);
        return;
    }
}
