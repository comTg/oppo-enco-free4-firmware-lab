package com.oplus.melody.btsdk.api.data;

import V9.T;
import Va.b;
import Z4.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.melody.common.util.u;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class TriangleInfo extends com.oplus.melody.common.data.a implements Parcelable {
    public static final Parcelable.Creator<TriangleInfo> CREATOR = new a();
    public static final int NO_REPLY = -1;
    public static final String TAG = "TriangleInfo";

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public static final int f18455V1 = 1;
    public static final int V2 = 2;
    private int mCapability;
    private int mIsAnotherDeviceAutoSwitchLinkOpen;
    private int mIsConnectedByRelativeDeviceForUseOperateState;
    private int mIsEarphoneA2dpIdleState;
    private int mIsEarphoneHfpIdleState;
    private boolean mIsEarphoneStatusReply;
    private boolean mIsRelativeDeviceNameReply;
    private int mIsSetPhoneNoActiveCommandState;
    private String mRelativeDeviceName;
    private int mRelativeDeviceNameLength;
    private int mVersion;
    private int mWear;

    public class a implements Parcelable.Creator<TriangleInfo> {
        @Override // android.os.Parcelable.Creator
        public final TriangleInfo createFromParcel(Parcel parcel) {
            return new TriangleInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final TriangleInfo[] newArray(int i10) {
            return new TriangleInfo[i10];
        }
    }

    public TriangleInfo() {
        this.mCapability = -1;
        this.mVersion = -1;
        this.mWear = -1;
        this.mIsSetPhoneNoActiveCommandState = -1;
        this.mIsConnectedByRelativeDeviceForUseOperateState = -1;
        this.mIsEarphoneStatusReply = false;
        this.mIsEarphoneHfpIdleState = -1;
        this.mIsEarphoneA2dpIdleState = -1;
        this.mIsAnotherDeviceAutoSwitchLinkOpen = -1;
        this.mIsRelativeDeviceNameReply = false;
        this.mRelativeDeviceNameLength = 0;
        this.mRelativeDeviceName = null;
    }

    public TriangleInfo copyFrom(TriangleInfo triangleInfo) {
        int i10 = triangleInfo.mCapability;
        if (i10 != -1) {
            this.mCapability = i10;
        }
        int i11 = triangleInfo.mVersion;
        if (i11 != -1) {
            this.mVersion = i11;
        }
        int i12 = triangleInfo.mWear;
        if (i12 != -1) {
            this.mWear = i12;
        }
        boolean z6 = triangleInfo.mIsEarphoneStatusReply;
        this.mIsEarphoneStatusReply = z6;
        if (z6) {
            this.mIsSetPhoneNoActiveCommandState = triangleInfo.mIsSetPhoneNoActiveCommandState;
            this.mIsConnectedByRelativeDeviceForUseOperateState = triangleInfo.mIsConnectedByRelativeDeviceForUseOperateState;
            this.mIsEarphoneHfpIdleState = triangleInfo.mIsEarphoneHfpIdleState;
            this.mIsEarphoneA2dpIdleState = triangleInfo.mIsEarphoneA2dpIdleState;
            this.mIsAnotherDeviceAutoSwitchLinkOpen = triangleInfo.mIsAnotherDeviceAutoSwitchLinkOpen;
        }
        boolean z10 = triangleInfo.mIsRelativeDeviceNameReply;
        this.mIsRelativeDeviceNameReply = z10;
        if (z10 || z6) {
            this.mRelativeDeviceName = triangleInfo.mRelativeDeviceName;
        }
        TriangleInfo triangleInfo2 = new TriangleInfo();
        triangleInfo2.mCapability = this.mCapability;
        triangleInfo2.mVersion = this.mVersion;
        triangleInfo2.mWear = this.mWear;
        triangleInfo2.mIsEarphoneStatusReply = this.mIsEarphoneStatusReply;
        triangleInfo2.mIsConnectedByRelativeDeviceForUseOperateState = this.mIsConnectedByRelativeDeviceForUseOperateState;
        triangleInfo2.mIsSetPhoneNoActiveCommandState = this.mIsSetPhoneNoActiveCommandState;
        triangleInfo2.mIsEarphoneHfpIdleState = this.mIsEarphoneHfpIdleState;
        triangleInfo2.mIsEarphoneA2dpIdleState = this.mIsEarphoneA2dpIdleState;
        triangleInfo2.mIsAnotherDeviceAutoSwitchLinkOpen = this.mIsAnotherDeviceAutoSwitchLinkOpen;
        triangleInfo2.mIsRelativeDeviceNameReply = this.mIsRelativeDeviceNameReply;
        triangleInfo2.mRelativeDeviceName = this.mRelativeDeviceName;
        return triangleInfo2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCapability() {
        return this.mCapability;
    }

    public String getRelativeDeviceName() {
        return this.mRelativeDeviceName;
    }

    public int getRelativeDeviceNameLength() {
        return this.mRelativeDeviceNameLength;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public int getWear() {
        return this.mWear;
    }

    public int isAnotherDeviceAutoSwitchLinkOpenState() {
        return this.mIsAnotherDeviceAutoSwitchLinkOpen;
    }

    public int isConnectedByRelativeDeviceForUseOperateState() {
        return this.mIsConnectedByRelativeDeviceForUseOperateState;
    }

    public int isEarphoneA2dpIdleState() {
        return this.mIsEarphoneA2dpIdleState;
    }

    public int isEarphoneHfpIdleState() {
        return this.mIsEarphoneHfpIdleState;
    }

    public boolean isEarphoneStatusReply() {
        return this.mIsEarphoneStatusReply;
    }

    public boolean isRelativeDeviceNameReply() {
        return this.mIsRelativeDeviceNameReply;
    }

    public int isSetPhoneNoActiveCommandState() {
        return this.mIsSetPhoneNoActiveCommandState;
    }

    public void setAnotherDeviceAutoSwitchLinkOpenState(int i10) {
        this.mIsAnotherDeviceAutoSwitchLinkOpen = i10;
    }

    public void setCapability(int i10) {
        this.mCapability = i10;
    }

    public void setConnectedByRelativeDeviceForUseOperateState(int i10) {
        this.mIsConnectedByRelativeDeviceForUseOperateState = i10;
    }

    public void setEarphoneA2dpIdleState(int i10) {
        this.mIsEarphoneA2dpIdleState = i10;
    }

    public void setEarphoneHfpIdleState(int i10) {
        this.mIsEarphoneHfpIdleState = i10;
    }

    public void setEarphoneStatusReply(boolean z6) {
        this.mIsEarphoneStatusReply = z6;
    }

    public void setPhoneNoActiveCommandState(int i10) {
        this.mIsSetPhoneNoActiveCommandState = i10;
    }

    public void setRelativeDeviceName(String str) {
        this.mRelativeDeviceName = str;
    }

    public void setRelativeDeviceNameLength(int i10) {
        this.mRelativeDeviceNameLength = i10;
    }

    public void setRelativeDeviceNameReply(boolean z6) {
        this.mIsRelativeDeviceNameReply = z6;
    }

    public void setVersion(int i10) {
        this.mVersion = i10;
    }

    public void setWear(int i10) {
        this.mWear = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mCapability);
        parcel.writeInt(this.mVersion);
        parcel.writeInt(this.mWear);
        parcel.writeByte(this.mIsEarphoneStatusReply ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mIsConnectedByRelativeDeviceForUseOperateState);
        parcel.writeInt(this.mIsSetPhoneNoActiveCommandState);
        parcel.writeInt(this.mIsEarphoneHfpIdleState);
        parcel.writeInt(this.mIsEarphoneA2dpIdleState);
        parcel.writeInt(this.mIsAnotherDeviceAutoSwitchLinkOpen);
        parcel.writeByte(this.mIsRelativeDeviceNameReply ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mRelativeDeviceName);
    }

    public TriangleInfo(int i10, byte[] bArr) {
        this.mCapability = -1;
        this.mVersion = -1;
        this.mWear = -1;
        this.mIsSetPhoneNoActiveCommandState = -1;
        this.mIsConnectedByRelativeDeviceForUseOperateState = -1;
        this.mIsEarphoneStatusReply = false;
        this.mIsEarphoneHfpIdleState = -1;
        this.mIsEarphoneA2dpIdleState = -1;
        this.mIsAnotherDeviceAutoSwitchLinkOpen = -1;
        this.mIsRelativeDeviceNameReply = false;
        this.mRelativeDeviceNameLength = 0;
        this.mRelativeDeviceName = null;
        if (i10 >= bArr.length) {
            T.i(b.l(i10, "TriangleInfo offset not vaild, offset = ", ", data.length"), bArr.length, TAG);
            return;
        }
        u.a aVar = I8.a.f1526a;
        if (u.l()) {
            StringBuilder sbL = b.l(i10, "TriangleInfo  offset = ", ", data = ");
            sbL.append(Zb.a.g(bArr));
            I8.a.a(TAG, sbL.toString());
        }
        int iN = e.n(bArr, i10, 2, true);
        boolean z6 = (iN & 1) != 0;
        boolean z10 = (iN & 2) != 0;
        boolean z11 = (iN & 4) != 0;
        boolean z12 = (iN & 8) != 0;
        boolean z13 = (iN & 16) != 0;
        if (u.l()) {
            I8.a.a(TAG, "TriangleInfo isReplyCapability = " + z6 + ", isReplyVersion = " + z10 + ", isReplyWear = " + z11 + ", isReplyStatus = " + z12 + ", isReplyRelativeDeviceName = " + z13);
        }
        int i11 = i10 + 2;
        if (i11 >= bArr.length) {
            StringBuilder sbL2 = b.l(i11, "TriangleInfo offset not vaild, offset = ", ", data = ");
            sbL2.append(Zb.a.g(bArr));
            I8.a.f(TAG, sbL2.toString());
            return;
        }
        if (z6) {
            setCapability(e.n(bArr, i11, 1, true));
            i11 = i10 + 3;
        }
        if (z10) {
            if (i11 >= bArr.length) {
                StringBuilder sbL3 = b.l(i11, "TriangleInfo offset not vaild when parse version, offset = ", ", data = ");
                sbL3.append(Zb.a.g(bArr));
                I8.a.f(TAG, sbL3.toString());
                return;
            }
            setVersion(e.n(bArr, i11, 1, true));
            i11++;
        }
        if (z11) {
            if (i11 >= bArr.length) {
                StringBuilder sbL4 = b.l(i11, "TriangleInfo offset not vaild when parse wear, offset = ", ", data = ");
                sbL4.append(Zb.a.g(bArr));
                I8.a.f(TAG, sbL4.toString());
                return;
            }
            setWear(e.n(bArr, i11, 1, true));
            i11++;
        }
        if (z12) {
            if (i11 >= bArr.length) {
                StringBuilder sbL5 = b.l(i11, "TriangleInfo offset not vaild when parse status, offset = ", ", data = ");
                sbL5.append(Zb.a.g(bArr));
                I8.a.f(TAG, sbL5.toString());
                return;
            }
            int iN2 = e.n(bArr, i11, 1, true);
            setEarphoneStatusReply(true);
            setPhoneNoActiveCommandState((iN2 & 1) == 0 ? 0 : 1);
            setConnectedByRelativeDeviceForUseOperateState((iN2 & 2) != 0 ? 1 : 0);
            setEarphoneHfpIdleState((iN2 & 4) != 0 ? 0 : 1);
            setEarphoneA2dpIdleState((iN2 & 8) != 0 ? 0 : 1);
            setAnotherDeviceAutoSwitchLinkOpenState((iN2 & 16) != 0 ? 0 : 1);
            i11++;
        } else {
            setEarphoneStatusReply(false);
        }
        if (z13) {
            if (i11 >= bArr.length) {
                StringBuilder sbL6 = b.l(i11, "TriangleInfo offset not vaild when parse namelength, offset = ", ", data = ");
                sbL6.append(Zb.a.g(bArr));
                I8.a.f(TAG, sbL6.toString());
                return;
            }
            setRelativeDeviceNameReply(true);
            setRelativeDeviceNameLength(e.n(bArr, i11, 1, true));
            int i12 = i11 + 1;
            if (getRelativeDeviceNameLength() > 0) {
                if (i12 >= bArr.length) {
                    StringBuilder sbL7 = b.l(i12, "TriangleInfo offset not vaild when parse name, offset = ", ", data = ");
                    sbL7.append(Zb.a.g(bArr));
                    I8.a.f(TAG, sbL7.toString());
                    return;
                }
                int relativeDeviceNameLength = getRelativeDeviceNameLength();
                byte[] bArr2 = new byte[relativeDeviceNameLength];
                try {
                    System.arraycopy(bArr, i12, bArr2, 0, relativeDeviceNameLength);
                    setRelativeDeviceName(new String(bArr2, Charset.defaultCharset()));
                    return;
                } catch (Exception e5) {
                    StringBuilder sbL8 = b.l(relativeDeviceNameLength, "TriangleInfo nameBytes.length = ", ", data = ");
                    sbL8.append(Zb.a.g(bArr));
                    sbL8.append(", e = ");
                    sbL8.append(e5.getMessage());
                    I8.a.f(TAG, sbL8.toString());
                    return;
                }
            }
            I8.a.l(TAG, "TriangleInfo nameLength error, nameLength = " + getRelativeDeviceNameLength() + ", data = " + Zb.a.g(bArr));
            return;
        }
        if (z12 && isSetPhoneNoActiveCommandState() == 1) {
            setRelativeDeviceName(null);
        }
    }

    public TriangleInfo(Parcel parcel) {
        this.mCapability = -1;
        this.mVersion = -1;
        this.mWear = -1;
        this.mIsSetPhoneNoActiveCommandState = -1;
        this.mIsConnectedByRelativeDeviceForUseOperateState = -1;
        this.mIsEarphoneStatusReply = false;
        this.mIsEarphoneHfpIdleState = -1;
        this.mIsEarphoneA2dpIdleState = -1;
        this.mIsAnotherDeviceAutoSwitchLinkOpen = -1;
        this.mIsRelativeDeviceNameReply = false;
        this.mRelativeDeviceNameLength = 0;
        this.mRelativeDeviceName = null;
        this.mCapability = parcel.readInt();
        this.mVersion = parcel.readInt();
        this.mWear = parcel.readInt();
        this.mIsEarphoneStatusReply = parcel.readByte() != 0;
        this.mIsConnectedByRelativeDeviceForUseOperateState = parcel.readInt();
        this.mIsSetPhoneNoActiveCommandState = parcel.readInt();
        this.mIsEarphoneHfpIdleState = parcel.readInt();
        this.mIsEarphoneA2dpIdleState = parcel.readInt();
        this.mIsAnotherDeviceAutoSwitchLinkOpen = parcel.readInt();
        this.mIsRelativeDeviceNameReply = parcel.readByte() != 0;
        this.mRelativeDeviceName = parcel.readString();
    }
}
