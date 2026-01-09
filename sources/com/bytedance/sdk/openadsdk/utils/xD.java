package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.facebook.spectrum.image.ImageSize;
import com.ironsource.zk;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.vungle.ads.internal.signals.b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;
import org.json.JSONObject;
import v3.a;
/* loaded from: classes.dex */
public class xD {
    private static final byte[] AC;
    public static Integer Ry;
    private static String fzd;
    private static final HashSet<String> jOT;

    /* renamed from: kj  reason: collision with root package name */
    private static String f10985kj;
    private static final byte[] yN;
    private static final ExecutorService tU = Executors.newSingleThreadExecutor();
    private static volatile boolean zJ = false;
    private static final AtomicInteger LbE = new AtomicInteger(0);
    private static volatile String QlQ = "";
    private static final ReentrantLock KN = new ReentrantLock();
    private static String ISU = null;
    private static String jC = null;
    private static String QM = null;
    private static final HashSet<String> BOt = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* renamed from: com.bytedance.sdk.openadsdk.utils.xD$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(xD.QlQ)) {
                    com.bytedance.sdk.component.QM.LbE lbE = new com.bytedance.sdk.component.QM.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry());
                    lbE.setWebViewClient(new LbE.Ry());
                    String unused = xD.QlQ = lbE.getUserAgentString();
                }
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", "", e10);
            } catch (NoClassDefFoundError e11) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", "", e11);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Ry implements Callable<String> {
        private final int Ry;

        Ry(int i10) {
            this.Ry = i10;
        }

        private String tU() {
            String str;
            Throwable th2;
            try {
                str = System.getProperty("http.agent");
                if (str != null) {
                    try {
                        if (!"unKnow".equals(str)) {
                            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_ua_data", "android_system_ua", str);
                            } else {
                                com.bytedance.sdk.openadsdk.core.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()).Ry("android_system_ua", str);
                            }
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        com.bytedance.sdk.component.utils.AC.Ry("getUA", "e:" + th2.getMessage());
                        return str;
                    }
                }
                xD.kp();
            } catch (Throwable th4) {
                str = "unKnow";
                th2 = th4;
            }
            return str;
        }

        private synchronized String zJ() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.xD.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = xD.qv();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", e10.getMessage());
            }
            return strArr[0];
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: Ry */
        public synchronized String call() {
            String str;
            str = "unKnow";
            int i10 = this.Ry;
            if (i10 == 1) {
                str = zJ();
            } else if (i10 == 2) {
                str = tU();
            }
            return str;
        }
    }

    /* loaded from: classes.dex */
    public static class tU {
        public final ComponentName Ry;
        public final int tU;

        public tU(ComponentName componentName, int i10) {
            this.Ry = componentName;
            this.tU = i10;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        jOT = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        Ry = null;
        AC = new byte[]{108, 111, 97, 100, 105, 110, 103};
        yN = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static String ACI() {
        int i10 = -FtF();
        if (i10 >= 0) {
            return "Etc/GMT+".concat(String.valueOf(i10));
        }
        return "Etc/GMT".concat(String.valueOf(i10));
    }

    public static long BOt() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static int FtF() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static int ISU(int i10) {
        if (i10 != 1) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 != 6) {
                        return i10;
                    }
                    return 5;
                }
                return 4;
            }
            return 1;
        }
        return 0;
    }

    public static boolean KN(int i10) {
        return i10 == 6;
    }

    public static boolean LbE(int i10) {
        return i10 == 4;
    }

    public static String QM() {
        return zJ("MemTotal");
    }

    public static boolean QlQ(int i10) {
        return i10 == 5;
    }

    public static String Ry(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            if (i10 != 7) {
                                return null;
                            }
                            return "rewarded_video";
                        }
                        return "fullscreen_interstitial_ad";
                    }
                    return "open_ad";
                }
                return "interaction";
            }
            return "banner_ad";
        }
        return "embeded_ad";
    }

    private static boolean VgX() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String eJ() {
        String str = f10985kj;
        if (TextUtils.isEmpty(str)) {
            String str2 = new String(yN);
            f10985kj = str2;
            return str2;
        }
        return str;
    }

    public static String fzd() {
        int pjf = pjf();
        return (pjf == 1 || pjf == 2) ? "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json" : "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    public static String jC() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) com.bytedance.sdk.openadsdk.core.FtF.Ry().getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j10 = memoryInfo.totalMem;
            if (j10 > 0) {
                return String.valueOf(j10 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static long jOT() {
        try {
            if (VgX()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return statFs.getBlockCount() * statFs.getBlockSize();
            }
            return 0L;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th2.getMessage());
            return 0L;
        }
    }

    public static String kj() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", e10.toString());
            return "";
        }
    }

    public static void kp() {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("check_class_exist", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.utils.xD.3
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                boolean jOT2 = xD.jOT("androidx.recyclerview.widget.RecyclerView");
                boolean jOT3 = xD.jOT("android.support.v7.widget.RecyclerView");
                jSONObject.put("androidX_class_exist", jOT2);
                jSONObject.put("support_class_exist", jOT3);
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("check_class_exist").tU(jSONObject.toString());
            }
        });
    }

    public static int pjf() {
        try {
            String id2 = TimeZone.getDefault().getID();
            if (BOt.contains(id2)) {
                return 2;
            }
            if (id2 != null && id2.startsWith("Asia/")) {
                return 2;
            }
            if (id2 != null && id2.startsWith("Europe/")) {
                return 4;
            }
            if (id2 != null && id2.startsWith("America/")) {
                if (!jOT.contains(id2)) {
                    return 5;
                }
            }
            return 3;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th2.toString());
            return 0;
        }
    }

    static /* synthetic */ String qv() {
        return utO();
    }

    public static String ri() {
        String str = fzd;
        if (TextUtils.isEmpty(str)) {
            String str2 = new String(AC);
            fzd = str2;
            return str2;
        }
        return str;
    }

    public static String tU(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? i10 != 7 ? "unknow" : "rewarded_video_landingpage" : "fullscreen_interstitial_ad" : "splash_ad_landingpage" : "interaction_landingpage" : "banner_ad_landingpage" : "embeded_ad_landingpage";
    }

    private static String utO() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            webView.setWebViewClient(new LbE.Ry());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                    com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    com.bytedance.sdk.openadsdk.core.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()).Ry("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("getUA", "e:" + th2.getMessage());
            return "unKnow";
        }
    }

    public static boolean vv() {
        if (LbE.get() == 1) {
            return true;
        }
        return false;
    }

    private static String yN(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(zk.f28659b, "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", KN()).toString();
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", e10.getMessage());
            return str;
        }
    }

    public static String zJ(int i10) {
        return i10 != 1 ? i10 != 2 ? (i10 == 3 || i10 == 4) ? "open_ad" : i10 != 7 ? i10 != 8 ? "embeded_ad" : "fullscreen_interstitial_ad" : "rewarded_video" : "interaction" : "banner_ad";
    }

    public static boolean AC() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static synchronized String ISU() {
        String str;
        synchronized (xD.class) {
            if (TextUtils.isEmpty(QM) && com.bytedance.sdk.openadsdk.core.FtF.Ry() != null) {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.FtF.Ry().getPackageManager().getPackageInfo(QlQ(), 0);
                jC = String.valueOf(packageInfo.versionCode);
                QM = packageInfo.versionName;
            }
            str = QM;
        }
        return str;
    }

    public static synchronized String KN() {
        String str;
        synchronized (xD.class) {
            if (TextUtils.isEmpty(jC) && com.bytedance.sdk.openadsdk.core.FtF.Ry() != null) {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.FtF.Ry().getPackageManager().getPackageInfo(QlQ(), 0);
                jC = String.valueOf(packageInfo.versionCode);
                QM = packageInfo.versionName;
            }
            str = jC;
        }
        return str;
    }

    public static String LbE() {
        return pIU.Ry();
    }

    public static boolean QM(Context context) {
        if (context == null) {
            return false;
        }
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static synchronized String QlQ() {
        String str;
        Context Ry2;
        synchronized (xD.class) {
            if (TextUtils.isEmpty(ISU) && (Ry2 = com.bytedance.sdk.openadsdk.core.FtF.Ry()) != null) {
                ISU = Ry2.getPackageName();
            }
            str = ISU;
        }
        return str;
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, View view) {
    }

    public static int fzd(Context context) {
        List<ResolveInfo> queryIntentActivities;
        Integer num = Ry;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(queryIntentActivities.size());
        Ry = valueOf;
        return valueOf.intValue();
    }

    public static boolean tU(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int zJ(Context context, Intent intent) {
        if (intent == null) {
            return 0;
        }
        try {
            return context.getPackageManager().queryIntentActivities(intent, ImageSize.MAX_IMAGE_SIDE_DIMENSION).size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int AC(Context context) {
        return ISU(com.bytedance.sdk.component.utils.kp.Ry(context, 0L));
    }

    public static long LbE(Context context) {
        return com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("free_internal_storage", 0L).longValue();
    }

    public static String LbE(String str) {
        return Ry(str, false);
    }

    public static boolean QM(String str) {
        if (com.bytedance.sdk.openadsdk.core.fzd.QlQ()) {
            return true;
        }
        com.bytedance.sdk.component.utils.AC.tU("You must use method '" + str + "' after initialization, please check.");
        return false;
    }

    public static Intent Ry(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static int BOt(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th2.getMessage());
            return -1;
        }
    }

    public static boolean LbE(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        return vvVar != null && vvVar.HVo() == 3 && vvVar.FQj() && (vvVar.qH() == 4 || vvVar.qH() == 5);
    }

    public static tU tU(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
        if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
            ActivityInfo activityInfo = queryIntentActivities.get(0).activityInfo;
            if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
                return new tU(new ComponentName(activityInfo.packageName, activityInfo.name), queryIntentActivities.size());
            }
            return new tU(null, queryIntentActivities.size());
        }
        return new tU(null, 0);
    }

    public static boolean zJ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.tU.Ry(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static long QlQ(Context context) {
        return com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("total_sdcard_storage", 0L).longValue();
    }

    public static boolean jC(Context context) {
        if (context != null) {
            return !(context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30);
        }
        throw new IllegalArgumentException("params context is null");
    }

    public static long jOT(Context context) {
        int i10;
        try {
            i10 = context.getApplicationInfo().minSdkVersion;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th2.getMessage());
            i10 = -1;
        }
        return i10;
    }

    public static String yN() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    public static void BOt(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.AC.tU("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.");
    }

    public static String QlQ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.FtF.LbE().qi();
        }
        return TextUtils.isEmpty(str) ? pjf() == 2 ? "https://log.sgsnssdk.com/service/2/app_log/" : "https://log-mva.isnssdk.com/service/2/app_log/" : !str.startsWith("http") ? AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX.concat(str) : str;
    }

    public static void yN(Context context) {
        try {
            AtomicInteger atomicInteger = LbE;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean isEnabled = accessibilityManager.isEnabled();
            boolean isTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (isEnabled && isTouchExplorationEnabled) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry().zJ();
                return;
            }
            atomicInteger.set(2);
        } catch (Exception unused) {
            LbE.set(2);
        }
    }

    public static boolean Ry(Context context, Intent intent) {
        return zJ(context, intent) > 0;
    }

    public static boolean jOT(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String ISU(Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", e10.toString());
            return "";
        }
    }

    public static int KN(Context context) {
        return com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("is_root", -1);
    }

    public static boolean Ry() {
        return (com.bytedance.sdk.openadsdk.core.kj.Ry() == null || com.bytedance.sdk.openadsdk.core.kj.Ry().LbE()) ? false : true;
    }

    public static void jC(final String str) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("reportMultiLog", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.utils.xD.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                if (!xD.zJ && com.bytedance.sdk.openadsdk.core.FtF.LbE().qH()) {
                    boolean unused = xD.zJ = true;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error", str);
                    return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("reportMultiLog").tU(jSONObject.toString());
                }
                return null;
            }
        });
    }

    public static String zJ() {
        if (!TextUtils.isEmpty(QlQ)) {
            return QlQ;
        }
        com.bytedance.sdk.openadsdk.multipro.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        String Ry2 = com.bytedance.sdk.openadsdk.core.QM.Ry("sdk_local_web_ua", (long) b.TWENTY_FOUR_HOURS_MILLIS);
        QlQ = Ry2;
        if (TextUtils.isEmpty(Ry2)) {
            ReentrantLock reentrantLock = KN;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(QlQ)) {
                            QlQ = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.FtF.Ry());
                        }
                        com.bytedance.sdk.openadsdk.core.QM.Ry("sdk_local_web_ua", QlQ);
                        reentrantLock.unlock();
                    } catch (Exception e10) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", "", e10);
                        return QlQ;
                    } catch (NoClassDefFoundError e11) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", "", e11);
                        return QlQ;
                    }
                }
            } finally {
                KN.unlock();
            }
        }
        return QlQ;
    }

    public static boolean KN(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null) {
            return null;
        }
        try {
            return zJ(vvVar.mKs());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean jC(int i10) {
        if (i10 <= 0) {
            return false;
        }
        return i10 >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i10;
    }

    public static String ISU(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static int Ry(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c10 = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c10 = 3;
                    break;
                }
                break;
            case 564365438:
                if (str.equals("cache_splash_ad")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 2;
            case 1:
                return 7;
            case 2:
            case 4:
                return 4;
            case 3:
                return 5;
            case 5:
                return 3;
            default:
                return 1;
        }
    }

    public static int tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null) {
            return -1;
        }
        int mKs = vvVar.mKs();
        int i10 = 1;
        if (mKs != 1) {
            if (mKs != 3) {
                if (mKs != 5) {
                    i10 = 7;
                    if (mKs != 7) {
                        return mKs != 8 ? -1 : 5;
                    }
                }
                return i10;
            }
            return 4;
        }
        return 2;
    }

    public static String Ry(Context context) {
        String tU2 = com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("total_memory", (String) null);
        if (tU2 == null || tU(tU2) <= 0) {
            tU2 = zJ("MemTotal");
            if (tU(tU2) <= 0) {
                tU2 = jC();
            }
            com.bytedance.sdk.openadsdk.core.zJ.Ry(context).Ry("total_memory", tU2);
        }
        return tU2;
    }

    public static String tU() {
        String tU2;
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        try {
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                tU2 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("sp_multi_ua_data", "android_system_ua", "unKnow");
            } else {
                tU2 = com.bytedance.sdk.openadsdk.core.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()).tU("android_system_ua", "unKnow");
            }
        } catch (Exception unused) {
        }
        if (tU2 == null || "unKnow".equals(tU2)) {
            FutureTask futureTask = new FutureTask(new Ry(2));
            tU.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
            com.bytedance.sdk.component.utils.AC.Ry("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
            return str;
        }
        return tU2;
    }

    public static String Ry(String str, boolean z10) {
        String str2;
        String kV = com.bytedance.sdk.openadsdk.core.FtF.LbE().kV();
        if (TextUtils.isEmpty(kV)) {
            int pjf = pjf();
            if (pjf == 1) {
                str2 = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + "pangolin16.sgsnssdk.com" + str;
            } else if (pjf == 2) {
                str2 = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + "pangolin16.sgsnssdk.com" + str;
            } else {
                str2 = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + "pangolin16.isnssdk.com" + str;
            }
            if (!z10) {
                return kV.Ry(str2);
            }
            return yN(str2);
        }
        String str3 = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + kV + str;
        if (kV.Ry() && !z10) {
            str3 = kV.Ry(str3);
        }
        return z10 ? yN(str3) : str3;
    }

    public static long tU(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String zJ(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String readLine;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th.getMessage());
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            return null;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                        }
                    }
                } while (!readLine.contains(str));
                if (readLine == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused4) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused5) {
                    }
                    return null;
                }
                String str2 = readLine.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused6) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused7) {
                }
                return str2;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static String tU(Context context) {
        return com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("total_memory", "0");
    }

    public static JSONObject Ry(boolean z10, com.bytedance.sdk.openadsdk.core.model.vv vvVar, long j10, long j11, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("creative_id", vvVar.FKK());
            jSONObject.put("load_time", j10);
            c4.b Jl = vvVar.Jl();
            if (Jl != null) {
                jSONObject.put("video_size", Jl.p());
                jSONObject.put("video_resolution", Jl.n());
            }
            if (!z10) {
                jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, j11);
                if (TextUtils.isEmpty(str)) {
                    str = "unknown";
                }
                jSONObject.put("error_message", str);
            }
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", "getVideoDownload json error", e10);
        }
        return jSONObject;
    }

    public static long zJ(Context context) {
        return com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("total_internal_storage", 0L).longValue();
    }

    public static JSONObject Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, long j10, a aVar) {
        if (vvVar == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("creative_id", vvVar.FKK());
            jSONObject.put("buffers_time", j10);
            c4.b Jl = vvVar.Jl();
            if (Jl != null) {
                jSONObject.put("video_size", Jl.p());
                jSONObject.put("video_resolution", Jl.n());
            }
            Ry(jSONObject, aVar);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", "getVideoAction json error", e10);
        }
        return jSONObject;
    }

    public static boolean zJ(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null) {
            return true;
        }
        int tU2 = com.bytedance.sdk.openadsdk.core.FtF.LbE().tU(vvVar.UMT());
        int zJ2 = com.bytedance.sdk.component.utils.kj.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        if (tU2 != 1) {
            if (tU2 == 2) {
                return QlQ(zJ2) || LbE(zJ2) || KN(zJ2);
            } else if (tU2 != 3) {
                return tU2 != 5 || LbE(zJ2) || KN(zJ2);
            } else {
                return false;
            }
        }
        return LbE(zJ2);
    }

    private static void Ry(JSONObject jSONObject, a aVar) {
        if (jSONObject.has("video_resolution") || aVar == null) {
            return;
        }
        try {
            jSONObject.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(aVar.LbE()), Integer.valueOf(aVar.QlQ())));
        } catch (Throwable unused) {
        }
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str) {
        if (vvVar != null) {
            try {
                String rn2 = vvVar.rn();
                if (TextUtils.isEmpty(rn2) && vvVar.akK() != null && vvVar.akK().zJ() == 1 && !TextUtils.isEmpty(vvVar.akK().tU())) {
                    rn2 = vvVar.akK().tU();
                }
                String str2 = rn2;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.kV.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), str2, vvVar, Ry(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static void Ry(String str, String str2, Context context) {
        int i10;
        if (TextUtils.isEmpty(str2) || !QM(context)) {
            return;
        }
        int length = str2.length();
        int i11 = 1;
        if (length % 3572 == 0) {
            i10 = length / 3572;
        } else {
            i10 = (length / 3572) + 1;
        }
        int i12 = 3572;
        int i13 = 0;
        while (i11 <= i10) {
            if (i12 < length) {
                Log.d(str, i10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i11 + ":" + str2.substring(i13, i12));
                i11++;
                i13 = i12;
                i12 += 3572;
            } else {
                Log.d(str, i10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + i11 + ":" + str2.substring(i13));
                return;
            }
        }
    }

    public static void Ry(StringBuilder sb2, String str, String str2) {
        int indexOf;
        if (sb2 == null || TextUtils.isEmpty(str) || (indexOf = sb2.indexOf(str)) <= 0) {
            return;
        }
        sb2.replace(indexOf, str.length() + indexOf, str2);
    }

    public static com.bytedance.sdk.openadsdk.common.LbE Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, com.bytedance.sdk.component.QM.LbE lbE, Context context, String str) {
        int qH = vvVar.qH();
        if (vvVar.FQj() && (qH == 1 || qH == 3)) {
            lbE.Ry(true, (View) new com.bytedance.sdk.openadsdk.common.zJ(context));
            return new com.bytedance.sdk.openadsdk.common.LbE(vvVar, lbE, str, false);
        }
        return null;
    }

    public static void Ry(JSONObject jSONObject) {
        int intValue;
        try {
            Pair<String, Long> LbE2 = com.bytedance.sdk.openadsdk.core.QM.LbE("oem_store");
            int i10 = -1;
            if (LbE2 != null && ((intValue = Integer.valueOf((String) LbE2.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) LbE2.second).longValue() < com.bytedance.sdk.openadsdk.ri.Ry.Ry("oem_store_state_time", 259200000))) {
                i10 = intValue;
            }
            jSONObject.put("oem_store", i10);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th2.getMessage());
        }
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, com.bytedance.sdk.component.QM.LbE lbE) {
        Ry(vvVar, lbE, false);
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, com.bytedance.sdk.component.QM.LbE lbE, boolean z10) {
        com.bytedance.sdk.openadsdk.core.model.QlQ AC2;
        ArrayList arrayList;
        if (vvVar == null || lbE == null) {
            return;
        }
        int qH = vvVar.qH();
        if (vvVar.FQj()) {
            if ((qH == 2 || qH == 3 || qH == 5) && (AC2 = vvVar.AC()) != null) {
                List<Integer> KN2 = AC2.KN();
                ArrayList arrayList2 = new ArrayList();
                if (z10) {
                    for (int i10 = 0; i10 < KN2.size(); i10++) {
                        arrayList2.add(Integer.valueOf(KN2.get(i10).intValue() - 1));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = KN2;
                }
                lbE.Ry(true, AC2.LbE(), AC2.QlQ(), arrayList, AC2.ISU(), AC2.zJ());
            }
        }
    }

    public static int Ry(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            int size = copyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < size; i10++) {
                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i10);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.ToolUtils", th2.toString());
            return -1;
        }
    }

    public static JSONObject Ry(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
