package com.oplus.melody.btsdk.api.data;

import Z4.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.melody.alive.component.speechfind.SpeechFindManager;
import com.oplus.melody.common.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import p023b8.c;
import p023b8.d;

/* JADX INFO: compiled from: OneshotStateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b&\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0002BCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0019J\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u0019J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0019J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0019J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0019J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0019J\u000f\u0010'\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b'\u0010\u001bJ\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0019J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0019J\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\u0019R\u001a\u0010+\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001bR\u001a\u0010.\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u0010\u001bR\u0018\u00100\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u00101\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b5\u00104\u0012\u0004\b6\u0010\u0004R\u0016\u00107\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00102R\u0016\u00108\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00104R\u0016\u0010:\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00104R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00104R\u0016\u0010<\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00104R\u0018\u0010=\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010,R\u0016\u0010>\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00104R\u0016\u0010?\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00104R\u0016\u0010@\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00104¨\u0006D"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/OneshotStateInfo;", "Lcom/oplus/melody/common/data/a;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "dataOffset", "", ClientDataEntity.COL_DATA, "Lsd/l;", "initData", "(I[B)V", "", "address", "initRspData", "(Ljava/lang/String;I[B)V", "initEventData", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "getAddress", "()Ljava/lang/String;", "getRspStatus", "getOperateType", "", "isEvent", "()Z", "isSupportOneshot", "getWakeupSwitch", "getSampleRateType", "getSampleRate", "getAudioEncodeFormat", "getChannelNum", "getEncodeType", "getFrameSize", "getEarphoneSessionStatus", "getVadStatus", "TAG", "Ljava/lang/String;", "getTAG", "ENCODE_TYPE_OPUS", "getENCODE_TYPE_OPUS", "mAddress", "mIsEvent", "Z", "mRspStatus", "I", "mOperateType", "getMOperateType$annotations", "mIsSupportOneshot", "mWakeupSwitch", "mSampleRateType", "mSampleRate", "mAudioEncodeFormat", "mChannelNum", "mEncodeType", "mFrameSize", "mEarphoneSessionStatus", "mVadStatus", "CREATOR", "SampleRateType", "a", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneshotStateInfo extends a implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final String ENCODE_TYPE_OPUS;
    private final String TAG;
    private String mAddress;
    private int mAudioEncodeFormat;
    private int mChannelNum;
    private int mEarphoneSessionStatus;
    private String mEncodeType;
    private int mFrameSize;
    private boolean mIsEvent;
    private boolean mIsSupportOneshot;
    private int mOperateType;
    private int mRspStatus;
    private int mSampleRate;
    private int mSampleRateType;
    private int mVadStatus;
    private int mWakeupSwitch;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.melody.btsdk.api.data.OneshotStateInfo$SampleRateType[], still in use, count: 1, list:
      (r0v1 com.oplus.melody.btsdk.api.data.OneshotStateInfo$SampleRateType[]) from 0x0024: INVOKE (r0v1 com.oplus.melody.btsdk.api.data.OneshotStateInfo$SampleRateType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):yd.a A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):yd.a<E extends java.lang.Enum<E>> (m)] (LINE:37)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: OneshotStateInfo.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/melody/btsdk/api/data/OneshotStateInfo$SampleRateType;", "", "", SpeechFindManager.TYPE, "I", "a", "()I", "btsdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SampleRateType {
        SAMPLE_RATE_TYPE_16K(0),
        SAMPLE_RATE_TYPE_32K(1),
        SAMPLE_RATE_TYPE_48K(2);

        private final int type;

        static {
            kotlin.enums.a.a(sampleRateTypeArr);
        }

        public SampleRateType(int i10) {
            super(str, i);
            this.type = i10;
        }

        public static SampleRateType valueOf(String str) {
            return (SampleRateType) Enum.valueOf(SampleRateType.class, str);
        }

        public static SampleRateType[] values() {
            return (SampleRateType[]) f18454j.clone();
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.oplus.melody.btsdk.api.data.OneshotStateInfo$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneshotStateInfo.kt */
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

    public OneshotStateInfo() {
        this.TAG = "OneshotStateInfo";
        this.ENCODE_TYPE_OPUS = "opus";
    }

    private final void initData(int dataOffset, byte[] data) {
        if (dataOffset >= data.length) {
            c.l(dataOffset, "initData offset not valid before parse mIsSupportOneshot, offset = ", this.TAG);
            return;
        }
        byte b3 = data[dataOffset];
        if (((byte) (b3 & 1)) == 1) {
            this.mIsSupportOneshot = true;
            if (((byte) (b3 & 2)) != 0) {
                this.mWakeupSwitch = 1;
            }
        }
        int i10 = dataOffset + 1;
        if (i10 >= data.length) {
            c.l(i10, "initData offset not valid before parse mSampleRate, offset = ", this.TAG);
            return;
        }
        byte b10 = data[i10];
        this.mSampleRateType = b10;
        if (b10 == SampleRateType.SAMPLE_RATE_TYPE_16K.getType()) {
            this.mSampleRate = 16000;
        } else if (this.mSampleRateType == SampleRateType.SAMPLE_RATE_TYPE_32K.getType()) {
            this.mSampleRate = 32000;
        } else if (this.mSampleRateType == SampleRateType.SAMPLE_RATE_TYPE_48K.getType()) {
            this.mSampleRate = 48000;
        } else {
            c.l(this.mSampleRateType, "initData sampleRateType not valid, mSampleRateType = ", this.TAG);
        }
        int i11 = dataOffset + 2;
        if (i11 >= data.length) {
            c.l(i11, "initData offset not valid before parse mAudioEncodeFormat, offset = ", this.TAG);
            return;
        }
        this.mAudioEncodeFormat = data[i11];
        int i12 = dataOffset + 3;
        if (i12 >= data.length) {
            c.l(i12, "initData offset not valid before parse mChannelNum, offset = ", this.TAG);
            return;
        }
        this.mChannelNum = data[i12] + 1;
        int i13 = dataOffset + 4;
        if (i13 >= data.length) {
            c.l(i13, "initData offset not valid before parse mEncodeType, offset = ", this.TAG);
            return;
        }
        byte b11 = data[i13];
        if (b11 == 0) {
            this.mEncodeType = this.ENCODE_TYPE_OPUS;
        } else {
            c.l(b11, "initData encodeType not valid, encodeType = ", this.TAG);
        }
        int i14 = dataOffset + 5;
        if (dataOffset + 6 >= data.length) {
            c.l(i14, "initData offset not valid before parse mFrameSize, offset = ", this.TAG);
            return;
        }
        this.mFrameSize = e.n(data, i14, 2, true);
        int i15 = dataOffset + 7;
        if (i15 >= data.length) {
            c.l(i15, "initData offset not valid before parse mEarphoneSessionStatus, offset = ", this.TAG);
            return;
        }
        this.mEarphoneSessionStatus = data[i15];
        int i16 = dataOffset + 8;
        if (i16 >= data.length) {
            c.l(i16, "initData offset not valid before parse mVadStatus, offset = ", this.TAG);
        } else {
            this.mVadStatus = data[i16];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String initEventData$lambda$0(int i10, byte[] bArr) {
        return "initEventData dataOffset：" + i10 + ", data:" + Zb.a.g(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String initRspData$lambda$0(int i10, byte[] bArr) {
        return "initRspData dataOffset：" + i10 + ", data:" + Zb.a.g(bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: getAddress, reason: from getter */
    public final String getMAddress() {
        return this.mAddress;
    }

    /* JADX INFO: renamed from: getAudioEncodeFormat, reason: from getter */
    public final int getMAudioEncodeFormat() {
        return this.mAudioEncodeFormat;
    }

    /* JADX INFO: renamed from: getChannelNum, reason: from getter */
    public final int getMChannelNum() {
        return this.mChannelNum;
    }

    public final String getENCODE_TYPE_OPUS() {
        return this.ENCODE_TYPE_OPUS;
    }

    /* JADX INFO: renamed from: getEarphoneSessionStatus, reason: from getter */
    public final int getMEarphoneSessionStatus() {
        return this.mEarphoneSessionStatus;
    }

    /* JADX INFO: renamed from: getEncodeType, reason: from getter */
    public final String getMEncodeType() {
        return this.mEncodeType;
    }

    /* JADX INFO: renamed from: getFrameSize, reason: from getter */
    public final int getMFrameSize() {
        return this.mFrameSize;
    }

    /* JADX INFO: renamed from: getOperateType, reason: from getter */
    public final int getMOperateType() {
        return this.mOperateType;
    }

    /* JADX INFO: renamed from: getRspStatus, reason: from getter */
    public final int getMRspStatus() {
        return this.mRspStatus;
    }

    /* JADX INFO: renamed from: getSampleRate, reason: from getter */
    public final int getMSampleRate() {
        return this.mSampleRate;
    }

    /* JADX INFO: renamed from: getSampleRateType, reason: from getter */
    public final int getMSampleRateType() {
        return this.mSampleRateType;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: renamed from: getVadStatus, reason: from getter */
    public final int getMVadStatus() {
        return this.mVadStatus;
    }

    /* JADX INFO: renamed from: getWakeupSwitch, reason: from getter */
    public final int getMWakeupSwitch() {
        return this.mWakeupSwitch;
    }

    public final void initEventData(String address, int dataOffset, byte[] data) {
        i.e(address, "address");
        I8.a.c(this.TAG, new d(dataOffset, 0, data));
        this.mIsEvent = true;
        this.mAddress = address;
        if (data == null) {
            I8.a.f(this.TAG, "initEventData data is null!");
        } else {
            initData(dataOffset, data);
        }
    }

    public final void initRspData(String address, int dataOffset, byte[] data) {
        i.e(address, "address");
        I8.a.c(this.TAG, new F8.a(dataOffset, 1, data));
        this.mIsEvent = false;
        this.mAddress = address;
        if (data == null) {
            I8.a.f(this.TAG, "initRspData data is null!");
            return;
        }
        if (dataOffset >= data.length) {
            c.l(dataOffset, "initRspData offset not valid before parse mRspStatus, offset = ", this.TAG);
            return;
        }
        this.mRspStatus = data[dataOffset];
        int i10 = dataOffset + 1;
        if (i10 >= data.length) {
            c.l(i10, "initRspData offset not valid before parse mOperateType, offset = ", this.TAG);
            return;
        }
        byte b3 = data[i10];
        this.mOperateType = b3;
        int i11 = dataOffset + 2;
        if (b3 == 3) {
            initData(i11, data);
        }
    }

    /* JADX INFO: renamed from: isEvent, reason: from getter */
    public final boolean getMIsEvent() {
        return this.mIsEvent;
    }

    /* JADX INFO: renamed from: isSupportOneshot, reason: from getter */
    public final boolean getMIsSupportOneshot() {
        return this.mIsSupportOneshot;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        i.e(dest, "dest");
        dest.writeString(this.mAddress);
        dest.writeInt(this.mRspStatus);
        dest.writeInt(this.mOperateType);
        dest.writeInt(this.mIsEvent ? 1 : 0);
        dest.writeInt(this.mIsSupportOneshot ? 1 : 0);
        dest.writeInt(this.mWakeupSwitch);
        dest.writeInt(this.mSampleRateType);
        dest.writeInt(this.mSampleRate);
        dest.writeInt(this.mAudioEncodeFormat);
        dest.writeInt(this.mChannelNum);
        dest.writeString(this.mEncodeType);
        dest.writeInt(this.mFrameSize);
        dest.writeInt(this.mEarphoneSessionStatus);
        dest.writeInt(this.mVadStatus);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneshotStateInfo(Parcel parcel) {
        this();
        i.e(parcel, "parcel");
        this.mAddress = parcel.readString();
        this.mRspStatus = parcel.readInt();
        this.mOperateType = parcel.readInt();
        this.mIsEvent = parcel.readInt() == 1;
        this.mIsSupportOneshot = parcel.readInt() == 1;
        this.mWakeupSwitch = parcel.readInt();
        this.mSampleRateType = parcel.readInt();
        this.mSampleRate = parcel.readInt();
        this.mAudioEncodeFormat = parcel.readInt();
        this.mChannelNum = parcel.readInt();
        this.mEncodeType = parcel.readString();
        this.mFrameSize = parcel.readInt();
        this.mEarphoneSessionStatus = parcel.readInt();
        this.mVadStatus = parcel.readInt();
    }

    private static /* synthetic */ void getMOperateType$annotations() {
    }
}
