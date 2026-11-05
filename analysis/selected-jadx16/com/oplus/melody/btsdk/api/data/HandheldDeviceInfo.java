package com.oplus.melody.btsdk.api.data;

import R7.f;
import V9.T;
import Va.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.oplus.melody.common.util.u;
import p023b8.c;

/* JADX INFO: loaded from: classes.dex */
public class HandheldDeviceInfo extends com.oplus.melody.common.data.a implements Parcelable {
    public static final int ADDRESS_LENGTH = 6;
    public static final Parcelable.Creator<HandheldDeviceInfo> CREATOR = new a();
    public static final int HIGH_LEVEL_DEVICE = 2;
    public static final int LOW_LEVEL_DEVICE = 1;
    public static final String TAG = "HandheldDeviceInfo";
    private long mCreateTime;
    private String mEarphoneAddress;
    private String mHandheldAddress;
    private boolean mHasLowLevelDevice;
    private boolean mIsAutoMode;
    private boolean mIsHighLevel;

    public class a implements Parcelable.Creator<HandheldDeviceInfo> {
        @Override // android.os.Parcelable.Creator
        public final HandheldDeviceInfo createFromParcel(Parcel parcel) {
            return new HandheldDeviceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final HandheldDeviceInfo[] newArray(int i10) {
            return new HandheldDeviceInfo[i10];
        }
    }

    public HandheldDeviceInfo() {
        this.mIsHighLevel = false;
        this.mIsAutoMode = false;
        this.mEarphoneAddress = null;
        this.mHandheldAddress = null;
        this.mCreateTime = 0L;
        this.mHasLowLevelDevice = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$parseData$0() {
        return "parseData mIsAutoMode = " + this.mIsAutoMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$parseData$1() {
        return "parseData mHasLowLevelDevice = " + this.mHasLowLevelDevice;
    }

    private String parseAddress(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        String strG = Zb.a.g(bArr);
        if (TextUtils.isEmpty(strG)) {
            I8.a.f(TAG, "parseAddress hexStr is empty!");
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (strG.length() % 2 != 0) {
            I8.a.f(TAG, "parseAddress hexStr.length() is odd num!, hexStr.length() = " + strG.length());
            return null;
        }
        int length = strG.length() / 2;
        for (int i10 = 0; i10 < length; i10++) {
            if (sb2.length() != 0) {
                sb2.append(":");
            }
            sb2.append(strG.substring(((length - 1) - i10) * 2, (length - i10) * 2));
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateTime() {
        return this.mCreateTime;
    }

    public String getEarphoneAddress() {
        return this.mEarphoneAddress;
    }

    public String getHandheldAddress() {
        return this.mHandheldAddress;
    }

    public boolean hasLowLevelDevice() {
        return this.mHasLowLevelDevice;
    }

    public boolean isAutoMode() {
        return this.mIsAutoMode;
    }

    public boolean isHighLevel() {
        return this.mIsHighLevel;
    }

    public void parseData(String str, int i10, byte[] bArr, boolean z6) {
        if (i10 >= bArr.length) {
            T.i(b.l(i10, "parseData offset not valid, offset = ", ", data.length"), bArr.length, TAG);
            return;
        }
        this.mEarphoneAddress = str;
        this.mCreateTime = SystemClock.elapsedRealtime();
        this.mIsHighLevel = z6;
        u.a aVar = I8.a.f1526a;
        if (u.l()) {
            I8.a.a(TAG, "parseData data = " + Zb.a.g(bArr) + ", offset = " + i10);
        }
        if (this.mIsHighLevel) {
            this.mIsAutoMode = bArr[i10] == 0;
            int i11 = 1 + i10;
            I8.a.c(TAG, new f(this, 19));
            if (this.mIsAutoMode) {
                return;
            }
            if (i10 + 6 >= bArr.length) {
                T.i(b.l(i11, "parseData high parse address, offset not valid, offset = ", ", data.length"), bArr.length, TAG);
                return;
            }
            byte[] bArr2 = new byte[6];
            try {
                System.arraycopy(bArr, i11, bArr2, 0, 6);
                this.mHandheldAddress = parseAddress(bArr2);
                I8.a.e(TAG, "parseData high mHandheldAddress = " + this.mHandheldAddress);
                return;
            } catch (Exception e5) {
                I8.a.f(TAG, "parseData high parse address data = " + Zb.a.g(bArr) + ", e = " + e5.getMessage());
                return;
            }
        }
        this.mHasLowLevelDevice = bArr[i10] != 0;
        int i12 = 1 + i10;
        I8.a.c(TAG, new R7.b(this, 18));
        if (this.mHasLowLevelDevice) {
            if (i10 + 6 >= bArr.length) {
                T.i(b.l(i12, "parseData low parse address, offset not valid, offset = ", ", data.length"), bArr.length, TAG);
                return;
            }
            byte[] bArr3 = new byte[6];
            try {
                System.arraycopy(bArr, i12, bArr3, 0, 6);
                this.mHandheldAddress = parseAddress(bArr3);
                I8.a.e(TAG, "parseData heldDeviceAddressBytes mHandheldAddress = " + this.mHandheldAddress);
            } catch (Exception e10) {
                I8.a.f(TAG, "parseData low parse address data = " + Zb.a.g(bArr) + ", e = " + e10.getMessage());
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mIsHighLevel ? 1 : 0);
        parcel.writeInt(this.mIsAutoMode ? 1 : 0);
        parcel.writeInt(this.mHasLowLevelDevice ? 1 : 0);
        parcel.writeString(this.mHandheldAddress);
        parcel.writeString(this.mEarphoneAddress);
        parcel.writeLong(this.mCreateTime);
    }

    public HandheldDeviceInfo(String str, int i10, byte[] bArr) {
        boolean z6 = false;
        this.mIsHighLevel = false;
        this.mIsAutoMode = false;
        this.mEarphoneAddress = null;
        this.mHandheldAddress = null;
        this.mCreateTime = 0L;
        this.mHasLowLevelDevice = false;
        if (i10 >= bArr.length) {
            T.i(b.l(i10, "HandheldDeviceInfo offset not valid, offset = ", ", data.length"), bArr.length, TAG);
            return;
        }
        byte b3 = bArr[i10];
        int i11 = i10 + 1;
        if (b3 != 1) {
            if (b3 != 2) {
                c.l(b3, "HandheldDeviceInfo level not valid, level = ", TAG);
                return;
            }
            z6 = true;
        }
        parseData(str, i11, bArr, z6);
    }

    public HandheldDeviceInfo(String str, int i10, byte[] bArr, boolean z6) {
        this.mIsHighLevel = false;
        this.mIsAutoMode = false;
        this.mEarphoneAddress = null;
        this.mHandheldAddress = null;
        this.mCreateTime = 0L;
        this.mHasLowLevelDevice = false;
        parseData(str, i10, bArr, z6);
    }

    public HandheldDeviceInfo(Parcel parcel) {
        this.mIsHighLevel = false;
        this.mIsAutoMode = false;
        this.mEarphoneAddress = null;
        this.mHandheldAddress = null;
        this.mCreateTime = 0L;
        this.mHasLowLevelDevice = false;
        this.mIsHighLevel = parcel.readInt() == 1;
        this.mIsAutoMode = parcel.readInt() == 1;
        this.mHasLowLevelDevice = parcel.readInt() == 1;
        this.mHandheldAddress = parcel.readString();
        this.mEarphoneAddress = parcel.readString();
        this.mCreateTime = parcel.readLong();
    }
}
