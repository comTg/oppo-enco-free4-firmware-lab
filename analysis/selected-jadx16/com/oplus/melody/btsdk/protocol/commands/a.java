package com.oplus.melody.btsdk.protocol.commands;

import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f18473b;

    public /* synthetic */ a(byte[] bArr, int i10) {
        this.f18472a = i10;
        this.f18473b = bArr;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18472a) {
            case 0:
                return "parseConnectDevicesInfo length error data = " + Zb.a.g(this.f18473b);
            default:
                return "send to get key function, data payload: " + Zb.a.g(this.f18473b);
        }
    }
}
