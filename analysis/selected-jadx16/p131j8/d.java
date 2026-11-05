package p131j8;

import A9.C0357j;
import D3.k;
import com.oplus.melody.common.util.C0740n;
import com.oplus.melody.common.util.C0741o;
import com.oplus.melody.common.util.C0742p;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.a;
import kotlin.jvm.internal.i;
import p256sd.b;

/* JADX INFO: compiled from: UpgradeFileInfo.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f24412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f24414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f24415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f24416e;
    public final b f;

    public d(int i10, File file) {
        i.e(file, "file");
        this.f24412a = file;
        this.f24413b = i10;
        final int i11 = 0;
        this.f24414c = a.a(new Fd.a(this) { // from class: j8.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f24411b;

            {
                this.f24411b = this;
            }

            @Override // Fd.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return C0742p.e(this.f24411b.f24412a);
                    default:
                        byte[] bArrL = C0740n.l(this.f24411b.f24412a, "MD5");
                        return bArrL == null ? new byte[0] : bArrL;
                }
            }
        });
        this.f24415d = a.a(new k(this, 8));
        this.f24416e = a.a(new C0357j(this, 13));
        final int i12 = 1;
        this.f = a.a(new Fd.a(this) { // from class: j8.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f24411b;

            {
                this.f24411b = this;
            }

            @Override // Fd.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return C0742p.e(this.f24411b.f24412a);
                    default:
                        byte[] bArrL = C0740n.l(this.f24411b.f24412a, "MD5");
                        return bArrL == null ? new byte[0] : bArrL;
                }
            }
        });
    }

    public final C0741o.b a(int i10) {
        List<C0741o.b> sectionList;
        if (i10 < 0 || i10 >= b() || (sectionList = ((C0741o) this.f24414c.getValue()).getSectionList()) == null) {
            return null;
        }
        return sectionList.get(i10);
    }

    public final int b() {
        return ((Number) this.f24416e.getValue()).intValue();
    }

    public final int c() {
        List<C0741o.b> sectionList = ((C0741o) this.f24414c.getValue()).getSectionList();
        if (sectionList == null) {
            sectionList = Collections.EMPTY_LIST;
        }
        Iterator<C0741o.b> it = sectionList.iterator();
        int sizeCompress = 0;
        while (it.hasNext()) {
            sizeCompress += it.next().getSizeCompress();
        }
        return sizeCompress;
    }
}
