package p155l9;

import A9.AbstractC0350c;
import A9.B;
import Aa.n;
import B9.A;
import E9.b;
import Fa.l;
import H.f;
import M8.C0403c;
import M8.C0405e;
import M8.C0412l;
import M8.D;
import M8.F;
import M8.G;
import M8.H;
import M8.L;
import M8.N;
import M8.o;
import R7.j;
import Z4.e;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC0534s;
import androidx.media3.exoplayer.C0556w;
import com.heytap.headset.HeyMelodyApplication;
import com.heytap.headset.R;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.melody.btsdk.api.data.UpgradeStateInfo;
import com.oplus.melody.btsdk.api.data.VersionInfo;
import com.oplus.melody.common.addon.a;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0736j;
import com.oplus.melody.common.util.C0740n;
import com.oplus.melody.common.util.C0741o;
import com.oplus.melody.common.util.C0742p;
import com.oplus.melody.common.util.I;
import com.oplus.melody.common.util.K;
import com.oplus.melody.common.util.P;
import com.oplus.melody.common.util.r;
import com.oplus.melody.common.util.u;
import com.oplus.melody.model.net.data.FirmwareInfoDO;
import com.oplus.melody.model.net.m;
import com.oplus.melody.model.repository.earphone.AbstractC0764c;
import com.oplus.melody.model.repository.earphone.DeviceVersionDTO;
import com.oplus.melody.model.repository.earphone.EarphoneDTO;
import com.oplus.melody.model.repository.earphone.T;
import com.oplus.melody.model.repository.firmware.FirmwareDTO;
import com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO;
import com.oplus.melody.track.constant.AppConstant$OtaState;
import i9.h;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p016b0.C0627c;
import p025ba.z;
import p026bb.c;
import p026bb.s;
import p262t4.d;

