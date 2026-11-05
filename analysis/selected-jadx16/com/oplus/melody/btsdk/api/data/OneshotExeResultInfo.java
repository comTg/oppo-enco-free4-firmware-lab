package com.oplus.melody.btsdk.api.data;

import Z4.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.melody.common.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import p023b8.c;

/* JADX INFO: compiled from: OneshotExeResultInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010#R\"\u0010'\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010#R\"\u0010*\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010#¨\u0006/"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/OneshotExeResultInfo;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "address", "", ClientDataEntity.COL_DATA, "", "dataOffset", "", "initData", "(Ljava/lang/String;[BI)Z", "dest", "flags", "Lsd/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "TAG", "Ljava/lang/String;", "mAddress", "getMAddress", "()Ljava/lang/String;", "setMAddress", "(Ljava/lang/String;)V", "mWakeupTime", "I", "getMWakeupTime", "setMWakeupTime", "(I)V", "mEncodeTime", "getMEncodeTime", "setMEncodeTime", "mSendingTime", "getMSendingTime", "setMSendingTime", "mWakeupLen", "getMWakeupLen", "setMWakeupLen", "CREATOR", "a", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneshotExeResultInfo extends a implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final String TAG;
    private String mAddress;
    private int mEncodeTime;
    private int mSendingTime;
    private int mWakeupLen;
    private int mWakeupTime;

    /* JADX INFO: renamed from: com.oplus.melody.btsdk.api.data.OneshotExeResultInfo$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneshotExeResultInfo.kt */
    public static final class Companion implements Parcelable.Creator<OneshotAudioDataInfo> {
        @Override // android.os.Parcelable.Creator
        public final OneshotAudioDataInfo createFromParcel(Parcel parcel) {
            i.e(parcel, "parcel");
            return new OneshotAudioDataInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final OneshotAudioDataInfo[] newArray(int i10) {
            return new OneshotAudioDataInfo[i10];
        }
    }

    public OneshotExeResultInfo() {
        this.TAG = "OneshotExeResultInfo";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getMAddress() {
        return this.mAddress;
    }

    public final int getMEncodeTime() {
        return this.mEncodeTime;
    }

    public final int getMSendingTime() {
        return this.mSendingTime;
    }

    public final int getMWakeupLen() {
        return this.mWakeupLen;
    }

    public final int getMWakeupTime() {
        return this.mWakeupTime;
    }

    public final boolean initData(String address, byte[] data, int dataOffset) {
        i.e(address, "address");
        i.e(data, "data");
        this.mAddress = address;
        if (dataOffset + 10 > data.length) {
            c.l(dataOffset, "initData offset not valid before parse mWakeupTime, offset = ", this.TAG);
            return false;
        }
        this.mWakeupTime = e.n(data, dataOffset, 2, true);
        this.mEncodeTime = e.n(data, dataOffset + 2, 2, true);
        this.mSendingTime = e.n(data, dataOffset + 4, 2, true);
        this.mWakeupLen = e.n(data, dataOffset + 6, 4, true);
        return true;
    }

    public final void setMAddress(String str) {
        this.mAddress = str;
    }

    public final void setMEncodeTime(int i10) {
        this.mEncodeTime = i10;
    }

    public final void setMSendingTime(int i10) {
        this.mSendingTime = i10;
    }

    public final void setMWakeupLen(int i10) {
        this.mWakeupLen = i10;
    }

    public final void setMWakeupTime(int i10) {
        this.mWakeupTime = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.mAddress);
        dest.writeInt(this.mWakeupTime);
        dest.writeInt(this.mEncodeTime);
        dest.writeInt(this.mSendingTime);
        dest.writeInt(this.mWakeupLen);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneshotExeResultInfo(Parcel parcel) {
        this();
        i.e(parcel, "parcel");
        this.mAddress = parcel.readString();
        this.mWakeupTime = parcel.readInt();
        this.mEncodeTime = parcel.readInt();
        this.mSendingTime = parcel.readInt();
        this.mWakeupLen = parcel.readInt();
    }
}
