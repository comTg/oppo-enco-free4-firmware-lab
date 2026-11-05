package com.oplus.melody.btsdk.protocol.commands;

import android.os.Handler;
import com.oplus.melody.btsdk.api.data.BluetoothReceiveData;
import com.oplus.melody.btsdk.api.data.SetCommandStateInfo;
import com.oplus.melody.btsdk.multidevice.HeadsetCoreService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SetCommandManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HeadsetCoreService f18509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f18510c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p195o8.b f18508a = o8.b.a.f25665a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p142k8.c f18511d = k8.c.a.f24495a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, WeakReference<d>> f18512e = new ConcurrentHashMap<>();

    public s(HeadsetCoreService headsetCoreService, Handler handler) {
        this.f18510c = handler;
        this.f18509b = headsetCoreService;
    }

    public final void a(String str, p195o8.a aVar, int i10) {
        d dVar;
        SetCommandStateInfo setCommandStateInfo = new SetCommandStateInfo();
        setCommandStateInfo.mAddress = str;
        setCommandStateInfo.mSetStatus = i10;
        setCommandStateInfo.mResponseCommand = aVar.f25658a;
        byte[] bArr = aVar.f25661d;
        if (bArr != null && bArr.length > 1) {
            setCommandStateInfo.mRspValue = bArr[1];
        }
        BluetoothReceiveData bluetoothReceiveData = new BluetoothReceiveData(1048576, setCommandStateInfo);
        HeadsetCoreService.d.f18467a.getClass();
        HeadsetCoreService.m0(bluetoothReceiveData);
        WeakReference<d> weakReferenceRemove = this.f18512e.remove(Integer.valueOf(aVar.a()));
        if (weakReferenceRemove == null || (dVar = weakReferenceRemove.get()) == null) {
            return;
        }
        if (i10 == 0) {
            dVar.a();
        } else {
            dVar.b();
        }
    }
}
