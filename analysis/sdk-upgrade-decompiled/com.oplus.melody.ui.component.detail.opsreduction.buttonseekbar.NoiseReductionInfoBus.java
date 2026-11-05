package com.oplus.melody.ui.component.detail.opsreduction.buttonseekbar;
public class NoiseReductionInfoBus extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String address;
    private int title;

    static NoiseReductionInfoBus()
    {
        com.oplus.melody.ui.component.detail.opsreduction.buttonseekbar.NoiseReductionInfoBus.CREATOR = new com.oplus.melody.ui.component.detail.opsreduction.buttonseekbar.NoiseReductionInfoBus$a();
        return;
    }

    private NoiseReductionInfoBus()
    {
        return;
    }

    public synthetic NoiseReductionInfoBus(int p1)
    {
        return;
    }

    public NoiseReductionInfoBus(android.os.Parcel p2)
    {
        this.title = p2.readInt();
        this.address = p2.readString();
        return;
    }

    public static bridge synthetic void c(com.oplus.melody.ui.component.detail.opsreduction.buttonseekbar.NoiseReductionInfoBus p0, String p1)
    {
        p0.address = p1;
        return;
    }

    public static bridge synthetic void d(com.oplus.melody.ui.component.detail.opsreduction.buttonseekbar.NoiseReductionInfoBus p1)
    {
        p1.title = 0;
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getAddress()
    {
        return this.address;
    }

    public int getTitle()
    {
        return this.title;
    }

    public void setAddress(String p1)
    {
        this.address = p1;
        return;
    }

    public void setTitle(int p1)
    {
        this.title = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeInt(this.title);
        p1.writeString(this.address);
        return;
    }
}