/* JADX INFO: compiled from: FirmwareRepositoryServerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f24992l = Pattern.compile("^(\\d+)_([\\da-zA-Z]+)_(\\d+)(?:_(\\d+))?");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0412l f24993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f24994k;

    public q() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f24993j = new C0412l(1L);
        this.f24994k = new ConcurrentHashMap();
    }

    @Override // p155l9.a
    public final void a(String str) {
        u.b("FirmwareRepository", "start cancel Upgrade -----");
        HeyMelodyApplication heyMelodyApplication = C0736j.f18650a;
        c.g(heyMelodyApplication, DataTypeConstants.DEBUG_TYPE, "param_address", str, heyMelodyApplication);
    }

    @Override // p155l9.a
    public final void b(UpgradeStateInfo upgradeStateInfo) {
        String str = upgradeStateInfo.mAddress;
        r rVarR = r(str);
        if (u.l()) {
            u.b("FirmwareRepository", "finishUpgrade oldStatus=" + rVarR.f24997c.get() + ", upgradeStatus=" + upgradeStateInfo.mUpgradeFinishStatus + ", address=" + u.r(str) + ", upgradeType=" + rVarR.f25000g);
        }
        if (i(str)) {
            C0405e.l(rVarR.f24995a, upgradeStateInfo);
            boolean z6 = upgradeStateInfo.mUpgradeFinishStatus == 0;
            EarphoneDTO earphoneDTOW = AbstractC0764c.E().w(str);
            if (earphoneDTOW != null) {
                androidx.lifecycle.u<FirmwareDTO> uVar = rVarR.f24996b;
                e.I(earphoneDTOW.getProductId(), str, rVarR.f25000g == 0 ? 2 : 1, AppConstant$OtaState.UPGRADE_SUCCESS.getState() + upgradeStateInfo.mUpgradeFinishStatus, T.s(earphoneDTOW), uVar.d() != null ? uVar.d().getSoftwareVersion() : "");
            }
            int i10 = z6 ? 3 : 4;
            u.c("FirmwareRepositoryValueHolder", new n(rVarR, i10, 10));
            rVarR.f24997c.set(i10);
            if (z6 || !T.o(earphoneDTOW)) {
                rVarR.b(null, 0L);
            } else {
                rVarR.b(new j(this, str, 0), TimeUnit.MINUTES.toMillis(10L));
            }
        }
    }

    @Override // p155l9.a
    public final AbstractC0534s<FirmwareDTO> c(String str) {
        return r(str).f24996b;
    }

    @Override // p155l9.a
    public final AbstractC0534s<FirmwareUpgradeStateDTO> d(String str) {
        r rVarR = r(str);
        return C0405e.h(rVarR.f24995a, new C0556w(rVarR, 24));
    }

    @Override // p155l9.a
    public final int f(String str) {
        return r(str).f24997c.get();
    }

    @Override // p155l9.a
    public final int g(String str) {
        return r(str).f25000g;
    }

    @Override // p155l9.a
    public final boolean h(String str) {
        return r(str).f;
    }

    @Override // T8.b, android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = 10;
        Bundle data = message.getData();
        int i11 = 1;
        switch (message.what) {
            case 16001:
                o oVar = F.f2306c;
                F.h(message, r(data.getString("arg1")).f24996b);
                return true;
            case 16002:
                o oVar2 = F.f2306c;
                F.h(message, d(data.getString("arg1")));
                return true;
            case 16003:
                o oVar3 = F.f2306c;
                F.c(message, l(data.getString("arg1"), data.getString("arg2"), data.getString("arg3"), data.getString("arg4"), data.getString("arg5")));
                return true;
            case 16004:
                FirmwareDTO firmwareDTO = (FirmwareDTO) r.g(data, "arg2", FirmwareDTO.class);
                String string = data.getString("arg1");
                if (string != null && firmwareDTO != null) {
                    o oVar4 = F.f2306c;
                    F.c(message, q(string, firmwareDTO, new z(message, i11)));
                    return true;
                }
                break;
            case 16006:
                m(data.getString("arg1"));
                break;
            case 16009:
                String string2 = data.getString("arg1");
                int i12 = data.getInt("arg2");
                r rVarR = r(string2);
                rVarR.getClass();
                u.c("FirmwareRepositoryValueHolder", new n(rVarR, i12, i10));
                rVarR.f24997c.set(i12);
                break;
            case 16010:
                String string3 = data.getString("arg1");
                int i13 = data.getInt("arg2");
                r rVarR2 = r(string3);
                rVarR2.getClass();
                u.c("FirmwareRepositoryValueHolder", new D(rVarR2, i13, 7));
                rVarR2.f25000g = i13;
                break;
            case 16012:
                o((EarphoneDTO) r.g(data, "arg2", EarphoneDTO.class), data.getString("arg1"));
                break;
            case 16013:
                int i14 = data.getInt("arg1");
                String string4 = data.getString("arg2");
                File file = new File(data.getString("arg3"));
                StringBuilder sbJ = p023b8.c.j(i14, "startLocalUpgrade ", string4, " type=", " file=");
                sbJ.append(file);
                u.f("FirmwareRepository", sbJ.toString());
                r rVarR3 = r(string4);
                rVarR3.getClass();
                u.c("FirmwareRepositoryValueHolder", new n(rVarR3, 2, i10));
                rVarR3.f24997c.set(2);
                v(file, string4, i14);
                break;
            case 16015:
                a(data.getString("arg1"));
                break;
            case 16016:
                FirmwareDTO firmwareDTO2 = (FirmwareDTO) r.g(data, "arg2", FirmwareDTO.class);
                String string5 = data.getString("arg3");
                String string6 = data.getString("arg1");
                if (string6 != null && firmwareDTO2 != null) {
                    o oVar5 = F.f2306c;
                    F.c(message, p(string6, firmwareDTO2, string5, new z(message, i11)));
                    return true;
                }
                break;
            case 16018:
                n(data.getString("arg1"), data.getBoolean("arg2", false));
                break;
        }
        F.g(message, null);
        return true;
    }

    @Override // p155l9.a
    public final boolean i(String str) {
        int i10 = r(str).f24997c.get();
        return i10 == 1 || i10 == 2;
    }

    @Override // p155l9.a
    public final void j(UpgradeStateInfo upgradeStateInfo) {
        r rVarR = r(upgradeStateInfo.mAddress);
        if (u.l()) {
            u.b("FirmwareRepository", "onUpgradeProgress percent=" + upgradeStateInfo.mUpgradePercent + ", address=" + u.r(upgradeStateInfo.mAddress) + ", upgradeType=" + rVarR.f25000g);
        }
        C0405e.l(rVarR.f24995a, upgradeStateInfo);
    }

    @Override // p155l9.a
    public final void k(UpgradeStateInfo upgradeStateInfo) {
        r rVarR = r(upgradeStateInfo.mAddress);
        if (u.l()) {
            u.b("FirmwareRepository", "onUpgradeStart upgradeType=" + rVarR.f25000g + ", address=" + u.r(upgradeStateInfo.mAddress));
        }
        C0405e.l(rVarR.f24995a, upgradeStateInfo);
        EarphoneDTO earphoneDTOW = AbstractC0764c.E().w(upgradeStateInfo.mAddress);
        if (earphoneDTOW != null) {
            e.I(earphoneDTOW.getProductId(), upgradeStateInfo.mAddress, rVarR.f25000g == 0 ? 2 : 1, AppConstant$OtaState.UPGRADE_START.getState(), T.s(earphoneDTOW), "");
        }
    }

    @Override // p155l9.a
    public final CompletableFuture<FirmwareDTO> l(final String str, final String str2, final String str3, final String str4, final String str5) {
        final String string = C0736j.f18650a.getString(R.string.melody_common_language_tag);
        final String strJoin = TextUtils.join(",", Arrays.asList(str, str2, str3, str4, str5, string));
        return this.f24993j.a("requestFirmwareInfo(" + strJoin + ')', false, new f() { // from class: l9.o
            @Override // H.f
            public final Object get() {
                m mVarB = m.b();
                String str6 = str5;
                String str7 = string;
                final String str8 = str;
                final String str9 = str2;
                CompletableFuture<U> completableFutureThenApply = mVarB.f(str8, str9, str3, str4, str6, str7).thenApply((Function<? super String, ? extends U>) new s(mVarB, 9));
                final String str10 = strJoin;
                return completableFutureThenApply.whenComplete((BiConsumer<? super U, ? super Throwable>) new BiConsumer() { // from class: l9.k
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        FirmwareInfoDO firmwareInfoDO = (FirmwareInfoDO) obj;
                        Throwable th = (Throwable) obj2;
                        String version = firmwareInfoDO != null ? firmwareInfoDO.getVersion() : null;
                        u.g("FirmwareRepository", "requestFirmwareInfo(" + str10 + ") version=" + version, th);
                        if (th == null) {
                            AbstractC0764c abstractC0764cE = AbstractC0764c.E();
                            String str11 = str8;
                            String strS = T.s(abstractC0764cE.w(str11));
                            int state = AppConstant$OtaState.REQUEST_RESULT.getState();
                            if (version == null) {
                                version = "";
                            }
                            e.I(str9, str11, 2, state, strS, version);
                        }
                    }
                });
            }
        }).thenApply(new Function() { // from class: l9.p
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                FirmwareInfoDO firmwareInfoDO = (FirmwareInfoDO) obj;
                q qVar = this.f24987a;
                qVar.getClass();
                String str6 = " args=(" + u.e(strJoin) + ')';
                androidx.lifecycle.u<FirmwareDTO> uVar = qVar.r(str).f24996b;
                if (firmwareInfoDO == null) {
                    FirmwareDTO firmwareDTOD = uVar.d();
                    if (firmwareDTOD != null) {
                        return firmwareDTOD;
                    }
                    throw MelodyException.e(404, "Firmware data is null," + str6);
                }
                String str7 = str5;
                if (TextUtils.isEmpty(str7)) {
                    str7 = VersionInfo.VENDOR_CODE_DEFAULT_VERSION;
                }
                FirmwareDTO firmwareDTO = new FirmwareDTO();
                firmwareDTO.setProductId(firmwareInfoDO.getProductId());
                firmwareDTO.setProductName(firmwareInfoDO.getName());
                firmwareDTO.setUpdateInfo(firmwareInfoDO.getUpdateInfo());
                List<FirmwareInfoDO.Content> content = firmwareInfoDO.getContent();
                if (content == null) {
                    content = Collections.EMPTY_LIST;
                }
                for (FirmwareInfoDO.Content content2 : content) {
                    Matcher matcher = q.f24992l.matcher(content2.getName().trim());
                    if (matcher.find()) {
                        String strGroup = matcher.group(2);
                        if ((VersionInfo.HARDWARE_CODE_DEFAULT_VERSION.equalsIgnoreCase(strGroup) || TextUtils.equals(strGroup, str3)) && TextUtils.equals(matcher.group(4), str7)) {
                            u.x("FirmwareRepository", "convertFirmwareInfo MATCH name=" + content2.getName());
                            String strGroup2 = matcher.group(3);
                            firmwareDTO.setName(content2.getName());
                            firmwareDTO.setDownloadUrl(content2.getUrl());
                            firmwareDTO.setDownloadSize(content2.getSize());
                            firmwareDTO.setDownloadSha256(content2.getFirmwareSHA256());
                            firmwareDTO.setSoftwareVersion(strGroup2);
                            firmwareDTO.setHardwareVersion(strGroup);
                            firmwareDTO.setVendorCode(str7);
                            if (!TextUtils.isEmpty(content2.getUpdateInfo())) {
                                firmwareDTO.setUpdateInfo(content2.getUpdateInfo());
                            }
                            C0405e.l(uVar, firmwareDTO);
                            return firmwareDTO;
                        }
                        u.x("FirmwareRepository", "convertFirmwareInfo NOT_MATCH name=" + content2.getName() + str6);
                    } else {
                        u.x("FirmwareRepository", "convertFirmwareInfo NOT_FOUND name=" + content2.getName() + str6);
                    }
                }
                throw MelodyException.e(404, "Firmware not match" + str6);
            }
        });
    }

    @Override // p155l9.a
    public final void m(String str) {
        u.c("FirmwareRepository", new B(str, 29));
        r rVarR = r(str);
        C0405e.l(rVarR.f24995a, null);
        u.c("FirmwareRepositoryValueHolder", new D(rVarR, 255, 7));
        rVarR.f25000g = 255;
        u.c("FirmwareRepositoryValueHolder", new n(rVarR, 0, 10));
        rVarR.f24997c.set(0);
        u.c("FirmwareRepositoryValueHolder", new a(rVarR, 23));
        s sVar = rVarR.f24999e;
        if (sVar != null) {
            sVar.a();
        }
        rVarR.f24999e = null;
        rVarR.b(null, 0L);
    }

    @Override // p155l9.a
    public final void n(String str, boolean z6) {
        r rVarR = r(str);
        rVarR.getClass();
        u.c("FirmwareRepositoryValueHolder", new l(rVarR, z6, 5));
        rVarR.f = z6;
    }

    @Override // p155l9.a
    public final void o(EarphoneDTO earphoneDTO, String str) {
        WhitelistConfigDTO whitelistConfigDTOC = AbstractC0350c.f().c(earphoneDTO.getProductId(), earphoneDTO.getName());
        if (whitelistConfigDTOC == null || whitelistConfigDTOC.getFunction() == null || !com.oplus.melody.common.util.T.e(whitelistConfigDTOC.getFunction().getAutoFirmwareUpdate(), false)) {
            u.x("FirmwareRepository", "startAutoUpgrade NOT_SUPPORT " + earphoneDTO.getProductId() + " for " + u.r(str));
            return;
        }
        u.c("FirmwareRepository", new e(earphoneDTO, str, 1));
        CompletableFuture<FirmwareDTO> completableFutureS = s(earphoneDTO);
        if (T.o(earphoneDTO)) {
            r(str).b(new j(this, str, 1), TimeUnit.SECONDS.toMillis(30L));
            return;
        }
        r(str).b(null, 0L);
        HeyMelodyApplication heyMelodyApplication = C0736j.f18650a;
        if (K.t(heyMelodyApplication)) {
            return;
        }
        I i10 = I.f18609a;
        if (I.c(heyMelodyApplication, "headset_channel")) {
            completableFutureS.thenAccept((Consumer<? super FirmwareDTO>) new b(2, earphoneDTO, heyMelodyApplication));
        }
    }

    @Override // p155l9.a
    public final CompletableFuture<Void> p(final String str, FirmwareDTO firmwareDTO, final String str2, com.oplus.melody.model.repository.zenmode.c cVar) {
        final r rVarR = r(str);
        return q(str, firmwareDTO, cVar).thenAccept((Consumer<? super File>) new Q9.f(this, rVarR, str, 1)).whenCompleteAsync(new BiConsumer() { // from class: l9.d
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Throwable th = (Throwable) obj2;
                q qVar = this.f24934a;
                qVar.getClass();
                r rVar = rVarR;
                String str3 = str;
                if (th != null || rVar.f25000g != 0) {
                    u.i("FirmwareRepository", "startForegroundUpgrade upgradeStatus=" + rVar.f24997c.get() + " upgradeType=" + rVar.f25000g + " address=" + u.r(str3), th);
                    return;
                }
                r rVarR2 = qVar.r(str3);
                s sVar = (s) H.g(str2).e(new G[0]);
                rVarR2.getClass();
                u.c("FirmwareRepositoryValueHolder", new a(rVarR2, 23));
                s sVar2 = rVarR2.f24999e;
                if (sVar2 != null) {
                    sVar2.a();
                }
                rVarR2.f24999e = sVar;
                if (sVar != null) {
                    sVar.b(rVarR2.f24998d);
                }
            }
        }, (Executor) L.c.f2327b);
    }

    public final CompletableFuture<File> q(final String str, final FirmwareDTO firmwareDTO, final com.oplus.melody.model.repository.zenmode.c cVar) {
        final long downloadSize = firmwareDTO.getDownloadSize();
        final String downloadUrl = firmwareDTO.getDownloadUrl();
        final String name = firmwareDTO.getName();
        final String downloadSha256 = firmwareDTO.getDownloadSha256();
        final File file = new File(new File(C0736j.f18650a.getFilesDir(), "melody-model-firmware" + File.separator + firmwareDTO.getProductId()), name);
        return CompletableFuture.supplyAsync(new Supplier() { // from class: l9.c
            @Override // java.util.function.Supplier
            public final Object get() {
                File file2 = file;
                if (!file2.isFile()) {
                    throw MelodyException.e(404, "Firmware not found");
                }
                long j10 = downloadSize;
                if (j10 > 0 && j10 != file2.length()) {
                    throw MelodyException.e(0, "Firmware size changed");
                }
                String string = B9.H.c("melody-model-firmware").getString(name, null);
                String str2 = downloadSha256;
                if (str2 != null && !str2.equalsIgnoreCase(string)) {
                    throw MelodyException.e(0, "Firmware server hash changed");
                }
                if (TextUtils.equals(string, C0740n.m(file2))) {
                    return file2;
                }
                throw MelodyException.e(0, "Firmware client hash changed");
            }
        }).exceptionally((Function) new h(1, file)).thenCompose(new Function() { // from class: l9.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                File file2 = (File) obj;
                final q qVar = this.f24967a;
                qVar.getClass();
                if (file2 != null) {
                    return CompletableFuture.completedFuture(file2);
                }
                com.oplus.melody.model.net.m mVarB = com.oplus.melody.model.net.m.b();
                com.oplus.melody.model.repository.zenmode.c cVar2 = cVar;
                String str2 = downloadUrl;
                final String str3 = downloadSha256;
                CompletableFuture<File> completableFutureA = mVarB.a(str2, str3, "SHA-256", cVar2);
                final File file3 = file;
                final String str4 = name;
                final String str5 = str;
                final long j10 = downloadSize;
                final FirmwareDTO firmwareDTO2 = firmwareDTO;
                return completableFutureA.thenApply(new Function() { // from class: l9.f
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        int firmwareFileCheckFlags;
                        File file4 = (File) obj2;
                        qVar.getClass();
                        long j11 = j10;
                        if (j11 > 0 && j11 != file4.length()) {
                            StringBuilder sbE = p083g0.c.e("Failed to check the file size expect ", j11, " but ");
                            sbE.append(file4.length());
                            throw MelodyException.e(0, sbE.toString());
                        }
                        AbstractC0350c abstractC0350cF = AbstractC0350c.f();
                        FirmwareDTO firmwareDTO3 = firmwareDTO2;
                        WhitelistConfigDTO whitelistConfigDTOC = abstractC0350cF.c(firmwareDTO3.getProductId(), firmwareDTO3.getProductName());
                        if (whitelistConfigDTOC != null && whitelistConfigDTOC.getFunction() != null && (firmwareFileCheckFlags = whitelistConfigDTOC.getFunction().getFirmwareFileCheckFlags()) != 0) {
                            C0741o c0741oE = C0742p.e(file4);
                            if ((firmwareFileCheckFlags & 1) != 0) {
                                String productId = firmwareDTO3.getProductId();
                                C0741o.a headerInfo = c0741oE.getHeaderInfo();
                                String strD = d.D(headerInfo != null ? headerInfo.getProductId() : 0);
                                if (!TextUtils.equals(productId, strD)) {
                                    String strI = Va.b.i("Failed to check PID expect ", productId, " but ", strD);
                                    u.w("FirmwareRepository", strI, null);
                                    throw MelodyException.e(0, strI);
                                }
                            }
                            if (u.k() && (firmwareFileCheckFlags & 4) != 0) {
                                String hardwareVersion = firmwareDTO3.getHardwareVersion();
                                C0741o.a headerInfo2 = c0741oE.getHeaderInfo();
                                String hardVersion = headerInfo2 != null ? headerInfo2.getHardVersion() : null;
                                if (!VersionInfo.HARDWARE_CODE_DEFAULT_VERSION.equalsIgnoreCase(hardwareVersion) && C0742p.b(hardwareVersion, hardVersion) != 0) {
                                    StringBuilder sbN = Va.b.n("Failed to check HW_VER expect ", hardwareVersion, " but ", hardVersion, ", PID=");
                                    sbN.append(firmwareDTO3.getProductId());
                                    u.w("FirmwareRepository", sbN.toString(), null);
                                }
                            }
                            if ((firmwareFileCheckFlags & 2) != 0) {
                                String softwareVersion = firmwareDTO3.getSoftwareVersion();
                                List<C0741o.b> sectionList = c0741oE.getSectionList();
                                if (sectionList == null) {
                                    sectionList = Collections.EMPTY_LIST;
                                }
                                if (sectionList.stream().noneMatch(new P(softwareVersion, 1))) {
                                    StringBuilder sbD = c.d("Failed to check SW_VER expect ", softwareVersion, ", PID=");
                                    sbD.append(firmwareDTO3.getProductId());
                                    String string = sbD.toString();
                                    u.w("FirmwareRepository", string, null);
                                    throw MelodyException.e(0, string);
                                }
                            }
                        }
                        File file5 = file3;
                        boolean zO = C0740n.o(file4, file5);
                        String str6 = str4;
                        if (!zO) {
                            throw MelodyException.e(0, "Failed to move the file " + str6);
                        }
                        String strM = str3;
                        if (TextUtils.isEmpty(strM)) {
                            strM = C0740n.m(file5);
                        }
                        B9.H.c("melody-model-firmware").edit().putString(str6, strM).apply();
                        String productId2 = firmwareDTO3.getProductId();
                        AbstractC0764c abstractC0764cE = AbstractC0764c.E();
                        String str7 = str5;
                        e.I(productId2, str7, 2, AppConstant$OtaState.DOWNLOAD_SUCCESS.getState(), T.s(abstractC0764cE.w(str7)), "");
                        return file5;
                    }
                });
            }
        });
    }

    public final r r(String str) {
        return (r) this.f24994k.computeIfAbsent(str, new com.oplus.melody.model.repository.hearingenhance.b(18));
    }

    public final CompletableFuture<FirmwareDTO> s(EarphoneDTO earphoneDTO) {
        String macAddress = earphoneDTO.getMacAddress();
        List<DeviceVersionDTO> deviceVersionList = earphoneDTO.getDeviceVersionList();
        if (deviceVersionList == null) {
            deviceVersionList = Collections.EMPTY_LIST;
        }
        DeviceVersionDTO deviceVersionDTOH = T.h(macAddress, deviceVersionList);
        if (deviceVersionDTOH == null) {
            return N.b(MelodyException.e(0, "The main device not found " + u.r(macAddress)));
        }
        u.c("FirmwareRepository", new e(earphoneDTO, macAddress, 0));
        String running = deviceVersionDTOH.getRunning();
        String str = running == null ? "" : running;
        String hardware = deviceVersionDTOH.getHardware();
        if (hardware == null) {
            hardware = "";
        }
        String vendorCode = deviceVersionDTOH.getVendorCode();
        return l(macAddress, earphoneDTO.getProductId(), hardware, str, vendorCode == null ? "" : vendorCode);
    }

    public final void t(File file, String str) {
        r rVarR = r(str);
        EarphoneDTO earphoneDTOW = AbstractC0764c.E().w(str);
        if (T.o(earphoneDTOW) && earphoneDTOW.getConnectionState() == 2 && rVarR.a(1, 2)) {
            u.c("FirmwareRepository", new l(str, 0));
            v(file, str, 1);
            return;
        }
        if (earphoneDTOW == null) {
            com.heytap.mspsdk.a.g(new StringBuilder("startAutoUpgradeAfterLoading IGNORE earphone is null, address="), str, "FirmwareRepository");
            rVarR.a(1, 4);
            return;
        }
        u.x("FirmwareRepository", "startAutoUpgradeAfterLoading ERROR status=" + rVarR.f24997c.get() + " autoOtaSwitch=" + earphoneDTOW.getAutoOTASwitch() + " connectionState=" + earphoneDTOW.getConnectionState() + " address=" + u.r(str));
        rVarR.a(1, 4);
    }

    public final void u(final String str) {
        final EarphoneDTO earphoneDTOW = AbstractC0764c.E().w(str);
        if (!T.o(earphoneDTOW)) {
            com.heytap.mspsdk.a.g(new StringBuilder("startAutoUpgradeInner OFF "), str, "FirmwareRepository");
            return;
        }
        final r rVarR = r(str);
        final int i10 = rVarR.f24997c.get();
        if (i10 != 0 && i10 != 4) {
            com.heytap.mspsdk.a.g(Va.b.l(i10, "startAutoUpgradeInner oldStatus=", " address="), str, "FirmwareRepository");
        } else {
            u.c("FirmwareRepository", new j(earphoneDTOW, str));
            s(earphoneDTOW).thenComposeAsync(new Function() { // from class: l9.h
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    FirmwareDTO firmwareDTO = (FirmwareDTO) obj;
                    q qVar = this.f24950a;
                    qVar.getClass();
                    String softwareVersion = firmwareDTO.getSoftwareVersion();
                    List<DeviceVersionDTO> deviceVersionList = earphoneDTOW.getDeviceVersionList();
                    String str2 = str;
                    String strG = T.g(str2, deviceVersionList);
                    if (C0742p.b(softwareVersion, strG) <= 0) {
                        throw MelodyException.e(304, "Firmware not modified new=" + softwareVersion + " old=" + strG);
                    }
                    r rVar = rVarR;
                    int i11 = i10;
                    if (!rVar.a(i11, 1)) {
                        StringBuilder sbL = Va.b.l(i11, "Firmware autoOTA expect status ", " but ");
                        sbL.append(rVar.f24997c.get());
                        throw MelodyException.e(0, sbL.toString());
                    }
                    EarphoneDTO earphoneDTOW2 = AbstractC0764c.E().w(str2);
                    if (earphoneDTOW2 != null) {
                        e.I(earphoneDTOW2.getProductId(), earphoneDTOW2.getMacAddress(), 1, AppConstant$OtaState.FOUND_NEW_UPDATE.getState(), T.s(earphoneDTOW2), "");
                    }
                    u.c("FirmwareRepository", new com.oplus.melody.model.repository.zenmode.m(softwareVersion, str2, 1));
                    return qVar.q(str2, firmwareDTO, null).thenCompose((Function<? super File, ? extends CompletionStage<U>>) new p132j9.d(5));
                }
            }).thenAccept((Consumer<? super U>) new Consumer() { // from class: l9.i
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    File file = (File) obj;
                    q qVar = this.f24955a;
                    qVar.getClass();
                    boolean zL = u.l();
                    String str2 = str;
                    if (zL) {
                        u.f("FirmwareRepository", "startAutoUpgradeInner startUpgrade. file=" + file + " mac=" + str2);
                    }
                    if (C0403c.f() && p077f8.b.j(str2)) {
                        AbstractC0764c.E().v0(1, 1, str2).whenComplete((BiConsumer) new R8.h(qVar, str2, file, rVarR, earphoneDTOW, 1));
                    } else {
                        qVar.t(file, str2);
                    }
                }
            }).exceptionally(new A(9, str, rVarR));
        }
    }

    public final void v(File file, String str, int i10) {
        r rVarR = r(str);
        rVarR.getClass();
        u.c("FirmwareRepositoryValueHolder", new D(rVarR, i10, 7));
        rVarR.f25000g = i10;
        rVarR.f24995a.i(null);
        C0627c.I(C0736j.f18650a, i10, 1, str, file.getAbsolutePath());
    }
}
