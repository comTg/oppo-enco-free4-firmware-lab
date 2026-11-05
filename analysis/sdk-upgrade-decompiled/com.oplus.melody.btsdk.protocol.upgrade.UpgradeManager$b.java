package com.oplus.melody.btsdk.protocol.upgrade;
public final class UpgradeManager$b extends android.os.Handler {
    public final ref.WeakReference a;

    public UpgradeManager$b(android.os.Looper p1, com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager p2)
    {
        super(p1);
        super.a = new ref.WeakReference(p2);
        return;
    }

    public final void handleMessage(android.os.Message p35)
    {
        com.oplus.melody.btsdk.ota.IUpgradeListener v2_14 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager) this.a.get());
        if (v2_14 != null) {
            I8.a.c("UpgradeManager", new M8.q(4, p35));
            String v4_1 = 0;
            I8.f v5_6 = 1;
            switch (p35.what) {
                case 0:
                    int v3_35 = ((String) p35.obj);
                    Throwable v0_40 = p35.arg1;
                    String v4_34 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a) v2_14.b.remove(v3_35));
                    if (v4_34 != null) {
                        v4_34.b.q(v0_40, v3_35);
                        I8.f v5_27 = v2_14.b.size();
                        if (v5_27 <= null) {
                            if (v2_14.j != null) {
                                v2_14.j.removeCallbacksAndMessages(0);
                                v2_14.j = 0;
                            }
                            com.oplus.melody.btsdk.api.data.VersionInfo v6_14 = v2_14.i;
                            if (v6_14 != null) {
                                v6_14.quitSafely();
                                v2_14.i = 0;
                            }
                        } else {
                            com.oplus.melody.btsdk.api.data.VersionInfo v6_16 = new StringBuilder("releaseWorkHandlerIfNeeded IGNORE size=");
                            v6_16.append(v5_27);
                            I8.a.l("UpgradeManager", v6_16.toString());
                        }
                        I8.a.d("UpgradeManager", new A9.E(v0_40, v4_34, 10), v3_35);
                        Throwable v0_42 = v4_34.g;
                        if (v0_42 != null) {
                            v0_42.run();
                            v4_34.g = 0;
                        }
                    } else {
                        String v4_37 = new StringBuilder("Can\'t find the item when finish for address , status = ");
                        v4_37.append(v0_40);
                        I8.a.m("UpgradeManager", v4_37.toString(), v3_35);
                        return;
                    }
                case 1:
                    this.obtainMessage(2, p35.obj).sendToTarget();
                    return;
                case 2:
                    Throwable v0_36 = ((j8.b) p35.obj);
                    ((q8.a) v0_36).c(v0_36.a, 3, new com.oplus.melody.btsdk.protocol.upgrade.a(v2_14, v0_36));
                    return;
                case 3:
                    Throwable v0_33 = ((j8.b) p35.obj);
                    ((q8.a) v0_33).c(v0_33.a, 1, new com.oplus.melody.btsdk.protocol.upgrade.b(v2_14, v0_33));
                    return;
                case 4:
                    int v1_45 = ((j8.b) p35.obj);
                    ((q8.a) p35).c(v1_45.a, 2, new com.oplus.melody.btsdk.protocol.upgrade.c(v2_14, p35.arg1));
                    return;
                case 5:
                    int v3_13 = ((android.util.Pair) p35.obj);
                    String v9_2 = ((String) v3_13.first);
                    int v3_15 = ((java.util.List) v3_13.second);
                    Throwable v0_23 = p35.arg1;
                    String v11_0 = v2_14.c(v9_2);
                    if (v11_0 != null) {
                        String v11_1 = v11_0.h;
                        if (v11_1 != null) {
                            ((com.oplus.melody.btsdk.api.manager.DeviceInfoManager) v11_1.c).getClass();
                            int v12_2 = com.google.android.material.textfield.i.A(v9_2);
                            if (com.google.android.material.textfield.i.J(v12_2)) {
                                String v4_10;
                                boolean v13_2 = ((String) v11_1.b);
                                if (!android.text.TextUtils.isEmpty(v13_2)) {
                                    v4_10 = java.util.Collections.singletonList(new j8.d(v0_23, new java.io.File(v13_2)));
                                } else {
                                    if ((v3_15 != 0) && (!v3_15.isEmpty())) {
                                        String v17_0;
                                        String v14_2;
                                        if (!v3_15.isEmpty()) {
                                            boolean v13_6 = new java.util.ArrayList();
                                            v14_2 = new java.util.HashMap();
                                            int v3_18 = v3_15.iterator();
                                            while (v3_18.hasNext()) {
                                                int v15_2 = ((com.oplus.melody.btsdk.api.data.VersionInfo) v3_18.next());
                                                String v4_12 = b0.c.u(v15_2.getDeviceType());
                                                int v10_4 = t4.d.B(((java.util.Collection) v14_2.get(Integer.valueOf(v4_12))));
                                                if (v4_12 == v5_6) {
                                                    String v17_1 = v5_6;
                                                    I8.f v5_11 = v15_2.getVersionType();
                                                    String v7_3 = v10_4.size();
                                                    com.oplus.melody.btsdk.api.data.VersionInfo v6_8 = 0;
                                                    while (v6_8 < v7_3) {
                                                        com.oplus.melody.btsdk.api.data.VersionInfo v20_0 = v10_4.get(v6_8);
                                                        v6_8++;
                                                        com.oplus.melody.btsdk.api.data.VersionInfo v20_1 = ((com.oplus.melody.btsdk.api.data.VersionInfo) v20_0);
                                                        if (v20_1.getVersionType() == v5_11) {
                                                            com.oplus.melody.btsdk.api.data.VersionInfo v6_9 = v20_1;
                                                        }
                                                        if (v6_9 != null) {
                                                            if ((v5_11 != 2) && (v5_11 != 3)) {
                                                                if ((v5_11 == 4) && (!android.text.TextUtils.equals(v6_9.getVersion(), v15_2.getVersion()))) {
                                                                    v6_9.getVersionType();
                                                                    v15_2.getVersion();
                                                                    v13_6.add(Integer.valueOf(v4_12));
                                                                }
                                                            } else {
                                                                if (com.oplus.melody.common.util.p.b(v6_9.getVersion(), v15_2.getVersion()) > 0) {
                                                                    v6_9.update(v15_2);
                                                                }
                                                            }
                                                        } else {
                                                            v10_4.add(v15_2);
                                                        }
                                                        v5_6 = v17_1;
                                                        String v7 = 4;
                                                    }
                                                    v6_9 = 0;
                                                } else {
                                                    v10_4.add(v15_2);
                                                }
                                            }
                                            v17_0 = v5_6;
                                            int v3_19 = v13_6.size();
                                            String v4_11 = 0;
                                            while (v4_11 < v3_19) {
                                                I8.f v5_9 = v13_6.get(v4_11);
                                                v4_11++;
                                                I8.f v5_10 = ((Integer) v5_9);
                                                v5_10.getClass();
                                                v14_2.remove(v5_10);
                                            }
                                        } else {
                                            v14_2 = 0;
                                            v17_0 = 1;
                                        }
                                        if (v14_2 != null) {
                                            int v3_21 = new java.util.ArrayList();
                                            String v4_18 = v14_2.keySet().iterator();
                                            while (v4_18.hasNext()) {
                                                int v16_2;
                                                boolean v23;
                                                int v22_1;
                                                String v11_6;
                                                java.util.HashMap v24;
                                                I8.f v5_17 = ((Integer) v4_18.next());
                                                com.oplus.melody.btsdk.api.data.VersionInfo v6_10 = v5_17.intValue();
                                                I8.f v5_19 = ((java.util.List) v14_2.get(v5_17));
                                                String v7_9 = new StringBuilder("comm_bt_ota_");
                                                v7_9.append(t4.d.D(v12_2));
                                                String v7_10 = v7_9.toString();
                                                boolean v13_7 = "hardware_version";
                                                int v15_3 = "device_type";
                                                int v35_1 = v4_18;
                                                String v4_19 = "vendor_code";
                                                com.oplus.melody.btsdk.api.data.VersionInfo v20_2 = v5_19;
                                                if (!android.text.TextUtils.isEmpty(v7_10)) {
                                                    v22_1 = v12_2;
                                                    int v12_4 = ((android.content.Context) v11_1.d);
                                                    if (v12_4 != 0) {
                                                        int v12_6 = v12_4.getFilesDir().getAbsolutePath();
                                                        v23 = v11_1;
                                                        v24 = v14_2;
                                                        String v11_3 = new java.io.File(g0.e.d(g0.e.e(v12_6), java.io.File.separator, v7_10));
                                                        if (v11_3.exists()) {
                                                            I8.a.c("RomUpdateUtils", new I8.g(0, v11_3));
                                                            int v1_8 = v11_3.listFiles();
                                                            if ((v1_8 != 0) && (v1_8.length != 0)) {
                                                                v11_6 = new java.util.ArrayList();
                                                                int v12_8 = 0;
                                                                while (v12_8 < v1_8.length) {
                                                                    int v26_0;
                                                                    String v25_1;
                                                                    int v1_11;
                                                                    String v14_5 = v1_8[v12_8];
                                                                    if ((v14_5 != null) && (v14_5.exists())) {
                                                                        v25_1 = v1_8;
                                                                        int v1_9 = v14_5.getName();
                                                                        v26_0 = v12_8;
                                                                        if (v1_9.endsWith(".bin")) {
                                                                            String v27_0 = v14_5;
                                                                            int v12_14 = v1_9.substring(0, v1_9.lastIndexOf(".")).split("_");
                                                                            String[] v28_0 = v12_14;
                                                                            if (v12_14.length >= 4) {
                                                                                v1_11 = new java.util.HashMap();
                                                                                v1_11.put("device_type", v28_0[0]);
                                                                                v1_11.put("hardware_version", v28_0[v17_0]);
                                                                                v1_11.put("software_version", v28_0[2]);
                                                                                v1_11.put("vendor_code", v28_0[3]);
                                                                                v1_11.put("file_path", v27_0.getAbsolutePath());
                                                                            } else {
                                                                                I8.a.f("RomUpdateUtils", "Name is not valid for version 1 ".concat(v1_9));
                                                                                v1_11 = 0;
                                                                            }
                                                                        } else {
                                                                            I8.a.f("RomUpdateUtils", "File is not a bin type ".concat(v1_9));
                                                                            v1_11 = 0;
                                                                        }
                                                                    } else {
                                                                        v25_1 = v1_8;
                                                                        v26_0 = v12_8;
                                                                    }
                                                                    if (v1_11 != 0) {
                                                                        v11_6.add(v1_11);
                                                                    }
                                                                    v12_8 = (v26_0 + 1);
                                                                    v1_8 = v25_1;
                                                                }
                                                                v16_2 = 0;
                                                            } else {
                                                                v16_2 = 0;
                                                                I8.a.f("RomUpdateUtils", "There\'s no file in the directory");
                                                                v11_6 = 0;
                                                            }
                                                        } else {
                                                            int v1_16 = new StringBuilder("Directory is not exists for ");
                                                            v1_16.append(v7_10);
                                                            v1_16.append(", path = ");
                                                            v1_16.append(v12_6);
                                                            I8.a.f("RomUpdateUtils", v1_16.toString());
                                                            v11_6 = 0;
                                                        }
                                                    } else {
                                                        v23 = v11_1;
                                                        v24 = v14_2;
                                                    }
                                                } else {
                                                    v23 = v11_1;
                                                    v22_1 = v12_2;
                                                }
                                                int v1_22;
                                                if (v11_6 != null) {
                                                    int v1_18 = v11_6.size();
                                                    String v14_9 = v16_2;
                                                    int v12_23 = 0;
                                                    while (v14_9 < v1_18) {
                                                        String v25_4;
                                                        String v27_1;
                                                        boolean v30;
                                                        String[] v28_1;
                                                        String v32;
                                                        String v14_10 = (v14_9 + 1);
                                                        int v26_1 = v1_18;
                                                        int v1_26 = ((java.util.HashMap) v11_6.get(v14_9));
                                                        if (v1_26 != 0) {
                                                            v27_1 = v11_6;
                                                            String v11_10 = ((String) v1_26.get(v15_3));
                                                            v25_4 = v14_10;
                                                            v28_1 = v15_3;
                                                            I8.a.c("RomUpdateUtils", new I8.e(v11_10, v6_10, 0));
                                                            if (t4.d.f(v11_10) == v6_10) {
                                                                java.util.Iterator v29_0;
                                                                String v11_15;
                                                                String v11_13 = ((String) v1_26.get(v13_7));
                                                                if ((v20_2 != null) && (v20_2.size() != 0)) {
                                                                    String v14_14 = v20_2.iterator();
                                                                    while (v14_14.hasNext()) {
                                                                        int v15_7 = ((com.oplus.melody.btsdk.api.data.VersionInfo) v14_14.next());
                                                                        v29_0 = v11_13;
                                                                        v30 = v13_7;
                                                                        boolean v13_8 = v17_0;
                                                                        if (v15_7.getVersionType() != v13_8) {
                                                                            v17_0 = v13_8;
                                                                            v11_13 = v29_0;
                                                                            v13_7 = v30;
                                                                        } else {
                                                                            v11_15 = v15_7.getVersion();
                                                                        }
                                                                    }
                                                                    v29_0 = v11_13;
                                                                    v30 = v13_7;
                                                                    v11_15 = 0;
                                                                }
                                                                if (!android.text.TextUtils.isEmpty(v29_0)) {
                                                                    if (!android.text.TextUtils.isEmpty(v11_15)) {
                                                                        boolean v13_11 = v29_0.toLowerCase();
                                                                        String v11_16 = v11_15.toLowerCase();
                                                                        if ((v13_11.equals(v11_16)) || ("all".equals(v13_11))) {
                                                                            if (!v1_26.containsKey(v4_19)) {
                                                                                v32 = v4_19;
                                                                            } else {
                                                                                String v4_25;
                                                                                String v11_19 = ((String) v1_26.get(v4_19));
                                                                                int v15_8 = "0";
                                                                                if ((v20_2 != null) && (v20_2.size() != 0)) {
                                                                                    java.util.Iterator v29_2 = v20_2.iterator();
                                                                                    while (v29_2.hasNext()) {
                                                                                        int v31_2 = ((com.oplus.melody.btsdk.api.data.VersionInfo) v29_2.next());
                                                                                        v32 = v4_19;
                                                                                        if (v31_2.getVersionType() != 4) {
                                                                                            v4_19 = v32;
                                                                                        } else {
                                                                                            v4_25 = v31_2.getVersion();
                                                                                        }
                                                                                    }
                                                                                    v32 = v4_19;
                                                                                    v4_25 = v15_8;
                                                                                }
                                                                                if ((android.text.TextUtils.isEmpty(v11_19)) || (!android.text.TextUtils.equals(v11_19, v4_25))) {
                                                                                    int v1_34 = new StringBuilder("Saved ");
                                                                                    v1_34.append(v11_19);
                                                                                    v1_34.append(", or device ");
                                                                                    v1_34.append(v4_25);
                                                                                    v1_34.append(", vendor version is empty.");
                                                                                    I8.a.f("RomUpdateUtils", v1_34.toString());
                                                                                    v14_9 = v25_4;
                                                                                    v1_18 = v26_1;
                                                                                    v11_6 = v27_1;
                                                                                    v15_3 = v28_1;
                                                                                    v13_7 = v30;
                                                                                    v4_19 = v32;
                                                                                    v17_0 = 1;
                                                                                }
                                                                            }
                                                                            int v1_28;
                                                                            int v31_3;
                                                                            String v4_27 = ((String) v1_26.get("software_version"));
                                                                            if (v12_23 != 0) {
                                                                                v31_3 = v1_26;
                                                                                v1_28 = ((String) v12_23.get("software_version"));
                                                                            } else {
                                                                                if ((v20_2 != null) && (v20_2.size() != 0)) {
                                                                                    String v11_22 = v20_2.iterator();
                                                                                    while (v11_22.hasNext()) {
                                                                                        com.oplus.melody.btsdk.api.data.VersionInfo v18_4 = ((com.oplus.melody.btsdk.api.data.VersionInfo) v11_22.next());
                                                                                        v31_3 = v1_26;
                                                                                        if (v18_4.getVersionType() != 2) {
                                                                                            v1_26 = v31_3;
                                                                                        } else {
                                                                                            v1_28 = v18_4.getVersion();
                                                                                            if ((!android.text.TextUtils.isEmpty(v4_27)) && (!android.text.TextUtils.isEmpty(v1_28))) {
                                                                                                if (com.oplus.melody.common.util.p.b(v4_27, v1_28) > 0) {
                                                                                                    v14_9 = v25_4;
                                                                                                    v1_18 = v26_1;
                                                                                                    v11_6 = v27_1;
                                                                                                    v15_3 = v28_1;
                                                                                                    v13_7 = v30;
                                                                                                    v12_23 = v31_3;
                                                                                                }
                                                                                            } else {
                                                                                                String v11_27 = new StringBuilder("Saved ");
                                                                                                v11_27.append(v4_27);
                                                                                                v11_27.append(", or device ");
                                                                                                v11_27.append(v1_28);
                                                                                                v11_27.append(", software version is empty.");
                                                                                                I8.a.f("RomUpdateUtils", v11_27.toString());
                                                                                            }
                                                                                            v32 = v4_19;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                v31_3 = v1_26;
                                                                                v1_28 = 0;
                                                                            }
                                                                        } else {
                                                                            int v1_37 = new StringBuilder("Hardware version is not the same ");
                                                                            v1_37.append(v13_11);
                                                                            v1_37.append(", ");
                                                                            v1_37.append(v11_16);
                                                                            I8.a.f("RomUpdateUtils", v1_37.toString());
                                                                        }
                                                                    } else {
                                                                        I8.a.f("RomUpdateUtils", "Device hardware version is empty.");
                                                                    }
                                                                } else {
                                                                    I8.a.f("RomUpdateUtils", "Saved hardware version is empty.");
                                                                }
                                                            } else {
                                                                I8.a.f("RomUpdateUtils", "Saved device type is empty.");
                                                                v32 = v4_19;
                                                                v30 = v13_7;
                                                            }
                                                        } else {
                                                            v32 = v4_19;
                                                            v27_1 = v11_6;
                                                            v30 = v13_7;
                                                            v25_4 = v14_10;
                                                            v28_1 = v15_3;
                                                        }
                                                    }
                                                    if (v12_23 != 0) {
                                                        int v1_20 = ((String) v12_23.get("file_path"));
                                                        String v4_21 = new java.io.File(v1_20);
                                                        if (v4_21.exists()) {
                                                            I8.a.c("RomUpdateUtils", new I8.f(v7_10, v1_20, 0));
                                                            v1_22 = new j8.d(v6_10, v4_21);
                                                        } else {
                                                            String v4_23 = new StringBuilder("File is null or not exists with path ");
                                                            v4_23.append(v1_20);
                                                            I8.a.f("RomUpdateUtils", v4_23.toString());
                                                            v1_22 = 0;
                                                        }
                                                    } else {
                                                        I8.a.f("RomUpdateUtils", "not find new latest soft version");
                                                    }
                                                }
                                                if (v1_22 == 0) {
                                                    I8.a.f("UpgradeChecker", "not find device info,continue");
                                                } else {
                                                    v3_21.add(v1_22);
                                                }
                                                v4_18 = v35_1;
                                                v12_2 = v22_1;
                                                v11_1 = v23;
                                                v14_2 = v24;
                                                v17_0 = 1;
                                            }
                                            v4_10 = v3_21;
                                            v2_14.e(v9_2, v4_10);
                                            return;
                                        } else {
                                            I8.a.f("UpgradeChecker", "The device info map is null.");
                                        }
                                    } else {
                                        I8.a.f("UpgradeChecker", "Version information list is not valid");
                                    }
                                    v4_10 = 0;
                                }
                                v2_14.e(v9_2, v4_10);
                                return;
                            } else {
                                v2_14.e(v9_2, 0);
                                return;
                            }
                        }
                    }
                case 6:
                    Throwable v0_15 = ((android.util.Pair) p35.obj);
                    int v3_11 = ((String) v0_15.first);
                    String v4_5 = v2_14.c(v3_11);
                    if (v4_5 != null) {
                        if (!v4_5.a.f(((java.util.List) v0_15.second), v2_14.h)) {
                            I8.a.g("UpgradeManager", "Failed when start upgrade.", v3_11);
                            v2_14.f(0, 257, v3_11);
                            return;
                        }
                    } else {
                        I8.a.f("UpgradeManager", "Can\'t find the item when receive check result.");
                        v2_14.f(0, 257, v3_11);
                        return;
                    }
                case 7:
                    Throwable v0_11 = ((String) p35.obj);
                    com.oplus.melody.btsdk.ota.IUpgradeListener v2_6 = v2_14.c(v0_11);
                    if (v2_6 != null) {
                        this.removeMessages(1, v2_6.a);
                        v2_6.a.b();
                        return;
                    } else {
                        I8.a.b("UpgradeManager", "Can\'t find the item when cancel", v0_11);
                        return;
                    }
                case 8:
                    Throwable v0_3 = ((android.util.Pair) p35.obj);
                    com.oplus.melody.btsdk.ota.IUpgradeListener v2_1 = v2_14.c(((String) v0_3.first));
                    if (v2_1 != null) {
                        int v3_5 = v2_1.a;
                        if (v3_5 != 0) {
                            v3_5.a(((o8.a) v0_3.second));
                            return;
                        }
                    }
                    if (v2_1 != null) {
                        String v4_4 = new StringBuilder("MSG_RECEIVE_PACKET processor=");
                        v4_4.append(v2_1.a);
                        I8.a.m("UpgradeManager", v4_4.toString(), ((String) v0_3.first));
                        return;
                    } else {
                        I8.a.m("UpgradeManager", "MSG_RECEIVE_PACKET itemPacket == null", ((String) v0_3.first));
                        return;
                    }
                case 9:
                    Throwable v0_30 = ((String) p35.obj);
                    int v3_25 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a) v2_14.c.remove(v0_30));
                    if (v3_25 == 0) {
                        I8.a.m("UpgradeManager", "MSG_PREPARE_UPGRADE NOT_FOUND", v0_30);
                        return;
                    } else {
                        I8.a.c("UpgradeManager", new p8.a(v3_25, v0_30, 0));
                        int v8_6 = v2_14.g;
                        if (v0_30 != null) {
                            com.oplus.melody.btsdk.api.manager.DeviceInfoManager$a.a.getClass();
                            if (com.google.android.material.textfield.i.J(com.google.android.material.textfield.i.A(v0_30))) {
                                v4_1 = new q8.a(v0_30, v8_6);
                            }
                        }
                        v3_25.a = v4_1;
                        if (v4_1 != null) {
                            int v8_7 = v2_14.c(v0_30);
                            if (v8_7 != 0) {
                                if (v3_25.e != 4) {
                                    if ((v8_7.d != 1) || (v3_25.d != 0)) {
                                        I8.f v5_35 = new StringBuilder("startUpgradeInner error lastItem.mUpgradeType:");
                                        v5_35.append(v8_7.d);
                                        v5_35.append(" lastItem.mUpgradeDeviceType:");
                                        v5_35.append(v8_7.e);
                                        v5_35.append(" mac=");
                                        v5_35.append(com.oplus.melody.common.util.u.r(v0_30));
                                        I8.a.l("UpgradeManager", v5_35.toString());
                                        v3_25.b.q(257, v0_30);
                                        return;
                                    } else {
                                        I8.a.c("UpgradeManager", new p8.a(v8_7, v0_30, 1));
                                        v8_7.b.q(260, v0_30);
                                    }
                                } else {
                                    I8.a.c("UpgradeManager", new Ca.e(25, v8_7, v0_30));
                                    v8_7.g = new M8.p(v2_14, v0_30, v3_25, 13);
                                    v2_14.b(v0_30);
                                    return;
                                }
                            }
                            v2_14.g(v0_30, v3_25);
                            return;
                        } else {
                            I8.a.b("UpgradeManager", "Can\'t find processor for the device", v0_30);
                            v2_14.f(0, 259, v0_30);
                            return;
                        }
                    }
                case 10:
                    int v3_9 = p35.arg1;
                    Throwable v0_22 = ((String) p35.obj);
                    String v4_9 = v2_14.c(v0_22);
                    if (v4_9 == null) {
                        v4_9 = ((com.oplus.melody.btsdk.protocol.upgrade.UpgradeManager$a) v2_14.c.get(v0_22));
                        if (v4_9 != null) {
                            v4_9.d = v3_9;
                            this.removeMessages(9, v0_22);
                            this.obtainMessage(9, v0_22).sendToTarget();
                        } else {
                            I8.a.m("UpgradeManager", "MSG_SWITCH_UPGRADE_TYPE NOT_FOUND", v0_22);
                            return;
                        }
                    }
                    Throwable v0_26 = v4_9.a;
                    if (v0_26 != null) {
                        v0_26.i = v3_9;
                        Throwable v0_27 = v0_26.c;
                        if (v0_27 != null) {
                            v0_27.m(v3_9);
                        }
                        return;
                    }
                default:
            }
        }
        return;
    }
}
