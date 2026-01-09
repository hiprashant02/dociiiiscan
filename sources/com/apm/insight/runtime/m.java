package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.b.h;
import com.apm.insight.b.i;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.File;
import java.util.Map;
/* compiled from: NpthCore.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f9240a = false;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f9241b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f9242c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f9243d = false;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f9244e = false;

    /* renamed from: f  reason: collision with root package name */
    private static c f9245f = new c();

    /* renamed from: g  reason: collision with root package name */
    private static volatile boolean f9246g = false;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f9247h = false;

    public static c a() {
        return f9245f;
    }

    public static boolean b() {
        return f9241b;
    }

    public static boolean c() {
        return f9242c;
    }

    public static boolean d() {
        return f9243d;
    }

    public static boolean e() {
        return f9240a;
    }

    public static void f() {
        if (f9240a && !f9241b) {
            Context g10 = com.apm.insight.e.g();
            com.apm.insight.g.a a10 = com.apm.insight.g.a.a();
            a10.a(new com.apm.insight.i.b(g10));
            a10.b(new com.apm.insight.g.d(g10));
        }
    }

    public static void g() {
        if (f9240a) {
            com.apm.insight.b.f.a(com.apm.insight.e.g()).c();
            f9242c = true;
        }
    }

    public static boolean h() {
        if (f9240a && !f9243d) {
            boolean a10 = NativeImpl.a(com.apm.insight.e.g());
            f9243d = a10;
            if (!a10) {
                f9244e = true;
            }
        }
        return f9243d;
    }

    public static boolean i() {
        return com.apm.insight.b.c.c();
    }

    public static void j() {
        if (f9240a) {
            com.apm.insight.b.f.a(com.apm.insight.e.g()).d();
            f9242c = false;
        }
    }

    public static void k() {
        NativeImpl.c();
    }

    public static boolean l() {
        if (!com.apm.insight.g.a.b() && !NativeImpl.e()) {
            return false;
        }
        return true;
    }

    public static boolean m() {
        if (!com.apm.insight.g.a.c() && !NativeImpl.e()) {
            return false;
        }
        return true;
    }

    public static boolean n() {
        return com.apm.insight.g.a.b();
    }

    public static boolean o() {
        return f9247h;
    }

    public static void p() {
        f9247h = true;
    }

    static /* synthetic */ boolean r() {
        f9246g = true;
        return true;
    }

    public static synchronized void a(Context context) {
        Application application;
        synchronized (m.class) {
            if (com.apm.insight.e.h() != null) {
                application = com.apm.insight.e.h();
            } else if (context instanceof Application) {
                application = (Application) context;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application != null) {
                    if (application.getBaseContext() != null) {
                        context = application.getBaseContext();
                    }
                } else {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
            }
            a(application, context);
        }
    }

    @Deprecated
    public static void b(String str) {
        if (com.apm.insight.e.i().isReportErrorEnable()) {
            com.apm.insight.g.a.c(str);
        }
    }

    public static void c(String str) {
        NativeImpl.b(str);
    }

    public static void d(boolean z10) {
        com.apm.insight.e.d(z10);
    }

    static /* synthetic */ void e(boolean z10) {
        Context g10 = com.apm.insight.e.g();
        com.apm.insight.runtime.a.f.a();
        k.a();
        int b10 = NativeImpl.b();
        NativeImpl.d();
        if (f9244e) {
            com.apm.insight.c.a();
            com.apm.insight.b.a.a("NativeLibraryLoad faild");
        } else if (b10 < 0) {
            com.apm.insight.c.a();
            com.apm.insight.b.a.a("createCallbackThread faild");
        }
        com.apm.insight.e.a.a().a(g10);
        com.apm.insight.c.a();
        com.apm.insight.k.h.a(g10);
        if (z10) {
            com.apm.insight.b.f.a(g10).c();
            f9242c = z10;
        }
        com.apm.insight.k.g.a().b();
        NativeImpl.g();
        com.apm.insight.k.j.d();
        NativeImpl.k();
        p.a("afterNpthInitAsync", "noValue");
    }

    public static void c(boolean z10) {
        com.apm.insight.e.c(z10);
    }

    public static void b(h.a aVar) {
        com.apm.insight.k.e.a(aVar);
    }

    private static boolean c(Context context) {
        try {
            return new File(context.getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void b(long j10) {
        NativeImpl.b(j10);
    }

    public static void b(boolean z10) {
        com.apm.insight.e.b(z10);
    }

    private static boolean b(Context context) {
        try {
            return new File(com.apm.insight.l.j.j(context), "npth").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void b(ICrashCallback iCrashCallback, CrashType crashType) {
        f9245f.b(iCrashCallback, crashType);
    }

    public static void b(IOOMCallback iOOMCallback) {
        f9245f.b(iOOMCallback);
    }

    public static synchronized void a(Application application, Context context) {
        synchronized (m.class) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (f9240a) {
                return;
            }
            f9240a = true;
            if (context != null && application != null) {
                com.apm.insight.e.a(application, context);
                if (com.apm.insight.e.u() && (b(application) || c(application))) {
                    Log.e("apminsight", "Inner npth checked.");
                    return;
                }
                com.apm.insight.g.a a10 = com.apm.insight.g.a.a();
                a10.a(new com.apm.insight.i.b(context));
                a10.b(new com.apm.insight.g.d(context));
                f9241b = true;
                NativeImpl.a();
                boolean a11 = NativeImpl.a(context);
                f9243d = a11;
                if (!a11) {
                    f9244e = true;
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    f9246g = true;
                    NativeImpl.i();
                }
                n.a().a(new Runnable() { // from class: com.apm.insight.runtime.m.2

                    /* renamed from: a  reason: collision with root package name */
                    private /* synthetic */ boolean f9250a = true;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!m.f9246g) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apm.insight.runtime.m.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    m.r();
                                    NativeImpl.i();
                                }
                            });
                        }
                        m.e(this.f9250a);
                    }
                }, 0L);
                com.apm.insight.a.a((Object) ("Npth.init takes " + (SystemClock.uptimeMillis() - uptimeMillis) + " ms."));
                return;
            }
            throw new IllegalArgumentException("context or Application must be not null.");
        }
    }

    public static void a(final String str, final h.a aVar) {
        n.a().a(new Runnable() { // from class: com.apm.insight.runtime.m.1
            @Override // java.lang.Runnable
            public final void run() {
                if (com.apm.insight.l.a.c(com.apm.insight.e.g())) {
                    com.apm.insight.b.d.a(str, aVar);
                }
            }
        });
    }

    public static void a(h.a aVar) {
        i.a(aVar);
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.apm.insight.d.a.a(str);
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, h.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.apm.insight.d.a.a(str, map, map2, aVar);
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, h.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.apm.insight.d.a.a(str, map, map2, map3, aVar);
    }

    @Deprecated
    public static void a(Throwable th2) {
        if (com.apm.insight.e.i().isReportErrorEnable()) {
            com.apm.insight.g.a.a(th2);
        }
    }

    public static void a(String str, i.a aVar, i.a aVar2) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return;
        }
        com.apm.insight.a.a.a().a(str, aVar, aVar2);
    }

    public static void a(long j10) {
        NativeImpl.a(j10);
    }

    public static void a(i.a aVar) {
        com.apm.insight.e.i().setEncryptImpl$22f2d42e(aVar);
    }

    public static void a(boolean z10) {
        com.apm.insight.e.a(z10);
    }

    public static void a(ICrashCallback iCrashCallback, CrashType crashType) {
        f9245f.a(iCrashCallback, crashType);
    }

    public static void a(IOOMCallback iOOMCallback) {
        f9245f.a(iOOMCallback);
    }
}
