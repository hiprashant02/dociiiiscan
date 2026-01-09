package com.inmobi.media;

import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.box.androidsdk.content.models.BoxUser;
import com.inmobi.media.E3;
import com.ironsource.b9;
import com.ironsource.ge;
import com.ironsource.io;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
/* loaded from: classes4.dex */
public final class E3 {

    /* renamed from: d  reason: collision with root package name */
    public static String f21431d;

    /* renamed from: g  reason: collision with root package name */
    public static final String f21434g;

    /* renamed from: h  reason: collision with root package name */
    public static final xj.o f21435h;

    /* renamed from: i  reason: collision with root package name */
    public static final String f21436i;

    /* renamed from: j  reason: collision with root package name */
    public static final String f21437j;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ pk.j[] f21429b = {kotlin.jvm.internal.g0.g(new kotlin.jvm.internal.b0(E3.class, "maxDeviceVolume", "getMaxDeviceVolume()I", 0)), kotlin.jvm.internal.g0.g(new kotlin.jvm.internal.b0(E3.class, "curDeviceVolume", "getCurDeviceVolume()I", 0))};

    /* renamed from: a  reason: collision with root package name */
    public static final E3 f21428a = new E3();

    /* renamed from: c  reason: collision with root package name */
    public static long f21430c = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final C1109v1 f21432e = new C1109v1((Integer) 15, (jk.a) D3.f21376a, false, 12);

    /* renamed from: f  reason: collision with root package name */
    public static final C1109v1 f21433f = new C1109v1((Integer) 15, (jk.a) C3.f21345a, true, 8);

    static {
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.r.f(RELEASE, "RELEASE");
        f21434g = RELEASE;
        f21435h = new xj.o("d-api-lev", "" + Build.VERSION.SDK_INT);
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.r.f(MANUFACTURER, "MANUFACTURER");
        f21436i = MANUFACTURER;
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.r.f(MODEL, "MODEL");
        f21437j = MODEL;
    }

    public static final boolean G() {
        return true;
    }

    public static final boolean I() {
        return true;
    }

    public static void K() {
        Kb.a(new Runnable() { // from class: af.t
            @Override // java.lang.Runnable
            public final void run() {
                E3.L();
            }
        });
    }

