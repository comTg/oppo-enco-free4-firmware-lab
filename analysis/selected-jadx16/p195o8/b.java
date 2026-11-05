package p195o8;

import java.util.HashMap;

/* JADX INFO: compiled from: PacketFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f25663b = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Integer> f25664a = new HashMap<>();

    /* JADX INFO: compiled from: PacketFactory.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25665a = new b();
    }

    public static p195o8.a b(p195o8.a aVar, byte[] bArr) {
        return new p195o8.a((aVar.f25658a & 32767) | 32768, aVar.f25659b & 255, bArr);
    }

    public final p195o8.a a(String str, int i10, byte[] bArr) {
        int iIntValue;
        synchronized (this) {
            try {
                Integer num = this.f25664a.get(str);
                int i11 = 0;
                if (num == null) {
                    num = 0;
                }
                iIntValue = num.intValue();
                int i12 = iIntValue + 1;
                if (i12 <= 255) {
                    i11 = i12;
                }
                this.f25664a.put(str, Integer.valueOf(i11));
            } catch (Throwable th) {
                throw th;
            }
        }
        return new p195o8.a(i10, iIntValue, bArr);
    }
}
