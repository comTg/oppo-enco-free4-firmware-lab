package com.oplus.melody.btsdk.protocol.commands;

import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f18484b;

    public /* synthetic */ g(byte[] bArr, int i10) {
        this.f18483a = i10;
        this.f18484b = bArr;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18483a) {
            case 0:
                return "handleRecvFullDialogRecoveryTime: " + ((int) this.f18484b[1]);
            case 1:
                return "handleReceiveHeadMotionType " + Zb.a.g(this.f18484b);
            default:
                StringBuilder sb2 = new StringBuilder("setHighAudioCodecType: ");
                byte[] bArr = this.f18484b;
                sb2.append((int) bArr[0]);
                sb2.append("  ");
                sb2.append((int) bArr[1]);
                sb2.append(" ");
                sb2.append((int) bArr[2]);
                return sb2.toString();
        }
    }
}
