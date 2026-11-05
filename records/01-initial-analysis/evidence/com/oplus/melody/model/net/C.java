package com.oplus.melody.model.net;

import M8.F;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.heytap.headset.HeyMelodyApplication;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.melody.alive.component.speechfind.SpeechFindManager;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0736j;
import com.oplus.melody.common.util.C0740n;
import com.oplus.melody.common.util.C0744s;
import com.oplus.melody.common.util.K;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.DigestInputStream;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;

/* JADX INFO: compiled from: SmartHomeIotCallHelperServerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f18958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f18959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap f18961m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CompletableFuture<Long> f18962n;

    /* JADX INFO: compiled from: SmartHomeIotCallHelperServerImpl.java */
    public class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18963a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.oplus.melody.model.repository.zenmode.c f18964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f18965c;

        public a(com.oplus.melody.model.repository.zenmode.c cVar, String str, String str2) {
            this.f18964b = cVar;
            this.f18965c = str;
        }

        @Override // com.oplus.melody.model.net.h
        public final void a(long j10, long j11) {
            if (j11 <= 0 || j10 < 0 || j10 > j11) {
                return;
            }
            int i10 = (int) ((j10 * 100.0f) / j11);
            com.oplus.melody.model.repository.zenmode.c cVar = this.f18964b;
            if (cVar != null && i10 != this.f18963a) {
                cVar.d(i10, this.f18965c);
            }
            this.f18963a = i10;
        }
    }

    /* JADX INFO: compiled from: SmartHomeIotCallHelperServerImpl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f18966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SecretKeySpec f18967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E f18968c;

        public b(String str, SecretKeySpec secretKeySpec, E e5) {
            this.f18966a = str;
            this.f18967b = secretKeySpec;
            this.f18968c = e5;
        }
    }

    public C() {
        HeyMelodyApplication heyMelodyApplication = C0736j.f18650a;
        this.f18959k = Integer.toString(K.j(heyMelodyApplication));
        this.f18958j = K.t(heyMelodyApplication) ? "2" : "1";
        this.f18960l = "pall";
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture<File> a(final String str, final String str2, final String str3, final com.oplus.melody.model.repository.zenmode.c cVar) {
        final long jNanoTime = System.nanoTime();
        final String string = UUID.randomUUID().toString();
        return r().thenCompose(new Function() { // from class: com.oplus.melody.model.net.A
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                this.f18950a.getClass();
                com.oplus.melody.model.repository.zenmode.c cVar2 = cVar;
                String str4 = str;
                String str5 = string;
                g.f18977b.put(str5, new C.a(cVar2, str4, str5));
                androidx.collection.a aVar = new androidx.collection.a();
                aVar.put("Melody-Download-Uuid", str5);
                return ((E) obj).m(str4, aVar);
            }
        }).thenApply((Function<? super U, ? extends U>) new Function() { // from class: com.oplus.melody.model.net.B
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str4 = string;
                String str5 = str3;
                try {
                    InputStream inputStreamX = ((okhttp3.v) obj).g().X();
                    try {
                        File file = new File(C0736j.f18650a.getCacheDir(), str4);
                        String str6 = str2;
                        if (str6 == null || str6.isEmpty()) {
                            C0740n.t(file, inputStreamX);
                        } else {
                            MessageDigest messageDigest = MessageDigest.getInstance(str5);
                            C0740n.t(file, new DigestInputStream(inputStreamX, messageDigest));
                            if (!str6.equalsIgnoreCase(com.oplus.melody.common.util.E.c(messageDigest.digest()))) {
                                inputStreamX.close();
                                throw MelodyException.e(0, "Failed to download " + str);
                            }
                        }
                        inputStreamX.close();
                        return file;
                    } catch (Throwable th) {
                        try {
                            inputStreamX.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    com.oplus.melody.common.util.u.i("SmartHomeIotCallHelper", "downloadResource", e);
                    throw MelodyException.e(0, "Failed to download " + str);
                } catch (NoSuchAlgorithmException e10) {
                    e = e10;
                    com.oplus.melody.common.util.u.i("SmartHomeIotCallHelper", "downloadResource", e);
                    throw MelodyException.e(0, "Failed to download " + str);
                }
            }
        }).whenComplete(new BiConsumer(string, jNanoTime) { // from class: com.oplus.melody.model.net.p

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f18991a;

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                g.f18977b.remove(this.f18991a);
                Pattern pattern = com.oplus.melody.common.util.u.f18668a;
            }
        });
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture c(ArrayList arrayList) {
        androidx.collection.a aVarP = p();
        aVarP.put("productId", TextUtils.join(",", arrayList));
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new o(this, aVarP, 0));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture d(int i10, String str, String str2) {
        androidx.collection.a aVarP = p();
        aVarP.put("productId", str);
        aVarP.put("language", str2);
        aVarP.put("color", Integer.toString(i10));
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new r(this, aVarP, 2));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture e(int i10, String str, String str2) {
        androidx.collection.a aVarP = p();
        ArrayList arrayList = new ArrayList();
        androidx.collection.a aVar = new androidx.collection.a();
        if (!TextUtils.isEmpty(str)) {
            aVar.put("productId", str.toUpperCase());
        }
        aVar.put("language", str2);
        aVar.put("color", Integer.toString(i10));
        arrayList.add(aVar);
        aVarP.put("imageInfoList", arrayList);
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new r(this, aVarP, 0));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture<String> f(String str, String str2, String str3, String str4, String str5, String str6) {
        androidx.collection.a aVarP = p();
        aVarP.put("productId", str2);
        aVarP.put("language", str6);
        aVarP.put("softwareVersion", str4);
        aVarP.put("macAddress", C0740n.j(str));
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new o(this, aVarP, 4));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture g(String str, int i10, int i11, String str2) {
        androidx.collection.a aVarP = p();
        aVarP.put("seriesId", Integer.valueOf(i11));
        aVarP.put("productId", str);
        aVarP.put("language", str2);
        aVarP.put("color", Integer.toString(i10));
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new o(this, aVarP, 2));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture h(int i10, String str, String str2) {
        androidx.collection.a aVarP = p();
        aVarP.put("productId", str);
        aVarP.put("language", str2);
        aVarP.put("color", Integer.toString(i10));
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new s(this, aVarP, 1));
    }

    @Override // T8.b, android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        String str;
        String str2;
        Bundle data = message.getData();
        switch (message.what) {
            case MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP /* 2001 */:
                M8.o oVar = F.f2306c;
                F.c(message, k(data.getInt("intColor", 0), data.getString(SpeechFindManager.TYPE), data.getString("productId")));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION /* 2002 */:
                M8.o oVar2 = F.f2306c;
                F.c(message, m(data.getString("arg1"), data.getString("arg2"), data.getString("arg3")));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME /* 2003 */:
                M8.o oVar3 = F.f2306c;
                String string = data.getString("arg1");
                if (string == null) {
                    string = "";
                }
                String string2 = data.getString("arg2");
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = data.getString("arg3");
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = data.getString("arg4");
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = data.getString("arg5");
                if (string5 == null) {
                    string5 = "";
                }
                String string6 = data.getString("arg6");
                if (string6 == null) {
                    str2 = string5;
                    str = "";
                } else {
                    String str3 = string5;
                    str = string6;
                    str2 = str3;
                }
                F.c(message, f(string, string2, string3, string4, str2, str));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL /* 2004 */:
                M8.o oVar4 = F.f2306c;
                F.c(message, h(data.getInt("intColor", 0), data.getString("productId"), data.getString("language")));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP /* 2005 */:
                M8.o oVar5 = F.f2306c;
                F.c(message, d(data.getInt("intColor", 0), data.getString("productId"), data.getString("language")));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK /* 2006 */:
                M8.o oVar6 = F.f2306c;
                F.c(message, c(data.getStringArrayList("productIds")));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION /* 2007 */:
                M8.o oVar7 = F.f2306c;
                F.c(message, e(data.getInt("intColor", 0), data.getString("productId"), data.getString("language")));
                return true;
            case MspSdkCode.EXCEPTION_CODE_2008_METHOD_ERROR_TYPE /* 2008 */:
            default:
                return false;
            case 2009:
                String string7 = data.getString("fileUrl");
                String string8 = data.getString("checkCode");
                String string9 = data.getString("algorithm");
                M8.o oVar8 = F.f2306c;
                F.c(message, a(string7 != null ? string7 : "", string8, string9, new p025ba.z(message, 1)));
                return true;
            case 2010:
                M8.o oVar9 = F.f2306c;
                F.c(message, i(data.getInt("intColor", 0), data.getString("productId"), data.getString("language")));
                return true;
            case 2011:
                M8.o oVar10 = F.f2306c;
                F.c(message, g(data.getString("productId"), data.getInt("intColor", 0), data.getInt("seriesId"), data.getString("language")));
                return true;
            case 2012:
                M8.o oVar11 = F.f2306c;
                F.c(message, r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new k(this, 2)));
                return true;
            case 2013:
                M8.o oVar12 = F.f2306c;
                F.c(message, j(data.getInt("arg2"), data.getInt("arg3"), data.getString("arg1")));
                return true;
            case 2014:
                M8.o oVar13 = F.f2306c;
                int i10 = data.getInt("arg1");
                androidx.collection.a aVarP = p();
                aVarP.put("dictId", Integer.toString(i10));
                F.c(message, r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new o(this, aVarP, 1)));
                return true;
        }
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture i(int i10, String str, String str2) {
        androidx.collection.a aVarP = p();
        aVarP.put("productId", str);
        aVarP.put("language", str2);
        aVarP.put("color", Integer.toString(i10));
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new r(this, aVarP, 1));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture j(int i10, int i11, String str) {
        androidx.collection.a aVarP = p();
        aVarP.put("productId", str);
        aVarP.put("color", Integer.toString(i10));
        aVarP.put("moduleId", Integer.toString(i11));
        S8.b.a().f();
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new s(this, aVarP, 0));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture k(int i10, final String str, String str2) {
        final androidx.collection.a aVarP = p();
        aVarP.put("productId", str2);
        aVarP.put("color", Integer.toString(i10));
        return r().thenCompose(new Function() { // from class: com.oplus.melody.model.net.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                final E e5 = (E) obj;
                C c4 = this.f18992a;
                c4.getClass();
                final String str3 = str;
                return c4.o(aVarP, new BiFunction() { // from class: com.oplus.melody.model.net.y
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj2, Object obj3) {
                        return e5.b(str3, (Map) obj2, (String) obj3);
                    }
                });
            }
        });
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture<String> l() {
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new o(this, p(), 3));
    }

    @Override // com.oplus.melody.model.net.m
    public final CompletableFuture<String> m(final String str, final String str2, final String str3) {
        androidx.collection.a aVarP = p();
        aVarP.put("language", str);
        aVarP.put("productId", str2);
        aVarP.put("color", str3);
        com.oplus.melody.common.util.u.c("SmartHomeIotCallHelper", new Supplier() { // from class: com.oplus.melody.model.net.z
            @Override // java.util.function.Supplier
            public final Object get() {
                return "requestZenModeInfoInside: " + str + " " + str2 + " " + str3;
            }
        });
        return r().thenCompose((Function<? super E, ? extends CompletionStage<U>>) new o(this, aVarP, 5));
    }

    public final CompletableFuture<String> o(Map<String, ?> map, BiFunction<Map<String, String>, String, CompletableFuture<String>> biFunction) {
        int iB;
        SecretKeySpec secretKeySpec = q(this.f18960l).f18967b;
        Object obj = map.get("color");
        String strC = null;
        if (obj != null && ((iB = com.oplus.melody.common.util.E.b(-1, obj)) < 0 || iB > 16)) {
            StringBuilder sbL = Va.b.l(iB, "检测到颜色错误：", " pid=");
            sbL.append(map.get("productId"));
            String string = sbL.toString();
            if (iB == -1) {
                throw MelodyException.e(0, string);
            }
            com.oplus.melody.common.util.u.w("SmartHomeIotCallHelper", string, null);
        }
        androidx.collection.a aVar = new androidx.collection.a();
        S8.b.a().c();
        aVar.put("Content-Type", "application/json");
        aVar.put("appid", "earphone");
        aVar.put("ts", String.valueOf(System.currentTimeMillis()));
        aVar.put("nonce", UUID.randomUUID().toString());
        aVar.put("sv", "v1");
        String strM = C0744s.m(map);
        byte[] bytes = strM.getBytes(StandardCharsets.UTF_8);
        try {
            Mac mac = Mac.getInstance("HmacSha1");
            mac.init(secretKeySpec);
            strC = com.oplus.melody.common.util.E.c(mac.doFinal(bytes));
        } catch (InvalidKeyException | NoSuchAlgorithmException e5) {
            com.oplus.melody.common.util.u.i("SmartHomeIotCallHelper", "request data sign failure:", e5);
        }
        aVar.put("sign", strC);
        return biFunction.apply(aVar, strM);
    }

    public final androidx.collection.a p() {
        androidx.collection.a aVar = new androidx.collection.a();
        aVar.put("platform", "android");
        aVar.put("channel", this.f18958j);
        aVar.put("versionCode", this.f18959k);
        return aVar;
    }

    public final b q(String str) {
        ConcurrentHashMap concurrentHashMap = this.f18961m;
        b bVar = (b) concurrentHashMap.get(str);
        return bVar == null ? (b) concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.oplus.melody.model.net.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str2 = (String) obj;
                C c4 = this.f19008a;
                c4.getClass();
                xe.b bVarD = oe.c.D(str2);
                kotlin.jvm.internal.c cVarA = kotlin.jvm.internal.k.a(InterfaceC0757a.class);
                D5.h hVar = re.a.f26870b;
                if (hVar == null) {
                    throw new IllegalStateException("KoinApplication has not been started");
                }
                InterfaceC0757a interfaceC0757a = (InterfaceC0757a) ((ye.b) hVar.f667b).f29200d.a(cVarA, bVarD, null);
                if (interfaceC0757a == null) {
                    if ("pall".equals(str2)) {
                        throw MelodyException.e(0, "fetchUrlRecord fallback failed");
                    }
                    return c4.q("pall");
                }
                Pair<String, String> pairA = interfaceC0757a.a();
                StringBuilder sbD = p026bb.c.d("fetchUrlRecord ", str2, " host='");
                sbD.append(pairA.e());
                sbD.append("'");
                com.oplus.melody.common.util.u.x("SmartHomeIotCallHelper", sbD.toString());
                String strE = pairA.e();
                String strF = pairA.f();
                okhttp3.q qVar = g.f18976a;
                retrofit2.t.b bVar2 = new retrofit2.t.b();
                bVar2.a(strE);
                okhttp3.q qVarA = g.a();
                Objects.requireNonNull(qVarA, "client == null");
                bVar2.f27027b = qVarA;
                C0759c c0759c = C0759c.f18971a;
                ArrayList arrayList = bVar2.f27029d;
                Objects.requireNonNull(c0759c, "factory == null");
                arrayList.add(c0759c);
                return new C.b(strE, new SecretKeySpec(strF.getBytes(StandardCharsets.UTF_8), "HmacSha1"), (E) bVar2.b().b(E.class));
            }
        }) : bVar;
    }

    public final CompletableFuture<E> r() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.melody.model.net.w
            @Override // java.util.function.Supplier
            public final Object get() {
                C c4 = this.f19007a;
                return c4.q(c4.f18960l).f18968c;
            }
        });
    }
}
