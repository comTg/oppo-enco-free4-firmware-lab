package com.oplus.melody.model.repository.earphone;

import android.text.TextUtils;
import com.oplus.melody.btsdk.api.data.BatteryInfo;
import com.oplus.melody.btsdk.api.data.DeviceInfo;
import com.oplus.melody.btsdk.api.data.SetCommandStateInfo;
import com.oplus.melody.common.data.WhitelistConfigDTO;
import com.oplus.melody.common.util.C0879e;
import com.oplus.melody.common.util.C0885k;
import com.oplus.melody.common.util.C0890q;
import com.oplus.melody.common.util.C0897y;
import com.oplus.melody.common.util.Y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: EarphoneUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f24312a = Pattern.compile("^[0-9]*$");

    public static int A(int i10, String str) {
        if (i10 != -1) {
            return i10;
        }
        WhitelistConfigDTO whitelistConfigDTOC = La.a.f().c(str, null);
        if (whitelistConfigDTOC != null && whitelistConfigDTOC.getDefaultColor() != -1) {
            C0897y.c("EarphoneUtils", new Ab.N(22, whitelistConfigDTOC, str));
            return whitelistConfigDTOC.getDefaultColor();
        }
        if (whitelistConfigDTOC == null || !"realme".equalsIgnoreCase(whitelistConfigDTOC.getBrand())) {
            return i10;
        }
        if (whitelistConfigDTOC.getSupportSpp()) {
            C0897y.c("EarphoneUtils", new Bc.n(str, 20));
            return 0;
        }
        C0897y.c("EarphoneUtils", new Fa.q(str, 27));
        return 1;
    }

    public static void B(EarphoneStatusDO.a aVar, int i10, List<BatteryInfo> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        Iterator<BatteryInfo> it = list.iterator();
        while (true) {
            boolean z10 = false;
            if (!it.hasNext()) {
                aVar.setBattery(0);
                aVar.setCharging(false);
                return;
            }
            BatteryInfo next = it.next();
            if (next != null && next.mDeviceType == i10) {
                aVar.setBattery(next.mLevel);
                int i11 = next.mCharging;
                boolean zIsCharging = aVar.isCharging();
                if (i11 != 0) {
                    z10 = true;
                    if (i11 != 1) {
                        z10 = zIsCharging;
                    }
                }
                aVar.setCharging(z10);
                return;
            }
        }
    }

    public static void a(ArrayList arrayList, int i10, int i11, boolean z10) {
        if (i11 <= 0) {
            return;
        }
        arrayList.add(new BatteryInfo(i10, i11, z10 ? 1 : 0));
    }

    public static DeviceVersionDTO b(int i10, List<DeviceVersionDTO> list) {
        for (DeviceVersionDTO deviceVersionDTO : list) {
            if (deviceVersionDTO.getDeviceType() == i10) {
                return deviceVersionDTO;
            }
        }
        return null;
    }

    public static String c(String str) {
        String strReplaceAll = (TextUtils.isEmpty(str) || !str.matches("[0-9]+")) ? null : String.format(Locale.getDefault(), "%03d", Integer.valueOf(str)).replaceAll("\\d(?!$)", "$0.");
        if (C0897y.l()) {
            C0897y.b("EarphoneUtils", "formatVersionCodeForSingleDevice version is " + strReplaceAll);
        }
        return strReplaceAll;
    }

    public static int d(int i10) {
        if (i10 == 11) {
            return 4;
        }
        if (i10 == 22) {
            return 6;
        }
        switch (i10) {
            case 16:
                return 1;
            case 17:
                return 2;
            case 18:
                return 3;
            case 19:
            case 20:
                return 4;
            default:
                switch (i10) {
                    case 26:
                    case 29:
                    case 33:
                    case 36:
                        return 2;
                    case 27:
                        return 4;
                    case 28:
                    case 32:
                        return 1;
                    case 30:
                    case 34:
                        return 3;
                    case 31:
                    case 35:
                        return 6;
                    default:
                        return i10;
                }
        }
    }

    public static int e(int i10, List<BatteryInfo> list) {
        if (C0879e.a(list)) {
            return 0;
        }
        for (BatteryInfo batteryInfo : list) {
            if (batteryInfo.mDeviceType == i10) {
                return batteryInfo.mLevel;
            }
        }
        return 0;
    }

    public static List<BatteryInfo> f(EarphoneDTO earphoneDTO) {
        if (earphoneDTO == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(3);
        if (earphoneDTO.isSupportSpp()) {
            a(arrayList, 1, earphoneDTO.getLeftBattery(), earphoneDTO.isLeftCharging());
            a(arrayList, 2, earphoneDTO.getRightBattery(), earphoneDTO.isRightCharging());
            a(arrayList, 3, earphoneDTO.getBoxBattery(), earphoneDTO.isBoxCharging());
            return arrayList;
        }
        a(arrayList, 1, earphoneDTO.getHeadsetLeftBattery(), false);
        a(arrayList, 2, earphoneDTO.getHeadsetRightBattery(), false);
        a(arrayList, 3, earphoneDTO.getHeadsetBoxBattery(), false);
        return arrayList;
    }

    public static SetCommandStateDTO g(SetCommandStateInfo setCommandStateInfo) {
        SetCommandStateDTO setCommandStateDTO = new SetCommandStateDTO();
        setCommandStateDTO.setAddress(setCommandStateInfo.getAddress());
        setCommandStateDTO.setSetCommandStatus(setCommandStateInfo.getSetStatus());
        return setCommandStateDTO;
    }

    public static int h(String str, List<DeviceVersionDTO> list) {
        String strI = i(str, list);
        if (TextUtils.isEmpty(strI)) {
            androidx.appcompat.widget.a.q(p011ab.p.o("getDeviceSoftwareIntVersion, versionStr = ", strI, ", addr = "), str, "EarphoneUtils");
            return -1;
        }
        try {
            return Integer.parseInt(strI);
        } catch (Exception e3) {
            C0897y.i("EarphoneUtils", "getDeviceSoftwareIntVersion", e3);
            return -1;
        }
    }

    public static String i(String str, List<DeviceVersionDTO> list) {
        DeviceVersionDTO deviceVersionDTOJ = j(str, list);
        if (deviceVersionDTOJ != null) {
            return deviceVersionDTOJ.getRunning();
        }
        return null;
    }

    public static DeviceVersionDTO j(String str, List<DeviceVersionDTO> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        DeviceVersionDTO deviceVersionDTO = null;
        DeviceVersionDTO deviceVersionDTO2 = null;
        for (DeviceVersionDTO deviceVersionDTO3 : list) {
            if (deviceVersionDTO3 != null && !TextUtils.isEmpty(deviceVersionDTO3.getRunning())) {
                int deviceType = deviceVersionDTO3.getDeviceType();
                if (deviceType == 1 || deviceType == 4) {
                    deviceVersionDTO = deviceVersionDTO3;
                } else if (deviceType == 2) {
                    deviceVersionDTO2 = deviceVersionDTO3;
                }
            }
        }
        if (deviceVersionDTO == null || (deviceVersionDTO2 != null && C0890q.b(deviceVersionDTO.getRunning(), deviceVersionDTO2.getRunning()) > 0)) {
            deviceVersionDTO = deviceVersionDTO2;
        }
        if (C0897y.l()) {
            C0897y.b("EarphoneUtils", "getMainDeviceVersion " + deviceVersionDTO + " mac=" + C0897y.r(str));
        }
        return deviceVersionDTO;
    }

    public static int k(int i10, List<WhitelistConfigDTO.NoiseReductionMode> list) {
        if (i10 == -1 || C0879e.a(list)) {
            return 1;
        }
        for (WhitelistConfigDTO.NoiseReductionMode noiseReductionMode : list) {
            if (noiseReductionMode != null) {
                if (noiseReductionMode.getProtocolIndex() == i10) {
                    return noiseReductionMode.getModeType();
                }
                List<WhitelistConfigDTO.NoiseReductionMode> childrenMode = noiseReductionMode.getChildrenMode();
                if (C0879e.a(childrenMode)) {
                    continue;
                } else {
                    Iterator<WhitelistConfigDTO.NoiseReductionMode> it = childrenMode.iterator();
                    while (it.hasNext()) {
                        if (it.next().getProtocolIndex() == i10) {
                            return noiseReductionMode.getModeType();
                        }
                    }
                }
            }
        }
        return 1;
    }

    public static int l(EarphoneDTO earphoneDTO) {
        WhitelistConfigDTO whitelistConfigDTOC;
        WhitelistConfigDTO.Function function;
        if (earphoneDTO == null || (whitelistConfigDTOC = La.a.f().c(earphoneDTO.getProductId(), earphoneDTO.getName())) == null || (function = whitelistConfigDTOC.getFunction()) == null) {
            return 1;
        }
        return k(earphoneDTO.getNoiseReductionModeIndex(), function.getNoiseReductionMode());
    }

    public static boolean m(int i10, List list) {
        return list != null && list.contains(Integer.valueOf(i10));
    }

    public static boolean n(DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            return deviceInfo.getDeviceConnectState() == 2 || deviceInfo.getDeviceHeadsetConnectState() == 2 || deviceInfo.getDeviceA2dpConnectState() == 2 || deviceInfo.getDeviceAclConnectState() == 2 || r(deviceInfo.getDeviceLeAudioConnectStateMap());
        }
        return false;
    }

    public static boolean o(EarphoneDTO earphoneDTO) {
        if (earphoneDTO != null) {
            return earphoneDTO.getConnectionState() == 2 || earphoneDTO.getHeadsetConnectionState() == 2 || earphoneDTO.getA2dpConnectionState() == 2 || earphoneDTO.getAclConnectionState() == 2 || r(earphoneDTO.getLeAudioConnectionStateMap());
        }
        return false;
    }

    public static boolean p(EarphoneDTO earphoneDTO) {
        if (earphoneDTO == null) {
            return false;
        }
        if (Y.j(La.a.f().c(earphoneDTO.getProductId(), earphoneDTO.getName())) && com.oplus.melody.common.util.S.j() >= 36) {
            return true;
        }
        int channelSwitch = earphoneDTO.getChannelSwitch();
        if (channelSwitch == 0) {
            return false;
        }
        if (channelSwitch != 1) {
            return q(earphoneDTO);
        }
        return true;
    }

    public static boolean q(EarphoneDTO earphoneDTO) {
        WhitelistConfigDTO whitelistConfigDTOC;
        return (earphoneDTO == null || com.oplus.melody.common.util.S.j() < 36 || (whitelistConfigDTOC = La.a.f().c(earphoneDTO.getProductId(), earphoneDTO.getName())) == null || whitelistConfigDTOC.getFunction() == null || !Y.e(whitelistConfigDTOC.getFunction().getDefaultSoundChannelSwitchOn(), false)) ? false : true;
    }

    public static boolean r(Map<String, Integer> map) {
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(String str) {
        WhitelistConfigDTO whitelistConfigDTOC = La.a.f().c(str, null);
        return whitelistConfigDTOC != null && "OnePlus".equalsIgnoreCase(whitelistConfigDTOC.getBrand());
    }

    public static boolean t(EarphoneDTO earphoneDTO) {
        int autoOTASwitch;
        if (earphoneDTO == null || com.oplus.melody.common.util.S.u(C0885k.f22410a) || (autoOTASwitch = earphoneDTO.getAutoOTASwitch()) == 0) {
            return false;
        }
        if (autoOTASwitch != 1) {
            p041ca.b.a().e();
            Ma.A.b();
        }
        return true;
    }

    public static boolean u(EarphoneDTO earphoneDTO) {
        WhitelistConfigDTO whitelistConfigDTOC;
        WhitelistConfigDTO.Function function;
        return (earphoneDTO == null || (whitelistConfigDTOC = La.a.f().c(earphoneDTO.getProductId(), earphoneDTO.getName())) == null || (function = whitelistConfigDTOC.getFunction()) == null || function.getNoiseReductionMode() == null || function.getNoiseReductionMode().isEmpty()) ? false : true;
    }

    public static long v(long j4, long j10) {
        if (j4 > 0) {
            return j10 > 0 ? Math.min(j4, j10) : j4;
        }
        if (j10 > 0) {
            return j10;
        }
        return 0L;
    }

    public static String w(EarphoneDTO earphoneDTO) {
        if (earphoneDTO == null) {
            return null;
        }
        if (earphoneDTO.isSupportSpp()) {
            if (earphoneDTO.getLeftBattery() == 0 && earphoneDTO.getRightBattery() == 0 && earphoneDTO.getBoxBattery() == 0) {
                return null;
            }
            return earphoneDTO.getLeftBattery() + "|" + earphoneDTO.getRightBattery() + "|" + earphoneDTO.getBoxBattery();
        }
        if (earphoneDTO.getHeadsetLeftBattery() == 0 && earphoneDTO.getHeadsetRightBattery() == 0 && earphoneDTO.getHeadsetBoxBattery() == 0) {
            return null;
        }
        return earphoneDTO.getHeadsetLeftBattery() + "|" + earphoneDTO.getHeadsetRightBattery() + "|" + earphoneDTO.getHeadsetBoxBattery();
    }

    public static String x(EarphoneDTO earphoneDTO) {
        if (earphoneDTO == null) {
            return null;
        }
        return y(earphoneDTO.getProductType(), earphoneDTO.getDeviceVersionList(), earphoneDTO.getHeadsetVersionList());
    }

    public static String y(String str, List list, List list2) {
        String strZ = z(str, list);
        return TextUtils.isEmpty(strZ) ? z(str, list2) : strZ;
    }

    public static String z(String str, List list) {
        boolean z10;
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        if (Y.n(str)) {
            DeviceVersionDTO deviceVersionDTOB = b(1, list);
            if (deviceVersionDTOB != null) {
                String strC = c(deviceVersionDTOB.getRunning());
                if (TextUtils.isEmpty(strC)) {
                    C0897y.y("EarphoneUtils", "parseVersionsInfo, single error version: " + deviceVersionDTOB);
                } else {
                    sb2.append(strC);
                }
            }
        } else {
            DeviceVersionDTO deviceVersionDTOB2 = b(1, list);
            Pattern pattern = f24312a;
            if (deviceVersionDTOB2 == null || TextUtils.isEmpty(deviceVersionDTOB2.getRunning()) || !pattern.matcher(deviceVersionDTOB2.getRunning()).matches()) {
                sb2.append(0);
                z10 = true;
            } else {
                sb2.append(deviceVersionDTOB2.getRunning());
                z10 = false;
            }
            sb2.append('.');
            DeviceVersionDTO deviceVersionDTOB3 = b(2, list);
            if (deviceVersionDTOB3 == null || TextUtils.isEmpty(deviceVersionDTOB3.getRunning()) || !pattern.matcher(deviceVersionDTOB3.getRunning()).matches()) {
                sb2.append(0);
                z10 = true;
            } else {
                sb2.append(deviceVersionDTOB3.getRunning());
            }
            sb2.append('.');
            DeviceVersionDTO deviceVersionDTOB4 = b(3, list);
            if (deviceVersionDTOB4 == null || TextUtils.isEmpty(deviceVersionDTOB4.getRunning()) || !pattern.matcher(deviceVersionDTOB4.getRunning()).matches()) {
                sb2.append(0);
            } else {
                sb2.append(deviceVersionDTOB4.getRunning());
                z11 = z10;
            }
            if (z11) {
                C0897y.y("EarphoneUtils", "parseVersionsInfo, error version: " + ((Object) sb2) + ", left: " + deviceVersionDTOB2 + ", right: " + deviceVersionDTOB3 + ", box: " + deviceVersionDTOB4);
            }
        }
        return sb2.toString();
    }
}
