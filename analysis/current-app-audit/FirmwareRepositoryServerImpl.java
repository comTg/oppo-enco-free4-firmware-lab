package p326va;

import Ab.A0;
import Ab.D;
import B8.s;
import C9.j;
import J.f;
import Ra.B;
import U8.C0539b;
import U8.C0543f;
import U8.C0552o;
import U8.ExecutorC0553p;
import U8.F;
import U8.T;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC0621s;
import androidx.lifecycle.u;
import com.google.android.material.datepicker.RunnableC0763c;
import com.google.gson.internal.a;
import com.heytap.headset.HeyMelodyApplication;
import com.heytap.headset.R;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.melody.app.discovery.C0871z;
import com.oplus.melody.btsdk.api.data.UpgradeStateInfo;
import com.oplus.melody.btsdk.api.data.VersionInfo;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.common.util.C0889o;
import com.oplus.melody.common.util.C0890q;
import com.oplus.melody.common.util.C0891s;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.common.util.E;
import com.oplus.melody.common.util.FirmwareFileDO;
import com.oplus.melody.common.util.O;
import com.oplus.melody.common.util.S;
import com.oplus.melody.common.util.W;
import com.oplus.melody.common.util.Y;
import com.oplus.melody.model.net.data.FirmwareInfoDO;
import com.oplus.melody.model.net.n;
import com.oplus.melody.model.repository.earphone.AbstractC0926b;
import com.oplus.melody.model.repository.earphone.DeviceVersionDTO;
import com.oplus.melody.model.repository.earphone.EarphoneDTO;
import com.oplus.melody.model.repository.earphone.Q;
import com.oplus.melody.model.repository.earphone.r;
import com.oplus.melody.model.repository.earphone.x;
import com.oplus.melody.model.repository.firmware.FirmwareDTO;
import com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO;
import com.oplus.melody.model.repository.zenmode.b;
import com.oplus.melody.model.repository.zenmode.d;
import com.oplus.melody.model.repository.zenmode.k;
import com.oplus.melody.track.constant.AppConstant$OtaState;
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
import p011ab.p;
import p026ba.g;
import p093g0.e;
import p182lb.c;
import p314ub.C1065e;

