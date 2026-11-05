package com.oplus.melody.model.repository.firmware;
public final class FirmwareDTO extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String mDownloadSha256;
    private int mDownloadSize;
    private String mDownloadUrl;
    private String mHardwareVersion;
    private String mName;
    private String mProductId;
    private String mProductName;
    private String mSoftwareVersion;
    private String mUpdateInfo;
    private String mVendorCode;

    static FirmwareDTO()
    {
        com.oplus.melody.model.repository.firmware.FirmwareDTO.CREATOR = new com.oplus.melody.model.repository.firmware.FirmwareDTO$a();
        return;
    }

    public FirmwareDTO()
    {
        return;
    }

    public FirmwareDTO(android.os.Parcel p2)
    {
        this.mName = p2.readString();
        this.mDownloadUrl = p2.readString();
        this.mDownloadSize = p2.readInt();
        this.mDownloadSha256 = p2.readString();
        this.mProductName = p2.readString();
        this.mProductId = p2.readString();
        this.mUpdateInfo = p2.readString();
        this.mSoftwareVersion = p2.readString();
        this.mHardwareVersion = p2.readString();
        this.mVendorCode = p2.readString();
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getDownloadSha256()
    {
        return this.mDownloadSha256;
    }

    public int getDownloadSize()
    {
        return this.mDownloadSize;
    }

    public String getDownloadUrl()
    {
        return this.mDownloadUrl;
    }

    public String getHardwareVersion()
    {
        return this.mHardwareVersion;
    }

    public String getName()
    {
        return this.mName;
    }

    public String getProductId()
    {
        return this.mProductId;
    }

    public String getProductName()
    {
        return this.mProductName;
    }

    public String getSoftwareVersion()
    {
        return this.mSoftwareVersion;
    }

    public String getUpdateInfo()
    {
        return this.mUpdateInfo;
    }

    public String getVendorCode()
    {
        return this.mVendorCode;
    }

    public void setDownloadSha256(String p1)
    {
        this.mDownloadSha256 = p1;
        return;
    }

    public void setDownloadSize(int p1)
    {
        this.mDownloadSize = p1;
        return;
    }

    public void setDownloadUrl(String p1)
    {
        this.mDownloadUrl = p1;
        return;
    }

    public void setHardwareVersion(String p1)
    {
        this.mHardwareVersion = p1;
        return;
    }

    public void setName(String p1)
    {
        this.mName = p1;
        return;
    }

    public void setProductId(String p1)
    {
        this.mProductId = p1;
        return;
    }

    public void setProductName(String p1)
    {
        this.mProductName = p1;
        return;
    }

    public void setSoftwareVersion(String p1)
    {
        this.mSoftwareVersion = p1;
        return;
    }

    public void setUpdateInfo(String p1)
    {
        this.mUpdateInfo = p1;
        return;
    }

    public void setVendorCode(String p1)
    {
        this.mVendorCode = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.mName);
        p1.writeString(this.mDownloadUrl);
        p1.writeInt(this.mDownloadSize);
        p1.writeString(this.mDownloadSha256);
        p1.writeString(this.mProductName);
        p1.writeString(this.mProductId);
        p1.writeString(this.mUpdateInfo);
        p1.writeString(this.mSoftwareVersion);
        p1.writeString(this.mHardwareVersion);
        p1.writeString(this.mVendorCode);
        return;
    }
}
