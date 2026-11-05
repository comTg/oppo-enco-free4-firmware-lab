package com.oplus.melody.ui.component.detail.automaticfirmwareupdate;

import Ab.C0378c0;
import Ab.D;
import Ab.P;
import Ab.j0;
import Ab.w0;
import Fa.C0450a;
import Fb.a;
import Ga.k;
import Ge.l;
import He.r;
import Ic.C0470e0;
import Ja.d;
import Ra.A;
import Ra.B;
import U8.C0539b;
import U8.C0543f;
import U8.C0544g;
import U8.ExecutorC0541d;
import U8.RunnableC0555s;
import U8.T;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.g;
import androidx.fragment.app.f;
import androidx.lifecycle.AbstractC0621s;
import androidx.lifecycle.C0622t;
import androidx.lifecycle.InterfaceC0616m;
import androidx.lifecycle.v;
import androidx.media3.session.C0680k1;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.heytap.headset.BuildConfig;
import com.heytap.headset.HeyMelodyApplication;
import com.heytap.headset.R;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.melody.app.discovery.N;
import com.oplus.melody.btsdk.api.data.VersionInfo;
import com.oplus.melody.btsdk.protocol.commands.t;
import com.oplus.melody.btsdk.protocol.commands.x;
import com.oplus.melody.btsdk.protocol.commands.z;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.helper.MelodyException;
import com.oplus.melody.common.util.C0876b;
import com.oplus.melody.common.util.C0879e;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.common.util.C0890q;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.common.util.S;
import com.oplus.melody.common.util.ServiceUtils;
import com.oplus.melody.common.util.Y;
import com.oplus.melody.model.repository.earphone.AbstractC0926b;
import com.oplus.melody.model.repository.earphone.DeviceVersionDTO;
import com.oplus.melody.model.repository.earphone.EarStatusDTO;
import com.oplus.melody.model.repository.earphone.Q;
import com.oplus.melody.model.repository.firmware.FirmwareDTO;
import com.oplus.melody.model.repository.firmware.FirmwareUpgradeStateDTO;
import com.oplus.melody.track.constant.AppConstant$FunctionType;
import com.oplus.melody.track.constant.AppConstant$OtaState;
import com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeFragment;
import com.oplus.melody.ui.component.detail.voiceassist.n;
import com.oplus.melody.ui.widget.MelodySwitchPreference;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.event.JSSetClientTitleEvent;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import p016b.u;
import p016b.w;
import p059dd.C0947g;
import p059dd.C0948h;
import p059dd.H;
import p059dd.j;
import p072eb.C0970o;
import p072eb.J;
import p093g0.e;
import p118ha.b;
import p143j2.o;
import p182lb.h;
import p182lb.p;
import p182lb.q;

