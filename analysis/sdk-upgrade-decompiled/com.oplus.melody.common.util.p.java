package com.oplus.melody.common.util;
public final class p {

    public static void a(byte[] p2, int p3, int p4, StringBuilder p5)
    {
        if ((p3 >= 0) && (p4 >= (p3 + 10))) {
            if (p5.length() > 0) {
                p5.append(10);
            }
            p5.append(new String(p2, p3, (p4 - p3), Nd.a.b));
        }
        return;
    }

    public static final int b(String p4, String p5)
    {
        if (p4 == 0) {
            p4 = "";
        }
        if (p5 == null) {
            p5 = "";
        }
        int v0_2 = ((int) Math.max(((double) p4.length()), ((double) p5.length())));
        return com.oplus.melody.common.util.p.c(v0_2, p4).compareTo(com.oplus.melody.common.util.p.c(v0_2, p5));
    }

    public static String c(int p3, String p4)
    {
        int v0_1 = (p3 - p4.length());
        if (v0_1 <= 0) {
            return p4;
        } else {
            StringBuilder v1_1 = new StringBuilder(p3);
            String v3_2 = 0;
            while (v3_2 < v0_1) {
                v1_1.append(48);
                v3_2++;
            }
            v1_1.append(p4);
            String v3_1 = v1_1.toString();
            kotlin.jvm.internal.i.d(v3_1, "toString(...)");
            return v3_1;
        }
    }

    public static void d(com.oplus.melody.common.util.o p18, java.io.File p19)
    {
        java.io.FileInputStream v3_1 = new java.io.FileInputStream(p19);
        int v9_1 = ((int) p19.length());
        com.oplus.melody.common.util.o$b v6_0 = 0;
        if (com.oplus.melody.common.util.p.l(v3_1, 4) != 1196118095) {
            String v5_1 = 0;
            String v4_5 = Math.max((v9_1 + -1024), 4);
            String v0_12 = (v4_5 - 4);
            if (v0_12 > null) {
                v3_1.skip(((long) v0_12));
            }
            String v0_14 = com.oplus.melody.common.util.p.j(v3_1, (v9_1 - v4_5));
            String v4_7 = new StringBuilder(v0_14.length);
            int v7_5 = v0_14.length;
            int v10_2 = 0;
            int v11_2 = -1;
            int v12_2 = -1;
            while (v10_2 < v7_5) {
                int v13_3 = (v0_14[v10_2] & 255);
                if ((v13_3 == 9) || ((v13_3 == 10) || (v13_3 == 13))) {
                    if ((v11_2 < 0) && ((v13_3 == 95) || (Character.isLetter(v13_3)))) {
                        v11_2 = v10_2;
                    }
                    v12_2 = (v10_2 + 1);
                } else {
                    if ((32 > v13_3) || (v13_3 >= 127)) {
                        com.oplus.melody.common.util.p.a(v0_14, v11_2, v12_2, v4_7);
                        v11_2 = -1;
                        v12_2 = -1;
                    } else {
                    }
                }
                v10_2++;
            }
            com.oplus.melody.common.util.p.a(v0_14, v11_2, v12_2, v4_7);
            String v0_15 = v4_7.toString();
            kotlin.jvm.internal.i.d(v0_15, "toString(...)");
            String v4_11 = new java.util.Properties();
            v4_11.load(new java.io.StringReader(v0_15));
            int v7_8 = v4_11.getProperty("HW_VER");
            try {
                int v8_3 = v4_11.getProperty("SW_VER");
            } catch (String v0_18) {
                v8_3 = 0;
                String v0_1 = kotlin.b.a(v0_18);
                int v13_0 = v7_8;
                String v2_0 = v8_3;
                String v0_2 = kotlin.Result.a(v0_1);
                if (v0_2 != null) {
                    com.oplus.melody.common.util.u.i("FirmwareUtils", "load trailing text failed", v0_2);
                }
                p18.setProtocolVersion(0);
                if (v5_1 != null) {
                    b0.c.d(16);
                    v6_0 = Integer.parseInt(v5_1, 16);
                }
                p18.setHeaderInfo(new com.oplus.melody.common.util.o$a(0, 0, v9_1, 0, v6_0, 0, v13_0, 1, 43, 0));
                p18.setSectionList(td.j.a(new com.oplus.melody.common.util.o$b(0, 0, v2_0, 0, v9_1, v9_1, 0, 0, 0, 459, 0)));
            }
            String v0_20 = v4_11.getProperty("PID");
            if (v0_20 == null) {
                v0_20 = v4_11.getProperty("PRODUCT_ID");
            }
            v5_1 = v0_20;
            if ((v5_1 != null) && (Nd.i.W(v5_1, "0x", 1) == 1)) {
                String v0_25 = v5_1.substring(2);
                kotlin.jvm.internal.i.d(v0_25, "substring(...)");
                v5_1 = v0_25;
            }
            v0_1 = sd.l.a;
        } else {
            p18.setProtocolVersion(com.oplus.melody.common.util.p.l(v3_1, 1));
            if (p18.getProtocolVersion() == 1) {
                String v0_9;
                p18.setHeaderInfo(com.oplus.melody.common.util.p.k(v3_1));
                String v0_8 = p18.getHeaderInfo();
                if (v0_8 == null) {
                    v0_9 = 0;
                } else {
                    v0_9 = v0_8.getSectionCount();
                }
                String v4_4 = new java.util.ArrayList(v0_9);
                while (v6_0 < v0_9) {
                    v4_4.add(com.oplus.melody.common.util.p.m(v3_1));
                    v6_0++;
                }
                p18.setSectionList(v4_4);
            }
        }
        v3_1.close();
        return;
    }

