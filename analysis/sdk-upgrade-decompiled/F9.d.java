package F9;
public final class d implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic d(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                android.widget.Toast.makeText(((android.content.Context) this.b), 2131887267, 0).show();
                return;
            case 1:
                String v0_35 = ((U6.a) this.b);
                String v4_11 = v0_35.c;
                X6.a v3_0;
                String v9_3 = v0_35.e.h();
                v4_11.getClass();
                com.oplus.drs.rom.sdk.comm.g$a v15 = v0_35.d;
                long v7_13 = v0_35.e;
                if (v9_3 <= 10485760) {
                    v3_0 = v7_13;
                } else {
                    int v11_2 = Long.valueOf(v9_3);
                    v4_11.getClass();
                    com.oplus.drs.rom.sdk.comm.log.TrackLogger.g("DRS_SDK_COMMON_ClientDataCacheManager", "Cache size exceeded: %s > %s", 0, new Object[] {v11_2, Long.valueOf(10485760)}));
                    X6.a v3_14 = v0_35.g;
                    String v5_9 = v0_35.b;
                    v4_11.getClass();
                    String v6_16 = v7_13.g();
                    v4_11.getClass();
                    v3_14.b(v9_3, v5_9, v6_16);
                    if (v15 != null) {
                        v4_11.getClass();
                    }
                    v4_11.getClass();
                    X6.a v3_16 = ((int) (((double) 10000) * 4591870180066957722));
                    if (v3_16 <= null) {
                    } else {
                        X6.a v3_17 = v7_13.d(v3_16);
                        com.oplus.drs.rom.sdk.comm.log.TrackLogger.e("DRS_SDK_COMMON_ClientDataCacheManager", "Cleaned oldest data (size exceeded): %s records", new Object[] {Integer.valueOf(v3_17)}));
                        if (v3_17 <= null) {
                        } else {
                            v3_0 = v7_13;
                            v0_35.g.a(v0_35.b, v3_17, "cache_size_exceeded", v9_3, v7_13.g(), System.currentTimeMillis());
                        }
                    }
                }
                String v9_0 = v3_0.g();
                v4_11.getClass();
                if (v9_0 <= 10000) {
                    return;
                } else {
                    String v6_0 = Integer.valueOf(v9_0);
                    v4_11.getClass();
                    com.oplus.drs.rom.sdk.comm.log.TrackLogger.g("DRS_SDK_COMMON_ClientDataCacheManager", "Cache count exceeded: %s > %s", 0, new Object[] {v6_0, Integer.valueOf(10000)}));
                    if (v15 != null) {
                        v4_11.getClass();
                    }
                    v4_11.getClass();
                    String v4_2 = ((int) (((double) 10000) * 4591870180066957722));
                    if (v4_2 <= null) {
                        return;
                    } else {
                        String v5_1 = v3_0.d(v4_2);
                        com.oplus.drs.rom.sdk.comm.log.TrackLogger.e("DRS_SDK_COMMON_ClientDataCacheManager", "Cleaned oldest data (count exceeded): %s records", new Object[] {Integer.valueOf(v5_1)}));
                        if (v5_1 <= null) {
                            return;
                        } else {
                            v0_35.g.a(v0_35.b, v5_1, "cache_count_exceeded", v3_0.h(), v9_0, System.currentTimeMillis());
                            return;
                        }
                    }
                }
            case 2:
                com.oplus.melody.common.util.u.b("TableMigrate", "run: restore hearing enhancement data");
                com.oplus.melody.model.db.HearingEnhancementEncryptDao.i().e(((com.oplus.melody.model.db.HearingEnhancementEntity) this.b));
                return;
            case 3:
                java.util.concurrent.atomic.AtomicBoolean v2_6 = ((b4.c) this.b);
                try {
                    Thread.sleep(500);
                    v2_6.j.a();
                } catch (String v0_26) {
                    X6.a v3_9 = new StringBuilder("clearKitHistoryZipFiles error: ");
                    v3_9.append(v0_26.getMessage());
                    v2_6.a("Logger", v3_9.toString());
                }
                return;
            case 4:
                ((com.coui.appcompat.edittext.COUIInputView) this.b).A.setVisibility(0);
                return;
            case 5:
                String v0_32 = ((com.heytap.webview.extension.fragment.b) this.b);
                v0_32.f = 4;
                v0_32.b.setVisibility(0);
                v0_32.a.setVisibility(8);
                return;
            default:
                java.util.concurrent.atomic.AtomicBoolean v2_3 = ((com.oplus.drs.core.config.impl.b) this.b);
                if (v2_3.a.compareAndSet(0, 1)) {
                    String v0_12 = v2_3.d;
                    String v5_3 = new java.util.ArrayList(v2_3.l.b());
                    if ((!android.text.TextUtils.isEmpty(v0_12)) && (!v5_3.contains(v0_12))) {
                        v5_3.add(v0_12);
                    }
                    if ((v5_3.isEmpty()) && (!android.text.TextUtils.isEmpty(v0_12))) {
                        v5_3.add(v0_12);
                    }
                    String v6_12 = new java.util.HashMap();
                    long v7_5 = v2_3.i.entrySet().iterator();
                    while (v7_5.hasNext()) {
                        String v8_5 = ((java.util.Map$Entry) v7_5.next());
                        v6_12.put(((String) v8_5.getKey()), Integer.valueOf(((i6.a) v8_5.getValue()).a));
                    }
                    long v7_8;
                    long v7_6 = v2_3.g;
                    if ((v7_6 == 0) || (v7_6.r() == null)) {
                        v7_8 = 0;
                    } else {
                        v7_8 = v2_3.g.r().intValue();
                    }
                    String v6_13 = com.oplus.drs.core.net.request.ConfigQueryRequest.buildIncrementalRequest(v5_3, v6_12, v2_3.j, v7_8, 0);
                    long v7_12 = new StringBuilder();
                    v7_12.append("Triggering immediate config refresh after feedbackRegion switch, appId=");
                    v7_12.append(v0_12);
                    v7_12.append(", appCount=");
                    v7_12.append(v5_3.size());
                    d6.f.k("ConfigService", v7_12.toString());
                    String v0_18 = f6.b.b.a(v6_13);
                    if (v0_18 != null) {
                        v2_3.m(v0_18);
                    }
                    v2_3.m.f(System.currentTimeMillis(), "last_update_config_time");
                    v2_3.a.set(0);
                    v2_3.f.set(0);
                } else {
                    d6.f.k("ConfigService", "Skip immediate region-switch refresh because config update is already running");
                    v2_3.f.set(0);
                }
                return;
        }
    }
}
