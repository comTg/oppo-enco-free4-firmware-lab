package com.oplus.melody.btsdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.melody.common.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlinx.parcelize.Parcelize;

/* JADX INFO: compiled from: MultiConnectInformationElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00014BC\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0010JZ\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010+R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b\t\u0010\u001c\"\u0004\b-\u0010.R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b\n\u0010\u001c\"\u0004\b/\u0010.R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010,\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b0\u0010.R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010(\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u0010+¨\u00065"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/MultiConnectInformationElement;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "", "address", "deviceName", "", "connectionState", "", "isCurrentDevice", "isMainAudioDevice", "isAudioActive", "deviceType", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZZI)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Lsd/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;IZZZI)Lcom/oplus/melody/btsdk/api/data/MultiConnectInformationElement;", "Ljava/lang/String;", "getAddress", "setAddress", "(Ljava/lang/String;)V", "getDeviceName", "setDeviceName", "I", "getConnectionState", "setConnectionState", "(I)V", "Z", "setCurrentDevice", "(Z)V", "setMainAudioDevice", "setAudioActive", "getDeviceType", "setDeviceType", "Companion", "a", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiConnectInformationElement extends a implements Parcelable {
    public static final int LENGTH_ADDRESS = 6;
    public static final int LENGTH_FLAG = 1;
    public static final int LENGTH_LENGTH = 1;
    public static final int LENGTH_NAME_LENGTH = 1;
    public static final int LENGTH_STATE = 1;
    private String address;
    private int connectionState;
    private String deviceName;
    private int deviceType;
    private boolean isAudioActive;
    private boolean isCurrentDevice;
    private boolean isMainAudioDevice;
    public static final Parcelable.Creator<MultiConnectInformationElement> CREATOR = new b();

    /* JADX INFO: compiled from: MultiConnectInformationElement.kt */
    public static final class b implements Parcelable.Creator<MultiConnectInformationElement> {
        @Override // android.os.Parcelable.Creator
        public final MultiConnectInformationElement createFromParcel(Parcel parcel) {
            i.e(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i10 = parcel.readInt();
            boolean z6 = false;
            boolean z10 = true;
            if (parcel.readInt() != 0) {
                z6 = true;
            }
            if (parcel.readInt() == 0) {
                z10 = z6;
            }
            return new MultiConnectInformationElement(string, string2, i10, z6, z10, parcel.readInt() != 0, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final MultiConnectInformationElement[] newArray(int i10) {
            return new MultiConnectInformationElement[i10];
        }
    }

    public MultiConnectInformationElement(String str, String str2, int i10, boolean z6, boolean z10, boolean z11, int i11) {
        this.address = str;
        this.deviceName = str2;
        this.connectionState = i10;
        this.isCurrentDevice = z6;
        this.isMainAudioDevice = z10;
        this.isAudioActive = z11;
        this.deviceType = i11;
    }

    public static /* synthetic */ MultiConnectInformationElement copy$default(MultiConnectInformationElement multiConnectInformationElement, String str, String str2, int i10, boolean z6, boolean z10, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = multiConnectInformationElement.address;
        }
        if ((i12 & 2) != 0) {
            str2 = multiConnectInformationElement.deviceName;
        }
        if ((i12 & 4) != 0) {
            i10 = multiConnectInformationElement.connectionState;
        }
        if ((i12 & 8) != 0) {
            z6 = multiConnectInformationElement.isCurrentDevice;
        }
        if ((i12 & 16) != 0) {
            z10 = multiConnectInformationElement.isMainAudioDevice;
        }
        if ((i12 & 32) != 0) {
            z11 = multiConnectInformationElement.isAudioActive;
        }
        if ((i12 & 64) != 0) {
            i11 = multiConnectInformationElement.deviceType;
        }
        boolean z12 = z11;
        int i13 = i11;
        boolean z13 = z10;
        int i14 = i10;
        return multiConnectInformationElement.copy(str, str2, i14, z6, z13, z12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getConnectionState() {
        return this.connectionState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCurrentDevice() {
        return this.isCurrentDevice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsMainAudioDevice() {
        return this.isMainAudioDevice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAudioActive() {
        return this.isAudioActive;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDeviceType() {
        return this.deviceType;
    }

    public final MultiConnectInformationElement copy(String address, String deviceName, int connectionState, boolean isCurrentDevice, boolean isMainAudioDevice, boolean isAudioActive, int deviceType) {
        return new MultiConnectInformationElement(address, deviceName, connectionState, isCurrentDevice, isMainAudioDevice, isAudioActive, deviceType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getAddress() {
        return this.address;
    }

    public final int getConnectionState() {
        return this.connectionState;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final int getDeviceType() {
        return this.deviceType;
    }

    public final boolean isAudioActive() {
        return this.isAudioActive;
    }

    public final boolean isCurrentDevice() {
        return this.isCurrentDevice;
    }

    public final boolean isMainAudioDevice() {
        return this.isMainAudioDevice;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setAudioActive(boolean z6) {
        this.isAudioActive = z6;
    }

    public final void setConnectionState(int i10) {
        this.connectionState = i10;
    }

    public final void setCurrentDevice(boolean z6) {
        this.isCurrentDevice = z6;
    }

    public final void setDeviceName(String str) {
        this.deviceName = str;
    }

    public final void setDeviceType(int i10) {
        this.deviceType = i10;
    }

    public final void setMainAudioDevice(boolean z6) {
        this.isMainAudioDevice = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.address);
        dest.writeString(this.deviceName);
        dest.writeInt(this.connectionState);
        dest.writeInt(this.isCurrentDevice ? 1 : 0);
        dest.writeInt(this.isMainAudioDevice ? 1 : 0);
        dest.writeInt(this.isAudioActive ? 1 : 0);
        dest.writeInt(this.deviceType);
    }
}
