package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.l.c;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.m;
import com.ironsource.zk;
import java.util.Map;
/* loaded from: classes.dex */
public final class Npth {
    private static boolean sInit;

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().b(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().a(attachUserData, crashType);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map != null && !map.isEmpty()) {
            e.b().a(map);
        }
    }

    public static void checkInnerNpth(boolean z10) {
        m.c(z10);
    }

    public static void dumpHprof(String str) {
        m.c(str);
    }

    public static void enableAnrInfo(boolean z10) {
        m.b(z10);
    }

    public static void enableLoopMonitor(boolean z10) {
        m.a(z10);
    }

    public static void enableNativeDump(boolean z10) {
        m.d(z10);
    }

    public static void enableThreadsBoost() {
        e.l();
    }

    public static ConfigManager getConfigManager() {
        return e.i();
    }

    public static boolean hasCrash() {
        return m.l();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return m.m();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return m.n();
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            init(context, iCommonParams, true, false, false);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            e.o();
            init(context, iCommonParams, true, false, true, true);
        }
    }

    public static boolean isANREnable() {
        return m.c();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return m.b();
    }

    public static boolean isNativeCrashEnable() {
        return m.d();
    }

    public static boolean isRunning() {
        return m.i();
    }

    public static boolean isStopUpload() {
        return m.o();
    }

    public static void openANRMonitor() {
        m.g();
    }

    public static void openJavaCrashMonitor() {
        m.f();
    }

    public static boolean openNativeCrashMonitor() {
        return m.h();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        m.a(iCrashCallback, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        m.a(iOOMCallback);
    }

    public static void registerSdk(int i10, String str) {
        e.a(i10, str);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().b(crashType, attachUserData);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().a(crashType, attachUserData);
        }
    }

    public static void reportDartError(String str) {
        m.a(str);
    }

    @Deprecated
    public static void reportError(Throwable th2) {
        m.a(th2);
    }

    public static void setAlogFlushAddr(long j10) {
        m.k();
    }

    public static void setAlogFlushV2Addr(long j10) {
        m.a(j10);
    }

    public static void setAlogLogDirAddr(long j10) {
        m.b(j10);
    }

    public static void setApplication(Application application) {
        e.a(application);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().a(attachUserData, crashType);
        }
    }

    public static void setBusiness(String str) {
        if (str != null) {
            e.a(str);
        }
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        e.b().a(iCrashFilter);
    }

    public static void setCurProcessName(String str) {
        com.apm.insight.l.a.a(str);
    }

    public static void stopAnr() {
        m.j();
    }

    public static void stopUpload() {
        m.p();
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        m.b(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        m.b(iOOMCallback);
    }

    @Deprecated
    public static void reportError(String str) {
        m.b(str);
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z10, boolean z11, boolean z12) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z10, z10, z11, z12);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams, int i10, String str) {
        synchronized (Npth.class) {
            e.o();
            e.b(i10, str);
            init(context, iCommonParams, true, true, true, true);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z10, boolean z11, boolean z12, boolean z13) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z10, z11, z12, z13, 0L);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z10, boolean z11, boolean z12, boolean z13, long j10) {
        Application application;
        Context context2 = context;
        synchronized (Npth.class) {
            if (e.h() != null) {
                application = e.h();
            } else if (context2 instanceof Application) {
                application = (Application) context2;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application != null) {
                    if (application.getBaseContext() != null) {
                        context2 = application.getBaseContext();
                    }
                } else {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
            }
            init(application, context2, iCommonParams, z10, z11, z12, z13, j10);
        }
    }

    public static synchronized void init(Application application, Context context, ICommonParams iCommonParams, boolean z10, boolean z11, boolean z12, boolean z13, long j10) {
        synchronized (Npth.class) {
            if (sInit) {
                return;
            }
            sInit = true;
            m.a(application, context);
            e.a(application, context, iCommonParams);
            Map<String, Object> a10 = e.a().a();
            int a11 = c.AnonymousClass1.a(a10.get("update_version_code"), 0);
            int a12 = c.AnonymousClass1.a(a10.get(zk.f28659b), 4444);
            MonitorCrash init = MonitorCrash.init(context, String.valueOf(a12), a11, String.valueOf(a10.get("app_version")));
            if (init != null) {
                init.config().setDeviceId(e.a().d()).setChannel(String.valueOf(a10.get("channel")));
            }
        }
    }

    public static void setAlogWriteAddr(long j10) {
    }
}
