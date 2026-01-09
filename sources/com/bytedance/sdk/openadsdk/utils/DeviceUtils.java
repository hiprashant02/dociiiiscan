package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import com.bytedance.sdk.openadsdk.utils.QlQ;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.ironsource.ge;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class DeviceUtils {
    private static int AC = 0;
    private static int BOt = 0;
    private static int QM = 0;
    public static String Ry = "";
    private static int jC;
    private static int jOT;
    private static int yN;
    private static volatile long tU = System.currentTimeMillis();
    private static volatile boolean zJ = false;
    private static volatile boolean LbE = false;
    private static volatile boolean QlQ = false;
    private static volatile boolean KN = true;
    private static long ISU = 0;
    private static AtomicBoolean fzd = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.AC.ISU> Ry = new CopyOnWriteArrayList<>();

        /* JADX INFO: Access modifiers changed from: private */
        public static void tU(Context context) {
            if (!DeviceUtils.LbE && context != null) {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                    intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                    context.registerReceiver(new AudioInfoReceiver(), intentFilter, null, com.bytedance.sdk.component.utils.ISU.Ry());
                    boolean unused = DeviceUtils.LbE = true;
                } catch (Throwable unused2) {
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                    if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                        int unused = DeviceUtils.BOt = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                        if (!Ry.isEmpty()) {
                            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.AudioInfoReceiver.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Iterator<com.bytedance.sdk.openadsdk.AC.ISU> it2 = AudioInfoReceiver.Ry.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().Ry(DeviceUtils.BOt);
                                    }
                                }
                            });
                        }
                        if (DeviceUtils.QM != 0) {
                            int unused2 = DeviceUtils.jOT = (int) ((DeviceUtils.BOt / DeviceUtils.QM) * 100.0d);
                        }
                    }
                } else if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                    int unused3 = DeviceUtils.AC = intent.getIntExtra("state", 0);
                }
            } catch (Exception unused4) {
            }
        }

        public static void Ry(com.bytedance.sdk.openadsdk.AC.ISU isu) {
            if (isu != null) {
                CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.AC.ISU> copyOnWriteArrayList = Ry;
                if (copyOnWriteArrayList.contains(isu)) {
                    return;
                }
                copyOnWriteArrayList.add(isu);
            }
        }

        public static void tU(com.bytedance.sdk.openadsdk.AC.ISU isu) {
            if (isu == null) {
                return;
            }
            Ry.remove(isu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry extends BroadcastReceiver {
        private Ry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void tU(Context context) {
            int i10 = Build.VERSION.SDK_INT;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (i10 >= 33) {
                    context.registerReceiver(new Ry(), intentFilter, 2);
                } else {
                    context.registerReceiver(new Ry(), intentFilter);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && context != null) {
                if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                    DeviceUtils.vv(context);
                } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                    int i10 = 0;
                    if (intent.getIntExtra("state", 0) == 1) {
                        i10 = 1;
                    }
                    int unused = DeviceUtils.yN = i10;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class tU extends BroadcastReceiver {
        tU() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceUtils.KN = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceUtils.KN = false;
            } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceUtils.tU = System.currentTimeMillis();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class zJ extends com.bytedance.sdk.component.jC.jC {
        public zJ() {
            super("gaid_task");
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.core.FtF.Ry());
                if (advertisingIdInfo != null) {
                    boolean isLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                    if (isLimitAdTrackingEnabled) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    DeviceUtils.tU(advertisingIdInfo, isLimitAdTrackingEnabled);
                } else {
                    i10 = -1;
                }
                if (i10 != -1) {
                    com.bytedance.sdk.openadsdk.core.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()).Ry("limit_ad_track", i10);
                }
            } catch (IOException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e10);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.DeviceUtils", th2.getMessage());
            }
        }
    }

    private static void ACI(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            QM = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            BOt = streamVolume;
            jOT = (int) ((streamVolume / QM) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    @JProtect
    public static void BOt() {
        qi.Ry((com.bytedance.sdk.component.jC.jC) new zJ());
        com.bytedance.sdk.openadsdk.core.settings.pjf.Ry(new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.kj.Ry
            public void Ry() {
                qi.Ry((com.bytedance.sdk.component.jC.jC) new zJ());
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.kj.Ry
            public void tU() {
                qi.Ry((com.bytedance.sdk.component.jC.jC) new zJ());
            }
        });
        Context Ry2 = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        if (Ry2 != null) {
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("cpu_count", jC.Ry());
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("cpu_max_frequency", jC.Ry(jC.Ry()));
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("cpu_min_frequency", jC.tU(jC.Ry()));
            String QM2 = xD.QM();
            if (QM2 != null) {
                com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("total_memory", QM2);
            }
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("total_internal_storage", xD.BOt());
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("free_internal_storage", com.bytedance.sdk.component.utils.yN.Ry());
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("total_sdcard_storage", xD.jOT());
            com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("is_root", xD.AC() ? 1 : 0);
            if (TextUtils.isEmpty(QM(Ry2))) {
                try {
                    Class.forName("com.unity3d.player.UnityPlayer");
                    Ry = "unity";
                } catch (ClassNotFoundException unused) {
                    Ry = "native";
                }
                com.bytedance.sdk.openadsdk.core.zJ.Ry(Ry2).Ry("framework_name", Ry);
            }
            jOT();
            ACI(Ry2);
            yN = ri(Ry2);
            KN.Ry(Ry2);
        }
    }

    private static int FtF(Context context) {
        return yN;
    }

    public static int ISU(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int KN() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.FtF.Ry().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    public static int QM() {
        return QM;
    }

    public static JSONObject QlQ(Context context) {
        return Ry(context, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (android.provider.Settings.System.getInt(r4.getContentResolver(), "SmartModeStatus") == 4) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int eJ(android.content.Context r4) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "XIAOMI"
            boolean r1 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L33
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1c
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "POWER_SAVE_MODE_OPEN"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L33
            if (r4 != r2) goto L19
            goto L1a
        L19:
            r2 = r3
        L1a:
            r3 = r2
            goto L32
        L1c:
            java.lang.String r1 = "HUAWEI"
            boolean r0 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L32
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "SmartModeStatus"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L33
            r0 = 4
            if (r4 != r0) goto L19
            goto L1a
        L32:
            return r3
        L33:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.DeviceUtils.eJ(android.content.Context):int");
    }

    public static int jC(Context context) {
        return jC;
    }

    public static void jOT() {
        try {
            int ringerMode = ((AudioManager) com.bytedance.sdk.openadsdk.core.FtF.Ry().getSystemService("audio")).getRingerMode();
            if (ringerMode == 2) {
                jC = 1;
            } else if (ringerMode == 1) {
                jC = 2;
            } else {
                jC = 0;
            }
        } catch (Throwable unused) {
        }
    }

    private static int kj(Context context) {
        return AC;
    }

    private static void kp(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver(null) { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.3
            @Override // android.database.ContentObserver
            public void onChange(boolean z10) {
                super.onChange(z10);
                DeviceUtils.vv(applicationContext);
            }
        });
    }

    private static float pjf(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ri(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("HUAWEI")) {
                if (!((PowerManager) context.getSystemService("power")).isPowerSaveMode()) {
                    return 0;
                }
                return 1;
            }
            return eJ(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void vv(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        qi.tU(new com.bytedance.sdk.component.jC.jC("DeviceUtils_get_low_power_mode") { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.2
            @Override // java.lang.Runnable
            public void run() {
                int unused = DeviceUtils.yN = DeviceUtils.ri(applicationContext);
            }
        });
    }

    public static int ISU() {
        return BOt;
    }

    public static int LbE(Context context) {
        if (zJ(context)) {
            return 3;
        }
        return tU(context) ? 2 : 1;
    }

    public static String QM(Context context) {
        if (TextUtils.isEmpty(Ry)) {
            Ry = com.bytedance.sdk.openadsdk.core.zJ.Ry(context).tU("framework_name", "");
        }
        return Ry;
    }

    public static float QlQ() {
        int i10 = -1;
        try {
            Context Ry2 = com.bytedance.sdk.openadsdk.core.FtF.Ry();
            if (Ry2 != null) {
                i10 = Settings.System.getInt(Ry2.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.DeviceUtils", th2.getMessage());
        }
        if (i10 < 0) {
            return -1.0f;
        }
        return Math.round((i10 / 255.0f) * 10.0f) / 10.0f;
    }

    private static int fzd(Context context) {
        int i10;
        try {
            i10 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } catch (Throwable unused) {
        }
        if (i10 == 32) {
            return 1;
        }
        return i10 == 16 ? 0 : -1;
    }

    public static int jC() {
        return jOT;
    }

    public static boolean zJ(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int KN(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.DeviceUtils", th2.getMessage());
            return -1;
        }
    }

    @JProtect
    public static boolean tU() {
        if (SystemClock.elapsedRealtime() - ISU >= 20000) {
            ISU = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) com.bytedance.sdk.openadsdk.core.FtF.Ry().getSystemService("power");
                if (powerManager != null) {
                    KN = powerManager.isInteractive();
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.DeviceUtils", th2.getMessage());
            }
        }
        return KN;
    }

    public static int zJ() {
        return com.bytedance.sdk.openadsdk.core.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()).tU("limit_ad_track", -1);
    }

    public static String LbE() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static void Ry(Context context) {
        if (zJ) {
            return;
        }
        try {
            tU tUVar = new tU();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.getApplicationContext().registerReceiver(tUVar, intentFilter);
            zJ = true;
        } catch (Throwable unused) {
        }
    }

    public static void jOT(Context context) {
        Context applicationContext;
        if (QlQ || context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                Ry.tU(applicationContext);
            } else {
                kp(applicationContext);
            }
            QlQ = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean tU(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void tU(JSONObject jSONObject) {
        jSONObject.put(ge.B, Build.MODEL);
        if (com.bytedance.sdk.openadsdk.core.FtF.LbE().bi(ge.S0)) {
            jSONObject.put(ge.S0, com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
        }
    }

    public static long Ry() {
        return tU;
    }

    private static void Ry(JSONObject jSONObject) {
        tU(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(AdvertisingIdClient.Info info, boolean z10) {
        if (z10 || !com.bytedance.sdk.openadsdk.core.FtF.LbE().bi(ge.S0)) {
            return;
        }
        String id2 = info.getId();
        String tU2 = com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU();
        if (!TextUtils.isEmpty(id2)) {
            com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().Ry(id2);
            com.bytedance.sdk.openadsdk.core.QM.zJ.Ry(id2);
        }
        if (tU2.equals(id2)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.AC.Ry();
    }

    @JProtect
    public static JSONObject Ry(Context context, boolean z10) {
        String tU2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", KN(context));
            Ry(jSONObject);
            jSONObject.put("type", LbE(context));
            jSONObject.put(ge.E, 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", xD.AC(context));
            jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.LbE.zJ());
            jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.LbE.tU());
            jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.LbE.LbE());
            jSONObject.put("screen_width", uV.zJ(context));
            jSONObject.put("screen_height", uV.LbE(context));
            jSONObject.put("sec_did", com.bytedance.sdk.openadsdk.core.QM.zJ.KN());
            com.bytedance.sdk.openadsdk.core.settings.KN LbE2 = com.bytedance.sdk.openadsdk.core.FtF.LbE();
            if (LbE2.bi("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.AC.zJ(context));
            jSONObject.put("rom_version", Gn.Ry());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.AC.tU(context));
            jSONObject.put(BoxUser.FIELD_TIMEZONE, xD.ACI());
            jSONObject.put(BoxUser.FIELD_LANGUAGE, com.bytedance.sdk.openadsdk.core.AC.tU());
            jSONObject.put("carrier_name", VgX.Ry());
            if (z10) {
                tU2 = xD.Ry(context);
            } else {
                tU2 = xD.tU(context);
            }
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(tU2) * RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE));
            jSONObject.put("locale_language", LbE());
            jSONObject.put("screen_bright", Math.ceil(QlQ() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", tU() ? 0 : 1);
            jSONObject.put("cpu_num", jC.Ry(context));
            jSONObject.put("cpu_max_freq", jC.tU(context));
            jSONObject.put("cpu_min_freq", jC.zJ(context));
            QlQ.Ry Ry2 = QlQ.Ry();
            jSONObject.put("battery_remaining_pct", (int) Ry2.tU);
            jSONObject.put("is_charging", Ry2.Ry);
            jSONObject.put("total_space", String.valueOf(xD.zJ(context)));
            jSONObject.put("free_space_in", String.valueOf(xD.LbE(context)));
            jSONObject.put("sdcard_size", String.valueOf(xD.QlQ(context)));
            jSONObject.put("rooted", xD.KN(context));
            jSONObject.put("enable_assisted_clicking", KN());
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.vv.Ry(context, "tt_choose_language"));
            jSONObject.put("airplane", ISU(context));
            jSONObject.put("darkmode", fzd(context));
            jSONObject.put("headset", kj(context));
            jSONObject.put("ringmute", jC(context));
            jSONObject.put("screenscale", pjf(context));
            jSONObject.put("volume", jC());
            jSONObject.put("low_power_mode", FtF(context));
            if (z10) {
                KN.Ry(jSONObject, context);
            }
            if (LbE2.bi("mnc")) {
                jSONObject.put("mnc", VgX.zJ());
            }
            if (LbE2.bi("mcc")) {
                jSONObject.put("mcc", VgX.tU());
            }
            jSONObject.put("act", com.bytedance.sdk.openadsdk.core.act.Ry.tU(context));
            jSONObject.put("act_event", com.bytedance.sdk.openadsdk.core.act.Ry.Ry());
            String zJ2 = com.bytedance.sdk.openadsdk.core.QM.zJ.zJ();
            com.bytedance.sdk.openadsdk.core.QM.zJ.LbE();
            if (!TextUtils.isEmpty(zJ2)) {
                jSONObject.put("sof_chara", zJ2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void BOt(Context context) {
        AudioInfoReceiver.tU(context);
    }
}
