package com.ironsource;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.box.androidsdk.content.models.BoxUser;
import com.facebook.spectrum.image.ImageSize;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.tasks.OnSuccessListener;
import com.ironsource.b9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.IronSourceSharedPreferencesUtilities;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.of;
import com.ironsource.q9;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
/* loaded from: classes4.dex */
public class ab implements of, of.a {
    private static final String A = "browser_user_agent";
    private static final String B = "browser_user_agent_time";
    private static final String C = "IABTCF_gdprApplies";
    private static final String D = "IABTCF_TCString";
    private static final String E = "IABTCF_AddtlConsent";

    /* renamed from: j  reason: collision with root package name */
    private static final String f23278j = "android";

    /* renamed from: k  reason: collision with root package name */
    private static final String f23279k = "com.google.android.gms.permission.AD_ID";

    /* renamed from: l  reason: collision with root package name */
    private static final String f23280l = "com.google.android.gms.ads.identifier.AdvertisingIdClient";

    /* renamed from: m  reason: collision with root package name */
    private static final String f23281m = "com.google.android.gms.appset.AppSet";

    /* renamed from: n  reason: collision with root package name */
    private static final String f23282n = "com.google.android.gms.tasks.OnSuccessListener";

    /* renamed from: o  reason: collision with root package name */
    private static final String f23283o = "getAdvertisingIdInfo";

    /* renamed from: p  reason: collision with root package name */
    private static final String f23284p = "getClient";

    /* renamed from: q  reason: collision with root package name */
    private static final String f23285q = "getAppSetIdInfo";

    /* renamed from: r  reason: collision with root package name */
    private static final String f23286r = "addOnSuccessListener";

    /* renamed from: s  reason: collision with root package name */
    private static final String f23287s = "getId";

    /* renamed from: t  reason: collision with root package name */
    private static final String f23288t = "isLimitAdTrackingEnabled";

    /* renamed from: u  reason: collision with root package name */
    private static final String f23289u = "Mediation_Shared_Preferences";

    /* renamed from: v  reason: collision with root package name */
    private static final String f23290v = "supersonic_shared_preferen";

    /* renamed from: w  reason: collision with root package name */
    private static final String f23291w = "cachedUUID";

    /* renamed from: x  reason: collision with root package name */
    private static final String f23292x = "auid";

    /* renamed from: y  reason: collision with root package name */
    private static final String f23293y = "unityads-installinfo";

    /* renamed from: z  reason: collision with root package name */
    private static final String f23294z = "unityads-idfi";

    /* renamed from: b  reason: collision with root package name */
    private String f23295b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f23296c = null;

    /* renamed from: d  reason: collision with root package name */
    private String f23297d = null;

    /* renamed from: e  reason: collision with root package name */
    private String f23298e = "";

    /* renamed from: f  reason: collision with root package name */
    private boolean f23299f = false;

    /* renamed from: g  reason: collision with root package name */
    private String f23300g = "";

    /* renamed from: h  reason: collision with root package name */
    private volatile String f23301h;

