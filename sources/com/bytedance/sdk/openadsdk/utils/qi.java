package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.jC.zJ.KN;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class qi {
    private static volatile com.bytedance.sdk.component.jC.zJ.KN BOt;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN ISU;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN KN;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN LbE;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN QM;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN QlQ;
    private static volatile ThreadPoolExecutor Ry;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN jC;
    private static volatile boolean tU;
    private static volatile com.bytedance.sdk.component.jC.zJ.KN zJ;

    static {
        com.bytedance.sdk.component.jC.zJ.zJ.Ry(new com.bytedance.sdk.component.jC.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.utils.qi.1
            @Override // com.bytedance.sdk.component.jC.zJ.Ry
            public void Ry(com.bytedance.sdk.component.jC.zJ.KN kn2, com.bytedance.sdk.component.jC.zJ.tU tUVar) {
                tUVar.tU();
                new RuntimeException();
            }
        });
        com.bytedance.sdk.component.jC.zJ.zJ.Ry(new com.bytedance.sdk.component.jC.zJ.QlQ() { // from class: com.bytedance.sdk.openadsdk.utils.qi.3
            @Override // com.bytedance.sdk.component.jC.zJ.QlQ
            public void Ry(final com.bytedance.sdk.component.jC.zJ.KN kn2) {
                if (!iy.Ry && kn2 != null) {
                    try {
                        LinkedHashMap<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry> Ry2 = kn2.Ry();
                        if (Ry2 != null && Ry2.size() > 0) {
                            for (Map.Entry<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry> entry : Ry2.entrySet()) {
                                final com.bytedance.sdk.component.jC.zJ.Ry.Ry value = entry.getValue();
                                if (value != null) {
                                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
                                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry("pag_thread_pool_state", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.utils.qi.3.1
                                        @Override // com.bytedance.sdk.openadsdk.fzd.tU
                                        public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                                            int tU2;
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("name", value.Ry());
                                                jSONObject.put("times", value.tU());
                                                jSONObject.put("runMaxTime", value.KN());
                                                jSONObject.put("waitMaxTime", value.QlQ());
                                                if (value.tU() == 0) {
                                                    tU2 = 1;
                                                } else {
                                                    tU2 = value.tU();
                                                }
                                                long j10 = tU2;
                                                jSONObject.put("avgRunTime", value.LbE() / j10);
                                                jSONObject.put("avgWaitTime", value.zJ() / j10);
                                                jSONObject.put("poolType", kn2.tU());
                                            } catch (Exception e10) {
                                                com.bytedance.sdk.component.utils.AC.Ry("ThreadUtils", "run: ", e10);
                                            }
                                            return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("pag_thread_pool_state").tU(jSONObject.toString());
                                        }
                                    });
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                }
            }
        });
        Ry = null;
        tU = false;
    }

    private static ThreadPoolExecutor AC() {
        int i10;
        if (Ry == null) {
            synchronized (qi.class) {
                if (Ry == null) {
                    if (com.bytedance.sdk.openadsdk.core.settings.pjf.AH()) {
                        i10 = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().wJ();
                        tU = true;
                    } else {
                        i10 = 4;
                    }
                    Ry = new ThreadPoolExecutor(i10, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                }
            }
        }
        return Ry;
    }

    public static com.bytedance.sdk.component.jC.zJ.KN BOt() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = BOt;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(BOt)) {
                    BOt = Ry("net", BOt);
                }
                kn2 = BOt;
            }
            return kn2;
        }
        return kn3;
    }

    private static com.bytedance.sdk.component.jC.zJ.KN FtF() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = ISU;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(ISU)) {
                    ISU = Ry("io", ISU);
                }
                kn2 = ISU;
            }
            return kn2;
        }
        return kn3;
    }

    public static ExecutorService ISU() {
        if (jOT()) {
            return FtF();
        }
        return com.bytedance.sdk.component.jC.KN.zJ();
    }

    public static boolean KN() {
        String str;
        if (jOT()) {
            str = "pag_log";
        } else {
            str = "csj_log";
        }
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    public static ExecutorService LbE() {
        if (jOT()) {
            return jC();
        }
        return com.bytedance.sdk.component.jC.KN.tU();
    }

    public static com.bytedance.sdk.component.jC.zJ.KN QM() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = QM;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(QM)) {
                    QM = Ry("express", QM);
                }
                kn2 = QM;
            }
            return kn2;
        }
        return kn3;
    }

    public static boolean QlQ() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static ScheduledExecutorService Ry() {
        return com.bytedance.sdk.component.jC.KN.KN();
    }

    private static com.bytedance.sdk.component.jC.zJ.KN fzd() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = LbE;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(LbE)) {
                    LbE = Ry("log", LbE);
                }
                kn2 = LbE;
            }
            return kn2;
        }
        return kn3;
    }

    public static com.bytedance.sdk.component.jC.zJ.KN jC() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = KN;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(KN)) {
                    KN = Ry("cache", KN);
                }
                kn2 = KN;
            }
            return kn2;
        }
        return kn3;
    }

    public static boolean jOT() {
        if (com.bytedance.sdk.openadsdk.core.settings.pjf.AH()) {
            return com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Kuk();
        }
        return true;
    }

    private static com.bytedance.sdk.component.jC.zJ.KN kj() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = QlQ;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(QlQ)) {
                    QlQ = Ry("aidl", QlQ);
                }
                kn2 = QlQ;
            }
            return kn2;
        }
        return kn3;
    }

    private static com.bytedance.sdk.component.jC.zJ.KN pjf() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = jC;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(jC)) {
                    jC = Ry("image", jC);
                }
                kn2 = jC;
            }
            return kn2;
        }
        return kn3;
    }

    public static ExecutorService tU() {
        if (jOT()) {
            return pjf();
        }
        return com.bytedance.sdk.component.jC.KN.BOt();
    }

    private static ThreadPoolExecutor yN() {
        com.bytedance.sdk.component.jC.zJ.KN kn2;
        com.bytedance.sdk.component.jC.zJ.KN kn3 = zJ;
        if (Ry(kn3)) {
            synchronized (qi.class) {
                if (Ry(zJ)) {
                    zJ = Ry("ad", zJ);
                }
                kn2 = zJ;
            }
            return kn2;
        }
        return kn3;
    }

    public static ExecutorService zJ() {
        if (jOT()) {
            return fzd();
        }
        return com.bytedance.sdk.component.jC.KN.LbE();
    }

    public static void QlQ(final com.bytedance.sdk.component.jC.jC jCVar) {
        if (iy.Ry) {
            return;
        }
        if (jOT()) {
            yN().execute(new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName(), jCVar) { // from class: com.bytedance.sdk.openadsdk.utils.qi.2
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            });
            return;
        }
        ThreadPoolExecutor AC = AC();
        AC.execute(jCVar);
        if (tU || !com.bytedance.sdk.openadsdk.core.settings.pjf.AH()) {
            return;
        }
        tU = true;
        AC.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().wJ());
    }

    public static void Ry(Runnable runnable) {
        if (runnable == null || iy.Ry) {
            return;
        }
        if (QlQ()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.fzd.zJ().post(runnable);
        }
    }

    public static void LbE(final com.bytedance.sdk.component.jC.jC jCVar) {
        if (jCVar == null || iy.Ry) {
            return;
        }
        if (jOT()) {
            yN().execute(new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.9
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.jC.KN.QlQ(jCVar);
        }
    }

    public static void tU(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.fzd.zJ().removeCallbacks(runnable);
    }

    public static void zJ(final com.bytedance.sdk.component.jC.jC jCVar) {
        if (jCVar == null || iy.Ry) {
            return;
        }
        if (jOT()) {
            fzd().execute(new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.7
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.jC.KN.zJ(jCVar);
        }
    }

    public static void tU(final com.bytedance.sdk.component.jC.jC jCVar) {
        if (iy.Ry) {
            return;
        }
        if (jOT()) {
            FtF().execute(new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.5
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.jC.KN.tU(jCVar);
        }
    }

    public static void Ry(final com.bytedance.sdk.component.jC.jC jCVar) {
        if (iy.Ry) {
            return;
        }
        if (jOT()) {
            jC().execute(new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.4
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.jC.KN.Ry(jCVar);
        }
    }

    public static void zJ(final com.bytedance.sdk.component.jC.jC jCVar, int i10) {
        if (jCVar == null || iy.Ry) {
            return;
        }
        if (jOT()) {
            kj().execute(new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.10
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            });
        } else {
            com.bytedance.sdk.component.jC.KN.zJ(jCVar, i10);
        }
    }

    public static void tU(final com.bytedance.sdk.component.jC.jC jCVar, int i10) {
        if (jCVar == null || iy.Ry) {
            return;
        }
        if (jOT()) {
            com.bytedance.sdk.component.jC.zJ.tU tUVar = new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.8
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            };
            tUVar.Ry(i10);
            fzd().execute(tUVar);
            return;
        }
        com.bytedance.sdk.component.jC.KN.tU(jCVar, i10);
    }

    public static void Ry(final com.bytedance.sdk.component.jC.jC jCVar, int i10) {
        if (jCVar == null || iy.Ry) {
            return;
        }
        if (jOT()) {
            com.bytedance.sdk.component.jC.zJ.tU tUVar = new com.bytedance.sdk.component.jC.zJ.tU(jCVar.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.qi.6
                @Override // java.lang.Runnable
                public void run() {
                    jCVar.run();
                }
            };
            tUVar.Ry(i10);
            FtF().execute(tUVar);
            return;
        }
        com.bytedance.sdk.component.jC.KN.Ry(jCVar, 5, i10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static KN.Ry tU(String str) {
        char c10;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        KN.Ry ry = new KN.Ry();
        str.hashCode();
        switch (str.hashCode()) {
            case -1308979344:
                if (str.equals("express")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 3107:
                if (str.equals("ad")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 3366:
                if (str.equals("io")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 107332:
                if (str.equals("log")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 108957:
                if (str.equals("net")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 2993840:
                if (str.equals("aidl")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 94416770:
                if (str.equals("cache")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 100313435:
                if (str.equals("image")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 1236319578:
                if (str.equals("monitor")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                return ry.Ry(str).Ry(2).tU(4).zJ(0).Ry(10000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case 1:
                return ry.Ry(str).Ry(4).tU(4).zJ(0).Ry(20000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case 2:
                return ry.Ry(str).Ry(4).tU(10).zJ(0).Ry(20000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case 3:
                return ry.Ry(str).Ry(4).tU(6).zJ(2).Ry(20000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case 4:
                return ry.Ry(str).Ry(10).tU(10).zJ(0).Ry(10000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case 5:
                return ry.Ry(str).Ry(2).tU(4).zJ(0).Ry(10000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case 6:
                return ry.Ry(str).Ry(0).tU(0).zJ(0).Ry(TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL).Ry(true).QlQ(-1).LbE(20).tU(false);
            case 7:
                return ry.Ry(str).Ry(3).tU(3).zJ(0).Ry(20000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            case '\b':
                return ry.Ry(str).Ry(2).tU(2).zJ(0).Ry(10000L).Ry(true).QlQ(-1).LbE(10).tU(false);
            default:
                return ry.Ry(str).Ry(8).tU(16).zJ(2).Ry(20000L).Ry(true).QlQ(-1).LbE(10).tU(false);
        }
    }

    public static void Ry(com.bytedance.sdk.component.jC.zJ.tU tUVar) {
        BOt().execute(tUVar);
    }

    private static boolean Ry(com.bytedance.sdk.component.jC.zJ.KN kn2) {
        if (kn2 != null) {
            return !kn2.zJ() && com.bytedance.sdk.openadsdk.core.settings.pjf.AH();
        }
        return true;
    }

    private static com.bytedance.sdk.component.jC.zJ.KN Ry(String str, com.bytedance.sdk.component.jC.zJ.KN kn2) {
        KN.Ry Ry2 = Ry(str);
        if (kn2 == null) {
            return Ry2.Ry();
        }
        kn2.Ry(Ry2);
        return kn2;
    }

    private static KN.Ry Ry(String str) {
        KN.Ry tU2 = tU(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.pjf.AH()) {
                tU2.tU(true);
                JSONObject Kk = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Kk();
                JSONObject optJSONObject = Kk != null ? Kk.optJSONObject(str) : null;
                if (optJSONObject != null) {
                    tU2.tU(true);
                    if (optJSONObject.has("coreSize")) {
                        tU2.Ry(optJSONObject.optInt("coreSize"));
                    }
                    if (optJSONObject.has("maxSize")) {
                        tU2.tU(optJSONObject.optInt("maxSize"));
                    }
                    if (optJSONObject.has("createSize")) {
                        tU2.zJ(optJSONObject.optInt("createSize"));
                    }
                    if (optJSONObject.has("keepAlive")) {
                        tU2.Ry(optJSONObject.optInt("keepAlive"));
                    }
                    if (optJSONObject.has("allowCoreTimeOut")) {
                        tU2.Ry(optJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (optJSONObject.has("reportLogThreshold")) {
                        tU2.QlQ(optJSONObject.optInt("reportLogThreshold"));
                    }
                    if (optJSONObject.has("logTaskCount")) {
                        tU2.LbE(optJSONObject.optInt("logTaskCount"));
                    }
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return tU2;
    }
}
