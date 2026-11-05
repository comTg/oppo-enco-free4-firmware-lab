package com.oplus.melody.btsdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.i;
import kotlinx.parcelize.Parcelize;

/* JADX INFO: compiled from: SimpleStateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\t¨\u0006 "}, d2 = {"Lcom/oplus/melody/btsdk/api/data/SimpleStateInfo;", "Landroid/os/Parcelable;", "", "address", "", "state", "<init>", "(Ljava/lang/String;I)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Lsd/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;I)Lcom/oplus/melody/btsdk/api/data/SimpleStateInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAddress", "I", "getState", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SimpleStateInfo implements Parcelable {
    public static final Parcelable.Creator<SimpleStateInfo> CREATOR = new a();
    private final String address;
    private final int state;

    /* JADX INFO: compiled from: SimpleStateInfo.kt */
    public static final class a implements Parcelable.Creator<SimpleStateInfo> {
        @Override // android.os.Parcelable.Creator
        public final SimpleStateInfo createFromParcel(Parcel parcel) {
            i.e(parcel, "parcel");
            return new SimpleStateInfo(parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final SimpleStateInfo[] newArray(int i10) {
            return new SimpleStateInfo[i10];
        }
    }

    public SimpleStateInfo(String address, int i10) {
        i.e(address, "address");
        this.address = address;
        this.state = i10;
    }

    public static /* synthetic */ SimpleStateInfo copy$default(SimpleStateInfo simpleStateInfo, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = simpleStateInfo.address;
        }
        if ((i11 & 2) != 0) {
            i10 = simpleStateInfo.state;
        }
        return simpleStateInfo.copy(str, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final SimpleStateInfo copy(String address, int state) {
        i.e(address, "address");
        return new SimpleStateInfo(address, state);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleStateInfo)) {
            return false;
        }
        SimpleStateInfo simpleStateInfo = (SimpleStateInfo) other;
        return i.a(this.address, simpleStateInfo.address) && this.state == simpleStateInfo.state;
    }

    public final String getAddress() {
        return this.address;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return Integer.hashCode(this.state) + (this.address.hashCode() * 31);
    }

    public String toString() {
        return "SimpleStateInfo(address=" + this.address + ", state=" + this.state + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.address);
        dest.writeInt(this.state);
    }

    public /* synthetic */ SimpleStateInfo(String str, int i10, int i11, e eVar) {
        this(str, (i11 & 2) != 0 ? 0 : i10);
    }
}