    public static final void L() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes() + availableBytes;
            if (Environment.getExternalStorageState().equals("mounted")) {
                availableBytes = availableBytes2;
            }
            f21430c = availableBytes / 1048576;
        } catch (Exception e10) {
            C0846d2 event = new C0846d2(e10);
            C1127w5 c1127w5 = C1127w5.f23075a;
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
    }

    public static void M() {
        Kb.a(new Runnable() { // from class: af.r
            @Override // java.lang.Runnable
            public final void run() {
                E3.N();
            }
        });
    }

    public static final void N() {
        UUID uuid;
        long freeBytes;
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        Object systemService = d10.getSystemService("storagestats");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager a10 = af.n.a(systemService);
        Object systemService2 = d10.getSystemService(b9.a.f23510k);
        kotlin.jvm.internal.r.e(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        kotlin.jvm.internal.r.f(storageVolumes, "getStorageVolumes(...)");
        long j10 = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            String uuid2 = storageVolume.getUuid();
            if (uuid2 == null) {
                uuid = StorageManager.UUID_DEFAULT;
                kotlin.jvm.internal.r.d(uuid);
            } else {
                try {
                    uuid = UUID.fromString(uuid2);
                    kotlin.jvm.internal.r.d(uuid);
                } catch (Exception unused) {
                }
            }
            if (storageVolume.getState().equals("mounted")) {
                try {
                    freeBytes = a10.getFreeBytes(uuid);
                    j10 += freeBytes;
                } catch (Exception e10) {
                    C0846d2 event = new C0846d2(e10);
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    kotlin.jvm.internal.r.g(event, "event");
                    C1127w5.f23078d.a(event);
                }
            }
        }
        f21430c = j10 / 1048576;
    }

    public static void O() {
        Kb.a(new Runnable() { // from class: af.u
            @Override // java.lang.Runnable
            public final void run() {
                E3.P();
            }
        });
    }

    public static final void P() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            float blockCountLong = ((float) statFs.getBlockCountLong()) * ((float) statFs.getBlockSizeLong());
            float blockCountLong2 = (((float) statFs2.getBlockCountLong()) * ((float) statFs2.getBlockSizeLong())) + blockCountLong;
            if (Environment.getExternalStorageState().equals("mounted")) {
                blockCountLong = blockCountLong2;
            }
            f21431d = "" + (blockCountLong / ((float) 1048576));
        } catch (Exception e10) {
            C0846d2 event = new C0846d2(e10);
            C1127w5 c1127w5 = C1127w5.f23075a;
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
    }

    public static void Q() {
        Kb.a(new Runnable() { // from class: af.s
            @Override // java.lang.Runnable
            public final void run() {
                E3.R();
            }
        });
    }

    public static final void R() {
        UUID uuid;
        long totalBytes;
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        Object systemService = d10.getSystemService("storagestats");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager a10 = af.n.a(systemService);
        Object systemService2 = d10.getSystemService(b9.a.f23510k);
        kotlin.jvm.internal.r.e(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        kotlin.jvm.internal.r.f(storageVolumes, "getStorageVolumes(...)");
        long j10 = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            String uuid2 = storageVolume.getUuid();
            if (uuid2 == null) {
                uuid = StorageManager.UUID_DEFAULT;
                kotlin.jvm.internal.r.d(uuid);
            } else {
                try {
                    uuid = UUID.fromString(uuid2);
                    kotlin.jvm.internal.r.d(uuid);
                } catch (Exception unused) {
                }
            }
            if (storageVolume.getState().equals("mounted")) {
                try {
                    totalBytes = a10.getTotalBytes(uuid);
                    j10 += totalBytes;
                } catch (Exception e10) {
                    C0846d2 event = new C0846d2(e10);
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    kotlin.jvm.internal.r.g(event, "event");
                    C1127w5.f23078d.a(event);
                }
            }
        }
        f21431d = "" + (j10 / 1048576);
    }

    public static String o() {
        ConnectivityManager connectivityManager;
        String str;
        Context d10 = Kb.d();
        if (d10 == null || !P9.a(d10, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        Object systemService = d10.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return "";
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e10) {
            kotlin.jvm.internal.r.f(E3.class.getSimpleName(), "getSimpleName(...)");
            e10.toString();
        }
        if (networkInfo == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 28) {
            int type = networkInfo.getType();
            int subtype = networkInfo.getSubtype();
            if (type != 0) {
                if (type != 1) {
                    str = String.valueOf(type);
                }
                return "1";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(type);
            sb2.append('|');
            sb2.append(subtype);
            str = sb2.toString();
            return str;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return "";
        }
        if (networkCapabilities.hasTransport(0)) {
            str = "0|" + networkInfo.getSubtype();
        } else {
            if (!networkCapabilities.hasTransport(1)) {
                if (networkCapabilities.hasTransport(2)) {
                    str = io.f24811e;
                } else if (networkCapabilities.hasTransport(3)) {
                    str = "9";
                } else if (networkCapabilities.hasTransport(4)) {
                    str = "17";
                } else if (networkCapabilities.hasTransport(5)) {
                    str = "10";
                } else if (networkCapabilities.hasTransport(6)) {
                    str = "11";
                } else {
                    str = "8";
                }
            }
            return "1";
        }
        return str;
    }

    public static final String q() {
        int p10 = f21428a.p();
        if (p10 != 0) {
            if (p10 != 1) {
                return "NIL";
            }
            return com.ironsource.x8.f28357b;
        }
        return ge.N0;
    }

    public final boolean A() {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        if (Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        return false;
    }

    public final boolean C() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        if (Build.VERSION.SDK_INT >= 35) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        return true;
    }

    public final boolean F() {
        return true;
    }

    public final boolean H() {
        return true;
    }

    public final boolean J() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public final int a(Context context, boolean z10) {
        if (context == null || z10) {
            return 0;
        }
        int intValue = ((Number) f21433f.getValue(this, f21429b[1])).intValue();
        int m10 = m();
        if (m10 <= 0) {
            kotlin.jvm.internal.r.f(E3.class.getSimpleName(), "getSimpleName(...)");
            return 0;
        }
        return (intValue * 100) / m10;
    }

    public final xj.o<String, String> b() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return null;
        }
        if (Settings.Global.getInt(d10.getContentResolver(), "airplane_mode_on", 0) != 0) {
            return new xj.o<>("d-airplane-m", "1");
        }
        return new xj.o<>("d-airplane-m", "0");
    }

    public final xj.o<String, String> c() {
        return f21435h;
    }

    public final xj.o<String, String> d() {
        if (Build.VERSION.SDK_INT >= 26) {
            M();
        } else {
            K();
        }
        long j10 = f21430c;
        if (j10 != -1) {
            return new xj.o<>("d-av-disk", String.valueOf(j10));
        }
        return null;
    }

    public final long e() {
        return f21430c;
    }

    public final xj.o<String, String> f() {
        String str;
        Context d10 = Kb.d();
        if (d10 == null) {
            return null;
        }
        Intent a10 = AbstractC1152y2.a(d10, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i10 = -1;
        if (a10 != null) {
            i10 = a10.getIntExtra("status", -1);
        }
        if (i10 == 2) {
            str = "1";
        } else {
            str = "0";
        }
        return new xj.o<>("d-bat-chrg", str);
    }

    public final xj.o<String, String> g() {
        Context d10 = Kb.d();
        Integer num = null;
        if (d10 == null) {
            return null;
        }
        Intent a10 = AbstractC1152y2.a(d10, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (a10 != null) {
            num = Integer.valueOf((int) ((a10.getIntExtra("level", -1) * 100) / a10.getIntExtra("scale", -1)));
        }
        return new xj.o<>("d-bat-lev", "" + num);
    }

    public final xj.o<String, String> h() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return null;
        }
        Object systemService = d10.getSystemService("power");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        if (((PowerManager) systemService).isPowerSaveMode()) {
            return new xj.o<>("d-bat-sav", "1");
        }
        return new xj.o<>("d-bat-sav", "0");
    }

    public final xj.o<String, String> i() {
        String str;
        int i10 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (i10 != 16) {
            if (i10 != 32) {
                return null;
            }
            str = "1";
        } else {
            str = "0";
        }
        return new xj.o<>("d-drk-m", str);
    }

    public final xj.o<String, String> j() {
        String str;
        Context d10 = Kb.d();
        if (d10 == null) {
            return null;
        }
        Object systemService = d10.getSystemService("notification");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
            if (currentInterruptionFilter != 2 && currentInterruptionFilter != 3 && currentInterruptionFilter != 4) {
                str = "0";
            } else {
                str = "1";
            }
            return new xj.o<>("d-dnd", str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final xj.o<String, String> k() {
        String language;
        ArrayList arrayList = new ArrayList();
        Context d10 = Kb.d();
        if (d10 == null) {
            return null;
        }
        Object systemService = d10.getSystemService("input_method");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
        kotlin.jvm.internal.r.f(enabledInputMethodList, "getEnabledInputMethodList(...)");
        for (InputMethodInfo inputMethodInfo : enabledInputMethodList) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true);
            kotlin.jvm.internal.r.f(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
            for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                if (kotlin.jvm.internal.r.b(inputMethodSubtype.getMode(), "keyboard")) {
                    String languageTag = inputMethodSubtype.getLanguageTag();
                    kotlin.jvm.internal.r.f(languageTag, "getLanguageTag(...)");
                    if (languageTag.length() > 0) {
                        language = Locale.forLanguageTag(inputMethodSubtype.getLanguageTag()).getLanguage();
                    } else {
                        language = new Locale(inputMethodSubtype.getLocale()).getLanguage();
                    }
                    kotlin.jvm.internal.r.d(language);
                    if (language.length() > 0) {
                        arrayList.add(language);
                    }
                }
            }
        }
        String jSONArray = new JSONArray((Collection) arrayList).toString();
        kotlin.jvm.internal.r.f(jSONArray, "toString(...)");
        return new xj.o<>("d-key-lang", jSONArray);
    }

    public final String l() {
        return f21436i;
    }

    public final int m() {
        return ((Number) f21432e.getValue(this, f21429b[0])).intValue();
    }

    public final String n() {
        return f21437j;
    }

    public final int p() {
        boolean K;
        boolean K2;
        String o10 = o();
        K = kotlin.text.u.K(o10, "0", false, 2, null);
        if (!K) {
            K2 = kotlin.text.u.K(o10, "1", false, 2, null);
            if (!K2) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final String s() {
        return f21434g;
    }

    public final xj.o<String, String> t() {
        if (Build.VERSION.SDK_INT >= 26) {
            Q();
        } else {
            O();
        }
        String str = f21431d;
        if (str != null) {
            return new xj.o<>("d-tot-disk", str);
        }
        return null;
    }

    public final xj.o<String, String> u() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return null;
        }
        Intent a10 = AbstractC1152y2.a(d10, (BroadcastReceiver) null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        if (a10 != null && a10.getIntExtra("state", 0) == 1) {
            return new xj.o<>("d-w-h", "1");
        }
        return new xj.o<>("d-w-h", "0");
    }

    public final void v() {
        d();
        t();
        m();
    }

    public final boolean w() {
        if (Build.VERSION.SDK_INT >= 27) {
            return true;
        }
        return false;
    }

    public final boolean x() {
        if (Build.VERSION.SDK_INT >= 28) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public final String a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        Object systemService = context.getSystemService(BoxUser.FIELD_PHONE);
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        return networkOperatorName == null ? "" : networkOperatorName;
    }

    public final Map<String, String> a(boolean z10) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("os-v", f21434g);
            String BRAND = Build.BRAND;
            kotlin.jvm.internal.r.f(BRAND, "BRAND");
            hashMap.put("d-brand-name", BRAND);
            hashMap.put("d-manufacturer-name", f21436i);
            hashMap.put("d-model-name", f21437j);
            hashMap.put("d-nettype-raw", o());
            String locale = Locale.getDefault().toString();
            kotlin.jvm.internal.r.f(locale, "toString(...)");
            hashMap.put("d-localization", locale);
            String language = Locale.getDefault().getLanguage();
            kotlin.jvm.internal.r.f(language, "getLanguage(...)");
            hashMap.put("d-language", language);
            hashMap.put("d-media-volume", String.valueOf(a(Kb.d(), z10)));
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f(E3.class.getSimpleName(), "getSimpleName(...)");
        }
        return hashMap;
    }

    public final B3 a() {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        return new B3(maxMemory, freeMemory, maxMemory - freeMemory);
    }

    public static /* synthetic */ void r() {
    }
}
