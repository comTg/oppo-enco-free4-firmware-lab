package com.oplus.melody.btsdk.protocol.commands;

import com.oplus.melody.btsdk.api.data.IntelligentNoiseModeInfo;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntelligentNoiseModeInfo f18477b;

    public /* synthetic */ e(IntelligentNoiseModeInfo intelligentNoiseModeInfo, int i10) {
        this.f18476a = i10;
        this.f18477b = intelligentNoiseModeInfo;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18476a) {
            case 0:
                return "Receive Earbuds intelligentNoiseModeInfo reduction data = " + this.f18477b;
            default:
                return "Receive intelligent Earbuds noise reduction data = " + this.f18477b;
        }
    }
}
