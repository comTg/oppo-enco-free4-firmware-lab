package com.oplus.melody.btsdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.i;
import kotlinx.parcelize.Parcelize;

/* JADX INFO: compiled from: BluetoothReceiveData.kt */
/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\nJ\u0012\u0010\u0012\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/BluetoothReceiveData;", "Landroid/os/Parcelable;", "T", "Lcom/oplus/melody/common/data/a;", "", "eventId", ClientDataEntity.COL_DATA, "<init>", "(ILandroid/os/Parcelable;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Lsd/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "()Landroid/os/Parcelable;", "copy", "(ILandroid/os/Parcelable;)Lcom/oplus/melody/btsdk/api/data/BluetoothReceiveData;", "I", "getEventId", "Landroid/os/Parcelable;", "getData", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BluetoothReceiveData<T extends Parcelable> extends com.oplus.melody.common.data.a implements Parcelable {
    public static final Parcelable.Creator<BluetoothReceiveData<?>> CREATOR = new a();
    private final T data;
    private final int eventId;

    /* JADX INFO: compiled from: BluetoothReceiveData.kt */
    public static final class a implements Parcelable.Creator<BluetoothReceiveData<?>> {
        @Override // android.os.Parcelable.Creator
        public final BluetoothReceiveData<?> createFromParcel(Parcel parcel) {
            i.e(parcel, "parcel");
            return new BluetoothReceiveData<>(parcel.readInt(), parcel.readParcelable(BluetoothReceiveData.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final BluetoothReceiveData<?>[] newArray(int i10) {
            return new BluetoothReceiveData[i10];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BluetoothReceiveData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BluetoothReceiveData copy$default(BluetoothReceiveData bluetoothReceiveData, int i10, Parcelable parcelable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = bluetoothReceiveData.eventId;
        }
        if ((i11 & 2) != 0) {
            parcelable = bluetoothReceiveData.data;
        }
        return bluetoothReceiveData.copy(i10, parcelable);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getEventId() {
        return this.eventId;
    }

    public final T component2() {
        return this.data;
    }

    public final BluetoothReceiveData<T> copy(int eventId, T data) {
        return new BluetoothReceiveData<>(eventId, data);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final T getData() {
        return this.data;
    }

    public final int getEventId() {
        return this.eventId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeInt(this.eventId);
        dest.writeParcelable(this.data, flags);
    }

    public BluetoothReceiveData(int i10, T t6) {
        this.eventId = i10;
        this.data = t6;
    }

    public /* synthetic */ BluetoothReceiveData(int i10, Parcelable parcelable, int i11, e eVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : parcelable);
    }
}
