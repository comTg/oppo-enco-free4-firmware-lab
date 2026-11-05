package com.oplus.melody.model.repository.earphone;
public final class KeyFunctionInfoDTO extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int buttonAction;
    private final int deviceButton;
    private final int deviceType;
    private int function;

    static KeyFunctionInfoDTO()
    {
        com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO.CREATOR = new com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO$a();
        return;
    }

    public KeyFunctionInfoDTO(int p1, int p2, int p3, int p4)
    {
        this.deviceType = p1;
        this.deviceButton = p2;
        this.buttonAction = p3;
        this.function = p4;
        return;
    }

    public KeyFunctionInfoDTO(com.oplus.melody.btsdk.api.data.KeyFunctionInfo p4)
    {
        kotlin.jvm.internal.i.e(p4, "info");
        this(p4.getDeviceType(), p4.getDeviceButton(), p4.getButtonAction(), p4.getFunction());
        return;
    }

    public static synthetic com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO copy$default(com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO p0, int p1, int p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.deviceType;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.deviceButton;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.buttonAction;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.function;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.deviceType;
    }

    public final int component2()
    {
        return this.deviceButton;
    }

    public final int component3()
    {
        return this.buttonAction;
    }

    public final int component4()
    {
        return this.function;
    }

    public final com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO copy(int p2, int p3, int p4, int p5)
    {
        return new com.oplus.melody.model.repository.earphone.KeyFunctionInfoDTO(p2, p3, p4, p5);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getButtonAction()
    {
        return this.buttonAction;
    }

    public final int getDeviceButton()
    {
        return this.deviceButton;
    }

    public final int getDeviceType()
    {
        return this.deviceType;
    }

    public final int getFunction()
    {
        return this.function;
    }

    public final void setFunction(int p1)
    {
        this.function = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.i.e(p1, "dest");
        p1.writeInt(this.deviceType);
        p1.writeInt(this.deviceButton);
        p1.writeInt(this.buttonAction);
        p1.writeInt(this.function);
        return;
    }
}