/* JADX INFO: compiled from: FirmwareRepositoryServerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f33489r = Pattern.compile("^(\\d+)_([\\da-zA-Z]+)_(\\d+)(?:_(\\d+))?");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0552o f33490p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ConcurrentHashMap f33491q;

    public m() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f33490p = new C0552o(1L);
        this.f33491q = new ConcurrentHashMap();
    }

    @Override // p326va.a
    public final void a(String str) {
        C0897y.b("FirmwareRepository", "start cancel Upgrade -----");
        HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
        e.e(heyMelodyApplication, DataTypeConstants.DEBUG_TYPE, "param_address", str, heyMelodyApplication);
    }

    @Override // p326va.a
    public final void b(UpgradeStateInfo upgradeStateInfo) {
        String str = upgradeStateInfo.mAddress;
        o oVarR = r(str);
        if (C0897y.l()) {
            C0897y.b("FirmwareRepository", "finishUpgrade oldStatus=" + oVarR.f33497c.get() + ", upgradeStatus=" + upgradeStateInfo.mUpgradeFinishStatus + ", address=" + C0897y.r(str) + ", upgradeType=" + oVarR.f33501g);
        }
        if (i(str)) {
            C0543f.k(oVarR.f33495a, upgradeStateInfo);
            boolean z10 = upgradeStateInfo.mUpgradeFinishStatus == 0;
            EarphoneDTO earphoneDTOW = AbstractC0926b.G().w(str);
            if (earphoneDTOW != null) {
                u<FirmwareDTO> uVar = oVarR.f33496b;
                B.h(earphoneDTOW.getProductId(), str, oVarR.f33501g == 0 ? 2 : 1, AppConstant$OtaState.UPGRADE_SUCCESS.getState() + upgradeStateInfo.mUpgradeFinishStatus, Q.x(earphoneDTOW), uVar.d() != null ? uVar.d().getSoftwareVersion() : "");
            }
            int i10 = z10 ? 3 : 4;
            C0897y.c("FirmwareRepositoryValueHolder", new D(oVarR, i10, 17));
            oVarR.f33497c.set(i10);
            if (z10 || !Q.t(earphoneDTOW)) {
                oVarR.b(null, 0L);
            } else {
                oVarR.b(new r(20, this, str), TimeUnit.MINUTES.toMillis(10L));
            }
        }
    }

    @Override // p326va.a
    public final AbstractC0621s<FirmwareDTO> c(String str) {
        return r(str).f33496b;
    }

    @Override // p326va.a
    public final AbstractC0621s<FirmwareUpgradeStateDTO> d(String str) {
        o oVarR = r(str);
        return C0543f.g(oVarR.f33495a, new a(oVarR, 19));
    }

    @Override // p326va.a
    public final int f(String str) {
        return r(str).f33497c.get();
    }

    @Override // p326va.a
    public final int g(String str) {
        return r(str).f33501g;
    }

    @Override // p326va.a
    public final boolean h(String str) {
        return r(str).f33500f;
    }

    @Override // p056da.b, android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = 17;
        int i11 = 0;
        Bundle data = message.getData();
        switch (message.what) {
            case 16001:
                ExecutorC0553p executorC0553p = U8.D.f6025c;
                U8.D.i(message, r(data.getString("arg1")).f33496b);
                return true;
            case 16002:
                ExecutorC0553p executorC0553p2 = U8.D.f6025c;
                U8.D.i(message, d(data.getString("arg1")));
                return true;
            case 16003:
                ExecutorC0553p executorC0553p3 = U8.D.f6025c;
                U8.D.c(message, l(data.getString("arg1"), data.getString("arg2"), data.getString("arg3"), data.getString("arg4"), data.getString("arg5")));
                return true;
            case 16004:
                FirmwareDTO firmwareDTO = (FirmwareDTO) C0891s.g(data, "arg2", FirmwareDTO.class);
                String string = data.getString("arg1");
                if (string != null && firmwareDTO != null) {
                    ExecutorC0553p executorC0553p4 = U8.D.f6025c;
                    U8.D.c(message, q(string, firmwareDTO, new b(message, i11)));
                    return true;
                }
                break;
            case 16006:
                m(data.getString("arg1"));
                break;
            case 16009:
                String string2 = data.getString("arg1");
                int i12 = data.getInt("arg2");
                o oVarR = r(string2);
                oVarR.getClass();
                C0897y.c("FirmwareRepositoryValueHolder", new D(oVarR, i12, i10));
                oVarR.f33497c.set(i12);
                break;
            case 16010:
                String string3 = data.getString("arg1");
                int i13 = data.getInt("arg2");
                o oVarR2 = r(string3);
                oVarR2.getClass();
                C0897y.c("FirmwareRepositoryValueHolder", new n(oVarR2, i13, i11));
                oVarR2.f33501g = i13;
                break;
            case 16012:
                o((EarphoneDTO) C0891s.g(data, "arg2", EarphoneDTO.class), data.getString("arg1"));
                break;
            case 16013:
                int i14 = data.getInt("arg1");
                String string4 = data.getString("arg2");
                File file = new File(data.getString("arg3"));
                StringBuilder sbL = p.l(i14, "startLocalUpgrade ", string4, " type=", " file=");
                sbL.append(file);
                C0897y.f("FirmwareRepository", sbL.toString());
                o oVarR3 = r(string4);
                oVarR3.getClass();
                C0897y.c("FirmwareRepositoryValueHolder", new D(oVarR3, 2, i10));
                oVarR3.f33497c.set(2);
                v(file, string4, i14);
                break;
            case 16015:
                a(data.getString("arg1"));
                break;
            case 16016:
                FirmwareDTO firmwareDTO2 = (FirmwareDTO) C0891s.g(data, "arg2", FirmwareDTO.class);
                String string5 = data.getString("arg3");
                String string6 = data.getString("arg1");
                if (string6 != null && firmwareDTO2 != null) {
                    ExecutorC0553p executorC0553p5 = U8.D.f6025c;
                    U8.D.c(message, p(string6, firmwareDTO2, string5, new b(message, i11)));
                    return true;
                }
                break;
            case 16018:
                n(data.getString("arg1"), data.getBoolean("arg2", false));
                break;
        }
        U8.D.h(message, null);
        return true;
    }

    @Override // p326va.a
    public final boolean i(String str) {
        int i10 = r(str).f33497c.get();
        return i10 == 1 || i10 == 2;
    }

    @Override // p326va.a
    public final void j(UpgradeStateInfo upgradeStateInfo) {
        o oVarR = r(upgradeStateInfo.mAddress);
        if (C0897y.l()) {
            C0897y.b("FirmwareRepository", "onUpgradeProgress percent=" + upgradeStateInfo.mUpgradePercent + ", address=" + C0897y.r(upgradeStateInfo.mAddress) + ", upgradeType=" + oVarR.f33501g);
        }
        C0543f.k(oVarR.f33495a, upgradeStateInfo);
    }

    @Override // p326va.a
    public final void k(UpgradeStateInfo upgradeStateInfo) {
        o oVarR = r(upgradeStateInfo.mAddress);
        if (C0897y.l()) {
            C0897y.b("FirmwareRepository", "onUpgradeStart upgradeType=" + oVarR.f33501g + ", address=" + C0897y.r(upgradeStateInfo.mAddress));
        }
        C0543f.k(oVarR.f33495a, upgradeStateInfo);
        EarphoneDTO earphoneDTOW = AbstractC0926b.G().w(upgradeStateInfo.mAddress);
        if (earphoneDTOW != null) {
            B.h(earphoneDTOW.getProductId(), upgradeStateInfo.mAddress, oVarR.f33501g == 0 ? 2 : 1, AppConstant$OtaState.UPGRADE_START.getState(), Q.x(earphoneDTOW), "");
        }
    }

    @Override // p326va.a
    public final CompletableFuture<FirmwareDTO> l(final String str, final String str2, final String str3, final String str4, final String str5) {
        final String string = C0885k.f22410a.getString(R.string.melody_common_language_tag);
        final String strJoin = TextUtils.join(",", Arrays.asList(str, str2, str3, str4, str5, string));
        return this.f33490p.a("requestFirmwareInfo(" + strJoin + ')', false, new f() { // from class: va.k
            @Override // J.f
            public final Object get() {
                n nVarE = n.e();
                String str6 = str5;
                String str7 = string;
                String str8 = str;
                String str9 = str2;
                return nVarE.j(str8, str9, str3, str4, str6, str7).thenApply((Function<? super String, ? extends U>) new W(nVarE, 8)).whenComplete((BiConsumer<? super U, ? super Throwable>) new C0871z(strJoin, str9, str8, 2));
            }
        }).thenApply(new Function() { // from class: va.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                FirmwareInfoDO firmwareInfoDO = (FirmwareInfoDO) obj;
                m mVar = this.f33484a;
                mVar.getClass();
                String str6 = " args=(" + C0897y.e(strJoin) + ')';
                u<FirmwareDTO> uVar = mVar.r(str).f33496b;
                if (firmwareInfoDO == null) {
                    FirmwareDTO firmwareDTOD = uVar.d();
                    if (firmwareDTOD != null) {
                        return firmwareDTOD;
                    }
                    throw MelodyException.f(404, "Firmware data is null," + str6);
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
                    Matcher matcher = m.f33489r.matcher(content2.getName().trim());
                    if (matcher.find()) {
                        String strGroup = matcher.group(2);
                        if ((VersionInfo.HARDWARE_CODE_DEFAULT_VERSION.equalsIgnoreCase(strGroup) || TextUtils.equals(strGroup, str3)) && TextUtils.equals(matcher.group(4), str7)) {
                            C0897y.y("FirmwareRepository", "convertFirmwareInfo MATCH name=" + content2.getName());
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
                            C0543f.k(uVar, firmwareDTO);
                            return firmwareDTO;
                        }
                        C0897y.y("FirmwareRepository", "convertFirmwareInfo NOT_MATCH name=" + content2.getName() + str6);
                    } else {
                        C0897y.y("FirmwareRepository", "convertFirmwareInfo NOT_FOUND name=" + content2.getName() + str6);
                    }
                }
                throw MelodyException.f(404, "Firmware not match" + str6);
            }
        });
    }

    @Override // p326va.a
    public final void m(String str) {
        C0897y.c("FirmwareRepository", new c(str, 9));
        o oVarR = r(str);
        C0543f.k(oVarR.f33495a, null);
        C0897y.c("FirmwareRepositoryValueHolder", new n(oVarR, 255, 0));
        oVarR.f33501g = 255;
        C0897y.c("FirmwareRepositoryValueHolder", new D(oVarR, 0, 17));
        oVarR.f33497c.set(0);
        C0897y.c("FirmwareRepositoryValueHolder", new C1065e(oVarR, 2));
        p pVar = oVarR.f33499e;
        if (pVar != null) {
            pVar.a();
        }
        oVarR.f33499e = null;
        oVarR.b(null, 0L);
    }

    @Override // p326va.a
    public final void n(String str, boolean z10) {
        o oVarR = r(str);
        oVarR.getClass();
        C0897y.c("FirmwareRepositoryValueHolder", new E9.b(oVarR, z10, 7));
        oVarR.f33500f = z10;
    }

    @Override // p326va.a
    public final void o(EarphoneDTO earphoneDTO, String str) {
        WhitelistConfigDTO whitelistConfigDTOC = La.a.f().c(earphoneDTO.getProductId(), earphoneDTO.getName());
        if (whitelistConfigDTOC == null || whitelistConfigDTOC.getFunction() == null || !Y.e(whitelistConfigDTOC.getFunction().getAutoFirmwareUpdate(), false)) {
            C0897y.y("FirmwareRepository", "startAutoUpgrade NOT_SUPPORT " + earphoneDTO.getProductId() + " for " + C0897y.r(str));
            return;
        }
        C0897y.c("FirmwareRepository", new d(earphoneDTO, str, 1));
        CompletableFuture<FirmwareDTO> completableFutureS = s(earphoneDTO);
        boolean zT = Q.t(earphoneDTO);
        if (zT) {
            r(str).b(new RunnableC0763c(23, this, str), TimeUnit.SECONDS.toMillis(30L));
        } else {
            r(str).b(null, 0L);
        }
        if (zT) {
            p041ca.b.a().f();
            return;
        }
        HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
        if (S.u(heyMelodyApplication)) {
            return;
        }
        O o6 = O.f22366a;
        if (O.c(heyMelodyApplication, "headset_channel")) {
            completableFutureS.thenAccept((Consumer<? super FirmwareDTO>) new s(5, earphoneDTO, heyMelodyApplication));
        }
    }

    @Override // p326va.a
    public final CompletableFuture<Void> p(String str, FirmwareDTO firmwareDTO, String str2, d dVar) {
        o oVarR = r(str);
        return q(str, firmwareDTO, dVar).thenAccept((Consumer<? super File>) new x(this, oVarR, str, 1)).whenCompleteAsync((BiConsumer<? super Void, ? super Throwable>) new p240pc.d(this, oVarR, str, str2, 1), (Executor) U8.Q.c.f6062b);
    }

    public final CompletableFuture<File> q(final String str, final FirmwareDTO firmwareDTO, final d dVar) {
        final long downloadSize = firmwareDTO.getDownloadSize();
        final String downloadUrl = firmwareDTO.getDownloadUrl();
        final String name = firmwareDTO.getName();
        final String downloadSha256 = firmwareDTO.getDownloadSha256();
        final File file = new File(new File(C0885k.f22410a.getFilesDir(), "melody-model-firmware" + File.separator + firmwareDTO.getProductId()), name);
        return CompletableFuture.supplyAsync(new Supplier() { // from class: va.c
            @Override // java.util.function.Supplier
            public final Object get() {
                File file2 = file;
                if (!file2.isFile()) {
                    throw MelodyException.f(404, "Firmware not found");
                }
                long j4 = downloadSize;
                if (j4 > 0 && j4 != file2.length()) {
                    throw MelodyException.f(0, "Firmware size changed");
                }
                String string = Ma.x.c("melody-model-firmware").getString(name, null);
                String str2 = downloadSha256;
                if (str2 != null && !str2.equalsIgnoreCase(string)) {
                    throw MelodyException.f(0, "Firmware server hash changed");
                }
                if (TextUtils.equals(string, C0889o.n(file2))) {
                    return file2;
                }
                throw MelodyException.f(0, "Firmware client hash changed");
            }
        }).exceptionally((Function) new k(file, 1)).thenCompose(new Function() { // from class: va.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                File file2 = (File) obj;
                final m mVar = this.f33464a;
                mVar.getClass();
                if (file2 != null) {
                    return CompletableFuture.completedFuture(file2);
                }
                n nVarE = n.e();
                d dVar2 = dVar;
                String str2 = downloadUrl;
                final String str3 = downloadSha256;
                CompletableFuture<File> completableFutureB = nVarE.b(str2, str3, "SHA-256", dVar2);
                final File file3 = file;
                final String str4 = name;
                final String str5 = str;
                final long j4 = downloadSize;
                final FirmwareDTO firmwareDTO2 = firmwareDTO;
                return completableFutureB.thenApply(new Function() { // from class: va.e
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        int firmwareFileCheckFlags;
                        File file4 = (File) obj2;
                        mVar.getClass();
                        long j10 = j4;
                        if (j10 > 0 && j10 != file4.length()) {
                            StringBuilder sbE = p187m0.c.e("Failed to check the file size expect ", j10, " but ");
                            sbE.append(file4.length());
                            throw MelodyException.f(0, sbE.toString());
                        }
                        La.a aVarF = La.a.f();
                        FirmwareDTO firmwareDTO3 = firmwareDTO2;
                        WhitelistConfigDTO whitelistConfigDTOC = aVarF.c(firmwareDTO3.getProductId(), firmwareDTO3.getProductName());
                        if (whitelistConfigDTOC != null && whitelistConfigDTOC.getFunction() != null && (firmwareFileCheckFlags = whitelistConfigDTOC.getFunction().getFirmwareFileCheckFlags()) != 0) {
                            FirmwareFileDO firmwareFileDOE = C0890q.e(file4);
                            if ((firmwareFileCheckFlags & 1) != 0) {
                                String productId = firmwareDTO3.getProductId();
                                FirmwareFileDO.a headerInfo = firmwareFileDOE.getHeaderInfo();
                                String strH = E.H(headerInfo != null ? headerInfo.getProductId() : 0);
                                if (!TextUtils.equals(productId, strH)) {
                                    String strG = j.g("Failed to check PID expect ", productId, " but ", strH);
                                    C0897y.x("FirmwareRepository", strG, null);
                                    throw MelodyException.f(0, strG);
                                }
                            }
                            if (C0897y.k() && (firmwareFileCheckFlags & 4) != 0) {
                                String hardwareVersion = firmwareDTO3.getHardwareVersion();
                                FirmwareFileDO.a headerInfo2 = firmwareFileDOE.getHeaderInfo();
                                String hardVersion = headerInfo2 != null ? headerInfo2.getHardVersion() : null;
                                if (!VersionInfo.HARDWARE_CODE_DEFAULT_VERSION.equalsIgnoreCase(hardwareVersion) && C0890q.b(hardwareVersion, hardVersion) != 0) {
                                    StringBuilder sbL = A0.l("Failed to check HW_VER expect ", hardwareVersion, " but ", hardVersion, ", PID=");
                                    sbL.append(firmwareDTO3.getProductId());
                                    C0897y.x("FirmwareRepository", sbL.toString(), null);
                                }
                            }
                            if ((firmwareFileCheckFlags & 2) != 0) {
                                String softwareVersion = firmwareDTO3.getSoftwareVersion();
                                List<FirmwareFileDO.b> sectionList = firmwareFileDOE.getSectionList();
                                if (sectionList == null) {
                                    sectionList = Collections.EMPTY_LIST;
                                }
                                if (sectionList.stream().noneMatch(new com.oplus.melody.common.util.Q(softwareVersion, 6))) {
                                    StringBuilder sbO = p.o("Failed to check SW_VER expect ", softwareVersion, ", PID=");
                                    sbO.append(firmwareDTO3.getProductId());
                                    String string = sbO.toString();
                                    C0897y.x("FirmwareRepository", string, null);
                                    throw MelodyException.f(0, string);
                                }
                            }
                        }
                        File file5 = file3;
                        boolean zP = C0889o.p(file4, file5);
                        String str6 = str4;
                        if (!zP) {
                            throw MelodyException.f(0, "Failed to move the file " + str6);
                        }
                        String strN = str3;
                        if (TextUtils.isEmpty(strN)) {
                            strN = C0889o.n(file5);
                        }
                        Ma.x.c("melody-model-firmware").edit().putString(str6, strN).apply();
                        String productId2 = firmwareDTO3.getProductId();
                        AbstractC0926b abstractC0926bG = AbstractC0926b.G();
                        String str7 = str5;
                        B.h(productId2, str7, 2, AppConstant$OtaState.DOWNLOAD_SUCCESS.getState(), Q.x(abstractC0926bG.w(str7)), "");
                        return file5;
                    }
                });
            }
        });
    }

    public final o r(String str) {
        return (o) this.f33491q.computeIfAbsent(str, new p298ta.d(4));
    }

    public final CompletableFuture<FirmwareDTO> s(EarphoneDTO earphoneDTO) {
        String macAddress = earphoneDTO.getMacAddress();
        List<DeviceVersionDTO> deviceVersionList = earphoneDTO.getDeviceVersionList();
        if (deviceVersionList == null) {
            deviceVersionList = Collections.EMPTY_LIST;
        }
        DeviceVersionDTO deviceVersionDTOJ = Q.j(macAddress, deviceVersionList);
        if (deviceVersionDTOJ == null) {
            return T.b(MelodyException.f(0, "The main device not found " + C0897y.r(macAddress)));
        }
        C0897y.c("FirmwareRepository", new d(earphoneDTO, macAddress, 0));
        String running = deviceVersionDTOJ.getRunning();
        String str = running == null ? "" : running;
        String hardware = deviceVersionDTOJ.getHardware();
        if (hardware == null) {
            hardware = "";
        }
        String vendorCode = deviceVersionDTOJ.getVendorCode();
        return l(macAddress, earphoneDTO.getProductId(), hardware, str, vendorCode == null ? "" : vendorCode);
    }

    public final void t(File file, String str) {
        o oVarR = r(str);
        EarphoneDTO earphoneDTOW = AbstractC0926b.G().w(str);
        if (Q.t(earphoneDTOW) && earphoneDTOW.getConnectionState() == 2 && oVarR.a(1, 2)) {
            C0897y.c("FirmwareRepository", new ob.a(str, 8));
            v(file, str, 1);
            return;
        }
        if (earphoneDTOW == null) {
            androidx.appcompat.widget.a.q(new StringBuilder("startAutoUpgradeAfterLoading IGNORE earphone is null, address="), str, "FirmwareRepository");
            oVarR.a(1, 4);
            return;
        }
        C0897y.y("FirmwareRepository", "startAutoUpgradeAfterLoading ERROR status=" + oVarR.f33497c.get() + " autoOtaSwitch=" + earphoneDTOW.getAutoOTASwitch() + " connectionState=" + earphoneDTOW.getConnectionState() + " address=" + C0897y.r(str));
        oVarR.a(1, 4);
    }

    public final void u(final String str) {
        final EarphoneDTO earphoneDTOW = AbstractC0926b.G().w(str);
        if (!Q.t(earphoneDTOW)) {
            androidx.appcompat.widget.a.q(new StringBuilder("startAutoUpgradeInner OFF "), str, "FirmwareRepository");
            return;
        }
        final o oVarR = r(str);
        final int i10 = oVarR.f33497c.get();
        if (i10 != 0 && i10 != 4) {
            androidx.appcompat.widget.a.q(A0.k(i10, "startAutoUpgradeInner oldStatus=", " address="), str, "FirmwareRepository");
        } else {
            C0897y.c("FirmwareRepository", new p164ka.c(7, earphoneDTOW, str));
            s(earphoneDTOW).thenComposeAsync(new Function() { // from class: va.g
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    FirmwareDTO firmwareDTO = (FirmwareDTO) obj;
                    m mVar = this.f33455a;
                    mVar.getClass();
                    String softwareVersion = firmwareDTO.getSoftwareVersion();
                    List<DeviceVersionDTO> deviceVersionList = earphoneDTOW.getDeviceVersionList();
                    String str2 = str;
                    String strI = Q.i(str2, deviceVersionList);
                    if (C0890q.b(softwareVersion, strI) <= 0) {
                        throw MelodyException.f(304, "Firmware not modified new=" + softwareVersion + " old=" + strI);
                    }
                    o oVar = oVarR;
                    int i11 = i10;
                    if (!oVar.a(i11, 1)) {
                        StringBuilder sbK = A0.k(i11, "Firmware autoOTA expect status ", " but ");
                        sbK.append(oVar.f33497c.get());
                        throw MelodyException.f(0, sbK.toString());
                    }
                    EarphoneDTO earphoneDTOW2 = AbstractC0926b.G().w(str2);
                    if (earphoneDTOW2 != null) {
                        B.h(earphoneDTOW2.getProductId(), earphoneDTOW2.getMacAddress(), 1, AppConstant$OtaState.FOUND_NEW_UPDATE.getState(), Q.x(earphoneDTOW2), "");
                    }
                    C0897y.c("FirmwareRepository", new Fa.n(softwareVersion, str2, 2));
                    return mVar.q(str2, firmwareDTO, null).thenCompose((Function<? super File, ? extends CompletionStage<U>>) new p207n8.a(7));
                }
            }).thenAccept((Consumer<? super U>) new Consumer() { // from class: va.h
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    File file = (File) obj;
                    m mVar = this.f33460a;
                    mVar.getClass();
                    boolean zL = C0897y.l();
                    String str2 = str;
                    if (zL) {
                        C0897y.f("FirmwareRepository", "startAutoUpgradeInner startUpgrade. file=" + file + " mac=" + str2);
                    }
                    if (C0539b.g() && p207n8.b.j(str2)) {
                        AbstractC0926b.G().y0(1, 1, str2).whenComplete((BiConsumer) new g(mVar, str2, file, oVarR, earphoneDTOW, 2));
                    } else {
                        mVar.t(file, str2);
                    }
                }
            }).exceptionally(new F(str, oVarR));
        }
    }

    public final void v(File file, String str, int i10) {
        o oVarR = r(str);
        oVarR.getClass();
        C0897y.c("FirmwareRepositoryValueHolder", new n(oVarR, i10, 0));
        oVarR.f33501g = i10;
        oVarR.f33495a.i(null);
        Wa.a.S(C0885k.f22410a, i10, 1, str, file.getAbsolutePath());
    }
}
