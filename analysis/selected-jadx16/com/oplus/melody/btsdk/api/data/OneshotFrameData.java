package com.oplus.melody.btsdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.melody.common.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

/* JADX INFO: compiled from: OneshotFrameData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0013R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/oplus/melody/btsdk/api/data/OneshotFrameData;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lsd/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "mSeqNum", "I", "getMSeqNum", "setMSeqNum", "(I)V", "mAudioDataSize", "getMAudioDataSize", "setMAudioDataSize", "", "mAudioData", "[B", "getMAudioData", "()[B", "setMAudioData", "([B)V", "CREATOR", "a", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneshotFrameData extends a implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private byte[] mAudioData;
    private int mAudioDataSize;
    private int mSeqNum;

    /* JADX INFO: renamed from: com.oplus.melody.btsdk.api.data.OneshotFrameData$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneshotFrameData.kt */
    public static final class Companion implements Parcelable.Creator<OneshotFrameData> {
        @Override // android.os.Parcelable.Creator
        public final OneshotFrameData createFromParcel(Parcel parcel) {
            i.e(parcel, "parcel");
            return new OneshotFrameData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final OneshotFrameData[] newArray(int i10) {
            return new OneshotFrameData[i10];
        }
    }

    public OneshotFrameData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final byte[] getMAudioData() {
        return this.mAudioData;
    }

    public final int getMAudioDataSize() {
        return this.mAudioDataSize;
    }

    public final int getMSeqNum() {
        return this.mSeqNum;
    }

    public final void setMAudioData(byte[] bArr) {
        this.mAudioData = bArr;
    }

    public final void setMAudioDataSize(int i10) {
        this.mAudioDataSize = i10;
    }

    public final void setMSeqNum(int i10) {
        this.mSeqNum = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        i.e(parcel, "parcel");
        parcel.writeInt(this.mSeqNum);
        parcel.writeInt(this.mAudioDataSize);
        parcel.writeByteArray(this.mAudioData);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneshotFrameData(Parcel parcel) {
        this();
        i.e(parcel, "parcel");
        this.mSeqNum = parcel.readInt();
        int i10 = parcel.readInt();
        this.mAudioDataSize = i10;
        byte[] bArr = new byte[i10];
        this.mAudioData = bArr;
        parcel.readByteArray(bArr);
    }
}
