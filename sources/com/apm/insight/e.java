package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.h;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: NpthBus.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static Context f8883a = null;

    /* renamed from: b  reason: collision with root package name */
    private static Application f8884b = null;

    /* renamed from: c  reason: collision with root package name */
    private static long f8885c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static String f8886d = "default";

    /* renamed from: e  reason: collision with root package name */
    private static boolean f8887e = false;

    /* renamed from: f  reason: collision with root package name */
    private static com.apm.insight.nativecrash.b f8888f;

    /* renamed from: i  reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f8891i;

    /* renamed from: n  reason: collision with root package name */
    private static volatile String f8896n;

    /* renamed from: g  reason: collision with root package name */
    private static ConfigManager f8889g = new ConfigManager();

    /* renamed from: h  reason: collision with root package name */
    private static a f8890h = new a();

    /* renamed from: j  reason: collision with root package name */
    private static h f8892j = null;

    /* renamed from: k  reason: collision with root package name */
    private static volatile String f8893k = null;

    /* renamed from: l  reason: collision with root package name */
    private static Object f8894l = new Object();

    /* renamed from: m  reason: collision with root package name */
    private static volatile int f8895m = 0;

    /* renamed from: o  reason: collision with root package name */
    private static int f8897o = 0;

    /* renamed from: p  reason: collision with root package name */
    private static boolean f8898p = true;

    /* renamed from: q  reason: collision with root package name */
    private static boolean f8899q = true;

    /* renamed from: r  reason: collision with root package name */
    private static boolean f8900r = false;

    /* renamed from: s  reason: collision with root package name */
    private static boolean f8901s = true;

    public static com.apm.insight.nativecrash.b a() {
        if (f8888f == null) {
            f8888f = h.a(f8883a);
        }
        return f8888f;
    }

    public static a b() {
        return f8890h;
    }

    public static h c() {
        if (f8892j == null) {
            synchronized (e.class) {
                f8892j = new h();
            }
        }
        return f8892j;
    }

    public static void d(boolean z10) {
        f8901s = z10;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    public static String f() {
        if (f8893k == null) {
            synchronized (f8894l) {
                if (f8893k == null) {
                    f8893k = Long.toHexString(new Random().nextLong()) + "U";
                }
            }
        }
        return f8893k;
    }

    public static Context g() {
        return f8883a;
    }

    public static Application h() {
        return f8884b;
    }

    public static ConfigManager i() {
        return f8889g;
    }

    public static long j() {
        return f8885c;
    }

    public static String k() {
        return f8886d;
    }

    public static void l() {
        f8897o = 1;
    }

    public static int m() {
        return f8897o;
    }

    public static boolean n() {
        return f8887e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void o() {
        f8887e = true;
    }

    public static ConcurrentHashMap<Integer, String> p() {
        return f8891i;
    }

    public static int q() {
        return f8895m;
    }

    public static String r() {
        return f8896n;
    }

    public static boolean s() {
        return f8898p;
    }

    public static boolean t() {
        return f8899q;
    }

    public static boolean u() {
        return f8900r;
    }

    public static boolean v() {
        return f8901s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(int i10, String str) {
        f8895m = i10;
        f8896n = str;
    }

    public static boolean d() {
        if (f8889g.isDebugMode()) {
            Object obj = a().a().get("channel");
            return (obj == null ? "unknown" : String.valueOf(obj)).contains("local_test");
        }
        return false;
    }

    public static void a(com.apm.insight.nativecrash.b bVar) {
        f8888f = bVar;
    }

    public static void b(boolean z10) {
        f8899q = z10;
    }

    public static void a(Application application) {
        if (application != null) {
            f8884b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (f8884b == null) {
            f8885c = System.currentTimeMillis();
            f8883a = context;
            f8884b = application;
            f8893k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    public static void c(boolean z10) {
        f8900r = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Application application, Context context, ICommonParams iCommonParams) {
        a(application, context);
        f8888f = new com.apm.insight.nativecrash.b(f8883a, iCommonParams, a());
    }

    public static String a(long j10, CrashType crashType, boolean z10, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j10);
        sb2.append("_");
        sb2.append(crashType.getName());
        sb2.append('_');
        sb2.append(f());
        sb2.append('_');
        sb2.append(z10 ? "oom_" : "normal_");
        sb2.append(f8885c);
        sb2.append('_');
        sb2.append(z11 ? "ignore_" : "normal_");
        sb2.append(Long.toHexString(new Random().nextLong()));
        sb2.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        f8886d = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i10, String str) {
        if (f8891i == null) {
            synchronized (e.class) {
                if (f8891i == null) {
                    f8891i = new ConcurrentHashMap<>();
                }
            }
        }
        f8891i.put(Integer.valueOf(i10), str);
    }

    public static void a(boolean z10) {
        f8898p = z10;
    }
}