    public static final com.oplus.melody.common.util.o e(java.io.File p7)
    {
        kotlin.jvm.internal.i.e(p7, "file");
        com.oplus.melody.common.util.o v1_1 = new com.oplus.melody.common.util.o(0, 0, 0, 7, 0);
        try {
            com.oplus.melody.common.util.p.d(v1_1, p7);
            Throwable v0_1 = sd.l.a;
        } catch (Throwable v0_2) {
            v0_1 = kotlin.b.a(v0_2);
        }
        if (!(v0_1 instanceof kotlin.Result$Failure)) {
            StringBuilder v2_3 = new StringBuilder("loadFileInfo: success ");
            v2_3.append(p7);
            com.oplus.melody.common.util.u.f("FirmwareUtils", v2_3.toString());
        }
        Throwable v0_3 = kotlin.Result.a(v0_1);
        if (v0_3 != null) {
            StringBuilder v2_6 = new StringBuilder("loadFileInfo: failure ");
            v2_6.append(p7);
            com.oplus.melody.common.util.u.g("FirmwareUtils", v2_6.toString(), v0_3);
        }
        return v1_1;
    }

    public static byte[] f(java.nio.ByteBuffer p1, int p2)
    {
        if (p2 <= p1.remaining()) {
            byte[] v2_1 = new byte[p2];
            p1.get(v2_1);
            return v2_1;
        } else {
            byte[] v1_2 = new byte[0];
            return v1_2;
        }
    }

    public static int g(java.nio.ByteBuffer p0)
    {
        return (p0.get() & 255);
    }

    public static String h(java.nio.ByteBuffer p4, int p5)
    {
        StringBuilder v0_1 = new StringBuilder();
        String v4_1 = com.oplus.melody.common.util.p.f(p4, p5);
        int v5_1 = v4_1.length;
        int v1 = 0;
        while (v1 < v5_1) {
            int v2_1 = (v4_1[v1] & 255);
            if (v2_1 < 10) {
                v2_1 += 48;
            }
            v0_1.appendCodePoint(v2_1);
            v1++;
        }
        return v0_1.toString();
    }

    public static String i(java.nio.ByteBuffer p3, int p4)
    {
        String v3_1 = com.oplus.melody.common.util.p.f(p3, p4);
        if (v3_1.length != 0) {
            int v1 = 0;
            while ((v1 < v3_1.length) && (v3_1[v1] != null)) {
                v1++;
            }
            return new String(v3_1, 0, v1, java.nio.charset.StandardCharsets.UTF_8);
        } else {
            return "";
        }
    }

    public static byte[] j(java.io.FileInputStream p3, int p4)
    {
        java.io.EOFException v0_0 = new byte[p4];
        String v3_1 = p3.read(v0_0);
        if (p4 != v3_1) {
            throw new java.io.EOFException(g0.c.d("readByteArray expect ", p4, v3_1, " but "));
        } else {
            return v0_0;
        }
    }

    public static com.oplus.melody.common.util.o$a k(java.io.FileInputStream p10)
    {
        String v0_3 = com.oplus.melody.common.util.p.l(p10, 4);
        if (v0_3 < 46) {
            throw new java.io.EOFException(V9.S.d(v0_3, "readHeaderInfo expect 46 but "));
        } else {
            java.io.EOFException v10_3 = java.nio.ByteBuffer.wrap(com.oplus.melody.common.util.p.j(p10, v0_3)).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            kotlin.jvm.internal.i.d(v10_3, "order(...)");
            return new com.oplus.melody.common.util.o$a(com.oplus.melody.common.util.p.g(v10_3), com.oplus.melody.common.util.p.f(v10_3, 32), v10_3.getInt(), com.oplus.melody.common.util.p.g(v10_3), v10_3.getInt(), com.oplus.melody.common.util.p.g(v10_3), com.oplus.melody.common.util.p.h(v10_3, 2), com.oplus.melody.common.util.p.g(v10_3));
        }
    }

    public static int l(java.io.FileInputStream p5, int p6)
    {
        byte[] v5_1 = com.oplus.melody.common.util.p.j(p5, p6);
        int v0 = 0;
        int v1 = 0;
        int v2_2 = 0;
        while (v0 < v5_1.length) {
            v1 += ((v5_1[v0] & 255) << (v2_2 * 8));
            v0++;
            v2_2++;
        }
        return v1;
    }

    public static com.oplus.melody.common.util.o$b m(java.io.FileInputStream p11)
    {
        String v0_3 = com.oplus.melody.common.util.p.l(p11, 4);
        if (v0_3 < 104) {
            throw new java.io.EOFException(V9.S.d(v0_3, "readSectionInfo expect 104 but "));
        } else {
            java.io.EOFException v11_3 = java.nio.ByteBuffer.wrap(com.oplus.melody.common.util.p.j(p11, v0_3)).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            kotlin.jvm.internal.i.d(v11_3, "order(...)");
            return new com.oplus.melody.common.util.o$b(com.oplus.melody.common.util.p.g(v11_3), com.oplus.melody.common.util.p.i(v11_3, 32), com.oplus.melody.common.util.p.h(v11_3, 3), com.oplus.melody.common.util.p.i(v11_3, 24), v11_3.getInt(), v11_3.getInt(), com.oplus.melody.common.util.p.f(v11_3, 32), v11_3.getInt(), com.oplus.melody.common.util.p.f(v11_3, 32));
        }
    }
}
