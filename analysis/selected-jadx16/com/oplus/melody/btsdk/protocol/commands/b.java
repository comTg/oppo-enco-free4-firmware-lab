package com.oplus.melody.btsdk.protocol.commands;

import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f18475b;

    public /* synthetic */ b(byte[] bArr, int i10) {
        this.f18474a = i10;
        this.f18475b = bArr;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18474a) {
            case 0:
                return "parseNoiseReductionResult: Length is not valid when receive PersonalizedNoiseReductionResult, length =" + this.f18475b.length;
            default:
                return "handleRecvFullDialogRecoveryTime: " + ((int) this.f18475b[0]);
        }
    }
}
