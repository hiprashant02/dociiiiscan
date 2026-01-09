package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxUser;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class kp {
    private static final Object Ry = new Object();
    private static final Map<Ry, Object> tU = new ConcurrentHashMap();
    private static AtomicBoolean zJ = new AtomicBoolean(false);
    private static volatile int LbE = -1;
    private static volatile long QlQ = 0;
    private static volatile int KN = 60000;
    private static pjf ISU = null;
    private static final AtomicBoolean jC = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(Context context, Intent intent, boolean z10, int i10);
    }

    /* loaded from: classes.dex */
    private static class tU extends BroadcastReceiver {
        private tU() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z10 = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (kp.tU != null && kp.tU.size() > 0) {
                z10 = true;
            }
            kp.tU(context, intent, z10, booleanExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(final Context context, final Intent intent, final boolean z10, final boolean z11) {
        if (!z10 && z11) {
            LbE = 0;
        } else if (jC.compareAndSet(false, true)) {
            com.bytedance.sdk.component.jC.KN.tU(new com.bytedance.sdk.component.jC.jC("getNetworkType") { // from class: com.bytedance.sdk.component.utils.kp.1
                @Override // java.lang.Runnable
                public void run() {
                    int tU2;
                    if (!z11) {
                        tU2 = kp.tU(context);
                    } else {
                        tU2 = 0;
                    }
                    int unused = kp.LbE = tU2;
                    kp.jC.set(false);
                    if (z10) {
                        kp.tU(context, intent, kp.LbE, z11);
                    }
                }
            });
        }
    }

    private static int zJ(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE);
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        pjf pjfVar = ISU;
                        return (pjfVar == null || !pjfVar.Ry(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(Context context, Intent intent, int i10, boolean z10) {
        Map<Ry, Object> map = tU;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Ry ry : map.keySet()) {
            if (ry != null) {
                ry.Ry(context, intent, !z10, i10);
            }
        }
    }

    public static int Ry(Context context, long j10) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (QlQ + j10 <= elapsedRealtime) {
            return tU(context);
        }
        if (LbE == -1) {
            return tU(context);
        }
        if (elapsedRealtime - QlQ >= KN) {
            tU(context, (Intent) null, false, false);
        }
        return LbE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int tU(Context context) {
        LbE = zJ(context);
        QlQ = SystemClock.elapsedRealtime();
        return LbE;
    }

    public static void Ry(Ry ry, Context context) {
        if (ry == null) {
            return;
        }
        if (!zJ.get()) {
            try {
                context.registerReceiver(new tU(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                zJ.set(true);
            } catch (Throwable unused) {
            }
        }
        tU.put(ry, Ry);
    }

    public static void Ry(Ry ry) {
        if (ry == null) {
            return;
        }
        tU.remove(ry);
    }
}
