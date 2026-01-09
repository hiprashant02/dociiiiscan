package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class Gn {
    private static int KN = Integer.MAX_VALUE;
    private static String QlQ = null;
    public static boolean Ry = false;
    public static boolean tU = false;
    private static final CharSequence zJ = "amigo";
    private static final CharSequence LbE = "funtouch";
    private static final ConcurrentHashMap<String, String> ISU = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public static class Ry implements Callable<String> {
        private final String Ry;

        public Ry(String str) {
            this.Ry = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: Ry */
        public String call() {
            String str = (String) Gn.ISU.get(this.Ry);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String zJ = Gn.zJ(this.Ry);
            System.currentTimeMillis();
            if (zJ != null) {
                Gn.ISU.put(this.Ry, zJ);
            }
            return zJ;
        }
    }

    public static String AC() {
        if (QlQ()) {
            return "miui_" + LbE("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    public static boolean ACI() {
        if (KN == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String ISU2 = xD.ISU("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(ISU2)) {
                KN = 1;
            } else {
                KN = 0;
            }
        }
        if (KN != 1) {
            return false;
        }
        return true;
    }

    public static String BOt() {
        if (jOT()) {
            return "eui_" + LbE("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String FtF() {
        String str = Build.DISPLAY;
        if (str != null && str.toLowerCase().contains("flyme")) {
            return str;
        }
        return "";
    }

    public static boolean ISU() {
        String LbE2 = LbE("ro.vivo.os.build.display.id");
        if (!TextUtils.isEmpty(LbE2) && LbE2.toLowerCase().contains(LbE)) {
            return true;
        }
        return false;
    }

    public static String KN() {
        return LbE("ro.vivo.os.build.display.id") + "_" + LbE("ro.vivo.product.version");
    }

    public static boolean LbE() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static String QM() {
        return Build.DISPLAY + "_" + LbE("ro.gn.sv.version");
    }

    public static boolean QlQ() {
        if (!tU) {
            try {
                Class.forName("miui.os.Build");
                Ry = true;
                tU = true;
                return true;
            } catch (Exception unused) {
                tU = true;
            }
        }
        return Ry;
    }

    public static String Ry() {
        if (!TextUtils.isEmpty(QlQ)) {
            return QlQ;
        }
        String Ry2 = com.bytedance.sdk.openadsdk.core.QM.Ry("sdk_local_rom_info", 604800000L);
        QlQ = Ry2;
        if (TextUtils.isEmpty(Ry2)) {
            String kp2 = kp();
            QlQ = kp2;
            com.bytedance.sdk.openadsdk.core.QM.Ry("sdk_local_rom_info", kp2);
        }
        return QlQ;
    }

    public static String fzd() {
        return LbE("ro.build.version.emui");
    }

    public static boolean jC() {
        String str = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(zJ)) {
            return true;
        }
        return false;
    }

    public static boolean jOT() {
        if (!TextUtils.isEmpty(LbE("ro.letv.release.version"))) {
            return true;
        }
        return false;
    }

    public static boolean kj() {
        if (!"smartisan".equalsIgnoreCase(Build.MANUFACTURER) && !"smartisan".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return true;
    }

    private static String kp() {
        if (kj()) {
            return pjf();
        }
        if (QlQ()) {
            return AC();
        }
        if (tU()) {
            return FtF();
        }
        if (ACI()) {
            return vv();
        }
        String yN = yN();
        if (!TextUtils.isEmpty(yN)) {
            return yN;
        }
        if (ISU()) {
            return KN();
        }
        if (jC()) {
            return QM();
        }
        if (LbE()) {
            return zJ();
        }
        String BOt = BOt();
        if (!TextUtils.isEmpty(BOt)) {
            return BOt;
        }
        return Build.DISPLAY;
    }

    public static String pjf() {
        if (kj()) {
            try {
                return "smartisan_".concat(String.valueOf(LbE("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static boolean ri() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String vv() {
        if (ACI()) {
            String ISU2 = xD.ISU("ro.build.version.kllkrom");
            return "coloros_" + LbE(ISU2) + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String yN() {
        String fzd = fzd();
        if (fzd != null && fzd.toLowerCase().contains("emotionui")) {
            return fzd + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String zJ() {
        return LbE("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean tU() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zJ(String str) {
        BufferedReader bufferedReader;
        Throwable th2;
        Process exec;
        String str2 = "";
        Process process = null;
        try {
            try {
                try {
                    exec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
                    } catch (IllegalThreadStateException unused) {
                        bufferedReader = null;
                    }
                } catch (IOException e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("ToolUtils", "Exception while closing InputStream", e10);
                }
            } catch (IllegalThreadStateException unused2) {
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th2 = th3;
        }
        try {
            str2 = bufferedReader.readLine();
            exec.exitValue();
            bufferedReader.close();
        } catch (IllegalThreadStateException unused3) {
            process = exec;
            try {
                process.destroy();
            } catch (Throwable unused4) {
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            return str2;
        } catch (Throwable th4) {
            th2 = th4;
            try {
                com.bytedance.sdk.component.utils.AC.Ry("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th2);
                return str2;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e11) {
                        com.bytedance.sdk.component.utils.AC.Ry("ToolUtils", "Exception while closing InputStream", e11);
                    }
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String LbE(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.bytedance.sdk.openadsdk.utils.Gn.ISU
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Ld
            return r1
        Ld:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L34
            com.bytedance.sdk.openadsdk.utils.Gn$Ry r1 = new com.bytedance.sdk.openadsdk.utils.Gn$Ry     // Catch: java.lang.Throwable -> L34
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L34
            com.bytedance.sdk.component.jC.ISU r4 = new com.bytedance.sdk.component.jC.ISU     // Catch: java.lang.Throwable -> L34
            r2 = 5
            r3 = 2
            r4.<init>(r1, r2, r3)     // Catch: java.lang.Throwable -> L34
            com.bytedance.sdk.openadsdk.utils.Gn$1 r1 = new com.bytedance.sdk.openadsdk.utils.Gn$1     // Catch: java.lang.Throwable -> L34
            java.lang.String r2 = "_getSystemPropertyTask"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L34
            com.bytedance.sdk.openadsdk.utils.qi.tU(r1)     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L34
            r2 = 1
            java.lang.Object r4 = r4.get(r2, r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L34
            goto L35
        L34:
            r4 = r0
        L35:
            if (r4 != 0) goto L38
            goto L39
        L38:
            r0 = r4
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.Gn.LbE(java.lang.String):java.lang.String");
    }

    public static boolean Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            str = fzd();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || ri();
    }
}
