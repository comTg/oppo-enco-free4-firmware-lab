package J9;
public final class D {

    public static boolean a(String p4, com.oplus.melody.common.data.WhitelistConfigDTO p5)
    {
        if ((p5 != 0) && ("pall".equals(com.oplus.melody.common.util.u.d))) {
            if (com.oplus.melody.common.util.u.l()) {
                String v0_2;
                String v0_1 = p5.getFunction();
                if (v0_1 == null) {
                    v0_2 = 0;
                } else {
                    v0_2 = Integer.valueOf(v0_1.getFirmwareTrack());
                }
                String v1_0 = p5.getName();
                StringBuilder v2_1 = new StringBuilder("supportTrack, cmd: ");
                v2_1.append(p4);
                v2_1.append(", firmwareTrack: ");
                v2_1.append(v0_2);
                v2_1.append(", name: ");
                A.b.i(v2_1, v1_0, "FirmwareTrackHelper");
            }
            if ((!android.text.TextUtils.equals("wakeup", p4)) && ((!android.text.TextUtils.equals("mds", p4)) && (!android.text.TextUtils.equals("factory_reset", p4)))) {
                boolean v4_3;
                boolean v4_2 = p5.getFunction();
                if (!v4_2) {
                    v4_3 = 0;
                } else {
                    v4_3 = v4_2.getFirmwareTrack();
                }
                return com.oplus.melody.common.util.T.e(v4_3, 0);
            }
        }
        return 1;
    }

    public static void b(String p3, Fd.l p4)
    {
        java.util.concurrent.ForkJoinPool.commonPool().execute(new Aa.i(3, p4, new com.oplus.melody.track.track.Track(p3, "10610002")));
        return;
    }

    public static final void c(String p8, String p9, String p10, int p11, int p12, String p13, String p14, com.oplus.melody.common.data.WhitelistConfigDTO p15)
    {
        if ((!android.text.TextUtils.isEmpty(p8)) && (L9.a.d(p8, p9))) {
            if (J9.D.a(0, p15)) {
                J9.D.b("firmware_connect_devices", new J9.A(p13, p14, p11, p12, p8, p9, p10));
                return;
            } else {
                A9.a.h("trackFirmwareConnectDevices, supportTrack: false, return, earbudsId: ", p8, "FirmwareTrackHelper");
                return;
            }
        } else {
            A9.a.h("trackFirmwareConnectDevices, someone is null, earbudsId: ", p8, "FirmwareTrackHelper");
            return;
        }
    }

    public static final void d(int p9, int p10, int p11, int p12, String p13, String p14, String p15)
    {
        if ((!android.text.TextUtils.isEmpty(p13)) && (L9.a.d(p13, p14))) {
            J9.D.b("firmware_touch_click", new J9.B(p9, p10, p12, p11, p13, p14, p15));
            return;
        } else {
            A9.a.h("trackFirmwareTouchClick, someone is null, earbudsId: ", p13, "FirmwareTrackHelper");
            return;
        }
    }
}
