package com.oplus.melody.btsdk.protocol.commands;

import V9.T;
import com.oplus.melody.app.discovery.J;
import com.oplus.melody.btsdk.api.data.BassEngineInfo;
import com.oplus.melody.btsdk.api.data.BatteryInfo;
import com.oplus.melody.btsdk.api.data.EarTone;
import com.oplus.melody.btsdk.api.data.EqInfo;
import com.oplus.melody.btsdk.api.data.FeatureSwitchInfo;
import com.oplus.melody.btsdk.api.data.HearingEnhancementEarScanResult;
import com.oplus.melody.btsdk.api.data.MultiConnectInformationElement;
import com.oplus.melody.btsdk.api.data.MultiConnectInformations;
import com.oplus.melody.btsdk.api.data.StatusInfo;
import com.oplus.melody.btsdk.api.data.VersionInfo;
import com.oplus.melody.common.util.E;
import com.oplus.melody.common.util.u;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CommandUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static String a(Set<Integer> set) {
        if (set == null || set.isEmpty()) {
            return "Set is empty";
        }
        StringBuilder sb2 = new StringBuilder("Set is ");
        for (Integer num : set) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(num.intValue() & 65535));
            sb2.append(";");
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<EqInfo> b(int i10, byte[] bArr) {
        ArrayList arrayList;
        byte[] bArr2;
        List<EqInfo> list = null;
        if (bArr == null || bArr.length <= i10) {
            I8.a.a("CommandUtil", "The length of data is not valid when all eq data");
            return null;
        }
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        if (i12 <= 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList2 = new ArrayList(i12);
        int i13 = 0;
        while (i13 < i12) {
            int i14 = i11 + 1;
            try {
                if (i14 > bArr.length) {
                    I8.a.f("CommandUtil", "parseAllEqData isSelect error i:" + i13 + " offset:" + i11 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    return list;
                }
                int iN = Z4.e.n(bArr, i11, 1, true);
                int i15 = i11 + 2;
                if (i15 > bArr.length) {
                    I8.a.f("CommandUtil", "parseAllEqData minValue error i:" + i13 + " offset:" + i14 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    return list;
                }
                byte b3 = bArr[i14];
                int i16 = i11 + 3;
                List<EqInfo> list2 = list;
                if (i16 > bArr.length) {
                    I8.a.f("CommandUtil", "parseAllEqData maxValue error i:" + i13 + " offset:" + i15 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    return list2;
                }
                byte b10 = bArr[i15];
                int i17 = i11 + 4;
                if (i17 > bArr.length) {
                    I8.a.f("CommandUtil", "parseAllEqData eqId error i:" + i13 + " offset:" + i16 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    return list2;
                }
                int iN2 = Z4.e.n(bArr, i16, 1, true);
                int i18 = i11 + 5;
                if (i18 > bArr.length) {
                    I8.a.f("CommandUtil", "parseAllEqData nameLength error i:" + i13 + " offset:" + i17 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    return list2;
                }
                int iN3 = Z4.e.n(bArr, i17, 1, true);
                int i19 = i18 + iN3;
                if (i19 > bArr.length) {
                    I8.a.f("CommandUtil", "parseAllEqData name error i:" + i13 + " offset:" + i18 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    return list2;
                }
                if (iN3 > 0) {
                    byte[] bArr3 = new byte[iN3];
                    System.arraycopy(bArr, i18, bArr3, 0, iN3);
                    i18 = i19;
                    bArr2 = bArr3;
                } else {
                    I8.a.l("CommandUtil", "parseAllEqData nameLength error, nameLength = " + iN3 + ", i:" + i13 + " offset:" + i18 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                    bArr2 = list2;
                }
                int i20 = i18 + 1;
                ArrayList arrayList3 = arrayList2;
                try {
                    if (i20 > bArr.length) {
                        I8.a.f("CommandUtil", "parseAllEqData frequencyNum error i:" + i13 + " offset:" + i18 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                        return list2;
                    }
                    int iN4 = Z4.e.n(bArr, i18, 1, true);
                    if (iN4 < 1) {
                        I8.a.f("CommandUtil", "parseAllEqData frequencyNum error, frequencyNum = " + iN4 + ", i:" + i13 + " offset:" + i20 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                        return list2;
                    }
                    int[] iArr = new int[iN4];
                    int[] iArr2 = new int[iN4];
                    int i21 = 0;
                    while (i21 < iN4) {
                        int i22 = iN4;
                        int i23 = i20 + 2;
                        int[] iArr3 = iArr2;
                        int[] iArr4 = iArr;
                        byte b11 = b10;
                        if (i23 > bArr.length) {
                            I8.a.f("CommandUtil", "parseAllEqData frequency error i:" + i13 + ", k:" + i21 + ", offset:" + i20 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                            return list2;
                        }
                        byte b12 = b3;
                        iArr4[i21] = Z4.e.n(bArr, i20, 2, true);
                        i20 += 3;
                        if (i20 > bArr.length) {
                            I8.a.f("CommandUtil", "parseAllEqData dbValue error i:" + i13 + ", k:" + i21 + ", offset:" + i23 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                            return list2;
                        }
                        iArr3[i21] = bArr[i23];
                        i21++;
                        iN4 = i22;
                        iArr2 = iArr3;
                        iArr = iArr4;
                        b10 = b11;
                        b3 = b12;
                    }
                    byte b13 = b10;
                    int[] iArr5 = iArr;
                    byte b14 = b3;
                    int[] iArr6 = iArr2;
                    EqInfo eqInfo = new EqInfo();
                    eqInfo.setEqId(iN2);
                    if (bArr2 != 0) {
                        eqInfo.setName(new String(bArr2, Charset.defaultCharset()));
                    }
                    eqInfo.setNameLength(iN3);
                    eqInfo.setIsSelected(iN);
                    eqInfo.setMinValue(b14);
                    eqInfo.setMaxValue(b13);
                    eqInfo.setFrequency(iArr5);
                    eqInfo.setDbValue(iArr6);
                    arrayList = arrayList3;
                    try {
                        arrayList.add(eqInfo);
                        I8.a.c("CommandUtil", new p009a9.a(eqInfo, 9));
                        i13++;
                        arrayList2 = arrayList;
                        i11 = i20;
                        list = list2;
                        i12 = i12;
                    } catch (Exception e5) {
                        e = e5;
                        I8.a.f("CommandUtil", "parseAllEqData throws Exception:" + e);
                        return arrayList;
                    }
                } catch (Exception e10) {
                    e = e10;
                    arrayList = arrayList3;
                }
            } catch (Exception e11) {
                e = e11;
                arrayList = arrayList2;
            }
        }
        return arrayList2;
    }

    public static BassEngineInfo c(int i10, byte[] bArr) {
        int i11;
        if (bArr == null || bArr.length <= (i11 = i10 + 2)) {
            I8.a.f("CommandUtil", "The length of data is not valid when parse bass engine status");
            return null;
        }
        BassEngineInfo bassEngineInfo = new BassEngineInfo();
        bassEngineInfo.setMinValue(bArr[i10]);
        bassEngineInfo.setMaxValue(bArr[i10 + 1]);
        bassEngineInfo.setCurrentValue(bArr[i11]);
        return bassEngineInfo;
    }

    public static ArrayList d(int i10, byte[] bArr) {
        if (bArr == null || bArr.length <= i10) {
            I8.a.a("CommandUtil", "The length of data is not valid when receive battery info");
            return null;
        }
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        if (i12 == 0 || bArr.length < (i12 * 2) + i11) {
            T.i(Va.b.l(i12, "Length is not valid when receive battery information. number=", ", length="), bArr.length, "CommandUtil");
            return null;
        }
        ArrayList arrayList = new ArrayList(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList.add(new BatteryInfo(i11, bArr));
            i11 += 2;
        }
        return arrayList;
    }

    public static ArrayList e(int i10, byte[] bArr) {
        if (bArr == null || bArr.length <= i10) {
            I8.a.f("CommandUtil", "The length is not valid when receive ear buds key");
            return null;
        }
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        if (i12 == 0 || bArr.length < (i12 * 2) + i11) {
            I8.a.c("CommandUtil", new p023b8.d(i12, 1, bArr));
            return null;
        }
        ArrayList arrayList = new ArrayList(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList.add(new StatusInfo(i11, bArr));
            i11 += 2;
        }
        return arrayList;
    }

    public static HearingEnhancementEarScanResult f(int i10, byte[] bArr) {
        try {
            HearingEnhancementEarScanResult hearingEnhancementEarScanResult = new HearingEnhancementEarScanResult();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.position(i10);
            hearingEnhancementEarScanResult.setAction(byteBufferWrap.get());
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            hearingEnhancementEarScanResult.setDataLength(byteBufferWrap.getShort());
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
            byte[] bArr2 = new byte[hearingEnhancementEarScanResult.getDataLength()];
            byteBufferWrap.get(bArr2);
            hearingEnhancementEarScanResult.setResultData(bArr2);
            hearingEnhancementEarScanResult.setUniqueId(byteBufferWrap.getInt());
            return hearingEnhancementEarScanResult;
        } catch (Exception e5) {
            I8.a.f("CommandUtil", "parseEarScanResult throws Exception: " + e5);
            return null;
        }
    }

    public static ArrayList g(int i10, byte[] bArr) {
        String str;
        try {
            int iN = Z4.e.n(bArr, i10, 1, true);
            int i11 = i10 + 1;
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < iN; i12++) {
                int iN2 = Z4.e.n(bArr, i11, 4, true);
                int iN3 = Z4.e.n(bArr, i11 + 4, 1, true);
                int iN4 = Z4.e.n(bArr, i11 + 5, 4, true);
                int iN5 = Z4.e.n(bArr, i11 + 9, 1, true);
                int i13 = i11 + 10;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                byteBufferWrap.position(i13);
                if (byteBufferWrap.hasRemaining()) {
                    int i14 = bArr[i13] & 255;
                    byte[] bArr2 = new byte[i14];
                    byteBufferWrap.get(bArr2, 0, i14);
                    i11 = i11 + 11 + i14;
                    str = new String(bArr2, Charset.defaultCharset());
                } else {
                    str = null;
                    i11 = i13;
                }
                arrayList.add(new EarTone(iN2, iN3, str, iN4, iN5));
            }
            return arrayList;
        } catch (Exception e5) {
            I8.a.f("CommandUtil", "parseEarToneResult throws Exception: " + e5);
            return null;
        }
    }

    public static MultiConnectInformations h(String str, int i10, byte[] bArr) {
        MultiConnectInformations multiConnectInformations;
        MultiConnectInformations multiConnectInformations2 = null;
        if (bArr == null || bArr.length <= i10) {
            I8.a.f("CommandUtil", "parseMultiConnectStateInfo length error data = " + Zb.a.g(bArr));
            return null;
        }
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        if (i12 <= 0) {
            T.i(Va.b.l(i12, "parseMultiConnectStateInfo error number: ", ", length = "), bArr.length, "CommandUtil");
            return null;
        }
        ArrayList arrayList = new ArrayList(i12);
        int i13 = 0;
        while (i13 < i12) {
            int i14 = i11 + 6;
            try {
                try {
                    if (i14 > bArr.length) {
                        I8.a.f("CommandUtil", "parseMultiConnectStateInfo mac error i:" + i13 + " offset:" + i11 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                        return multiConnectInformations2;
                    }
                    try {
                        String strD = E.d(bArr, i11, 6, true, ":");
                        int i15 = i11 + 7;
                        if (i15 > bArr.length) {
                            I8.a.f("CommandUtil", "parseMultiConnectStateInfo length error i:" + i13 + " offset:" + i14 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                            return multiConnectInformations2;
                        }
                        int iN = Z4.e.n(bArr, i14, 1, true);
                        int i16 = i11 + 8;
                        multiConnectInformations = multiConnectInformations2;
                        try {
                            if (i16 > bArr.length) {
                                I8.a.f("CommandUtil", "parseMultiConnectStateInfo state error i:" + i13 + " offset:" + i15 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                return multiConnectInformations;
                            }
                            int iN2 = Z4.e.n(bArr, i15, 1, true);
                            int i17 = i11 + 9;
                            if (i17 > bArr.length) {
                                I8.a.f("CommandUtil", "parseMultiConnectStateInfo flag error i:" + i13 + " offset:" + i16 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                return multiConnectInformations;
                            }
                            int iN3 = Z4.e.n(bArr, i16, 1, true);
                            I8.a.c("CommandUtil", new J(iN3, 1));
                            boolean z6 = (iN3 & 1) != 0;
                            boolean z10 = (iN3 & 2) != 0;
                            boolean z11 = (iN3 & 4) != 0;
                            int i18 = (((iN3 >> 5) & 1) * 4) + (((iN3 >> 4) & 1) * 2) + ((iN3 >> 3) & 1);
                            int i19 = i11 + 10;
                            if (i19 > bArr.length) {
                                I8.a.f("CommandUtil", "parseMultiConnectStateInfo nameLen error i:" + i13 + " offset:" + i17 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                return multiConnectInformations;
                            }
                            int iN4 = Z4.e.n(bArr, i17, 1, true);
                            int i20 = i19 + iN4;
                            if (i20 > bArr.length) {
                                I8.a.f("CommandUtil", "parseMultiConnectStateInfo name error i:" + i13 + " offset:" + i19 + " len:" + bArr.length + " data:" + Zb.a.g(bArr));
                                return multiConnectInformations;
                            }
                            byte[] bArr2 = new byte[iN4];
                            System.arraycopy(bArr, i19, bArr2, 0, iN4);
                            i11 = ((iN - iN4) - 3) + i20;
                            if (strD != null && !strD.equalsIgnoreCase("00:00:00:00:00:00")) {
                                arrayList.add(new MultiConnectInformationElement(strD, new String(bArr2, Charset.defaultCharset()), iN2, z6, z10, z11, i18));
                            }
                            i13++;
                            multiConnectInformations2 = multiConnectInformations;
                        } catch (Exception e5) {
                            e = e5;
                            multiConnectInformations2 = multiConnectInformations;
                            I8.a.f("CommandUtil", "parseMultiConnectStateInfo throws Exception:" + e.toString());
                            return multiConnectInformations2;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        multiConnectInformations = multiConnectInformations2;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
            }
            I8.a.f("CommandUtil", "parseMultiConnectStateInfo throws Exception:" + e.toString());
            return multiConnectInformations2;
        }
        MultiConnectInformations multiConnectInformations3 = new MultiConnectInformations();
        try {
            multiConnectInformations3.setList(arrayList);
            multiConnectInformations3.setAddress(str);
            return multiConnectInformations3;
        } catch (Exception e13) {
            e = e13;
            multiConnectInformations2 = multiConnectInformations3;
        }
    }

    public static ArrayList i(int i10, byte[] bArr) {
        if (bArr == null || bArr.length <= i10) {
            I8.a.a("CommandUtil", "The length of data is not valid when feature switch info");
            return null;
        }
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        if (i12 == 0 || bArr.length < (i12 * 2) + i11) {
            T.i(Va.b.l(i12, "Length is not valid when receive feature switch information. number = ", ", length = "), bArr.length, "CommandUtil");
            return null;
        }
        ArrayList arrayList = new ArrayList(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            FeatureSwitchInfo featureSwitchInfo = new FeatureSwitchInfo(i11, bArr);
            i11 += 2;
            arrayList.add(featureSwitchInfo);
        }
        return arrayList;
    }

    public static int j(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            return bArr[0];
        }
        I8.a.f("CommandUtil", "The length is 0, when parse data is null.");
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d A[LOOP:0: B:21:0x006b->B:22:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    public static ArrayList k(int i10, byte[] bArr) {
        String[] strArrSplit;
        int length;
        ArrayList arrayList;
        int i11;
        if (bArr == null || bArr.length <= i10) {
            I8.a.f("CommandUtil", "There is no continue value when parse key type value.");
        } else {
            int i12 = i10 + 1;
            int i13 = bArr[i10] & 255;
            if (bArr.length > i12) {
                String str = new String(bArr, i12, bArr.length - i12, StandardCharsets.UTF_8);
                strArrSplit = str.split(",");
                if (strArrSplit == null || strArrSplit.length != i13 * 3) {
                    I8.a.f("CommandUtil", "The number is not valid " + i13 + ", raw string = " + str + ", count = 3");
                }
                if (strArrSplit == null) {
                    I8.a.f("CommandUtil", "Parse value failed when receive remote version command");
                    return null;
                }
                length = strArrSplit.length / 3;
                arrayList = new ArrayList(length);
                for (i11 = 0; i11 < length; i11++) {
                    int i14 = i11 * 3;
                    arrayList.add(new VersionInfo(strArrSplit[i14], strArrSplit[i14 + 1], strArrSplit[i14 + 2]));
                }
                u.a aVar = I8.a.f1526a;
                if (u.l()) {
                    I8.a.c("CommandUtil", new D3.r(arrayList, 9));
                }
                return arrayList;
            }
            T.i(new StringBuilder("The length of data is not valid "), bArr.length, "CommandUtil");
        }
        strArrSplit = null;
        if (strArrSplit == null) {
            I8.a.f("CommandUtil", "Parse value failed when receive remote version command");
            return null;
        }
        length = strArrSplit.length / 3;
        arrayList = new ArrayList(length);
        while (i11 < length) {
            int i15 = i11 * 3;
            arrayList.add(new VersionInfo(strArrSplit[i15], strArrSplit[i15 + 1], strArrSplit[i15 + 2]));
        }
        u.a aVar2 = I8.a.f1526a;
        if (u.l()) {
            I8.a.c("CommandUtil", new D3.r(arrayList, 9));
        }
        return arrayList;
    }
}
