package p195o8;

import Z4.e;
import com.oplus.melody.btsdk.protocol.SDKException;
import com.oplus.melody.common.util.u;
import java.util.Locale;
import p083g0.f;

/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f25661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25662e;

    public a(byte[] bArr) throws SDKException {
        this.f25662e = 101;
        int length = bArr.length - 5;
        if (length < 0) {
            throw new SDKException();
        }
        int iN = e.n(bArr, 0, 2, true);
        this.f25658a = iN;
        this.f25659b = bArr[2] & 255;
        int iN2 = e.n(bArr, 3, 2, true);
        if (iN2 > length) {
            this.f25660c = length;
            String str = String.format(Locale.CHINA, "检测到包长度错误：cmd=%04x expect %d but %d", Integer.valueOf(iN), Integer.valueOf(iN2), Integer.valueOf(length));
            u.a aVar = I8.a.f1526a;
            u.w("Packet", str, null);
        } else {
            this.f25660c = iN2;
        }
        byte[] bArr2 = new byte[length];
        this.f25661d = bArr2;
        if (length > 0) {
            System.arraycopy(bArr, 5, bArr2, 0, length);
        }
    }

    public final int a() {
        return ((this.f25659b & 255) << 16) | (this.f25658a & 32767);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Packet{key=0x");
        sb2.append(Integer.toHexString(a()));
        sb2.append(" len=");
        sb2.append(this.f25660c);
        sb2.append(", productType=");
        return f.d(sb2, this.f25662e, "}");
    }

    public a(int i10, byte[] bArr) {
        this.f25662e = 101;
        this.f25658a = i10;
        this.f25659b = 0;
        this.f25661d = bArr;
        this.f25660c = bArr.length;
    }

    public a(int i10, int i11, byte[] bArr) {
        this.f25662e = 101;
        this.f25658a = i10;
        this.f25659b = i11;
        this.f25661d = bArr;
        this.f25660c = bArr.length;
    }
}
