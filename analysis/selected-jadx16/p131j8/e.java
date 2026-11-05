package p131j8;

/* JADX INFO: compiled from: UpgradeInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24419c;

    public e(int i10, byte[] bArr) {
        this.f24418b = bArr[i10];
        byte b3 = bArr[i10 + 1];
        this.f24419c = (b3 & 1) != 0;
        if ((b3 & 2) != 0) {
            this.f24417a = 1;
        } else {
            this.f24417a = 0;
        }
    }

    public final String toString() {
        return "Device type = " + this.f24418b + ", support ota = " + this.f24419c + ", ota type = " + this.f24417a;
    }
}
