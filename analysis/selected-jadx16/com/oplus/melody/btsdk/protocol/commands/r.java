package com.oplus.melody.btsdk.protocol.commands;

import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p195o8.a f18507b;

    public /* synthetic */ r(p195o8.a aVar, int i10) {
        this.f18506a = i10;
        this.f18507b = aVar;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18506a) {
            case 0:
                return "Receive unrecognized command " + Integer.toHexString(this.f18507b.a());
            case 1:
                return "remove timeout listener, " + this.f18507b;
            default:
                return Va.b.i("sendMultiSppCmdInfo, cmd: 0x", Zb.a.E(303), ", data: ", Zb.a.g(this.f18507b.f25661d));
        }
    }
}
