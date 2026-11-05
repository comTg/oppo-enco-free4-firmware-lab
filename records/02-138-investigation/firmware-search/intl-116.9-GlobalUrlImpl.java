package K6;

import A6.g;
import android.util.Base64;
import com.oplus.melody.common.util.A;
import com.oplus.melody.common.util.C0818m;
import com.oplus.melody.common.util.K;
import com.oplus.melody.model.net.InterfaceC0843a;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import kotlin.Pair;

/* JADX INFO: compiled from: GlobalUrlImpl.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0843a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2766a = new a();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    @Override // com.oplus.melody.model.net.InterfaceC0843a
    public final Pair<String, String> a() {
        String str;
        String strC;
        String str2 = "";
        String strA = C0818m.a();
        if (C0818m.f19504c.contains(strA)) {
            str = "in";
        } else if (C0818m.f19502a.contains(strA)) {
            str = "eu";
        } else {
            str = C0818m.f19503b.contains(strA) ? "us" : "sg";
        }
        String strF = g.f("iot-earbuds-", str, ".allawnos.com");
        byte[] bytes = strF.getBytes(StandardCharsets.UTF_8);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes);
            strC = K.c(messageDigest.digest());
        } catch (Exception e10) {
            A.o(5, "MelodyTextUtils", "toDigestString", e10);
            strC = "";
        }
        if (strC != null) {
            switch (strC) {
                case "5d2979b132ee412c9f4454b8606c869311d8df1693db0938cbdfaa11ca7b9aa3":
                    str2 = "[application key constant omitted]";
                    break;
                case "daa3ce442a9626d1c78652a13cd13140bf0021d09efd0e911e94ac70413c53c4":
                    str2 = "[application key constant omitted]";
                    break;
                case "fae5b3fe7788745986169cc624d8a356212f8778b3a6a3922692df60bb2bfced":
                case "9a5a8431f01ed6e12aef05f34dc6bead1ef6b0a45592725dffe15311b8605f1a":
                    str2 = "[application key constant omitted]";
                    break;
                default:
                    A.h("GlobalUrl", "getKey unknown ".concat(strF));
                    break;
            }
        } else {
            A.h("GlobalUrl", "getKey unknown ".concat(strF));
        }
        return new Pair<>(g.f("https://", strF, "/"), new String(Base64.decode(str2, 8), StandardCharsets.UTF_8));
    }
}
