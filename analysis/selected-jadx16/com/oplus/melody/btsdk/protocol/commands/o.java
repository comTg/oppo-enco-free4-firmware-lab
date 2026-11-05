package com.oplus.melody.btsdk.protocol.commands;

import android.util.Pair;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pair f18499b;

    public /* synthetic */ o(Pair pair, int i10) {
        this.f18498a = i10;
        this.f18499b = pair;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18498a) {
            case 0:
                return "onReceiveSpineRelatedData MSG_RECEIVE_SPINE_CALIBRATION_RESULT: " + this.f18499b.second;
            case 1:
                return "onReceiveSpineRelatedData MSG_RECEIVE_SPINE_CERVICAL_REMIND_EVENT " + this.f18499b.second;
            default:
                return "MSG_RECEIVE_EAR_RESTORE_DATA_INFO, restoreDataList: " + this.f18499b.second;
        }
    }
}
