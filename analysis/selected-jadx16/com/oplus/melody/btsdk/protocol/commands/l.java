package com.oplus.melody.btsdk.protocol.commands;

import android.net.Uri;
import android.util.Pair;
import com.oplus.melody.btsdk.api.data.CurrentNoiseModeInfo;
import com.oplus.melody.btsdk.api.data.DebugFeatureInfo;
import com.oplus.melody.btsdk.api.data.HeadsetTipInfo;
import com.oplus.melody.btsdk.api.data.HearingEnhanceEarScanStatusInfo;
import com.oplus.melody.btsdk.api.data.SimpleStateInfo;
import com.oplus.melody.btsdk.api.data.ToneFileVertifyInformation;
import com.oplus.melody.btsdk.settinglib.LeDevice;
import com.oplus.melody.common.addon.MelodyAppSwitchManager;
import com.oplus.melody.common.addon.MelodyOnAppSwitchObserver;
import com.oplus.melody.common.util.C0728b;
import com.oplus.melody.common.util.u;
import com.oplus.melody.model.db.A;
import com.oplus.melody.model.db.J;
import com.oplus.melody.model.repository.personaldress.DressSeriesDTO;
import com.oplus.melody.ui.component.detail.dress.PersonalDressDetailActivity;
import com.oplus.melody.ui.component.detail.dress.PersonalDressDetailFragment;
import com.oplus.melody.ui.component.detail.dress.PersonalDressDetailViewModel;
import com.oplus.melody.ui.component.detail.zenmode.main.ZenModeMainActivity;
import com.oplus.melody.ui.component.detail.zenmode.scene.ZenModeSceneActivity;
import com.oplus.melody.ui.component.detail.zenmode.v2.ZenModeMainActivityV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18492b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f18491a = i10;
        this.f18492b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        String string = null;
        ArrayList arrayList = null;
        Boolean boolValueOf = null;
        Object obj = this.f18492b;
        switch (this.f18491a) {
            case 0:
                return "info " + ((p131j8.e) obj);
            case 1:
                return "onReceiveSpineRelatedData MSG_RECEIVE_SPINE_RANGE_DETECTION_RESULT: " + ((Pair) obj).second;
            case 2:
                return "setTone information = " + ((ToneFileVertifyInformation) obj).getName();
            case 3:
                return MelodyAppSwitchManager.unregisterAppSwitchObserver$lambda$1$0((MelodyOnAppSwitchObserver) obj);
            case 4:
                return "onActivityStopped, mActivityCount: " + ((C0728b) obj).f18640b;
            case 5:
                long[] jArr = (long[]) obj;
                if (jArr != null) {
                    string = Arrays.toString(jArr);
                    kotlin.jvm.internal.i.d(string, "toString(...)");
                }
                return p083g0.e.c("insert, ids: ", string);
            case 6:
                return "insertOrUpdate " + u.r(((A) obj).getMacAddress());
            case 7:
                StringBuilder sb2 = new StringBuilder("EVENT_ID_BT_RECEIVE_VOICE_RECOGNITION isOpen=");
                SimpleStateInfo simpleStateInfo = (SimpleStateInfo) obj;
                sb2.append(simpleStateInfo.getState());
                sb2.append(" mac=");
                sb2.append(u.r(simpleStateInfo.getAddress()));
                return sb2.toString();
            case 8:
                return "request spine data " + ((J) obj).getUtc();
            case 9:
                return "no remote data, set raw name: " + ((com.oplus.melody.ui.component.detail.zenmode.scene.b) obj).f20585e;
            case 10:
                int i10 = ZenModeSceneActivity.f20574w;
                StringBuilder sb3 = new StringBuilder("switchFragment: mZenModeSceneFragment == null");
                sb3.append(((ZenModeSceneActivity) obj).f20575t == null);
                return sb3.toString();
            case 11:
                return "onUpgradeFinish, mPendingWearStatus: " + ((com.oplus.melody.ui.component.detail.zenmode.scene.o) obj).f20653g;
            case 12:
                int i11 = p342z9.c.f29519c;
                p342z9.c cVarA = z9.c.a.a();
                if (cVarA != null) {
                    String str = ((p054da.c) obj).f21708a.f19549b;
                    boolValueOf = Boolean.valueOf(cVarA.g());
                }
                u.c("NameAndBatteryInfoItem", new S3.f(boolValueOf, 3));
                return Boolean.valueOf(kotlin.jvm.internal.i.a(boolValueOf, Boolean.TRUE));
            case 13:
                return ((ea.e) obj).f22279x.getKey() + " set successful";
            case 14:
                return "m_bt_le.isLeAudioOpen true, " + ((LeDevice) obj);
            case 15:
                return "setCurrentNoiseReduction: reductionInfo:" + ((CurrentNoiseModeInfo) obj);
            case 16:
                return "MSG_RECEIVE_EAR_SCAN_STATUS_EVENT, earScanStatusPair: " + ((HearingEnhanceEarScanStatusInfo) obj);
            case 17:
                int i12 = PersonalDressDetailActivity.f19823n;
                return "onEarphoneVOReceived " + ((p144ka.s) obj);
            case 18:
                int i13 = PersonalDressDetailFragment.f19827L;
                return "playPreviewAnim uri=" + ((Uri) obj);
            case 19:
                PersonalDressDetailViewModel personalDressDetailViewModel = (PersonalDressDetailViewModel) obj;
                return "onCleared mApplyFuture==null:" + (personalDressDetailViewModel.f19871n == null) + " mTransferToneFuture==null:" + (personalDressDetailViewModel.f19870m == null);
            case 20:
                List<DressSeriesDTO.SeriesData> seriesList = ((DressSeriesDTO) obj).getSeriesList();
                if (seriesList != null) {
                    List<DressSeriesDTO.SeriesData> list = seriesList;
                    arrayList = new ArrayList(td.l.h(list));
                    for (DressSeriesDTO.SeriesData seriesData : list) {
                        arrayList.add("seriesId:" + seriesData.getId() + " dress:" + seriesData.getThemeIdList());
                    }
                }
                return "startRequestPersonalDressSeriesDto all series completed, dto:" + arrayList;
            case 21:
                return "handleRecvDebugFeature, featureInfo: " + ((DebugFeatureInfo) obj);
            case 22:
                int i14 = ZenModeMainActivity.f20565u;
                StringBuilder sb4 = new StringBuilder("switchFragment: mZenModeMainFragment == null");
                sb4.append(((ZenModeMainActivity) obj).f20566t == null);
                return sb4.toString();
            case 23:
                HeadsetTipInfo headsetTipInfo = (HeadsetTipInfo) obj;
                return "handTip address:" + u.r(headsetTipInfo.getAddress()) + " type:" + headsetTipInfo.getType();
            case 24:
                int i15 = ZenModeMainActivityV2.f20671u;
                StringBuilder sb5 = new StringBuilder("switchFragment: mZenModeMainFragment == null is ");
                sb5.append(((ZenModeMainActivityV2) obj).f20672t == null);
                return sb5.toString();
            case 25:
                return "Start upgrade mUpgradeFileInfoList.size()" + ((p222q8.a) obj).f26382j.size();
            case 26:
                StringBuilder sb6 = new StringBuilder("mCurrentBlockSize ");
                q8.c.e eVar = (q8.c.e) obj;
                sb6.append(eVar.f26420h);
                sb6.append(" mFileSendOffset = ");
                sb6.append(eVar.f26416c);
                return sb6.toString();
            case 27:
                return "Validation is success, send the next file " + ((q8.c.g) obj).f26425b.f26406s;
            case 28:
                return "onCustomDataChanged assignment mAdjustEqInfo " + ((p132j9.b) obj).getEqId();
            default:
                return "mLowLatencyDisabled changed:" + ((p224qa.j) obj).f26489f0;
        }
    }
}
