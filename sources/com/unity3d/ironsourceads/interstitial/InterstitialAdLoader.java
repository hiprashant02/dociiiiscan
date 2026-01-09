package com.unity3d.ironsourceads.interstitial;

import com.ironsource.cm;
import com.ironsource.fm;
import com.ironsource.hj;
import com.ironsource.ig;
import com.ironsource.ln;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import ii.a;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InterstitialAdLoader {
    public static final InterstitialAdLoader INSTANCE = new InterstitialAdLoader();

    /* renamed from: a */
    private static final Executor f40912a = ig.f24794a.c();

    private InterstitialAdLoader() {
    }

    public static final void a(cm loadTask) {
        r.g(loadTask, "$loadTask");
        loadTask.start();
    }

    public static final void loadAd(InterstitialAdRequest adRequest, InterstitialAdLoaderListener listener) {
        r.g(adRequest, "adRequest");
        r.g(listener, "listener");
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: " + adRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(f40912a, new hj(adRequest, listener, ln.f25202e.a(IronSource.AD_UNIT.INTERSTITIAL), null, 8, null));
    }

    public final void internalLoadAd$mediationsdk_release(Executor executor, fm loadTaskProvider) {
        r.g(executor, "executor");
        r.g(loadTaskProvider, "loadTaskProvider");
        executor.execute(new a(loadTaskProvider.a()));
    }
}
