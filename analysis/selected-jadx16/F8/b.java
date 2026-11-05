package F8;

import A9.C;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.melody.common.util.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: OPOv1Wrapper.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f1008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1009c = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1010j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1011k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1012l = 20;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1013m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1014n = 20;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1015o = MspSdkCode.EXCEPTION_CODE_2000_DOWN_APP;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1016p = -1;

    public static int b(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10++;
            byte b3 = bArr[i10];
            if ((b3 & 128) == 0) {
                return ((b3 & 127) << (i12 * 7)) | i11;
            }
            i11 |= (b3 & 127) << (i12 * 7);
            i12++;
        }
    }

    public final ArrayList c() {
        if (this.f1011k == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f1011k);
        this.f1011k.clear();
        return arrayList;
    }

    public final Object clone() throws CloneNotSupportedException {
        b bVar;
        CloneNotSupportedException e5;
        try {
            bVar = (b) super.clone();
            try {
                bVar.f1011k = new ArrayList();
                return bVar;
            } catch (CloneNotSupportedException e10) {
                e5 = e10;
                I8.a.f("OPOv1Wrapper", "clone throws CloneNotSupportedException:" + e5);
                return bVar;
            }
        } catch (CloneNotSupportedException e11) {
            bVar = null;
            e5 = e11;
        }
    }

    public final B8.a d(byte[] bArr) {
        int length = bArr.length;
        B8.a aVar = new B8.a();
        if (bArr.length < 4) {
            I8.a.l("OPOv1Wrapper", "parseLinkLayerPacket, length is invalid with data = " + Zb.a.g(bArr));
            return null;
        }
        int i10 = b(bArr) > 127 ? 2 : 1;
        int i11 = bArr[i10 + 1] & 3;
        if (bArr[0] != -86) {
            I8.a.l("OPOv1Wrapper", "parseLinkLayerPacket length is invalid with data = " + Zb.a.g(bArr));
            return null;
        }
        if (i11 == 0) {
            aVar.f347c = false;
            aVar.f345a = Arrays.copyOfRange(bArr, i10 + 3, bArr.length);
            aVar.f346b = true;
            return aVar;
        }
        I8.a.a("OPOv1Wrapper", "parseLinkLayerPacket controlFSNInfo is multi package.");
        aVar.f347c = true;
        aVar.f345a = Arrays.copyOfRange(bArr, i10 + 4, bArr.length);
        if (3 != i11) {
            aVar.f346b = false;
            return aVar;
        }
        I8.a.a("OPOv1Wrapper", "parseLinkLayerPacket Receive all frame.");
        aVar.f346b = true;
        return aVar;
    }

    public final List<byte[]> e(byte[] bArr) {
        int length = bArr.length;
        u.a aVar = I8.a.f1526a;
        if (u.l()) {
            StringBuilder sb2 = new StringBuilder("Enter spliceMTUPackage, leftDataLen = ");
            sb2.append(this.f1009c);
            sb2.append(", totalDataLen = ");
            sb2.append(this.f1010j);
            sb2.append(", dataContentBytes.length = ");
            byte[] bArr2 = this.f1008b;
            sb2.append(bArr2 != null ? Integer.valueOf(bArr2.length) : "null");
            sb2.append(", dataLen = ");
            sb2.append(length);
            sb2.append(" data=");
            sb2.append(Zb.a.g(bArr));
            I8.a.a("OPOv1Wrapper", sb2.toString());
        }
        if (-86 != bArr[0] || this.f1010j != 0) {
            I8.a.c("OPOv1Wrapper", new C(this, 7));
            if (length != this.f1009c && -86 == bArr[0]) {
                I8.a.l("OPOv1Wrapper", "spliceMTUPackage pre mtu data content invalid, drop it. data=" + Zb.a.g(this.f1008b));
                this.f1010j = 0;
                this.f1009c = 0;
                this.f1008b = null;
                return e(bArr);
            }
            byte[] bArr3 = this.f1008b;
            if (bArr3 != null) {
                byte[] bArr4 = new byte[bArr3.length + bArr.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                System.arraycopy(bArr, 0, bArr4, bArr3.length, bArr.length);
                this.f1008b = bArr4;
            }
            int i10 = this.f1009c;
            if (length >= i10) {
                if (length == i10) {
                    I8.a.a("OPOv1Wrapper", "spliceMTUPackage data content len equal mLeftDataLen.");
                    this.f1010j = 0;
                    this.f1009c = 0;
                    byte[] bArr5 = this.f1008b;
                    if (bArr5 != null) {
                        this.f1011k.add(bArr5);
                    }
                    return c();
                }
                I8.a.a("OPOv1Wrapper", "spliceMTUPackage data content len more than mLeftDataLen.");
                byte[] bArr6 = this.f1008b;
                if (bArr6 != null) {
                    this.f1011k.add(Arrays.copyOf(bArr6, this.f1010j));
                    byte[] bArr7 = this.f1008b;
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr7, this.f1010j, bArr7.length);
                    this.f1010j = 0;
                    this.f1009c = 0;
                    if (-86 == bArrCopyOfRange[0]) {
                        return e(bArrCopyOfRange);
                    }
                }
                return c();
            }
            I8.a.a("OPOv1Wrapper", "spliceMTUPackage data content len less than mLeftDataLen.");
            this.f1009c -= length;
        } else {
            if (length < 9) {
                I8.a.l("OPOv1Wrapper", "spliceMTUPackage strDataContentHex length is invalid with data = " + Zb.a.g(bArr));
                return c();
            }
            int iB = b(bArr);
            int i11 = iB + 1 + (iB > 127 ? 2 : 1);
            if (i11 == bArr.length) {
                this.f1011k.add(bArr);
                return c();
            }
            if (i11 < bArr.length) {
                I8.a.c("OPOv1Wrapper", new a(i11, 0, bArr));
                this.f1011k.add(Arrays.copyOf(bArr, i11));
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i11, bArr.length);
                this.f1010j = 0;
                this.f1009c = 0;
                return -86 == bArrCopyOfRange2[0] ? e(bArrCopyOfRange2) : c();
            }
            StringBuilder sbK = Va.b.k(i11, length, "spliceMTUPackage frame incomplete, frameLength > dataContent, frameLength= ", ", dataLen = ", ", data=");
            sbK.append(Zb.a.g(bArr));
            I8.a.l("OPOv1Wrapper", sbK.toString());
            this.f1008b = bArr;
            this.f1010j = i11;
            this.f1009c = i11 - bArr.length;
        }
        return c();
    }
}
