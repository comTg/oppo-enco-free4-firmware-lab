package com.oplus.melody.btsdk.protocol.commands;

import com.oplus.melody.btsdk.api.data.NoiseReductionInfo;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NoiseReductionInfo f18490b;

    public /* synthetic */ k(NoiseReductionInfo noiseReductionInfo, int i10) {
        this.f18489a = i10;
        this.f18490b = noiseReductionInfo;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18489a) {
            case 0:
                return "Receive Earbuds support noise reduction data = " + this.f18490b;
            default:
                return "set noise reduction value = " + this.f18490b;
        }
    }
}
