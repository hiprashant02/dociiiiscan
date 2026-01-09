package com.inmobi.media;

import android.content.Context;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.Ea;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes4.dex */
public final class Ea implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static final B6 f21467a;

    /* renamed from: b  reason: collision with root package name */
    public static G6 f21468b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicBoolean f21469c;

    /* renamed from: d  reason: collision with root package name */
    public static TelemetryConfig f21470d;

    /* renamed from: e  reason: collision with root package name */
    public static CrashConfig f21471e;

    /* renamed from: f  reason: collision with root package name */
    public static final ReentrantLock f21472f;

    /* renamed from: g  reason: collision with root package name */
    public static final Da f21473g;

    /* renamed from: h  reason: collision with root package name */
    public static final ReferenceQueue f21474h;

    /* renamed from: i  reason: collision with root package name */
    public static final ConcurrentHashMap f21475i;

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicBoolean f21476j;

    static {
        Ea ea2 = new Ea();
        f21467a = B6.f21329c;
        f21469c = new AtomicBoolean(false);
        f21472f = new ReentrantLock();
        f21473g = Da.f21413a;
        f21474h = new ReferenceQueue();
        f21475i = new ConcurrentHashMap();
        f21476j = new AtomicBoolean(false);
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a10 = I2.a("telemetry", Kb.b(), ea2);
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        f21470d = (TelemetryConfig) a10;
        Config a11 = I2.a("crashReporting", Kb.b(), ea2);
        kotlin.jvm.internal.r.e(a11, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        f21471e = (CrashConfig) a11;
    }

    public static C0894g5 a(String logType, String placementType, boolean z10) {
        kotlin.jvm.internal.r.g(logType, "logType");
        kotlin.jvm.internal.r.g(placementType, "placementType");
        Context context = Kb.d();
        if (context != null) {
            try {
                b();
                TelemetryConfig.LoggingConfig loggingConfig = f21470d.getLoggingConfig();
                double b10 = b(logType, placementType, loggingConfig);
                B6 logLevel = a(logType, placementType, loggingConfig);
                int maxNoOfEntries = loggingConfig.getMaxNoOfEntries();
                kotlin.jvm.internal.r.g(context, "context");
                kotlin.jvm.internal.r.g(logLevel, "logLevel");
                return new C0894g5(context, b10, logLevel, !loggingConfig.getEnabled(), z10, maxNoOfEntries, loggingConfig.getExpiry() * 1000, false);
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                return null;
            }
        }
        return null;
    }

    public static void b() {
        if (f21468b != null) {
            return;
        }
        ReentrantLock reentrantLock = f21472f;
        if (reentrantLock.tryLock()) {
            try {
                if (f21468b == null && f21469c.get()) {
                    Context d10 = Kb.d();
                    if (d10 != null) {
                        TelemetryConfig.LoggingConfig loggingConfig = f21470d.getLoggingConfig();
                        f21468b = new G6(d10, loggingConfig.getLoggingUrl(), loggingConfig.getRetryInterval() * 1000, loggingConfig.getExpiry(), loggingConfig.getMaxRetries(), loggingConfig.getMaxNoOfEntries());
                    }
                    G6 g62 = f21468b;
                    if (g62 != null) {
                        AbstractC0939j5.a(g62);
                    }
                }
                reentrantLock.unlock();
            } catch (Throwable th2) {
                f21472f.unlock();
                throw th2;
            }
        }
    }

    public static final void c() {
        boolean E;
        WeakReference weakReference;
        InterfaceC0879f5 interfaceC0879f5;
        while (f21469c.get()) {
            Reference remove = f21474h.remove();
            ConcurrentHashMap concurrentHashMap = f21475i;
            E = yj.z.E(concurrentHashMap.keySet(), remove);
            if (E) {
                xj.o oVar = (xj.o) concurrentHashMap.get(remove);
                if (oVar != null && (weakReference = (WeakReference) oVar.d()) != null && (interfaceC0879f5 = (InterfaceC0879f5) weakReference.get()) != null) {
                    ((C0894g5) interfaceC0879f5).a("ReferenceTracker", " reference " + ((String) oVar.c()) + " reference is GCed.");
                }
                kotlin.jvm.internal.k0.c(concurrentHashMap).remove(remove);
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (((WeakReference) ((xj.o) entry.getValue()).d()).get() == null) {
                    f21475i.remove(entry.getKey());
                }
            }
        }
    }

    public static B6 a(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return C6.a(loggingConfig.getBanner().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getBanner().getNonAb().getLogLevel());
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return C6.a(loggingConfig.getNative().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getNative().getNonAb().getLogLevel());
                }
                break;
            case -171121434:
                if (str.equals("intNative")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return C6.a(loggingConfig.getInt_native().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getInt_native().getNonAb().getLogLevel());
                }
                break;
            case 93166550:
                if (str.equals("audio")) {
                    return C6.a(loggingConfig.getAudio().getNonAb().getLogLevel());
                }
                break;
            case 1957200954:
                if (str.equals("intHtml")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return C6.a(loggingConfig.getInt_html().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getInt_html().getNonAb().getLogLevel());
                }
                break;
            case 1966366787:
                if (str.equals("getToken")) {
                    return C6.a(loggingConfig.getGetToken().getLogLevel());
                }
                break;
        }
        return f21467a;
    }

    public static double b(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return loggingConfig.getBanner().getAb().getSamplePercent();
                    }
                    return loggingConfig.getBanner().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case -1052618729:
                if (str.equals("native")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return loggingConfig.getNative().getAb().getSamplePercent();
                    }
                    return loggingConfig.getNative().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case -171121434:
                if (str.equals("intNative")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return loggingConfig.getInt_native().getAb().getSamplePercent();
                    }
                    return loggingConfig.getInt_native().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case 93166550:
                if (str.equals("audio")) {
                    return loggingConfig.getAudio().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case 1957200954:
                if (str.equals("intHtml")) {
                    if (kotlin.jvm.internal.r.b(str2, "AB")) {
                        return loggingConfig.getInt_html().getAb().getSamplePercent();
                    }
                    return loggingConfig.getInt_html().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case 1966366787:
                if (str.equals("getToken")) {
                    return loggingConfig.getGetToken().getSamplePercent();
                }
                return 0.01d;
            default:
                return 0.01d;
        }
    }

    public static void a(Object obj, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(obj, "obj");
        try {
            if (f21470d.getLoggingConfig().getEnabled()) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).a("RemoteLoggerComponent", "starting to track reference of " + obj);
                }
                if (interfaceC0879f5 != null) {
                    f21475i.put(new PhantomReference(obj, f21474h), new xj.o(obj.toString(), new WeakReference(interfaceC0879f5)));
                    if (f21476j.getAndSet(true)) {
                        return;
                    }
                    ScheduledExecutorService scheduledExecutorService = M6.f21708a;
                    Runnable runnable = new Runnable() { // from class: af.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            Ea.c();
                        }
                    };
                    kotlin.jvm.internal.r.g("RemoteLoggerComponent", "tag");
                    kotlin.jvm.internal.r.g(runnable, "runnable");
                    try {
                        M6.f21709b.submit(runnable);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof TelemetryConfig) {
            f21470d = (TelemetryConfig) config;
            G6 g62 = f21468b;
            if (g62 != null) {
                g62.f21519g.set(true);
            }
            f21468b = null;
            Runnable runnable = new Runnable() { // from class: af.y
                @Override // java.lang.Runnable
                public final void run() {
                    Ea.a();
                }
            };
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            kotlin.jvm.internal.r.g(runnable, "runnable");
            Xc.f22080a.execute(runnable);
        } else if (config instanceof CrashConfig) {
            f21471e = (CrashConfig) config;
        }
    }

    public static final void a() {
        b();
    }
}
