package com.oplus.melody.btsdk.protocol.commands;

import android.os.Handler;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;

/* JADX INFO: compiled from: RequestCommandManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f18500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p195o8.b f18501b = o8.b.a.f25665a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HeadsetCoreService f18502c;

    public p(HeadsetCoreService headsetCoreService, Handler handler) {
        this.f18500a = handler;
        this.f18502c = headsetCoreService;
    }
}
