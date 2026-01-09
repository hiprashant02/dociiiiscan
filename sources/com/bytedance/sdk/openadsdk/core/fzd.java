package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.b9;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fzd {
    private static volatile HandlerThread ISU = null;
    public static long QlQ = 0;
    public static volatile boolean Ry = false;
    public static AtomicBoolean tU = new AtomicBoolean(false);
    public static long zJ = 0;
    private static volatile int KN = 0;
    public static float LbE = 1.0f;
    private static volatile Handler jC = null;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_init_handle", 10);
        ISU = handlerThread;
        handlerThread.start();
        QlQ = System.currentTimeMillis();
    }

    public static void ISU() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - zJ <= 10000) {
            return;
        }
        synchronized (fzd.class) {
            if (elapsedRealtime - zJ <= 10000) {
                return;
            }
            zJ = elapsedRealtime;
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.fzd.2
                @Override // java.lang.Runnable
                public void run() {
                    String zJ2 = com.bytedance.sdk.openadsdk.core.settings.pjf.zJ(FtF.Ry());
                    if (!TextUtils.equals(zJ2, com.bytedance.sdk.openadsdk.core.settings.pjf.LbE)) {
                        com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(6, true);
                        com.bytedance.sdk.openadsdk.core.settings.pjf.LbE = zJ2;
                    }
                }
            });
        }
    }

    public static void KN() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - zJ <= 10000) {
            return;
        }
        zJ = elapsedRealtime;
        com.bytedance.sdk.openadsdk.utils.qi.Ry(new com.bytedance.sdk.component.jC.jC("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.fzd.1
            @Override // java.lang.Runnable
            public void run() {
                String zJ2 = com.bytedance.sdk.openadsdk.core.settings.pjf.zJ(FtF.Ry());
                if (!TextUtils.equals(zJ2, com.bytedance.sdk.openadsdk.core.settings.pjf.LbE)) {
                    com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(6, true);
                    com.bytedance.sdk.openadsdk.core.settings.pjf.LbE = zJ2;
                }
            }
        });
    }

    public static int LbE() {
        return KN;
    }

    public static boolean QlQ() {
        if (LbE() == 1) {
            return true;
        }
        return false;
    }

    public static void Ry(long j10) {
        QlQ = j10;
    }

    public static void jC() {
        tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.fzd.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.fzd.3.1
                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                            ry.tU(b9.a.f23505f);
                            return ry;
                        }
                    });
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("InitHelper", th2.getMessage());
                }
            }
        });
    }

    public static Handler tU() {
        if (ISU != null && ISU.isAlive()) {
            if (jC == null) {
                synchronized (fzd.class) {
                    if (jC == null) {
                        jC = new Handler(ISU.getLooper());
                    }
                }
            }
        } else {
            synchronized (fzd.class) {
                if (ISU == null || !ISU.isAlive()) {
                    HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                    ISU = handlerThread;
                    handlerThread.start();
                    jC = new Handler(ISU.getLooper());
                }
            }
        }
        return jC;
    }

    public static Handler zJ() {
        return new Handler(Looper.getMainLooper());
    }

    public static long Ry() {
        return QlQ;
    }

    public static void Ry(int i10) {
        KN = i10;
    }

    public static void Ry(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                if ("mediation".equals(jSONObject.optString("name", ""))) {
                    QM.tU().tU(jSONObject.optString("value", ""));
                    return;
                }
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("InitHelper", th2.getMessage());
        }
    }
}
