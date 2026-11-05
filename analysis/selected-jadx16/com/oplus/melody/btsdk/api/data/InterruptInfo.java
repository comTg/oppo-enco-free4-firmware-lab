package com.oplus.melody.btsdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.i;
import kotlinx.parcelize.Parcelize;

/* JADX INFO: compiled from: InterruptInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000bJ.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/InterruptInfo;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "", "address", "", "interruptType", "interruptReason", "<init>", "(Ljava/lang/String;II)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Lsd/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;II)Lcom/oplus/melody/btsdk/api/data/InterruptInfo;", "Ljava/lang/String;", "getAddress", "I", "getInterruptType", "getInterruptReason", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InterruptInfo extends com.oplus.melody.common.data.a implements Parcelable {
    public static final Parcelable.Creator<InterruptInfo> CREATOR = new a();
    private final String address;
    private final int interruptReason;
    private final int interruptType;

    /* JADX INFO: compiled from: InterruptInfo.kt */
    public static final class a implements Parcelable.Creator<InterruptInfo> {
        @Override // android.os.Parcelable.Creator
        public final InterruptInfo createFromParcel(Parcel parcel) {
            i.e(parcel, "parcel");
            return new InterruptInfo(parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final InterruptInfo[] newArray(int i10) {
            return new InterruptInfo[i10];
        }
    }

    public InterruptInfo() {
        this(null, 0, 0, 7, null);
    }

    public static /* synthetic */ InterruptInfo copy$default(InterruptInfo interruptInfo, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = interruptInfo.address;
        }
        if ((i12 & 2) != 0) {
            i10 = interruptInfo.interruptType;
        }
        if ((i12 & 4) != 0) {
            i11 = interruptInfo.interruptReason;
        }
        return interruptInfo.copy(str, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getInterruptType() {
        return this.interruptType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInterruptReason() {
        return this.interruptReason;
    }

    public final InterruptInfo copy(String address, int interruptType, int interruptReason) {
        i.e(address, "address");
        return new InterruptInfo(address, interruptType, interruptReason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getAddress() {
        return this.address;
    }

    public final int getInterruptReason() {
        return this.interruptReason;
    }

    public final int getInterruptType() {
        return this.interruptType;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.address);
        dest.writeInt(this.interruptType);
        dest.writeInt(this.interruptReason);
    }

    public InterruptInfo(String address, int i10, int i11) {
        i.e(address, "address");
        this.address = address;
        this.interruptType = i10;
        this.interruptReason = i11;
    }

    public /* synthetic */ InterruptInfo(String str, int i10, int i11, int i12, e eVar) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? -1 : i10, (i12 & 4) != 0 ? -1 : i11);
    }
}