/* JADX INFO: compiled from: FirmwareUpgradeFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\r\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ª\u00012\u00020\u00012\u00020\u0002:\u0004©\u0001ª\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u001a\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u000f2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u0006\u0010U\u001a\u000201J\b\u0010V\u001a\u00020SH\u0002J\u0010\u0010W\u001a\u00020S2\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010Z\u001a\u00020S2\u0006\u0010[\u001a\u00020*H\u0002J\u0010\u0010\\\u001a\u0002012\u0006\u0010]\u001a\u00020\u0006H\u0002J\u001a\u0010^\u001a\u00020S2\b\u0010_\u001a\u0004\u0018\u00010,2\u0006\u0010`\u001a\u000201H\u0002J$\u0010a\u001a\u00020S2\b\u0010b\u001a\u0004\u0018\u00010\u00062\u0006\u0010_\u001a\u00020,2\b\u0010c\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010d\u001a\u00020\u00062\b\u0010e\u001a\u0004\u0018\u00010\u0006H\u0002J\"\u0010f\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u00062\b\u0010c\u001a\u0004\u0018\u00010\u00062\u0006\u0010h\u001a\u00020\u0006H\u0002J\u0012\u0010i\u001a\u00020S2\b\u0010_\u001a\u0004\u0018\u00010,H\u0002J\u0012\u0010j\u001a\u00020S2\b\u0010k\u001a\u0004\u0018\u00010lH\u0002J\u0010\u0010m\u001a\u00020S2\u0006\u0010n\u001a\u00020\u0006H\u0002J\u0010\u0010o\u001a\u00020S2\u0006\u0010p\u001a\u00020\u000fH\u0002J\u0010\u0010q\u001a\u00020S2\u0006\u0010p\u001a\u00020\u000fH\u0002J\u0010\u0010r\u001a\u00020S2\u0006\u0010s\u001a\u000203H\u0002J\u0010\u0010t\u001a\u00020S2\u0006\u0010u\u001a\u000203H\u0002J\u0010\u0010t\u001a\u00020S2\u0006\u0010v\u001a\u00020\u0006H\u0002J\b\u0010w\u001a\u00020SH\u0002J\u001c\u0010x\u001a\u00020S2\u0006\u0010y\u001a\u0002012\n\b\u0002\u0010z\u001a\u0004\u0018\u00010lH\u0002J\b\u0010{\u001a\u00020SH\u0002J\u0012\u0010|\u001a\u00020S2\b\u0010}\u001a\u0004\u0018\u00010HH\u0002J\u0010\u0010~\u001a\u00020S2\u0006\u0010}\u001a\u00020HH\u0002J\u0010\u0010\u007f\u001a\u00020S2\u0006\u0010}\u001a\u00020HH\u0002J\u0011\u0010\u0080\u0001\u001a\u00020S2\u0006\u0010[\u001a\u00020*H\u0002J\u0011\u0010\u0081\u0001\u001a\u00020S2\u0006\u0010[\u001a\u00020*H\u0002J\u0011\u0010\u0082\u0001\u001a\u00020S2\u0006\u0010[\u001a\u00020*H\u0002J\u0011\u0010\u0083\u0001\u001a\u00020S2\u0006\u0010[\u001a\u00020*H\u0002J\t\u0010\u0084\u0001\u001a\u00020SH\u0002J\t\u0010\u0085\u0001\u001a\u00020SH\u0002J\u0012\u0010\u0086\u0001\u001a\u00020S2\u0007\u0010\u0087\u0001\u001a\u000203H\u0002J\u0012\u0010\u0088\u0001\u001a\u00020S2\u0007\u0010\u0089\u0001\u001a\u000203H\u0002J\u0014\u0010\u008a\u0001\u001a\u00020S2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010JH\u0002J\t\u0010\u008c\u0001\u001a\u00020SH\u0002J\t\u0010\u008d\u0001\u001a\u00020SH\u0002J\t\u0010\u008e\u0001\u001a\u00020SH\u0002J\t\u0010\u008f\u0001\u001a\u00020SH\u0002J\t\u0010\u0090\u0001\u001a\u00020SH\u0002J\u0015\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010[\u001a\u0004\u0018\u00010*H\u0002J\t\u0010\u0092\u0001\u001a\u00020SH\u0002J+\u0010\u0093\u0001\u001a\u00020S2\u0007\u0010\u0094\u0001\u001a\u0002062\u0007\u0010\u0095\u0001\u001a\u0002062\u000e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020S0\u0097\u0001H\u0002J\t\u0010\u0098\u0001\u001a\u00020SH\u0002J\u0011\u0010\u0099\u0001\u001a\u00020S2\u0006\u0010[\u001a\u00020*H\u0002J\t\u0010\u009a\u0001\u001a\u00020SH\u0002J\u001d\u0010\u009b\u0001\u001a\u00020S2\u0012\b\u0002\u0010\u009c\u0001\u001a\u000b\u0012\u0004\u0012\u00020S\u0018\u00010\u0097\u0001H\u0002J\u001b\u0010\u009d\u0001\u001a\u00020S2\b\u0010_\u001a\u0004\u0018\u00010,2\u0006\u0010`\u001a\u000201H\u0002J\u0014\u0010\u009e\u0001\u001a\u00020S2\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u000fH\u0016J\t\u0010 \u0001\u001a\u00020SH\u0016J\t\u0010¡\u0001\u001a\u00020SH\u0016J\t\u0010¢\u0001\u001a\u00020SH\u0002J\t\u0010£\u0001\u001a\u00020SH\u0016J\t\u0010¤\u0001\u001a\u00020SH\u0016J\t\u0010¥\u0001\u001a\u00020SH\u0016J\t\u0010¦\u0001\u001a\u00020SH\u0002J\t\u0010§\u0001\u001a\u00020SH\u0002J\t\u0010¨\u0001\u001a\u00020SH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0004\n\u0002\u00108R\u000e\u00109\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010?\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010>R\u000e\u0010@\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010D\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010F\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010G\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010J\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006«\u0001"}, d2 = {"Lcom/oplus/melody/ui/component/detail/automaticfirmwareupdate/FirmwareUpgradeFragment;", "Lcom/oplus/melody/ui/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "mAddress", "", "mDeviceName", "mProductId", "mProductColorId", "mViewModel", "Lcom/oplus/melody/ui/component/detail/automaticfirmwareupdate/FirmwareUpgradeViewModel;", "mSwitchView", "Lcom/oplus/melody/ui/widget/MelodySwitchPreference;", "mRootView", "Landroid/view/View;", "mUpdateView", "Landroid/widget/ImageView;", "mNewVersion", "Landroid/widget/TextView;", "mCurrentVersion", "mUpgradeTitle", "mUpgradeDescribeTitle", "mUpgradeDescribe", "mButtonAction", "Landroid/widget/Button;", "mFirmwareOuterLinearlayout", "Landroid/widget/LinearLayout;", "mVersionTips", "mUpgradeProgress", "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", "mCardItemDescribe", "Lcom/coui/appcompat/cardlist/COUICardListSelectedItemLayout;", "mCardItemAttention", "mCardItemAutoSwitch", "mLoadingDialog", "Landroidx/appcompat/app/AlertDialog;", "mOutOfBoxDialog", "mShowOutOfBoxDialogRunnable", "Ljava/lang/Runnable;", "mConfirmDialog", "mFirmwareVersionVO", "Lcom/oplus/melody/ui/component/detail/firmwareversion/FirmwareVersionVO;", "mFirmwareDTO", "Lcom/oplus/melody/model/repository/firmware/FirmwareDTO;", "mFirmwareFound", "mHandler", "Landroid/os/Handler;", "mUserCanceled", "", "mState", "", "mTargetVersionStr", "mStartCheckTime", "", "mShowNewVersion", "Ljava/lang/Boolean;", "mMinOtaBattery", "mAutoFirmwareUpdate", "mUpgradePhase", "Lcom/oplus/melody/ui/component/detail/automaticfirmwareupdate/FirmwareUpgradeFragment$UpgradePhase;", "isPostUpgradeWaiting", "()Z", "isUpgradeSucceeded", "mPageVisible", "mUpgradeDisconnectElapsed", "mLeftReconnectCost", "mRightReconnectCost", "mVersionInfoListLiveDataRecord", "Lcom/oplus/melody/common/helper/LiveDataRecord;", "mFirmwareUpgradeLiveDataRecord", "mUpgradeStateLiveDataRecord", "Lcom/oplus/melody/model/repository/firmware/FirmwareUpgradeStateDTO;", "mEarStatusLiveDataRecord", "Lcom/oplus/melody/model/repository/earphone/EarStatusDTO;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "shouldReplaceFragment", "initView", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDeviceVersionChanged", "deviceVersion", "isUpgradeSuccessFinished", "macAddress", "onFirmwareVersionFound", "firmwareDTO", "showTips", "displayNewVersion", "newVersionStr", "versionStr", "formatFirmwareNewVersion", "softwareVersion", "buildNewVersionStr", "firmwareNewVersion", "earphoneType", "restoreUpgradingFirmwareInfo", "showUpgradeDescribe", "updateInfo", "", "switchTitleContent", "newContent", "doContentExpand", "contentView", "doContentCollapse", "onDownloadProgress", "mProgress", "showErrorTips", "tipsId", "tipsText", "resetTips", "showBottomAction", "enabled", "text", "showBottomProgress", "onFirmwareUpgradeStateChanged", "firmwareUpgradeState", "onEventUpgradeProgress", "onEventUpgradeFinish", "onUpgradeSuccessReconnected", "checkUpgradeSuccessAfterReconnect", "recordEarReconnectTime", "trackReconnectTimeDiff", "applyReconnectSuppression", "clearReconnectSuppression", "onEventUpgradeError", ClientDataEntity.COL_STATUS, "setCurrentState", "state", "onEarStatusChanged", "earStatus", "scheduleShowOutOfBoxDialog", "showOutOfBoxDialog", "dismissOutOfBoxDialog", "dismissConfirmDialog", "stopUpgradeByUser", "getVersionStr", "checkFirmware", "invokeDelay", "startTime", "awaitTime", "function", "Lkotlin/Function0;", "startDownloadFirmware", "showStartBeforeTipDialog", "downloadOrUpgradeContinue", "showTurnOnAutoSwitch", "onDismiss", "showCheckNoNewVersion", "onClick", "v", "onStart", Constants.JS_ACTION_ON_RESUME, "recheckOutOfBoxPauseTipIfUpgrading", "onStop", "onPause", "onDestroy", "startDeamonService", "addKeepScreenOnFlag", "clearKeepScreenOnFlag", "UpgradePhase", "Companion", "ui_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FirmwareUpgradeFragment extends Xa.c implements View.OnClickListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Button f25101A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public LinearLayout f25102B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public TextView f25103C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public COUIInstallLoadProgress f25104D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public COUICardListSelectedItemLayout f25105E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public COUICardListSelectedItemLayout f25106F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public COUICardListSelectedItemLayout f25107G;
    public g H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public g f25108I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public h f25109J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public g f25110K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Fb.a f25111L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public FirmwareDTO f25112M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public FirmwareDTO f25113N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Handler f25114O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f25115P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f25116Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public String f25117R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f25118S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f25119T;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f25123X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f25124Y;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public C0544g<Fb.a> f25127b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public C0544g<FirmwareDTO> f25128c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public C0544g<FirmwareUpgradeStateDTO> f25129d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public C0544g<EarStatusDTO> f25130e0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f25131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f25132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f25133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FirmwareUpgradeViewModel f25134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public MelodySwitchPreference f25135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f25136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageView f25137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f25138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f25139x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f25140y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f25141z;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f25120U = 30;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f25121V = true;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public UpgradePhase f25122W = UpgradePhase.f25142a;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f25125Z = -1;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f25126a0 = -1;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FirmwareUpgradeFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/melody/ui/component/detail/automaticfirmwareupdate/FirmwareUpgradeFragment$UpgradePhase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "WAIT_DISCONNECT", "WAIT_RECONNECT", "DONE", "ui_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpgradePhase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final UpgradePhase f25142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final UpgradePhase f25143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final UpgradePhase f25144c;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final UpgradePhase f25145p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final /* synthetic */ UpgradePhase[] f25146q;

        static {
            UpgradePhase upgradePhase = new UpgradePhase("IDLE", 0);
            f25142a = upgradePhase;
            UpgradePhase upgradePhase2 = new UpgradePhase("WAIT_DISCONNECT", 1);
            f25143b = upgradePhase2;
            UpgradePhase upgradePhase3 = new UpgradePhase("WAIT_RECONNECT", 2);
            f25144c = upgradePhase3;
            UpgradePhase upgradePhase4 = new UpgradePhase("DONE", 3);
            f25145p = upgradePhase4;
            UpgradePhase[] upgradePhaseArr = {upgradePhase, upgradePhase2, upgradePhase3, upgradePhase4};
            f25146q = upgradePhaseArr;
            kotlin.enums.a.a(upgradePhaseArr);
        }

        public UpgradePhase() {
            throw null;
        }

        public static UpgradePhase valueOf(String str) {
            return (UpgradePhase) Enum.valueOf(UpgradePhase.class, str);
        }

        public static UpgradePhase[] values() {
            return (UpgradePhase[]) f25146q.clone();
        }
    }

    /* JADX INFO: compiled from: FirmwareUpgradeFragment.kt */
    public static final class a extends u {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ g f25147d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar) {
            super(true);
            this.f25147d = gVar;
        }

        @Override // p016b.u
        public final void b() {
            this.f25147d.cancel();
        }
    }

    /* JADX INFO: compiled from: FirmwareUpgradeFragment.kt */
    public static final class b implements v, kotlin.jvm.internal.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f25148a;

        public b(n nVar) {
            this.f25148a = nVar;
        }

        @Override // kotlin.jvm.internal.g
        public final Ge.a<?> a() {
            return this.f25148a;
        }

        @Override // androidx.lifecycle.v
        public final /* synthetic */ void b(Object obj) {
            this.f25148a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof v) && (obj instanceof kotlin.jvm.internal.g)) {
                return i.b(a(), ((kotlin.jvm.internal.g) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: compiled from: FirmwareUpgradeFragment.kt */
    public static final class c implements com.oplus.melody.leaudio.a.InterfaceC0245a {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:31:0x008c  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:54:0x0146  */
        /* JADX WARN: Code duplicated, block: B:56:0x014a  */
        @Override // com.oplus.melody.leaudio.a.InterfaceC0245a
        public final void a(int i10, String str) {
            FirmwareUpgradeViewModel firmwareUpgradeViewModel;
            FirmwareDTO firmwareDTO;
            COUIInstallLoadProgress cOUIInstallLoadProgress;
            C0544g<EarStatusDTO> c0544g;
            EarStatusDTO earStatusDTOA;
            C0544g<FirmwareUpgradeStateDTO> c0544g2;
            String name;
            HeyMelodyApplication heyMelodyApplication;
            int i11 = 1;
            int i12 = 0;
            C0897y.f("FirmwareUpgradeFragment", "m_spp_le.directConnectSpp.onConnectResult, addr: " + str + ", status: " + i10);
            if (!TextUtils.equals(str, FirmwareUpgradeFragment.this.f25131p) || i10 != 0) {
                if (i10 == 8 || i10 == 9 || i10 == 18) {
                    FirmwareUpgradeFragment.this.J(i10);
                    return;
                } else {
                    FirmwareUpgradeFragment.this.Q(0);
                    FirmwareUpgradeFragment.this.T(null, false);
                    return;
                }
            }
            FirmwareUpgradeFragment firmwareUpgradeFragment = FirmwareUpgradeFragment.this;
            String str2 = firmwareUpgradeFragment.f25131p;
            if (str2 != null && (firmwareUpgradeViewModel = firmwareUpgradeFragment.f25134s) != null && (firmwareDTO = firmwareUpgradeFragment.f25112M) != null && firmwareUpgradeFragment.isAdded()) {
                firmwareUpgradeFragment.A();
                Fb.a aVar = firmwareUpgradeFragment.f25111L;
                C0544g<EarStatusDTO> c0544g3 = firmwareUpgradeFragment.f25130e0;
                EarStatusDTO earStatusDTOA2 = c0544g3 != null ? c0544g3.a() : null;
                if (aVar == null || !Y.o(aVar.getEarphoneType())) {
                    C0897y.c("FirmwareUpgradeFragment", new p182lb.u(firmwareUpgradeFragment, i12));
                    firmwareUpgradeFragment.f25115P = false;
                    firmwareUpgradeFragment.f25118S = SystemClock.elapsedRealtime();
                    cOUIInstallLoadProgress = firmwareUpgradeFragment.f25104D;
                    if (cOUIInstallLoadProgress != null) {
                        i.j("mUpgradeProgress");
                        throw null;
                    }
                    cOUIInstallLoadProgress.setEnabled(true);
                    cOUIInstallLoadProgress.setText(firmwareUpgradeFragment.getString(R.string.melody_common_firmware_downloading, 0));
                    cOUIInstallLoadProgress.setProgress(0);
                    firmwareUpgradeFragment.S();
                    firmwareUpgradeFragment.Q(2);
                    c0544g = firmwareUpgradeFragment.f25130e0;
                    if (c0544g != null) {
                        earStatusDTOA = c0544g.a();
                    } else {
                        earStatusDTOA = null;
                    }
                    firmwareUpgradeFragment.I(earStatusDTOA);
                    firmwareUpgradeFragment.u();
                    c0544g2 = firmwareUpgradeFragment.f25129d0;
                    if (c0544g2 != null) {
                        c0544g2.b();
                    }
                    name = p182lb.v.class.getName();
                    heyMelodyApplication = C0885k.f22410a;
                    if (heyMelodyApplication != null) {
                        i.j("context");
                        throw null;
                    }
                    List<String> list = S.f22375a;
                    if (BuildConfig.APPLICATION_ID.equals(heyMelodyApplication.getPackageName())) {
                        name = "";
                    }
                    C0897y.c("FirmwareUpgradeViewModel", new C0378c0(27, firmwareDTO, str2));
                    CompletableFuture<Void> completableFutureP = p326va.a.e().p(str2, firmwareDTO, name, new com.oplus.melody.model.repository.zenmode.b(firmwareUpgradeViewModel, i11));
                    i.e(completableFutureP, "startForegroundUpgrade(...)");
                    completableFutureP.thenAccept((Consumer<? super Void>) new j0(new A(firmwareUpgradeFragment, firmwareUpgradeViewModel, str2), 23)).exceptionally((Function<Throwable, ? extends Void>) new C0450a(firmwareUpgradeFragment, 25));
                } else if (!aVar.isBothEarConnected()) {
                    firmwareUpgradeFragment.Q(4);
                    firmwareUpgradeFragment.U(R.string.melody_common_firmware_upgrade_custom_error);
                } else if (earStatusDTOA2 == null || earStatusDTOA2.bothInBox()) {
                    C0897y.c("FirmwareUpgradeFragment", new p182lb.u(firmwareUpgradeFragment, i12));
                    firmwareUpgradeFragment.f25115P = false;
                    firmwareUpgradeFragment.f25118S = SystemClock.elapsedRealtime();
                    cOUIInstallLoadProgress = firmwareUpgradeFragment.f25104D;
                    if (cOUIInstallLoadProgress != null) {
                        i.j("mUpgradeProgress");
                        throw null;
                    }
                    cOUIInstallLoadProgress.setEnabled(true);
                    cOUIInstallLoadProgress.setText(firmwareUpgradeFragment.getString(R.string.melody_common_firmware_downloading, 0));
                    cOUIInstallLoadProgress.setProgress(0);
                    firmwareUpgradeFragment.S();
                    firmwareUpgradeFragment.Q(2);
                    c0544g = firmwareUpgradeFragment.f25130e0;
                    if (c0544g != null) {
                        earStatusDTOA = c0544g.a();
                    } else {
                        earStatusDTOA = null;
                    }
                    firmwareUpgradeFragment.I(earStatusDTOA);
                    firmwareUpgradeFragment.u();
                    c0544g2 = firmwareUpgradeFragment.f25129d0;
                    if (c0544g2 != null) {
                        c0544g2.b();
                    }
                    name = p182lb.v.class.getName();
                    heyMelodyApplication = C0885k.f22410a;
                    if (heyMelodyApplication != null) {
                        i.j("context");
                        throw null;
                    }
                    List<String> list2 = S.f22375a;
                    if (BuildConfig.APPLICATION_ID.equals(heyMelodyApplication.getPackageName())) {
                        name = "";
                    }
                    C0897y.c("FirmwareUpgradeViewModel", new C0378c0(27, firmwareDTO, str2));
                    CompletableFuture<Void> completableFutureP2 = p326va.a.e().p(str2, firmwareDTO, name, new com.oplus.melody.model.repository.zenmode.b(firmwareUpgradeViewModel, i11));
                    i.e(completableFutureP2, "startForegroundUpgrade(...)");
                    completableFutureP2.thenAccept((Consumer<? super Void>) new j0(new A(firmwareUpgradeFragment, firmwareUpgradeViewModel, str2), 23)).exceptionally((Function<Throwable, ? extends Void>) new C0450a(firmwareUpgradeFragment, 25));
                } else {
                    firmwareUpgradeFragment.Q(4);
                    firmwareUpgradeFragment.U(R.string.melody_common_firmware_upgrade_out_out_box);
                }
            }
            HeyMelodyApplication heyMelodyApplication2 = C0885k.f22410a;
            if (heyMelodyApplication2 == null) {
                i.j("context");
                throw null;
            }
            List<String> list3 = S.f22375a;
            if (BuildConfig.APPLICATION_ID.equals(heyMelodyApplication2.getPackageName())) {
                H.a(FirmwareUpgradeFragment.this.getActivity());
            }
        }

        @Override // com.oplus.melody.leaudio.a.InterfaceC0245a
        public final void b() {
            FirmwareUpgradeFragment.this.H(0);
        }
    }

    public static String D(Fb.a aVar) {
        if (aVar == null) {
            return null;
        }
        aVar.getIsSpp();
        return Q.y(aVar.getEarphoneType(), aVar.getDeviceVersionList(), aVar.getHeadsetVersionList());
    }

    public static String w(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        List listH = str2 != null ? new Regex("\\.").h(str2) : null;
        if (Y.n(str3)) {
            sb2.append(Q.c(str));
        } else {
            e.g(sb2, str, ".", str, ".");
            String str4 = listH != null ? (String) r.B(2, listH) : null;
            if (str4 == null) {
                str4 = "";
            }
            sb2.append(str4);
        }
        String string = sb2.toString();
        i.e(string, "toString(...)");
        return string;
    }

    public final void A() {
        g gVar = this.f25110K;
        if (gVar != null && gVar.isShowing()) {
            C0897y.b("FirmwareUpgradeFragment", "dismissConfirmDialog");
            gVar.dismiss();
        }
        this.f25110K = null;
    }

    public final void B() {
        Handler handler;
        h hVar = this.f25109J;
        if (hVar != null && (handler = this.f25114O) != null) {
            handler.removeCallbacks(hVar);
        }
        this.f25109J = null;
        g gVar = this.f25108I;
        if (gVar != null && gVar.isShowing()) {
            C0897y.b("FirmwareUpgradeFragment", "dismissOutOfBoxDialog");
            gVar.dismiss();
        }
        this.f25108I = null;
    }

    public final void C(String str, FirmwareDTO firmwareDTO, String str2) {
        if (TextUtils.isEmpty(str) || !isAdded()) {
            return;
        }
        C0897y.c("FirmwareUpgradeFragment", new p082f4.g(2, str, this));
        this.f25117R = str;
        this.f25112M = firmwareDTO;
        String string = getString(R.string.melody_common_firmware_find_new_version_title);
        i.e(string, "getString(...)");
        Z(string);
        TextView textView = this.f25138w;
        if (textView == null) {
            i.j("mNewVersion");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.f25139x;
        if (textView2 == null) {
            i.j("mCurrentVersion");
            throw null;
        }
        textView2.setText(getString(R.string.melody_common_firmware_current_version_summary, str2));
        X(firmwareDTO.getUpdateInfo());
        Button button = this.f25101A;
        if (button == null) {
            i.j("mButtonAction");
            throw null;
        }
        if (!TextUtils.equals(button.getText(), getString(R.string.melody_common_retry))) {
            Button button2 = this.f25101A;
            if (button2 == null) {
                i.j("mButtonAction");
                throw null;
            }
            button2.setText(getString(R.string.melody_common_firmware_download_and_upgrade));
        }
        TextView textView3 = this.f25138w;
        if (textView3 == null) {
            i.j("mNewVersion");
            throw null;
        }
        textView3.setVisibility(0);
        int i10 = this.f25116Q;
        if (i10 == 2 || i10 == 3) {
            S();
        } else {
            R(null, true);
        }
        TextView textView4 = this.f25103C;
        if (textView4 == null) {
            i.j("mVersionTips");
            throw null;
        }
        textView4.setVisibility(8);
        Boolean bool = this.f25119T;
        Boolean bool2 = Boolean.TRUE;
        if (i.b(bool, bool2)) {
            return;
        }
        this.f25119T = bool2;
        Fb.a aVar = this.f25111L;
        if (aVar != null) {
            B.h(aVar.getProductId(), aVar.getMacAddress(), 2, AppConstant$OtaState.FOUND_NEW_UPDATE.getState(), D(aVar), "");
        }
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = this.f25106F;
        if (cOUICardListSelectedItemLayout == null) {
            i.j("mCardItemAttention");
            throw null;
        }
        cOUICardListSelectedItemLayout.setVisibility(0);
        cOUICardListSelectedItemLayout.post(new androidx.core.view.B(1, cOUICardListSelectedItemLayout));
        ImageView imageView = this.f25137v;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.melody_ui_firmware_upgrade_find_new_img);
        } else {
            i.j("mUpdateView");
            throw null;
        }
    }

    public final void E(long j4, long j10, Te.a<l> aVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j4;
        if (jElapsedRealtime < j10) {
            Handler handler = this.f25114O;
            if (handler != null) {
                handler.postDelayed(new d(1, aVar), j10 - jElapsedRealtime);
                return;
            }
            return;
        }
        Handler handler2 = this.f25114O;
        if (handler2 != null) {
            handler2.post(new p112h4.h(aVar, 8));
        }
    }

    public final boolean F() {
        UpgradePhase upgradePhase = this.f25122W;
        return upgradePhase == UpgradePhase.f25143b || upgradePhase == UpgradePhase.f25144c;
    }

    public final boolean G(String str) {
        FirmwareUpgradeStateDTO firmwareUpgradeStateDTOA;
        C0544g<FirmwareUpgradeStateDTO> c0544g = this.f25129d0;
        return c0544g != null && (firmwareUpgradeStateDTOA = c0544g.a()) != null && firmwareUpgradeStateDTOA.getMUpgradeFinishStatus() == 0 && firmwareUpgradeStateDTOA.getMUpgradeState() == 1048584 && this.f25134s != null && FirmwareUpgradeViewModel.e(str) == 0;
    }

    public final void H(int i10) {
        C0897y.c("FirmwareUpgradeFragment", new x(i10, 16));
        S();
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.f25104D;
        if (cOUIInstallLoadProgress == null) {
            i.j("mUpgradeProgress");
            throw null;
        }
        cOUIInstallLoadProgress.setEnabled(true);
        int i11 = (i10 * 2) / 100;
        cOUIInstallLoadProgress.setText(getString(R.string.melody_common_firmware_downloading, Integer.valueOf(i11)));
        cOUIInstallLoadProgress.setProgress(i11);
    }

    public final void I(EarStatusDTO earStatusDTO) {
        if (isAdded()) {
            int i10 = this.f25116Q;
            boolean z10 = i10 == 2 || i10 == 3;
            if (z10) {
                Fb.a aVar = this.f25111L;
                if (!Y.n(aVar != null ? aVar.getEarphoneType() : null)) {
                    if (earStatusDTO == null) {
                        C0897y.c("FirmwareUpgradeFragment", new C0970o(z10, 6));
                        return;
                    }
                    boolean zBothInBox = earStatusDTO.bothInBox();
                    C0897y.c("FirmwareUpgradeFragment", new Hc.i(1, earStatusDTO, z10, !zBothInBox));
                    if (zBothInBox) {
                        B();
                        return;
                    }
                    if (isAdded()) {
                        g gVar = this.f25108I;
                        if ((gVar == null || !gVar.isShowing()) && this.f25109J == null) {
                            C0897y.c("FirmwareUpgradeFragment", new t(16));
                            h hVar = new h(this, 0);
                            this.f25109J = hVar;
                            Handler handler = this.f25114O;
                            if (handler != null) {
                                handler.postDelayed(hVar, 300L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            if (!F()) {
                B();
                return;
            }
            Fb.a aVar2 = this.f25111L;
            if (aVar2 == null) {
                return;
            }
            y(aVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    public final void J(int i10) {
        C0897y.c("FirmwareUpgradeFragment", new D(i10, this, 15));
        B();
        this.f25122W = UpgradePhase.f25142a;
        v();
        if (this.f25115P) {
            C0897y.c("FirmwareUpgradeFragment", new z(i10, 21));
            z();
            return;
        }
        Q(i10 == 258 ? 0 : 4);
        if (i10 == 8 || i10 == 9) {
            U(R.string.melody_common_firmware_upgrade_device_busy);
        } else if (i10 == 16) {
            String string = getString(R.string.melody_common_firmware_upgrade_device_low_battery2, NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(this.f25120U)));
            i.e(string, "getString(...)");
            V(string);
        } else if (i10 == 18) {
            U(R.string.melody_common_firmware_upgrade_device_busy);
        } else if (i10 == 21) {
            U(R.string.melody_common_firmware_upgrade_out_out_box);
        } else if (i10 == 258) {
            T(null, false);
        } else if ("OPPO Enco Air".equals(this.f25132q) || "OPPO Enco Play".equals(this.f25132q)) {
            U(R.string.melody_common_firmware_upgrade_upgrade_error_tips);
        } else {
            U(R.string.melody_common_firmware_upgrade_custom_error);
        }
        z();
        Fb.a aVar = this.f25111L;
        String productId = aVar != null ? aVar.getProductId() : null;
        String strD = D(this.f25111L);
        Fb.a aVar2 = this.f25111L;
        B.g(0, "firmware manual update error, status:" + i10 + ", product_id: " + productId + ", version: " + strD + ", addr_id: " + Ta.a.c(aVar2 != null ? aVar2.getMacAddress() : null));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:59:0x0122  */
    public final void K(FirmwareUpgradeStateDTO firmwareUpgradeStateDTO) {
        FirmwareUpgradeFragment firmwareUpgradeFragment;
        String str;
        if (firmwareUpgradeStateDTO == null || firmwareUpgradeStateDTO.getMelodyUpgradeType() != 0) {
            C0897y.c("FirmwareUpgradeFragment", new j(firmwareUpgradeStateDTO, 17));
            return;
        }
        if (!isAdded()) {
            C0897y.y("FirmwareUpgradeFragment", "onFirmwareUpgradeStateChanged: fragment not added, ignore " + firmwareUpgradeStateDTO);
            return;
        }
        if (this.f25115P) {
            C0897y.c("FirmwareUpgradeFragment", new p059dd.l(firmwareUpgradeStateDTO, 18));
            return;
        }
        C0897y.c("FirmwareUpgradeFragment", new p118ha.b(firmwareUpgradeStateDTO, 6));
        switch (firmwareUpgradeStateDTO.getMUpgradeState()) {
            case 1048582:
                Q(3);
                u();
                return;
            case 1048583:
                if (firmwareUpgradeStateDTO.getMelodyUpgradeStatus() == 2) {
                    S();
                }
                int mUpgradePercent = ((firmwareUpgradeStateDTO.getMUpgradePercent() * 98) / 100) + 2;
                COUIInstallLoadProgress cOUIInstallLoadProgress = this.f25104D;
                if (cOUIInstallLoadProgress == null) {
                    i.j("mUpgradeProgress");
                    throw null;
                }
                cOUIInstallLoadProgress.setText(getString(R.string.melody_common_firmware_downloading, Integer.valueOf(mUpgradePercent)));
                int progress = cOUIInstallLoadProgress.getProgress();
                if (mUpgradePercent <= 2 || progress != 0) {
                    cOUIInstallLoadProgress.setProgress(mUpgradePercent);
                } else {
                    cOUIInstallLoadProgress.a(mUpgradePercent, true);
                }
                if (this.f25116Q != 3) {
                    Q(3);
                    u();
                    return;
                }
                return;
            case 1048584:
                if (this.f25116Q == 0) {
                    C0897y.y("FirmwareUpgradeFragment", "onEventUpgradeFinish IGNORE " + firmwareUpgradeStateDTO);
                } else {
                    int mUpgradeFinishStatus = firmwareUpgradeStateDTO.getMUpgradeFinishStatus();
                    if (mUpgradeFinishStatus != 0) {
                        C0897y.h("FirmwareUpgradeFragment", "onFirmwareUpgradeStateChanged upgrade error, status = " + mUpgradeFinishStatus);
                        if (mUpgradeFinishStatus == 260) {
                            C0897y.b("FirmwareUpgradeFragment", "user canceled , ignore..");
                        } else {
                            firmwareUpgradeFragment = this;
                            firmwareUpgradeFragment.E(this.f25118S, 700L, new Ja.n(this, mUpgradeFinishStatus, 1));
                        }
                        str = firmwareUpgradeFragment.f25131p;
                        if (C0539b.g()) {
                            ForkJoinPool.commonPool().execute(new RunnableC0555s(str, 2));
                            return;
                        } else {
                            C0680k1.p("directDisconnectSpp.isSppOverLeSupport=false, addr: ", C0897y.r(str), "m_spp_le.LeAudioConnectSppManager");
                            return;
                        }
                    }
                    B();
                    UpgradePhase upgradePhase = this.f25122W;
                    UpgradePhase upgradePhase2 = UpgradePhase.f25144c;
                    boolean z10 = upgradePhase == upgradePhase2;
                    Fb.a aVar = this.f25111L;
                    UpgradePhase upgradePhase3 = ((aVar == null || aVar.isConnected()) && !z10) ? UpgradePhase.f25143b : upgradePhase2;
                    this.f25122W = upgradePhase3;
                    if (upgradePhase3 != upgradePhase2) {
                        this.f25124Y = 0L;
                    } else if (this.f25124Y <= 0) {
                        this.f25124Y = SystemClock.elapsedRealtime();
                    }
                    this.f25125Z = -1L;
                    this.f25126a0 = -1L;
                    v();
                    COUIInstallLoadProgress cOUIInstallLoadProgress2 = this.f25104D;
                    if (cOUIInstallLoadProgress2 == null) {
                        i.j("mUpgradeProgress");
                        throw null;
                    }
                    cOUIInstallLoadProgress2.setProgress(100);
                    cOUIInstallLoadProgress2.setEnabled(false);
                    cOUIInstallLoadProgress2.setText(getString(R.string.melody_common_firmware_upgrade_complete_restart));
                    S();
                    Q(5);
                    z();
                    O();
                    TextView textView = this.f25103C;
                    if (textView == null) {
                        i.j("mVersionTips");
                        throw null;
                    }
                    textView.setVisibility(0);
                    textView.setText(getString(R.string.melody_common_firmware_upgrade_success_tips));
                }
                firmwareUpgradeFragment = this;
                str = firmwareUpgradeFragment.f25131p;
                if (C0539b.g()) {
                    C0680k1.p("directDisconnectSpp.isSppOverLeSupport=false, addr: ", C0897y.r(str), "m_spp_le.LeAudioConnectSppManager");
                    return;
                } else {
                    ForkJoinPool.commonPool().execute(new RunnableC0555s(str, 2));
                    return;
                }
            default:
                return;
        }
    }

    public final void L(FirmwareDTO firmwareDTO, final boolean z10) {
        Bundle arguments;
        String string;
        Intent intent;
        if (firmwareDTO == null || !isAdded()) {
            C0897y.y("FirmwareUpgradeFragment", "onFirmwareVersionFound: ignore " + firmwareDTO);
            return;
        }
        C0897y.c("FirmwareUpgradeFragment", new C0948h(firmwareDTO, 19));
        if (F()) {
            this.f25113N = firmwareDTO;
            C0897y.c("FirmwareUpgradeFragment", new j(firmwareDTO, 16));
            return;
        }
        this.f25113N = firmwareDTO;
        int i10 = this.f25116Q;
        if (i10 == 3 || i10 == 2) {
            C0897y.y("FirmwareUpgradeFragment", "onFirmwareVersionFound, restore upgrading info mState=" + i10);
            P(firmwareDTO);
            return;
        }
        if (i10 == 4) {
            this.f25112M = firmwareDTO;
            p072eb.S.b(i10, "onFirmwareVersionFound, IGNORE UI mState=", "FirmwareUpgradeFragment");
            return;
        }
        Fb.a aVar = this.f25111L;
        if (aVar == null) {
            return;
        }
        if (!aVar.isConnected()) {
            C0897y.y("FirmwareUpgradeFragment", "onFirmwareVersionFound, IGNORE disconnected");
            return;
        }
        if (!aVar.isVersionReceived()) {
            C0897y.y("FirmwareUpgradeFragment", "onFirmwareVersionFound, IGNORE noVersionReceived");
            return;
        }
        String strD = (this.f25116Q != 5 || TextUtils.isEmpty(this.f25117R)) ? D(aVar) : this.f25117R;
        String strI = Q.i(aVar.getMacAddress(), aVar.getDeviceVersionList());
        String softwareVersion = firmwareDTO.getSoftwareVersion();
        if (softwareVersion == null) {
            softwareVersion = "";
        }
        String strJ0 = p031bf.n.j0(3, softwareVersion);
        C0897y.c("FirmwareUpgradeFragment", new C0470e0(strD, strJ0, strI, z10, 1));
        if (TextUtils.isEmpty(strD) || TextUtils.isEmpty(strJ0) || TextUtils.isEmpty(strI)) {
            C0897y.b("FirmwareUpgradeFragment", "onFirmwareNewVersionFound versionStr is null , showCheckNoNewVersion.");
            this.f25117R = null;
            Q(0);
            E(this.f25118S, 1500L, new Te.a() { // from class: lb.l
                @Override // Te.a
                public final Object invoke() {
                    this.f30714a.T(null, z10);
                    return Ge.l.f2444a;
                }
            });
            return;
        }
        int iB = C0890q.b(strJ0, strI);
        if ((this.f25116Q == 5 && !TextUtils.isEmpty(this.f25117R)) || iB == 0) {
            C0897y.b("FirmwareUpgradeFragment", "onFirmwareNewVersionFound version is equals current version.");
            this.f25117R = null;
            Q(0);
            E(this.f25118S, 1500L, new Ja.l(this, firmwareDTO, z10));
            return;
        }
        if (iB < 0) {
            C0897y.b("FirmwareUpgradeFragment", "onFirmwareNewVersionFound new version is less than current version.");
            this.f25117R = null;
            Q(0);
            E(this.f25118S, 1500L, new Te.a() { // from class: lb.m
                @Override // Te.a
                public final Object invoke() {
                    this.f30716a.T(null, z10);
                    return l.f2444a;
                }
            });
            return;
        }
        String earphoneType = aVar.getEarphoneType();
        i.e(earphoneType, "getEarphoneType(...)");
        C(w(strJ0, strD, earphoneType), firmwareDTO, strD);
        if (!this.f25121V || (arguments = getArguments()) == null || (string = arguments.getString("auto_firmware_update")) == null || !Boolean.parseBoolean(string)) {
            return;
        }
        f activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.removeExtra("auto_firmware_update");
        }
        this.f25121V = false;
        Button button = this.f25101A;
        if (button != null) {
            onClick(button);
        } else {
            i.j("mButtonAction");
            throw null;
        }
    }

    public final void M() {
        int i10 = this.f25116Q;
        if (i10 == 2 || i10 == 3) {
            C0544g<EarStatusDTO> c0544g = this.f25130e0;
            I(c0544g != null ? c0544g.a() : null);
        }
    }

    public final void O() {
        C0897y.b("FirmwareUpgradeFragment", "resetTips");
        TextView textView = this.f25103C;
        if (textView == null) {
            i.j("mVersionTips");
            throw null;
        }
        textView.setVisibility(8);
        textView.setText("");
    }

    public final void P(FirmwareDTO firmwareDTO) {
        if (firmwareDTO == null || !isAdded()) {
            return;
        }
        int i10 = this.f25116Q;
        if (i10 == 2 || i10 == 3) {
            this.f25113N = firmwareDTO;
            this.f25112M = firmwareDTO;
            if (i.b(this.f25119T, Boolean.TRUE)) {
                return;
            }
            Fb.a aVar = this.f25111L;
            if (aVar == null || !aVar.isVersionReceived()) {
                C0897y.c("FirmwareUpgradeFragment", new com.oplus.melody.btsdk.protocol.commands.u(12));
                return;
            }
            String strD = D(aVar);
            String strI = Q.i(aVar.getMacAddress(), aVar.getDeviceVersionList());
            String softwareVersion = firmwareDTO.getSoftwareVersion();
            if (softwareVersion == null) {
                softwareVersion = "";
            }
            String strJ0 = p031bf.n.j0(3, softwareVersion);
            if (TextUtils.isEmpty(strD) || TextUtils.isEmpty(strJ0) || TextUtils.isEmpty(strI)) {
                C0897y.c("FirmwareUpgradeFragment", new p137ic.a(5));
                return;
            }
            if (C0890q.b(strJ0, strI) <= 0) {
                C0897y.c("FirmwareUpgradeFragment", new t(18));
                return;
            }
            String earphoneType = aVar.getEarphoneType();
            i.e(earphoneType, "getEarphoneType(...)");
            String strW = w(strJ0, strD, earphoneType);
            C0897y.c("FirmwareUpgradeFragment", new p149ja.d(strW, 1));
            C(strW, firmwareDTO, strD);
        }
    }

    public final void Q(int i10) {
        int i11 = this.f25116Q;
        this.f25116Q = i10;
        if (i11 == i10) {
            return;
        }
        C0897y.c("FirmwareUpgradeFragment", new k(i10, i11, 4));
    }

    public final void R(String str, boolean z10) {
        Fb.a aVar;
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.f25104D;
        if (cOUIInstallLoadProgress == null) {
            i.j("mUpgradeProgress");
            throw null;
        }
        cOUIInstallLoadProgress.setVisibility(4);
        Button button = this.f25101A;
        if (button == null) {
            i.j("mButtonAction");
            throw null;
        }
        boolean z11 = false;
        button.setVisibility(0);
        if (z10 && (aVar = this.f25111L) != null && aVar.isConnected()) {
            z11 = true;
        }
        button.setEnabled(z11);
        if (str != null) {
            button.setText(str);
        }
    }

    public final void S() {
        Button button = this.f25101A;
        if (button == null) {
            i.j("mButtonAction");
            throw null;
        }
        button.setVisibility(4);
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.f25104D;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setVisibility(0);
        } else {
            i.j("mUpgradeProgress");
            throw null;
        }
    }

    public final void T(FirmwareDTO firmwareDTO, boolean z10) {
        int i10 = 1;
        if (isAdded()) {
            C0897y.c("FirmwareUpgradeFragment", new p182lb.j(z10, this));
            if (F()) {
                C0897y.c("FirmwareUpgradeFragment", new p137ic.a(6));
                return;
            }
            int i11 = this.f25116Q;
            if (i11 == 2 || i11 == 3) {
                C0897y.c("FirmwareUpgradeFragment", new p182lb.k(this, i10));
                return;
            }
            g gVar = this.H;
            if (gVar != null) {
                gVar.dismiss();
            }
            TextView textView = this.f25103C;
            if (textView == null) {
                i.j("mVersionTips");
                throw null;
            }
            textView.setVisibility(z10 ? 0 : 8);
            textView.setText(getString(R.string.melody_common_firmware_upgrade_no_new_version_tips));
            R(getString(R.string.melody_common_firmware_check_new_version), true);
            X(firmwareDTO != null ? firmwareDTO.getUpdateInfo() : null);
            String string = getString(R.string.melody_common_firmware_already_new_version_title);
            i.e(string, "getString(...)");
            Z(string);
            TextView textView2 = this.f25138w;
            if (textView2 == null) {
                i.j("mNewVersion");
                throw null;
            }
            textView2.setVisibility(8);
            Boolean bool = this.f25119T;
            Boolean bool2 = Boolean.FALSE;
            if (i.b(bool, bool2)) {
                return;
            }
            this.f25119T = bool2;
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = this.f25106F;
            if (cOUICardListSelectedItemLayout == null) {
                i.j("mCardItemAttention");
                throw null;
            }
            if (cOUICardListSelectedItemLayout.getVisibility() != 8) {
                int measuredHeight = cOUICardListSelectedItemLayout.getMeasuredHeight();
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ViewGroup.LayoutParams layoutParams = cOUICardListSelectedItemLayout.getLayoutParams();
                i.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ref$IntRef.element = ((LinearLayout.LayoutParams) layoutParams).topMargin;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUICardListSelectedItemLayout, (Property<COUICardListSelectedItemLayout, Float>) View.ALPHA, 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(133L);
                objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.83f, 0.83f));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(measuredHeight, 0.0f);
                valueAnimatorOfFloat.setDuration(400L);
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                valueAnimatorOfFloat.addUpdateListener(new Kc.b(cOUICardListSelectedItemLayout, ref$IntRef, measuredHeight, i10));
                AnimatorSet animatorSet = new AnimatorSet();
                valueAnimatorOfFloat.addListener(new p182lb.f(cOUICardListSelectedItemLayout, ref$IntRef));
                animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
                animatorSet.start();
            }
            ImageView imageView = this.f25137v;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.melody_ui_firmware_upgrade_already_new_img);
            } else {
                i.j("mUpdateView");
                throw null;
            }
        }
    }

    public final void U(int i10) {
        if (!isAdded()) {
            C0897y.h("FirmwareUpgradeFragment", "showErrorTips: fragment not attached");
            return;
        }
        String string = getString(i10);
        i.e(string, "getString(...)");
        V(string);
    }

    public final void V(String str) {
        if (!isAdded()) {
            C0897y.h("FirmwareUpgradeFragment", "showErrorTips: fragment not attached");
            return;
        }
        if (this.f25116Q != 5) {
            C0897y.c("FirmwareUpgradeFragment", new q(this, 2));
            Button button = this.f25101A;
            if (button == null) {
                i.j("mButtonAction");
                throw null;
            }
            if (this.f25116Q > 1) {
                button.setText(getString(R.string.melody_common_retry));
            }
            R(null, true);
        }
        if (TextUtils.isEmpty(str)) {
            TextView textView = this.f25103C;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            } else {
                i.j("mVersionTips");
                throw null;
            }
        }
        TextView textView2 = this.f25103C;
        if (textView2 == null) {
            i.j("mVersionTips");
            throw null;
        }
        textView2.setVisibility(0);
        textView2.setText(str);
    }

    public final void W(Fb.a aVar) {
        f fVarRequireActivity = requireActivity();
        i.e(fVarRequireActivity, "requireActivity(...)");
        X8.b bVar = new X8.b(fVarRequireActivity);
        if ("N".equals(aVar.getEarphoneType())) {
            bVar.q(R.string.melody_common_firmware_upgrade_start_before_tip2);
        } else {
            bVar.q(R.string.melody_common_firmware_upgrade_start_before_tip);
        }
        bVar.o(R.string.melody_ui_common_confirm, new Cc.i(this, 16));
        bVar.i(R.string.melody_ui_common_cancel, null);
        bVar.setCancelable(false);
        this.f25110K = bVar.show();
    }

    public final void X(String str) {
        if (TextUtils.isEmpty(str)) {
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = this.f25105E;
            if (cOUICardListSelectedItemLayout != null) {
                cOUICardListSelectedItemLayout.setVisibility(8);
                return;
            } else {
                i.j("mCardItemDescribe");
                throw null;
            }
        }
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout2 = this.f25105E;
        if (cOUICardListSelectedItemLayout2 == null) {
            i.j("mCardItemDescribe");
            throw null;
        }
        cOUICardListSelectedItemLayout2.setVisibility(0);
        TextView textView = this.f25141z;
        if (textView != null) {
            textView.setText(str);
        } else {
            i.j("mUpgradeDescribe");
            throw null;
        }
    }

    public final void Y() {
        Fb.a aVar = this.f25111L;
        if (aVar == null) {
            return;
        }
        if (!aVar.isConnected()) {
            C0897y.b("FirmwareUpgradeFragment", "mConnected is false when startDownloadFirmware, return.");
            U(R.string.melody_common_firmware_upgrade_custom_error);
            return;
        }
        if (!aVar.isOtaAutoCheckOn() && aVar.isAutoOTASwitchUnknown()) {
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = this.f25107G;
            if (cOUICardListSelectedItemLayout == null) {
                i.j("mCardItemAutoSwitch");
                throw null;
            }
            if (cOUICardListSelectedItemLayout.getVisibility() == 0) {
                androidx.room.coroutines.c cVar = new androidx.room.coroutines.c(2, this, aVar);
                final Fb.a aVar2 = this.f25111L;
                if (aVar2 != null && isAdded()) {
                    C0897y.c("FirmwareUpgradeFragment", new p182lb.i(aVar2, 2));
                    f fVarRequireActivity = requireActivity();
                    i.e(fVarRequireActivity, "requireActivity(...)");
                    X8.b bVar = new X8.b(fVarRequireActivity);
                    bVar.q(R.string.melody_common_turn_on_auto_firmware_update);
                    bVar.o(R.string.melody_ui_multi_devices_dialog_open, new Nc.c(2, this, aVar2));
                    bVar.i(R.string.melody_ui_common_cancel, new Cc.i(aVar2, 15));
                    bVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: lb.s
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            a aVar3 = aVar2;
                            C0897y.c("FirmwareUpgradeFragment", new b(aVar3, 7));
                            if (this.f30730a.f25134s != null) {
                                String macAddress = aVar3.getMacAddress();
                                i.e(macAddress, "getMacAddress(...)");
                                AbstractC0926b.G().g0(0, macAddress);
                            }
                            B.j(AppConstant$FunctionType.FIRMWARE_AUTO_SWITCH_GUIDE.getFunType(), aVar3.getProductId(), aVar3.getMacAddress(), FirmwareUpgradeFragment.D(aVar3), JSSetClientTitleEvent.TOOLBAR_TYPE_FIXED_STR);
                        }
                    }).setOnDismissListener(new P(cVar, 5)).show().setCanceledOnTouchOutside(false);
                    B.j(AppConstant$FunctionType.FIRMWARE_AUTO_SWITCH_GUIDE.getFunType(), aVar2.getProductId(), aVar2.getMacAddress(), D(aVar2), VersionInfo.VENDOR_CODE_DEFAULT_VERSION);
                    return;
                }
                return;
            }
        }
        W(aVar);
    }

    public final void Z(String str) {
        int i10 = 1;
        TextView textView = this.f25140y;
        if (textView == null) {
            i.j("mUpgradeTitle");
            throw null;
        }
        CharSequence text = textView.getText();
        if (TextUtils.isEmpty(text) || TextUtils.equals(text, str)) {
            return;
        }
        TextView textView2 = this.f25140y;
        if (textView2 == null) {
            i.j("mUpgradeTitle");
            throw null;
        }
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(140L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.83f, 0.83f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(270L);
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.83f, 0.83f));
        AnimatorSet animatorSet = new AnimatorSet();
        objectAnimatorOfFloat2.addListener(new androidx.core.view.S(i10, textView2, str));
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v4) {
        if (Ma.z.a(0)) {
            C0897y.c("FirmwareUpgradeFragment", new C0947g(1, v4));
            return;
        }
        if (v4 == null || v4.getId() != R.id.btn_action) {
            return;
        }
        O();
        Button button = this.f25101A;
        if (button == null) {
            i.j("mButtonAction");
            throw null;
        }
        CharSequence text = button.getText();
        if (i.b(text, getString(R.string.melody_common_firmware_check_new_version))) {
            x();
            return;
        }
        if (i.b(text, getString(R.string.melody_common_firmware_download_and_upgrade))) {
            Y();
            return;
        }
        if (i.b(text, getString(R.string.melody_common_retry))) {
            if (this.f25116Q >= 2 || this.f25113N != null) {
                Y();
            } else {
                x();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        i.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        q(this.f25102B);
        M();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        i.f(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.melody_ui_fragment_firmware_upgrade, container, false);
        i.e(viewInflate, "inflate(...)");
        this.f25136u = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0544g<Fb.a> c0544g = this.f25127b0;
        if (c0544g != null) {
            c0544g.b();
        }
        C0544g<FirmwareDTO> c0544g2 = this.f25128c0;
        if (c0544g2 != null) {
            c0544g2.b();
        }
        C0544g<FirmwareUpgradeStateDTO> c0544g3 = this.f25129d0;
        if (c0544g3 != null) {
            c0544g3.b();
        }
        C0544g<EarStatusDTO> c0544g4 = this.f25130e0;
        if (c0544g4 != null) {
            c0544g4.b();
        }
        B();
        A();
        Handler handler = this.f25114O;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        String str = this.f25131p;
        if (str != null) {
            if (this.f25134s != null) {
                int iF = p326va.a.e().f(str);
                C0897y.c("FirmwareUpgradeViewModel", new Nc.e(iF, str, 11));
                if (iF == 2) {
                    return;
                }
            }
            String str2 = this.f25131p;
            if (C0539b.g()) {
                ForkJoinPool.commonPool().execute(new RunnableC0555s(str2, 2));
            } else {
                C0680k1.p("directDisconnectSpp.isSppOverLeSupport=false, addr: ", C0897y.r(str2), "m_spp_le.LeAudioConnectSppManager");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0897y.c("FirmwareUpgradeFragment", new p182lb.u(this, 1));
        if (S.u(requireContext())) {
            int i10 = this.f25116Q;
            if ((i10 == 2 || i10 == 3) && com.oplus.melody.common.util.P.b()) {
                Intent intent = new Intent();
                intent.setClassName(requireContext(), "com.heytap.headset.service.FirmwareUpgradeDeamonService");
                intent.putExtra("device_info", getArguments());
                ServiceUtils.startForegroundService(getContext(), intent);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        M();
    }

    @Override // Xa.c, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f25123X = true;
        String str = this.f25131p;
        if (str != null) {
            p326va.a.e().n(str, false);
            CompletableFuture.supplyAsync(new Bc.n(str, 9)).whenCompleteAsync((BiConsumer) new C9.c(new C9.b(this, 6), 15), (Executor) U8.Q.c.f6062b);
        }
        v();
    }

    @Override // Xa.c, androidx.fragment.app.Fragment
    public final void onStop() {
        this.f25123X = false;
        String str = this.f25131p;
        if (str != null) {
            p326va.a.e().n(str, true);
        }
        v();
        super.onStop();
    }

    @Override // Xa.c, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        WhitelistConfigDTO.Function function;
        i.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f activity = getActivity();
        androidx.appcompat.app.h hVar = activity instanceof androidx.appcompat.app.h ? (androidx.appcompat.app.h) activity : null;
        if (hVar == null) {
            return;
        }
        androidx.appcompat.app.a supportActionBar = hVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.n(true);
        }
        if (supportActionBar != null) {
            supportActionBar.r(true);
        }
        if (supportActionBar != null) {
            supportActionBar.t(R.string.melody_common_firmware_upgrade_title);
        }
        this.f25114O = new Handler(Looper.getMainLooper());
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.f25131p = arguments.getString("device_mac_info");
        this.f25132q = arguments.getString("device_name");
        this.f25133r = arguments.getString("product_id");
        arguments.getString("product_color");
        if (TextUtils.isEmpty(this.f25131p)) {
            C0897y.h("FirmwareUpgradeFragment", "mAddress is null, finish activity !");
            return;
        }
        androidx.lifecycle.S store = getViewModelStore();
        androidx.lifecycle.Q.b factory = getDefaultViewModelProviderFactory();
        V.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        i.f(store, "store");
        i.f(factory, "factory");
        W.d dVarC = C0.c.c(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        kotlin.jvm.internal.c cVarA = kotlin.jvm.internal.k.a(FirmwareUpgradeViewModel.class);
        String strA = cVarA.a();
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f25134s = (FirmwareUpgradeViewModel) dVarC.a(cVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA));
        WhitelistConfigDTO whitelistConfigDTOC = La.a.f().c(this.f25133r, this.f25132q);
        if (whitelistConfigDTOC != null && (function = whitelistConfigDTOC.getFunction()) != null) {
            this.f25120U = function.getMinOtaBattery();
        }
        View view2 = this.f25136u;
        if (view2 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById = view2.findViewById(R.id.firmware_upgrade_item_describe);
        i.e(viewFindViewById, "findViewById(...)");
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) viewFindViewById;
        this.f25105E = cOUICardListSelectedItemLayout;
        Z4.e.K(4, cOUICardListSelectedItemLayout);
        X(null);
        View view3 = this.f25136u;
        if (view3 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById2 = view3.findViewById(R.id.firmware_upgrade_item_attention);
        i.e(viewFindViewById2, "findViewById(...)");
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout2 = (COUICardListSelectedItemLayout) viewFindViewById2;
        this.f25106F = cOUICardListSelectedItemLayout2;
        Z4.e.K(4, cOUICardListSelectedItemLayout2);
        View view4 = this.f25136u;
        if (view4 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById3 = view4.findViewById(R.id.upgrade_attention_content);
        i.e(viewFindViewById3, "findViewById(...)");
        ((TextView) viewFindViewById3).setText(getString(R.string.melody_common_firmware_upgrade_focus_detail_3, NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(this.f25120U))));
        View view5 = this.f25136u;
        if (view5 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById4 = view5.findViewById(R.id.firmware_upgrade_item_auto_switch);
        i.e(viewFindViewById4, "findViewById(...)");
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout3 = (COUICardListSelectedItemLayout) viewFindViewById4;
        this.f25107G = cOUICardListSelectedItemLayout3;
        Z4.e.K(4, cOUICardListSelectedItemLayout3);
        View view6 = this.f25136u;
        if (view6 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById5 = view6.findViewById(R.id.auto_upgrade_switch);
        i.e(viewFindViewById5, "findViewById(...)");
        MelodySwitchPreference melodySwitchPreference = (MelodySwitchPreference) viewFindViewById5;
        this.f25135t = melodySwitchPreference;
        melodySwitchPreference.setTitle(R.string.melody_ui_auto_firmware_update);
        if (S.u(requireContext())) {
            View view7 = this.f25136u;
            if (view7 == null) {
                i.j("mRootView");
                throw null;
            }
            View viewFindViewById6 = view7.findViewById(R.id.divider);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout4 = this.f25107G;
            if (cOUICardListSelectedItemLayout4 == null) {
                i.j("mCardItemAutoSwitch");
                throw null;
            }
            cOUICardListSelectedItemLayout4.setVisibility(8);
        }
        View view8 = this.f25136u;
        if (view8 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById7 = view8.findViewById(R.id.upgrade_image);
        i.e(viewFindViewById7, "findViewById(...)");
        this.f25137v = (ImageView) viewFindViewById7;
        View view9 = this.f25136u;
        if (view9 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById8 = view9.findViewById(R.id.new_version);
        i.e(viewFindViewById8, "findViewById(...)");
        this.f25138w = (TextView) viewFindViewById8;
        View view10 = this.f25136u;
        if (view10 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById9 = view10.findViewById(R.id.current_version);
        i.e(viewFindViewById9, "findViewById(...)");
        this.f25139x = (TextView) viewFindViewById9;
        View view11 = this.f25136u;
        if (view11 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById10 = view11.findViewById(R.id.upgrade_title);
        i.e(viewFindViewById10, "findViewById(...)");
        this.f25140y = (TextView) viewFindViewById10;
        View view12 = this.f25136u;
        if (view12 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById11 = view12.findViewById(R.id.upgrade_describe_title);
        i.e(viewFindViewById11, "findViewById(...)");
        View view13 = this.f25136u;
        if (view13 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById12 = view13.findViewById(R.id.upgrade_describe);
        i.e(viewFindViewById12, "findViewById(...)");
        this.f25141z = (TextView) viewFindViewById12;
        View view14 = this.f25136u;
        if (view14 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById13 = view14.findViewById(R.id.btn_action);
        i.e(viewFindViewById13, "findViewById(...)");
        this.f25101A = (Button) viewFindViewById13;
        if (!C0876b.b(requireActivity()) || !C0876b.c(requireActivity())) {
            View view15 = this.f25136u;
            if (view15 == null) {
                i.j("mRootView");
                throw null;
            }
            LinearLayout linearLayout = (LinearLayout) view15.findViewById(R.id.firmware_outer_linear_layout);
            this.f25102B = linearLayout;
            r(linearLayout);
        }
        Button button = this.f25101A;
        if (button == null) {
            i.j("mButtonAction");
            throw null;
        }
        button.setOnClickListener(this);
        View view16 = this.f25136u;
        if (view16 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById14 = view16.findViewById(R.id.version_tips);
        i.e(viewFindViewById14, "findViewById(...)");
        this.f25103C = (TextView) viewFindViewById14;
        View view17 = this.f25136u;
        if (view17 == null) {
            i.j("mRootView");
            throw null;
        }
        View viewFindViewById15 = view17.findViewById(R.id.upgrade_progress);
        i.e(viewFindViewById15, "findViewById(...)");
        COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) viewFindViewById15;
        this.f25104D = cOUIInstallLoadProgress;
        cOUIInstallLoadProgress.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: lb.n
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view18, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                C0897y.c("FirmwareUpgradeFragment", new o(i10, i11, i12, i13, 0));
                FirmwareUpgradeFragment firmwareUpgradeFragment = this.f30718a;
                COUIInstallLoadProgress cOUIInstallLoadProgress2 = firmwareUpgradeFragment.f25104D;
                if (cOUIInstallLoadProgress2 == null) {
                    i.j("mUpgradeProgress");
                    throw null;
                }
                cOUIInstallLoadProgress2.setTouchModeWidth(i12 - i10);
                COUIInstallLoadProgress cOUIInstallLoadProgress3 = firmwareUpgradeFragment.f25104D;
                if (cOUIInstallLoadProgress3 != null) {
                    cOUIInstallLoadProgress3.setTouchModeHeight(i13 - i11);
                } else {
                    i.j("mUpgradeProgress");
                    throw null;
                }
            }
        });
        ImageView imageView = this.f25137v;
        if (imageView == null) {
            i.j("mUpdateView");
            throw null;
        }
        imageView.setOnClickListener(this);
        TextView textView = this.f25140y;
        if (textView == null) {
            i.j("mUpgradeTitle");
            throw null;
        }
        textView.setOnClickListener(this);
        MelodySwitchPreference melodySwitchPreference2 = this.f25135t;
        if (melodySwitchPreference2 == null) {
            i.j("mSwitchView");
            throw null;
        }
        melodySwitchPreference2.setBackground(null);
        MelodySwitchPreference melodySwitchPreference3 = this.f25135t;
        if (melodySwitchPreference3 == null) {
            i.j("mSwitchView");
            throw null;
        }
        melodySwitchPreference3.setOnSwitchChangeListener(new Ya.q(this, 3));
        FirmwareUpgradeViewModel firmwareUpgradeViewModel = this.f25134s;
        if (firmwareUpgradeViewModel != null) {
            String str = this.f25131p;
            i.c(str);
            f fVarRequireActivity = requireActivity();
            String str2 = this.f25132q;
            C0897y.c("FirmwareUpgradeViewModel", new p137ic.b(str, 3));
            AbstractC0926b.G().Q(fVarRequireActivity, str, str2);
            C0897y.c("FirmwareUpgradeViewModel", new Bc.n(str, 28));
            AbstractC0926b.G().V(str);
            firmwareUpgradeViewModel.f25150b.e(getViewLifecycleOwner(), new b(new n(this, 10)));
            C0544g<Fb.a> c0544g = this.f25127b0;
            if (c0544g != null) {
                c0544g.b();
            }
            C0622t c0622tB = C0543f.b(C0543f.g(AbstractC0926b.G().v(str), new J(28)));
            v vVar = new v() { // from class: com.oplus.melody.ui.component.detail.automaticfirmwareupdate.a
                @Override // androidx.lifecycle.v
                public final void b(Object obj) {
                    int i10;
                    FirmwareDTO firmwareDTO;
                    Fb.a it = (Fb.a) obj;
                    i.f(it, "it");
                    FirmwareUpgradeFragment firmwareUpgradeFragment = this.f25151a;
                    if (!firmwareUpgradeFragment.isAdded()) {
                        C0897y.y("FirmwareUpgradeFragment", "onDeviceVersionChanged: fragment not added, ignore " + it);
                        return;
                    }
                    C0897y.c("FirmwareUpgradeFragment", new p182lb.i(it, 0));
                    Fb.a aVar = firmwareUpgradeFragment.f25111L;
                    firmwareUpgradeFragment.f25111L = it;
                    MelodySwitchPreference melodySwitchPreference4 = firmwareUpgradeFragment.f25135t;
                    if (melodySwitchPreference4 == null) {
                        i.j("mSwitchView");
                        throw null;
                    }
                    melodySwitchPreference4.setChecked(it.isOtaAutoCheckOn());
                    if (firmwareUpgradeFragment.F()) {
                        if (!it.isConnected()) {
                            if (firmwareUpgradeFragment.f25122W == FirmwareUpgradeFragment.UpgradePhase.f25143b) {
                                firmwareUpgradeFragment.f25122W = FirmwareUpgradeFragment.UpgradePhase.f25144c;
                                firmwareUpgradeFragment.f25124Y = SystemClock.elapsedRealtime();
                            }
                            C0897y.c("FirmwareUpgradeFragment", new p137ic.a(2));
                            return;
                        }
                        if (firmwareUpgradeFragment.f25122W != FirmwareUpgradeFragment.UpgradePhase.f25144c) {
                            C0897y.c("FirmwareUpgradeFragment", new t(17));
                            return;
                        }
                        if (firmwareUpgradeFragment.f25124Y > 0 && !it.isSingleBatteryDevice()) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (firmwareUpgradeFragment.f25125Z < 0 && it.isLeftEarConnected()) {
                                firmwareUpgradeFragment.f25125Z = jElapsedRealtime - firmwareUpgradeFragment.f25124Y;
                                C0897y.c("FirmwareUpgradeFragment", new p(firmwareUpgradeFragment, 1));
                            }
                            if (firmwareUpgradeFragment.f25126a0 < 0 && it.isRightEarConnected()) {
                                firmwareUpgradeFragment.f25126a0 = jElapsedRealtime - firmwareUpgradeFragment.f25124Y;
                                C0897y.c("FirmwareUpgradeFragment", new q(firmwareUpgradeFragment, 1));
                            }
                        }
                        firmwareUpgradeFragment.y(it);
                        return;
                    }
                    if (aVar == null || aVar.isConnected() != it.isConnected()) {
                        if (it.isConnected()) {
                            firmwareUpgradeFragment.f25112M = null;
                            firmwareUpgradeFragment.O();
                        } else {
                            g gVar = firmwareUpgradeFragment.f25110K;
                            boolean z10 = gVar != null && gVar.isShowing();
                            String macAddress = it.getMacAddress();
                            i.e(macAddress, "getMacAddress(...)");
                            if (firmwareUpgradeFragment.G(macAddress) && ((i10 = firmwareUpgradeFragment.f25116Q) == 3 || i10 == 5)) {
                                FirmwareUpgradeFragment.UpgradePhase upgradePhase = firmwareUpgradeFragment.f25122W;
                                FirmwareUpgradeFragment.UpgradePhase upgradePhase2 = FirmwareUpgradeFragment.UpgradePhase.f25144c;
                                if (upgradePhase != upgradePhase2) {
                                    firmwareUpgradeFragment.f25122W = upgradePhase2;
                                    firmwareUpgradeFragment.f25124Y = SystemClock.elapsedRealtime();
                                }
                                C0897y.c("FirmwareUpgradeFragment", new com.oplus.melody.btsdk.protocol.commands.v(11));
                                return;
                            }
                            int i11 = firmwareUpgradeFragment.f25116Q;
                            if (i11 == 2 || i11 == 3 || z10) {
                                firmwareUpgradeFragment.Q(4);
                                firmwareUpgradeFragment.U(R.string.melody_common_firmware_upgrade_custom_error);
                            } else if (i11 == 4) {
                                firmwareUpgradeFragment.R(null, false);
                            } else {
                                firmwareUpgradeFragment.Q(0);
                                g gVar2 = firmwareUpgradeFragment.H;
                                if (gVar2 != null && gVar2.isShowing()) {
                                    firmwareUpgradeFragment.f25115P = true;
                                    g gVar3 = firmwareUpgradeFragment.H;
                                    if (gVar3 != null) {
                                        gVar3.dismiss();
                                    }
                                }
                                firmwareUpgradeFragment.R(firmwareUpgradeFragment.getString(R.string.melody_common_firmware_check_new_version), false);
                            }
                            firmwareUpgradeFragment.z();
                            firmwareUpgradeFragment.B();
                            firmwareUpgradeFragment.A();
                        }
                    }
                    if (firmwareUpgradeFragment.F() || !it.isConnected()) {
                        return;
                    }
                    String strD = FirmwareUpgradeFragment.D(it);
                    if (!TextUtils.isEmpty(strD)) {
                        if (i.b(firmwareUpgradeFragment.f25119T, Boolean.TRUE)) {
                            if (firmwareUpgradeFragment.f25116Q == 5 && !TextUtils.isEmpty(firmwareUpgradeFragment.f25117R)) {
                                strD = firmwareUpgradeFragment.f25117R;
                            }
                            TextView textView2 = firmwareUpgradeFragment.f25139x;
                            if (textView2 == null) {
                                i.j("mCurrentVersion");
                                throw null;
                            }
                            textView2.setText(firmwareUpgradeFragment.getString(R.string.melody_common_firmware_current_version_summary, strD));
                        } else {
                            TextView textView3 = firmwareUpgradeFragment.f25139x;
                            if (textView3 == null) {
                                i.j("mCurrentVersion");
                                throw null;
                            }
                            textView3.setText(strD);
                        }
                    }
                    String macAddress2 = it.getMacAddress();
                    i.e(macAddress2, "getMacAddress(...)");
                    boolean zG = firmwareUpgradeFragment.G(macAddress2);
                    C0897y.c("FirmwareUpgradeFragment", new p182lb.j(firmwareUpgradeFragment, zG));
                    int i12 = firmwareUpgradeFragment.f25116Q;
                    if (i12 == 5 || zG) {
                        if (i.b(firmwareUpgradeFragment.f25119T, Boolean.TRUE)) {
                            C0897y.c("FirmwareUpgradeFragment", new p137ic.a(3));
                            return;
                        }
                        firmwareUpgradeFragment.Q(0);
                        FirmwareDTO firmwareDTO2 = firmwareUpgradeFragment.f25113N;
                        if (firmwareDTO2 != null) {
                            firmwareUpgradeFragment.L(firmwareDTO2, false);
                        } else {
                            firmwareUpgradeFragment.T(null, false);
                        }
                    } else if (i12 == 2 || i12 == 3) {
                        FirmwareDTO firmwareDTO3 = firmwareUpgradeFragment.f25113N;
                        if (firmwareDTO3 == null) {
                            firmwareDTO3 = firmwareUpgradeFragment.f25112M;
                        }
                        firmwareUpgradeFragment.P(firmwareDTO3);
                    } else if (it.isVersionReceived() && (firmwareDTO = firmwareUpgradeFragment.f25113N) != null && !firmwareDTO.equals(firmwareUpgradeFragment.f25112M)) {
                        firmwareUpgradeFragment.L(firmwareUpgradeFragment.f25113N, false);
                    } else if (firmwareUpgradeFragment.f25116Q == 0 && !i.b(firmwareUpgradeFragment.f25119T, Boolean.TRUE)) {
                        firmwareUpgradeFragment.R(firmwareUpgradeFragment.getString(R.string.melody_common_firmware_check_new_version), true);
                    }
                    if (firmwareUpgradeFragment.f25116Q == 4) {
                        if (firmwareUpgradeFragment.f25112M == null) {
                            firmwareUpgradeFragment.f25112M = firmwareUpgradeFragment.f25113N;
                        }
                        firmwareUpgradeFragment.R(null, true);
                    }
                }
            };
            ExecutorC0541d executorC0541d = C0543f.f6098a;
            this.f25127b0 = C0543f.i(c0622tB, vVar, executorC0541d);
            C0544g<FirmwareDTO> c0544g2 = this.f25128c0;
            if (c0544g2 != null) {
                c0544g2.b();
            }
            AbstractC0621s<FirmwareDTO> abstractC0621sC = p326va.a.e().c(str);
            i.e(abstractC0621sC, "getFirmwareUpgradeLiveData(...)");
            this.f25128c0 = C0543f.i(C0543f.b(abstractC0621sC), new p182lb.t(this, 0), executorC0541d);
            C0544g<EarStatusDTO> c0544g3 = this.f25130e0;
            if (c0544g3 != null) {
                c0544g3.b();
            }
            this.f25130e0 = C0543f.i(C0543f.b(C0543f.g(AbstractC0926b.G().v(str), new p093g0.c(15))), new com.oplus.melody.health.module.g(this, 12), executorC0541d);
            if (FirmwareUpgradeViewModel.e(str) == 0) {
                int iF = p326va.a.e().f(str);
                C0897y.c("FirmwareUpgradeViewModel", new Nc.e(iF, str, 11));
                if (iF == 1 || iF == 2) {
                    Q(iF != 1 ? 3 : 2);
                    S();
                    C0544g<FirmwareUpgradeStateDTO> c0544g4 = this.f25129d0;
                    if (c0544g4 != null) {
                        c0544g4.b();
                    }
                    this.f25129d0 = C0543f.i(p326va.a.e().d(str), new p182lb.b(this, 1), executorC0541d);
                    C0544g<FirmwareDTO> c0544g5 = this.f25128c0;
                    P(c0544g5 != null ? c0544g5.a() : null);
                    M();
                }
            }
        }
        Xa.g.a(this);
    }

    public final void u() {
        HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
        if (heyMelodyApplication == null) {
            i.j("context");
            throw null;
        }
        List<String> list = S.f22375a;
        if (BuildConfig.APPLICATION_ID.equals(heyMelodyApplication.getPackageName())) {
            C0897y.b("FirmwareUpgradeFragment", "addKeepScreenOnFlag");
            U8.Q.c(new h(this, 1));
        }
    }

    public final void v() {
        String str = this.f25131p;
        if (str == null) {
            return;
        }
        com.oplus.melody.model.scan.a.a().d(str, this.f25123X && this.f25122W != UpgradePhase.f25142a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    public final void x() {
        final CompletableFuture<Void> completableFutureExceptionally;
        CompletableFuture<FirmwareDTO> completableFutureL;
        C0897y.c("FirmwareUpgradeFragment", new p(this, 0));
        Fb.a aVar = this.f25111L;
        if (aVar == null) {
            return;
        }
        if (!aVar.isConnected()) {
            C0897y.c("FirmwareUpgradeFragment", new q(this, 0));
            U(R.string.melody_common_firmware_upgrade_custom_error);
            return;
        }
        this.f25115P = false;
        this.f25118S = SystemClock.elapsedRealtime();
        List<DeviceVersionDTO> deviceVersionList = aVar.getIsSpp() ? aVar.getDeviceVersionList() : aVar.getHeadsetVersionList();
        if (this.f25134s != null) {
            String macAddress = aVar.getMacAddress();
            i.e(macAddress, "getMacAddress(...)");
            String productId = aVar.getProductId();
            i.e(productId, "getProductId(...)");
            String strD = D(this.f25111L);
            if (strD == null) {
                strD = "";
            }
            if (C0879e.a(deviceVersionList)) {
                completableFutureL = T.b(MelodyException.f(304, "startCheckUpgrade: versionList is empty"));
            } else {
                DeviceVersionDTO deviceVersionDTOJ = Q.j(macAddress, deviceVersionList);
                if (deviceVersionDTOJ == null) {
                    completableFutureL = T.b(MelodyException.f(304, "startCheckUpgrade: mainVersion is null"));
                } else {
                    String running = deviceVersionDTOJ.getRunning();
                    String str = running == null ? "" : running;
                    String hardware = deviceVersionDTOJ.getHardware();
                    if (hardware == null) {
                        hardware = "";
                    }
                    String vendorCode = deviceVersionDTOJ.getVendorCode();
                    String str2 = vendorCode != null ? vendorCode : "";
                    C0897y.c("FirmwareUpgradeViewModel", new N(productId, hardware, str, macAddress, 2));
                    B.h(productId, macAddress, 2, AppConstant$OtaState.ENTER.getState(), strD, "");
                    completableFutureL = p326va.a.e().l(macAddress, productId, hardware, str, str2);
                    i.e(completableFutureL, "requestFirmwareInfo(...)");
                }
            }
            CompletableFuture<Void> completableFutureThenAccept = completableFutureL.thenAccept((Consumer<? super FirmwareDTO>) new w0(new C9.k(this, 28), 23));
            if (completableFutureThenAccept != null) {
                completableFutureExceptionally = completableFutureThenAccept.exceptionally((Function<Throwable, ? extends Void>) new p057db.b(this, 5));
            } else {
                completableFutureExceptionally = null;
            }
        } else {
            completableFutureExceptionally = null;
        }
        f fVarRequireActivity = requireActivity();
        i.e(fVarRequireActivity, "requireActivity(...)");
        String string = getString(R.string.melody_common_firmware_checking_version);
        DialogInterface.OnCancelListener onCancelListener = new DialogInterface.OnCancelListener() { // from class: lb.r
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C0897y.b("FirmwareUpgradeFragment", "checkFirmware dialog cancel");
                CompletableFuture completableFuture = completableFutureExceptionally;
                if (completableFuture != null) {
                    completableFuture.cancel(true);
                }
                this.f25115P = true;
            }
        };
        o oVar = new o(fVarRequireActivity, string);
        oVar.h = true;
        g gVarA = oVar.a();
        gVarA.setCancelable(true);
        gVarA.setOnCancelListener(onCancelListener);
        gVarA.setCanceledOnTouchOutside(false);
        w onBackPressedDispatcher = gVarA.getOnBackPressedDispatcher();
        InterfaceC0616m viewLifecycleOwner = getViewLifecycleOwner();
        i.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.a(viewLifecycleOwner, new a(gVarA));
        this.H = gVarA;
    }

    public final void y(Fb.a aVar) {
        if (this.f25122W != UpgradePhase.f25144c) {
            C0897y.c("FirmwareUpgradeFragment", new p182lb.k(this, 0));
            return;
        }
        if (!aVar.isConnected() || !aVar.isBothEarConnected()) {
            C0897y.c("FirmwareUpgradeFragment", new p182lb.i(aVar, 1));
            return;
        }
        C0897y.c("FirmwareUpgradeFragment", new p137ic.a(4));
        if (!aVar.isSingleBatteryDevice()) {
            long j4 = this.f25125Z;
            long j10 = this.f25126a0;
            if (j4 < 0 || j10 < 0) {
                StringBuilder sbE = p187m0.c.e("trackReconnectTimeDiff: invalid cost, left=", j4, " right=");
                sbE.append(j10);
                C0897y.y("FirmwareUpgradeFragment", sbE.toString());
            } else {
                String productId = aVar.getProductId();
                String macAddress = aVar.getMacAddress();
                String strD = D(aVar);
                B.j(AppConstant$FunctionType.FIRMWARE_OTA_RECONNECT.getFunType(), productId, macAddress, strD, j4 + "|" + j10 + "|" + Math.abs(j4 - j10));
            }
        }
        this.f25122W = UpgradePhase.f25145p;
        if (!isAdded()) {
            C0897y.y("FirmwareUpgradeFragment", "onUpgradeSuccessReconnected: fragment not added");
            return;
        }
        this.f25112M = null;
        String strD2 = TextUtils.isEmpty(this.f25117R) ? D(aVar) : this.f25117R;
        if (!TextUtils.isEmpty(strD2)) {
            TextView textView = this.f25139x;
            if (textView == null) {
                i.j("mCurrentVersion");
                throw null;
            }
            textView.setText(getString(R.string.melody_common_firmware_current_version_summary, strD2));
        }
        this.f25117R = null;
        v();
        Q(0);
        FirmwareDTO firmwareDTO = this.f25113N;
        if (firmwareDTO != null) {
            L(firmwareDTO, false);
        } else {
            T(null, false);
        }
    }

    public final void z() {
        HeyMelodyApplication heyMelodyApplication = C0885k.f22410a;
        if (heyMelodyApplication == null) {
            i.j("context");
            throw null;
        }
        List<String> list = S.f22375a;
        if (BuildConfig.APPLICATION_ID.equals(heyMelodyApplication.getPackageName())) {
            C0897y.b("FirmwareUpgradeFragment", "clearKeepScreenOnFlag");
            U8.Q.c(new p112h4.h(this, 9));
        }
    }
}
