package com.oplus.melody.btsdk.api.data;

import Z4.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.melody.common.data.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import p023b8.c;

/* JADX INFO: compiled from: OneshotAudioDataInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0016J\u001d\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\f¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010!\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u00101R\"\u00102\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u00101R2\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/OneshotAudioDataInfo;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "address", "", "dataOffset", "", ClientDataEntity.COL_DATA, "Lsd/l;", "initData", "(Ljava/lang/String;I[B)V", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "getAddress", "()Ljava/lang/String;", "getFrameNum", "getChannelNum", "Ljava/util/ArrayList;", "Lcom/oplus/melody/btsdk/api/data/OneshotFrameData;", "Lkotlin/collections/ArrayList;", "getFrameDataList", "()Ljava/util/ArrayList;", "getOriginData", "()[B", "TAG", "Ljava/lang/String;", "mAddress", "getMAddress", "setMAddress", "(Ljava/lang/String;)V", "mOriginData", "[B", "getMOriginData", "setMOriginData", "([B)V", "mFrameNum", "I", "getMFrameNum", "setMFrameNum", "(I)V", "mChannelNum", "getMChannelNum", "setMChannelNum", "mFrameDataList", "Ljava/util/ArrayList;", "getMFrameDataList", "setMFrameDataList", "(Ljava/util/ArrayList;)V", "CREATOR", "a", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneshotAudioDataInfo extends a implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final String TAG;
    private String mAddress;
    private int mChannelNum;
    private ArrayList<OneshotFrameData> mFrameDataList;
    private int mFrameNum;
    private byte[] mOriginData;

    /* JADX INFO: renamed from: com.oplus.melody.btsdk.api.data.OneshotAudioDataInfo$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneshotAudioDataInfo.kt */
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

    public OneshotAudioDataInfo() {
        this.TAG = "OneshotAudioDataInfo";
        this.mFrameDataList = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: getAddress, reason: from getter */
    public final String getMAddress() {
        return this.mAddress;
    }

    /* JADX INFO: renamed from: getChannelNum, reason: from getter */
    public final int getMChannelNum() {
        return this.mChannelNum;
    }

    public final ArrayList<OneshotFrameData> getFrameDataList() {
        return this.mFrameDataList;
    }

    /* JADX INFO: renamed from: getFrameNum, reason: from getter */
    public final int getMFrameNum() {
        return this.mFrameNum;
    }

    public final String getMAddress() {
        return this.mAddress;
    }

    public final int getMChannelNum() {
        return this.mChannelNum;
    }

    public final ArrayList<OneshotFrameData> getMFrameDataList() {
        return this.mFrameDataList;
    }

    public final int getMFrameNum() {
        return this.mFrameNum;
    }

    public final byte[] getMOriginData() {
        return this.mOriginData;
    }

    public final byte[] getOriginData() {
        return this.mOriginData;
    }

    public final void initData(String address, int dataOffset, byte[] data) {
        i.e(address, "address");
        i.e(data, "data");
        this.mOriginData = data;
        this.mAddress = address;
        if (dataOffset + 1 >= data.length) {
            c.l(dataOffset, "initData offset not valid before parse mFrameNum, offset = ", this.TAG);
            return;
        }
        this.mFrameNum = e.n(data, dataOffset, 2, true);
        int i10 = dataOffset + 2;
        if (dataOffset + 3 >= data.length) {
            c.l(i10, "initData offset not valid before parse channelCode, offset = ", this.TAG);
            return;
        }
        this.mChannelNum = e.n(data, i10, 2, true) == 1 ? 1 : 2;
        int i11 = dataOffset + 4;
        int i12 = this.mFrameNum;
        if (i12 <= 0) {
            c.l(i12, "initData mFrameNum not valid!, mFrameNum = ", this.TAG);
            return;
        }
        int i13 = 0;
        while (i13 < i12) {
            int i14 = i11 + 2;
            if (i14 >= data.length) {
                c.l(i11, "initData offset not valid before parse seq num, offset = ", this.TAG);
                return;
            }
            int iN = e.n(data, i11, 2, true);
            if (i11 + 3 >= data.length) {
                c.l(i14, "initData offset not valid before parse data size, offset = ", this.TAG);
                return;
            }
            int iN2 = e.n(data, i14, 1, true);
            if (iN2 <= 0) {
                c.l(iN2, "initData dataSize not valid!, dataSize = ", this.TAG);
                return;
            }
            int i15 = i11 + 4;
            int i16 = i15 + iN2;
            if (i16 - 1 >= data.length) {
                I8.a.f(this.TAG, "initData offset not valid before parse position, offset = " + i15 + " + dataSize = " + iN2);
                return;
            }
            byte[] bArr = new byte[iN2];
            System.arraycopy(data, i15, bArr, 0, iN2);
            OneshotFrameData oneshotFrameData = new OneshotFrameData();
            oneshotFrameData.setMSeqNum(iN);
            oneshotFrameData.setMAudioDataSize(iN2);
            oneshotFrameData.setMAudioData(bArr);
            this.mFrameDataList.add(oneshotFrameData);
            i13++;
            i11 = i16;
        }
    }

    public final void setMAddress(String str) {
        this.mAddress = str;
    }

    public final void setMChannelNum(int i10) {
        this.mChannelNum = i10;
    }

    public final void setMFrameDataList(ArrayList<OneshotFrameData> arrayList) {
        i.e(arrayList, "<set-?>");
        this.mFrameDataList = arrayList;
    }

    public final void setMFrameNum(int i10) {
        this.mFrameNum = i10;
    }

    public final void setMOriginData(byte[] bArr) {
        this.mOriginData = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.mAddress);
        dest.writeInt(this.mFrameNum);
        dest.writeInt(this.mChannelNum);
        dest.writeList(this.mFrameDataList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneshotAudioDataInfo(Parcel parcel) {
        this();
        i.e(parcel, "parcel");
        this.mAddress = parcel.readString();
        this.mFrameNum = parcel.readInt();
        this.mChannelNum = parcel.readInt();
        ArrayList<OneshotFrameData> arrayList = parcel.readArrayList(OneshotFrameData.INSTANCE.getClass().getClassLoader());
        i.c(arrayList, "null cannot be cast to non-null type java.util.ArrayList<com.oplus.melody.btsdk.api.data.OneshotFrameData>");
        this.mFrameDataList = arrayList;
    }
}
