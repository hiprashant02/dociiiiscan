package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxUser;
import com.ironsource.b9;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
/* loaded from: classes4.dex */
public class ee implements Runnable {
    public static final String M = "sdkVersion";
    public static final String N = "AdvIdOptOutReason";
    private static final int O = 15;
    private static final int P = 840;
    private static final int Q = -720;
    private Context K;

    /* renamed from: a  reason: collision with root package name */
    private final String f24117a = getClass().getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final String f24118b = "bundleId";

    /* renamed from: c  reason: collision with root package name */
    private final String f24119c = "advertisingId";

    /* renamed from: d  reason: collision with root package name */
    private final String f24120d = b9.i.M;

    /* renamed from: e  reason: collision with root package name */
    private final String f24121e = "appKey";

    /* renamed from: f  reason: collision with root package name */
    private final String f24122f = "deviceOS";

    /* renamed from: g  reason: collision with root package name */
    private final String f24123g = "osVersion";

    /* renamed from: h  reason: collision with root package name */
    private final String f24124h = b9.i.f23697t;

    /* renamed from: i  reason: collision with root package name */
    private final String f24125i = b9.i.f23698u;

    /* renamed from: j  reason: collision with root package name */
    private final String f24126j = BoxUser.FIELD_LANGUAGE;

    /* renamed from: k  reason: collision with root package name */
    private final String f24127k = b9.i.f23680k;

    /* renamed from: l  reason: collision with root package name */
    private final String f24128l = b9.i.f23682l;

    /* renamed from: m  reason: collision with root package name */
    private final String f24129m = b9.i.f23694r;

    /* renamed from: n  reason: collision with root package name */
    private final String f24130n = "externalFreeMemory";

    /* renamed from: o  reason: collision with root package name */
    private final String f24131o = "internalFreeMemory";

    /* renamed from: p  reason: collision with root package name */
    private final String f24132p = "battery";

    /* renamed from: q  reason: collision with root package name */
    private final String f24133q = "gmtMinutesOffset";

    /* renamed from: r  reason: collision with root package name */
    private final String f24134r = b9.i.W;

    /* renamed from: s  reason: collision with root package name */
    private final String f24135s = "sessionId";

    /* renamed from: t  reason: collision with root package name */
    private final String f24136t = "pluginType";

    /* renamed from: u  reason: collision with root package name */
    private final String f24137u = "pluginVersion";

    /* renamed from: v  reason: collision with root package name */
    private final String f24138v = "plugin_fw_v";

    /* renamed from: w  reason: collision with root package name */
    private final String f24139w = "jb";

    /* renamed from: x  reason: collision with root package name */
    private final String f24140x = "advertisingIdType";

    /* renamed from: y  reason: collision with root package name */
    private final String f24141y = ge.X0;

    /* renamed from: z  reason: collision with root package name */
    private final String f24142z = "firstSession";
    private final String A = "mcc";
    private final String B = "mnc";
    private final String C = "icc";
    private final String D = "tz";
    private final String E = ge.K0;
    private final String F = "userLat";
    private final String G = "publisherAPI";
    private final String H = "missingDependencies";
    private final String I = "missingManifest";
    private final String J = "other";
    private final of L = nm.S().f();

    private ee() {
    }

    private String a(String str) {
        return TextUtils.isEmpty(str) ? "missingDependencies" : !xa.f28366a.b() ? "publisherAPI" : !this.L.v(this.K) ? "missingManifest" : Boolean.parseBoolean(str) ? "userLat" : "other";
    }

    private String b() {
        try {
            String str = Build.VERSION.RELEASE;
            int i10 = Build.VERSION.SDK_INT;
            return "" + i10 + "(" + str + ")";
        } catch (Exception e10) {
            o9.d().a(e10);
            return "";
        }
    }

    private String c() {
        return com.ironsource.mediationsdk.p.m().n();
    }

