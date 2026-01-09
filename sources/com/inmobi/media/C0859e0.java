package com.inmobi.media;

import android.app.Activity;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C0859e0;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.e0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0859e0 implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static ScheduledExecutorService f22420a;

    /* renamed from: b  reason: collision with root package name */
    public static ExecutorService f22421b;

    /* renamed from: c  reason: collision with root package name */
    public static final xj.j f22422c;

    /* renamed from: d  reason: collision with root package name */
    public static C0829c0 f22423d;

    /* renamed from: e  reason: collision with root package name */
    public static AdConfig f22424e;

    static {
        xj.j a10;
        C0859e0 c0859e0 = new C0859e0();
        a10 = xj.l.a(C0844d0.f22360a);
        f22422c = a10;
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a11 = I2.a("ads", Kb.b(), c0859e0);
        kotlin.jvm.internal.r.e(a11, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        f22424e = (AdConfig) a11;
    }

    public static void a(long j10, final C0843d execute) {
        kotlin.jvm.internal.r.g(execute, "execute");
        ScheduledExecutorService scheduledExecutorService = f22420a;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(5, new ThreadFactoryC1029p5("AdQualityComponent-aqHandler"));
            kotlin.jvm.internal.r.f(newScheduledThreadPool, "newScheduledThreadPool(...)");
            f22420a = newScheduledThreadPool;
        }
        ScheduledExecutorService scheduledExecutorService2 = f22420a;
        if (scheduledExecutorService2 == null) {
            kotlin.jvm.internal.r.x("aqHandlerExecutor");
            scheduledExecutorService2 = null;
        }
        scheduledExecutorService2.schedule(new Runnable() { // from class: af.k5
            @Override // java.lang.Runnable
            public final void run() {
                C0859e0.b(jk.a.this);
            }
        }, j10, TimeUnit.MILLISECONDS);
    }

    public static final void b(jk.a tmp0) {
        kotlin.jvm.internal.r.g(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static void a(final C0828c execute) {
        kotlin.jvm.internal.r.g(execute, "execute");
        ExecutorService executorService = f22421b;
        if (executorService == null || executorService.isShutdown()) {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC1029p5("AdQualityComponent-aqBeacon"));
            kotlin.jvm.internal.r.f(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            f22421b = newSingleThreadExecutor;
        }
        ExecutorService executorService2 = f22421b;
        if (executorService2 == null) {
            kotlin.jvm.internal.r.x("aqBeaconExecutor");
            executorService2 = null;
        }
        executorService2.submit(new Runnable() { // from class: af.l5
            @Override // java.lang.Runnable
            public final void run() {
                C0859e0.a(jk.a.this);
            }
        });
    }

    public static final void a(jk.a tmp0) {
        kotlin.jvm.internal.r.g(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof AdConfig) {
            AdConfig adConfig = (AdConfig) config;
            f22424e = adConfig;
            C0829c0 c0829c0 = f22423d;
            if (c0829c0 != null) {
                kotlin.jvm.internal.r.g(adConfig, "adConfig");
                c0829c0.f22289a = adConfig;
                if (!c0829c0.f22290b.get()) {
                    if (adConfig.getAdQuality().getEnabled()) {
                        c0829c0.a();
                    }
                } else if (!c0829c0.f22290b.get() || adConfig.getAdQuality().getEnabled()) {
                } else {
                    kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
                    kotlin.jvm.internal.r.g("kill switch encountered. shut down.", "message");
                    Log.i("AdQualityBeaconExecutor", "kill switch encountered. shut down.");
                    c0829c0.f22290b.set(false);
                    ExecutorService executorService = f22421b;
                    if (executorService != null) {
                        executorService.shutdown();
                        try {
                            try {
                                executorService.shutdownNow();
                            } catch (InterruptedException unused) {
                                executorService.shutdownNow();
                                Thread.currentThread().interrupt();
                            }
                        } catch (Exception e10) {
                            kotlin.jvm.internal.r.g("AdQualityComponent", "tag");
                            kotlin.jvm.internal.r.g("shutdown fail", "message");
                            Log.e("AdQualityComponent", "shutdown fail", e10);
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        }
    }

    public static void a(Activity activity, Ya renderView, String beaconUrl, boolean z10, JSONObject extras, La listener) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(renderView, "renderView");
        kotlin.jvm.internal.r.g(beaconUrl, "url");
        kotlin.jvm.internal.r.g(extras, "extras");
        kotlin.jvm.internal.r.g(listener, "listener");
        C0994n0 adQualityManager = renderView.getAdQualityManager();
        adQualityManager.getClass();
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(beaconUrl, "url");
        kotlin.jvm.internal.r.g(extras, "extras");
        kotlin.jvm.internal.r.g(listener, "listener");
        C0829c0 c0829c0 = null;
        if (extras.length() > 0 && beaconUrl.length() > 0) {
            adQualityManager.f22752j = beaconUrl;
            adQualityManager.f22753k = extras;
            adQualityManager.a("report ad starting");
            if (z10) {
                adQualityManager.a("report ad capture");
                adQualityManager.a(activity, 0L, true, listener);
            } else {
                adQualityManager.a("report ad report");
                adQualityManager.a(new AdQualityResult("", null, beaconUrl, extras.toString()), false);
            }
        } else {
            listener.f21687a.b("window.mraidview.broadcastEvent('AdReportFailed')");
            adQualityManager.a((Exception) null, "Incorrect parameters for reporting. url - " + beaconUrl + " , extras - " + extras);
        }
        C0829c0 c0829c02 = f22423d;
        if (c0829c02 == null) {
            kotlin.jvm.internal.r.x("executor");
        } else {
            c0829c0 = c0829c02;
        }
        c0829c0.getClass();
        kotlin.jvm.internal.r.g(beaconUrl, "beaconUrl");
        kotlin.jvm.internal.r.g(listener, "listener");
        c0829c0.f22292d.put(beaconUrl, new WeakReference(listener));
        String creativeID = renderView.getCreativeID();
        if (creativeID.length() > 0) {
            xj.j jVar = f22422c;
            if (((CopyOnWriteArrayList) jVar.getValue()).size() < f22424e.getAdReport().getCridls()) {
                ((CopyOnWriteArrayList) jVar.getValue()).add(creativeID);
            }
        }
    }

    public static void a(Ya view, Ya renderView, String beaconUrl, boolean z10, JSONObject extras, La listener) {
        kotlin.jvm.internal.r.g(view, "adView");
        kotlin.jvm.internal.r.g(renderView, "renderView");
        kotlin.jvm.internal.r.g(beaconUrl, "url");
        kotlin.jvm.internal.r.g(extras, "extras");
        kotlin.jvm.internal.r.g(listener, "listener");
        C0994n0 adQualityManager = renderView.getAdQualityManager();
        adQualityManager.getClass();
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(beaconUrl, "url");
        kotlin.jvm.internal.r.g(extras, "extras");
        kotlin.jvm.internal.r.g(listener, "listener");
        C0829c0 c0829c0 = null;
        if (extras.length() > 0 && beaconUrl.length() > 0) {
            adQualityManager.f22752j = beaconUrl;
            adQualityManager.f22753k = extras;
            if (z10) {
                adQualityManager.a(view, 0L, true, listener);
            } else {
                adQualityManager.a(new AdQualityResult("", null, beaconUrl, extras.toString()), false);
            }
        } else {
            listener.f21687a.b("window.mraidview.broadcastEvent('AdReportFailed')");
            adQualityManager.a((Exception) null, "Incorrect parameters for reporting. url - " + beaconUrl + " , extras - " + extras);
        }
        C0829c0 c0829c02 = f22423d;
        if (c0829c02 == null) {
            kotlin.jvm.internal.r.x("executor");
        } else {
            c0829c0 = c0829c02;
        }
        c0829c0.getClass();
        kotlin.jvm.internal.r.g(beaconUrl, "beaconUrl");
        kotlin.jvm.internal.r.g(listener, "listener");
        c0829c0.f22292d.put(beaconUrl, new WeakReference(listener));
        String creativeID = renderView.getCreativeID();
        if (creativeID.length() > 0) {
            xj.j jVar = f22422c;
            if (((CopyOnWriteArrayList) jVar.getValue()).size() < f22424e.getAdReport().getCridls()) {
                ((CopyOnWriteArrayList) jVar.getValue()).add(creativeID);
            }
        }
    }
}