    /* renamed from: i  reason: collision with root package name */
    private volatile String f23302i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements InvocationHandler {
        a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && (obj2 = objArr[0]) != null) {
                        String obj3 = obj2.getClass().getMethod(ab.f23287s, new Class[0]).invoke(objArr[0], new Object[0]).toString();
                        if (!TextUtils.isEmpty(obj3)) {
                            ab.this.f23300g = obj3;
                            return null;
                        }
                        return null;
                    }
                    return null;
                } catch (Exception e10) {
                    o9.d().a(e10);
                    return null;
                }
            }
            return null;
        }
    }

    private String O(Context context) {
        Object Q = Q(context);
        return Q.getClass().getMethod(f23287s, new Class[0]).invoke(Q, new Object[0]).toString();
    }

    private void P(Context context) {
        Object invoke = AppSet.class.getMethod(f23284p, Context.class).invoke(AppSet.class, context);
        Object invoke2 = invoke.getClass().getMethod(f23285q, new Class[0]).invoke(invoke, new Object[0]);
        invoke2.getClass().getMethod(f23286r, OnSuccessListener.class).invoke(invoke2, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{OnSuccessListener.class}, new a()));
    }

    private Object Q(Context context) {
        return AdvertisingIdClient.class.getMethod(f23283o, Context.class).invoke(AdvertisingIdClient.class, context);
    }

    private String R(Context context) {
        Object Q = Q(context);
        return String.valueOf(((Boolean) Q.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(Q, new Object[0])).booleanValue());
    }

    private String S(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f23289u, A, "");
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return "";
        }
    }

    private long T(Context context) {
        try {
            return Long.parseLong(IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f23289u, B, String.valueOf(-1L)));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return -1L;
        }
    }

    @Override // com.ironsource.of
    public int A(Context context) {
        int L = L(context);
        int H = H(context);
        if (((L == 0 || L == 2) && H == 2) || ((L == 1 || L == 3) && H == 1)) {
            return 2;
        }
        return 1;
    }

    @Override // com.ironsource.of
    public int B(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getIntFromDefaultSharedPrefs(context, C, -1);
        } catch (Exception e10) {
            o9.d().a(e10);
            return -1;
        }
    }

    @Override // com.ironsource.of
    public int C(Context context) {
        if (context == null) {
            return -1;
        }
        return Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
    }

    @Override // com.ironsource.of
    public String D(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, D, null);
        } catch (Exception e10) {
            o9.d().a(e10);
            return null;
        }
    }

    @Override // com.ironsource.of
    public boolean E(Context context) {
        if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) == 1) {
            return false;
        }
        return true;
    }

    @Override // com.ironsource.of
    public String F(Context context) {
        return Locale.getDefault().toString();
    }

    @Override // com.ironsource.of
    public String G(Context context) {
        if (xa.f28366a.c()) {
            try {
                P(context);
                if (!TextUtils.isEmpty(this.f23300g)) {
                    return this.f23300g;
                }
            } catch (Exception e10) {
                o9.d().a(e10);
            }
        }
        return "";
    }

    @Override // com.ironsource.of
    public int H(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    @Override // com.ironsource.of
    public String I(Context context) {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    @Override // com.ironsource.of
    public boolean J(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i10 = -1;
        if (registerReceiver != null) {
            i10 = registerReceiver.getIntExtra("status", -1);
        }
        if (i10 != 2 && i10 != 5) {
            return false;
        }
        return true;
    }

    @Override // com.ironsource.of
    public String K(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, E, null);
        } catch (Exception e10) {
            o9.d().a(e10);
            return null;
        }
    }

    @Override // com.ironsource.of
    public int L(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    @Override // com.ironsource.of
    public synchronized String M(Context context) {
        if (!TextUtils.isEmpty(this.f23295b)) {
            return this.f23295b;
        }
        if (IronSourceSharedPreferencesUtilities.getBooleanFromSharedPrefs(context, f23289u, of.f26513a, true)) {
            String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f23289u, f23291w, "");
            if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                String uuid = UUID.randomUUID().toString();
                this.f23295b = uuid;
                IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f23289u, f23291w, uuid);
            } else {
                this.f23295b = stringFromSharedPrefs;
            }
        }
        return this.f23295b;
    }

    @Override // com.ironsource.of
    public int N(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getRequestedOrientation();
        }
        return -1;
    }

    @Override // com.ironsource.of
    public int a() {
        return k();
    }

    @Override // com.ironsource.of
    public Boolean b(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Boolean.valueOf(memoryInfo.lowMemory);
    }

    @Override // com.ironsource.of
    public Long c(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Long.valueOf(memoryInfo.availMem);
    }

    @Override // com.ironsource.of
    public int d() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    @Override // com.ironsource.of
    public File e(Context context) {
        return context.getExternalCacheDir();
    }

    @Override // com.ironsource.of
    public String f(Context context) {
        if (context == null) {
            return "";
        }
        int N = N(context);
        if (N != 0) {
            if (N != 1) {
                if (N != 11) {
                    if (N != 12) {
                        switch (N) {
                            case 6:
                            case 8:
                                break;
                            case 7:
                            case 9:
                                break;
                            default:
                                return "none";
                        }
                    }
                }
            }
            return b9.h.D;
        }
        return b9.h.C;
    }

    @Override // com.ironsource.of
    public String g() {
        return Build.MANUFACTURER;
    }

    @Override // com.ironsource.of
    public float h() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    @Override // com.ironsource.of
    public String i() {
        try {
            return System.getProperty("os.arch");
        } catch (SecurityException e10) {
            IronLog.INTERNAL.error(e10.getMessage());
            return null;
        }
    }

    @Override // com.ironsource.of
    public long j() {
        return Calendar.getInstance(TimeZone.getDefault()).getTime().getTime();
    }

    @Override // com.ironsource.of
    public int k() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    @Override // com.ironsource.of
    public int l() {
        return Build.VERSION.SDK_INT;
    }

    @Override // com.ironsource.of
    public float m(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        try {
            return audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return -1.0f;
        }
    }

    @Override // com.ironsource.of
    public long n() {
        if (c()) {
            return a(Environment.getExternalStorageDirectory());
        }
        return 0L;
    }

    @Override // com.ironsource.of
    public long o() {
        return a(Environment.getDataDirectory());
    }

    @Override // com.ironsource.of
    public String p() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.ironsource.of
    public int q() {
        return -(TimeZone.getDefault().getOffset(j()) / 60000);
    }

    @Override // com.ironsource.of
    public String r(Context context) {
        try {
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), ImageSize.MAX_IMAGE_SIDE_DIMENSION);
            if (resolveActivity != null) {
                return resolveActivity.activityInfo.packageName;
            }
            return null;
        } catch (Throwable th2) {
            o9.d().a(th2);
            return null;
        }
    }

    @Override // com.ironsource.of
    public int s() {
        return d();
    }

    @Override // com.ironsource.of
    public String t() {
        try {
            return this.f23298e.isEmpty() ? S(ContextProvider.getInstance().getApplicationContext()) : this.f23298e;
        } catch (Exception e10) {
            o9.d().a(e10);
            return "";
        }
    }

    @Override // com.ironsource.of
    public File u(Context context) {
        return context.getExternalFilesDir(null);
    }

    @Override // com.ironsource.of
    public boolean v(Context context) {
        try {
            for (String str : context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                if (str.equalsIgnoreCase(f23279k)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            o9.d().a(e10);
            return false;
        }
    }

    @Override // com.ironsource.of
    public String w(Context context) {
        if (!TextUtils.isEmpty(this.f23297d)) {
            return this.f23297d;
        }
        if (context == null) {
            return null;
        }
        String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, "unityads-installinfo", f23294z, null);
        this.f23297d = stringFromSharedPrefs;
        return stringFromSharedPrefs;
    }

    @Override // com.ironsource.of
    public File x(Context context) {
        return context.getFilesDir();
    }

    @Override // com.ironsource.of
    public int y(Context context) {
        int i10;
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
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
            IronLog.INTERNAL.error(e10.toString());
            return -1;
        }
    }

    @Override // com.ironsource.of
    public ActivityManager.MemoryInfo z(Context context) {
        if (context != null && nm.S().d().a()) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            return null;
        }
        return null;
    }

    private long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1048576;
    }

    @Override // com.ironsource.of
    public String b() {
        String id2 = TimeZone.getDefault().getID();
        return id2 != null ? id2 : "";
    }

    @Override // com.ironsource.of
    public boolean c() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return Environment.isExternalStorageRemovable();
            }
            return false;
        } catch (Exception e10) {
            o9.d().a(e10);
            return false;
        }
    }

    @Override // com.ironsource.of
    public boolean d(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }

    @Override // com.ironsource.of
    public String e() {
        return Build.MODEL;
    }

    @Override // com.ironsource.of
    public boolean f() {
        return b("su");
    }

    @Override // com.ironsource.of
    public boolean g(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // com.ironsource.of
    public long h(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem;
        }
        return -1L;
    }

    @Override // com.ironsource.of
    public String i(Context context) {
        return s(context) ? "Tablet" : "Phone";
    }

    @Override // com.ironsource.of
    public String j(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE)) == null) ? "" : telephonyManager.getNetworkOperatorName();
    }

    @Override // com.ironsource.of
    public File k(Context context) {
        return context.getCacheDir();
    }

    @Override // com.ironsource.of
    public int l(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("plugged", -1);
        }
        return -1;
    }

    @Override // com.ironsource.of
    public String m() {
        return "android";
    }

    @Override // com.ironsource.of
    public String n(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE)) == null) ? "" : telephonyManager.getNetworkCountryIso();
    }

    @Override // com.ironsource.of
    public List<ApplicationInfo> o(Context context) {
        return context.getPackageManager().getInstalledApplications(0);
    }

    @Override // com.ironsource.of
    public String p(Context context) {
        String O;
        xa xaVar = xa.f28366a;
        if (xaVar.b()) {
            try {
                if (!xaVar.a()) {
                    O = O(context);
                } else if (this.f23302i == null) {
                    String O2 = O(context);
                    if (TextUtils.isEmpty(O2)) {
                        return O2;
                    }
                    this.f23302i = O2;
                    return O2;
                } else {
                    O = this.f23302i;
                }
                return O;
            } catch (Exception e10) {
                o9.d().a(e10);
                return null;
            }
        }
        return null;
    }

    @Override // com.ironsource.of
    public boolean q(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }

    @Override // com.ironsource.of
    public boolean r() {
        return this.f23299f;
    }

    @Override // com.ironsource.of
    public boolean s(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return ((float) displayMetrics.widthPixels) / displayMetrics.density >= 600.0f;
        }
        return false;
    }

    @Override // com.ironsource.of
    public synchronized String t(Context context) {
        if (!TextUtils.isEmpty(this.f23296c)) {
            return this.f23296c;
        } else if (context == null) {
            return "";
        } else {
            String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, "supersonic_shared_preferen", "auid", "");
            this.f23296c = stringFromSharedPrefs;
            if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                String uuid = UUID.randomUUID().toString();
                this.f23296c = uuid;
                IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, "supersonic_shared_preferen", "auid", uuid);
            }
            return this.f23296c;
        }
    }

    @Override // com.ironsource.of
    public long a(String str) {
        return a(new File(str));
    }

    @Override // com.ironsource.of
    public String b(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage();
    }

    @Override // com.ironsource.of
    public boolean c(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }

    private void b(Context context, long j10) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f23289u, B, String.valueOf(j10));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.of
    public Long a(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Long.valueOf(memoryInfo.threshold);
    }

    private boolean b(String str) {
        try {
            String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (int i10 = 0; i10 < 8; i10++) {
                if (new File(strArr[i10] + str).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            o9.d().a(e10);
            return false;
        }
    }

    @Override // com.ironsource.of
    public String a(Context context) {
        String R;
        try {
            if (!xa.f28366a.a()) {
                R = R(context);
            } else if (this.f23301h == null) {
                String R2 = R(context);
                if (TextUtils.isEmpty(R2)) {
                    return R2;
                }
                this.f23301h = R2;
                return R2;
            } else {
                R = this.f23301h;
            }
            return R;
        } catch (Exception e10) {
            o9.d().a(e10);
            return null;
        }
    }

    @Override // com.ironsource.of.a
    public void a(Context context, long j10) {
        if (context != null) {
            if (!new lv(new q9.a()).a(T(context), j10)) {
                String S = S(context);
                this.f23298e = S;
                this.f23299f = !S.isEmpty();
            }
            if (this.f23298e.isEmpty()) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    this.f23298e = defaultUserAgent;
                    a(context, defaultUserAgent);
                    if (j10 > 0) {
                        b(context, System.currentTimeMillis());
                    }
                } catch (Exception e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }
    }

    private void a(Context context, String str) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f23289u, A, str);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.of
    public boolean a(Activity activity) {
        int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
        return (systemUiVisibility | 4096) == systemUiVisibility || (systemUiVisibility | 2048) == systemUiVisibility;
    }
}