    private int d() {
        int i10;
        try {
            Intent registerReceiver = this.K.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i11 = 0;
            if (registerReceiver != null) {
                i10 = registerReceiver.getIntExtra("level", -1);
            } else {
                i10 = 0;
            }
            if (registerReceiver != null) {
                i11 = registerReceiver.getIntExtra("scale", -1);
            }
            if (i10 == -1 || i11 == -1) {
                return -1;
            }
            return (int) ((i10 / i11) * 100.0f);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f24117a + ":getBatteryLevel()", e10);
            return -1;
        }
    }

    private String e() {
        try {
            return this.K.getPackageName();
        } catch (Exception e10) {
            o9.d().a(e10);
            return "";
        }
    }

    private String f() {
        try {
            return Build.MODEL;
        } catch (Exception e10) {
            o9.d().a(e10);
            return "";
        }
    }

    private String g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception e10) {
            o9.d().a(e10);
            return "";
        }
    }

    private String h() {
        return "Android";
    }

    private long i() {
        if (s()) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1048576;
        }
        return -1L;
    }

    private int j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round(((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / 1000) / 60) / 15) * 15;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            logger.logException(ironSourceTag, this.f24117a + ":getGmtMinutesOffset()", e10);
            return 0;
        }
    }

    private long k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1048576;
        } catch (Exception e10) {
            o9.d().a(e10);
            return -1L;
        }
    }

    private String l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e10) {
            o9.d().a(e10);
            return "";
        }
    }

    private String m() {
        return com.ironsource.mediationsdk.p.m().q();
    }

    private String n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.K.getSystemService(BoxUser.FIELD_PHONE);
            if (telephonyManager == null) {
                return "";
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            if (networkOperatorName.equals("")) {
                return "";
            }
            return networkOperatorName;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            logger.logException(ironSourceTag, this.f24117a + ":getMobileCarrier()", e10);
            return "";
        }
    }

    private String o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e10);
            return "";
        }
    }

    private String p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e10);
            return "";
        }
    }

    private String q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e10);
            return "";
        }
    }

    private String r() {
        return IronSourceUtils.getSDKVersion();
    }

    private boolean s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e10) {
            o9.d().a(e10);
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            de.a().a(a());
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            logger.logException(ironSourceTag, "Thread name = " + getClass().getSimpleName(), e10);
        }
    }

    public ee(Context context) {
        this.K = context.getApplicationContext();
    }

    private Map<String, Object> a() {
        boolean z10;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("sessionId", IronSourceUtils.getSessionId());
        String e10 = e();
        if (!TextUtils.isEmpty(e10)) {
            hashMap.put("bundleId", e10);
            String b10 = c4.b(this.K, e10);
            if (!TextUtils.isEmpty(b10)) {
                hashMap.put(b9.i.W, b10);
            }
        }
        hashMap.put("appKey", c());
        String p10 = this.L.p(this.K);
        String a10 = this.L.a(this.K);
        boolean z11 = false;
        if (TextUtils.isEmpty(p10)) {
            p10 = this.L.M(this.K);
            z10 = true;
            str = !TextUtils.isEmpty(p10) ? IronSourceConstants.TYPE_UUID : "";
        } else {
            str = IronSourceConstants.TYPE_GAID;
            z10 = false;
        }
        if (!TextUtils.isEmpty(p10)) {
            hashMap.put("advertisingId", p10);
            hashMap.put("advertisingIdType", str);
        }
        if (!TextUtils.isEmpty(a10)) {
            z11 = Boolean.parseBoolean(a10);
            hashMap.put(b9.i.M, Boolean.valueOf(z11));
        }
        if (z10 || z11) {
            hashMap.put(N, a(a10));
        }
        hashMap.put("deviceOS", h());
        if (!TextUtils.isEmpty(b())) {
            hashMap.put("osVersion", b());
        }
        String connectionType = IronSourceUtils.getConnectionType(this.K);
        if (!TextUtils.isEmpty(connectionType)) {
            hashMap.put(b9.i.f23697t, connectionType);
        }
        String d10 = y8.d(this.K);
        if (!TextUtils.isEmpty(d10)) {
            hashMap.put(b9.i.f23698u, d10);
        }
        hashMap.put("sdkVersion", r());
        String l10 = l();
        if (!TextUtils.isEmpty(l10)) {
            hashMap.put(BoxUser.FIELD_LANGUAGE, l10);
        }
        String g10 = g();
        if (!TextUtils.isEmpty(g10)) {
            hashMap.put(b9.i.f23680k, g10);
        }
        String f10 = f();
        if (!TextUtils.isEmpty(f10)) {
            hashMap.put(b9.i.f23682l, f10);
        }
        String n10 = n();
        if (!TextUtils.isEmpty(n10)) {
            hashMap.put(b9.i.f23694r, n10);
        }
        hashMap.put("internalFreeMemory", Long.valueOf(k()));
        hashMap.put("externalFreeMemory", Long.valueOf(i()));
        hashMap.put("battery", Integer.valueOf(d()));
        int j10 = j();
        if (a(j10)) {
            hashMap.put("gmtMinutesOffset", Integer.valueOf(j10));
        }
        String p11 = p();
        if (!TextUtils.isEmpty(p11)) {
            hashMap.put("pluginType", p11);
        }
        String q10 = q();
        if (!TextUtils.isEmpty(q10)) {
            hashMap.put("pluginVersion", q10);
        }
        String o10 = o();
        if (!TextUtils.isEmpty(o10)) {
            hashMap.put("plugin_fw_v", o10);
        }
        String valueOf = String.valueOf(this.L.f());
        if (!TextUtils.isEmpty(valueOf)) {
            hashMap.put("jb", valueOf);
        }
        String m10 = m();
        if (!TextUtils.isEmpty(m10)) {
            hashMap.put(ge.X0, m10);
        }
        String valueOf2 = String.valueOf(IronSourceUtils.getFirstSession(this.K));
        if (!TextUtils.isEmpty(valueOf2)) {
            hashMap.put("firstSession", valueOf2);
        }
        String t10 = this.L.t(this.K);
        if (!TextUtils.isEmpty(t10)) {
            hashMap.put(ge.K0, t10);
        }
        hashMap.put("mcc", Integer.valueOf(x8.b(this.K)));
        hashMap.put("mnc", Integer.valueOf(x8.c(this.K)));
        String n11 = this.L.n(this.K);
        if (!TextUtils.isEmpty(n11)) {
            hashMap.put("icc", n11);
        }
        String b11 = this.L.b();
        if (!TextUtils.isEmpty(b11)) {
            hashMap.put("tz", b11);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + hashMap);
        return hashMap;
    }

    private boolean a(int i10) {
        return i10 <= P && i10 >= Q && i10 % 15 == 0;
    }
}
