package com.oplus.melody.btsdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.melody.common.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

/* JADX INFO: compiled from: OneshotEncodeState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/OneshotEncodeState;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "address", "", "state", "Lsd/l;", "init", "(Ljava/lang/String;I)V", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "getAddress", "()Ljava/lang/String;", "getState", "TAG", "Ljava/lang/String;", "mAddress", "getMAddress", "setMAddress", "(Ljava/lang/String;)V", "mState", "I", "getMState", "setMState", "(I)V", "CREATOR", "a", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneshotEncodeState extends a implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final String TAG;
    private String mAddress;
    private int mState;

    /* JADX INFO: renamed from: com.oplus.melody.btsdk.api.data.OneshotEncodeState$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneshotEncodeState.kt */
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

    public OneshotEncodeState() {
        this.TAG = "OneshotEncodeState";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: getAddress, reason: from getter */
    public final String getMAddress() {
        return this.mAddress;
    }

    public final String getMAddress() {
        return this.mAddress;
    }

    public final int getMState() {
        return this.mState;
    }

    public final int getState() {
        return this.mState;
    }

    public final void init(String address, int state) {
        i.e(address, "address");
        this.mAddress = address;
        this.mState = state;
    }

    public final void setMAddress(String str) {
        this.mAddress = str;
    }

    public final void setMState(int i10) {
        this.mState = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.mAddress);
        dest.writeInt(this.mState);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneshotEncodeState(Parcel parcel) {
        this();
        i.e(parcel, "parcel");
        this.mAddress = parcel.readString();
        this.mState = parcel.readInt();
    }
}
