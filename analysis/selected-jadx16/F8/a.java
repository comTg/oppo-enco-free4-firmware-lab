package F8;

import com.oplus.melody.btsdk.api.data.OneshotStateInfo;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f1006c;

    public /* synthetic */ a(int i10, int i11, byte[] bArr) {
        this.f1004a = i11;
        this.f1005b = i10;
        this.f1006c = bArr;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f1004a) {
            case 0:
                return "spliceMTUPackage,frameLength < dataContent " + this.f1005b + " < " + this.f1006c.length;
            default:
                return OneshotStateInfo.initRspData$lambda$0(this.f1005b, this.f1006c);
        }
    }
}
