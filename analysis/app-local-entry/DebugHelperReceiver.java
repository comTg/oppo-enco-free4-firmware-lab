package N6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DebugHelperReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends BroadcastReceiver {
    public static void a(Context context, Intent intent) {
        AtomicInteger atomicInteger = p067e6.f.f27615a;
        try {
            String stringExtra = intent.getStringExtra("appId");
            if (stringExtra != null && !stringExtra.isEmpty()) {
                "AppID filter: ".concat(stringExtra);
            }
            for (String str : a.k(context).l(stringExtra).split("\n")) {
                AtomicInteger atomicInteger2 = p067e6.f.f27615a;
            }
            AtomicInteger atomicInteger3 = p067e6.f.f27615a;
        } catch (Exception unused) {
            AtomicInteger atomicInteger4 = p067e6.f.f27615a;
        }
    }

    public static void b(Context context) {
        if (context == null) {
            AtomicInteger atomicInteger = p067e6.f.f27615a;
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_RECONCILIATION");
            intentFilter.addAction("com.oplus.drs.DEBUG_RECONCILIATION_STATS");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_UPLOAD");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_RT_UPLOAD");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_NR_UPLOAD");
            h hVar = new h();
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(hVar, intentFilter, 2);
            } else {
                context.registerReceiver(hVar, intentFilter);
            }
            AtomicInteger atomicInteger2 = p067e6.f.f27615a;
        } catch (Exception unused) {
            AtomicInteger atomicInteger3 = p067e6.f.f27615a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        byte b10;
        if (context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        "Received broadcast: ".concat(action);
        AtomicInteger atomicInteger = p067e6.f.f27615a;
        try {
            switch (action.hashCode()) {
                case -63622934:
                    if (!action.equals("com.oplus.drs.DEBUG_RECONCILIATION_STATS")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case 385923982:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_NR_UPLOAD")) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case 796396401:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_RECONCILIATION")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case 936694096:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_RT_UPLOAD")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case 1667810447:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_UPLOAD")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                try {
                    a aVarK = a.k(context);
                    aVarK.getClass();
                    if (aVarK.f4446e != null) {
                        aVarK.p(0L);
                    } else {
                        aVarK.i();
                    }
                    return;
                } catch (Exception unused) {
                    AtomicInteger atomicInteger2 = p067e6.f.f27615a;
                    return;
                }
            }
            if (b10 == 1) {
                a(context, intent);
                return;
            }
            if (b10 == 2) {
                try {
                    Context context2 = Y5.a.f7417b;
                    if (context2 != null) {
                        context = context2;
                    }
                    com.oplus.drs.core.upload.upload.c cVarE = com.oplus.drs.core.upload.upload.c.e(context);
                    cVarE.i();
                    cVarE.j();
                    return;
                } catch (Exception unused2) {
                    AtomicInteger atomicInteger3 = p067e6.f.f27615a;
                    return;
                }
            }
            if (b10 == 3) {
                try {
                    Context context3 = Y5.a.f7417b;
                    if (context3 != null) {
                        context = context3;
                    }
                    com.oplus.drs.core.upload.upload.c.e(context).b();
                    return;
                } catch (Exception unused3) {
                    AtomicInteger atomicInteger4 = p067e6.f.f27615a;
                    return;
                }
            }
            if (b10 != 4) {
                "Unknown action: ".concat(action);
                return;
            }
            try {
                Context context4 = Y5.a.f7417b;
                if (context4 != null) {
                    context = context4;
                }
                com.oplus.drs.core.upload.upload.c.e(context).a();
                return;
            } catch (Exception unused4) {
                AtomicInteger atomicInteger5 = p067e6.f.f27615a;
                return;
            }
        } catch (Exception unused5) {
            "Error handling broadcast: ".concat(action);
            AtomicInteger atomicInteger6 = p067e6.f.f27615a;
        }
        "Error handling broadcast: ".concat(action);
        AtomicInteger atomicInteger7 = p067e6.f.f27615a;
    }
}
