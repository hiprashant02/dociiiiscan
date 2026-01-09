package com.unity3d.ironsourceads.rewarded;

import com.ironsource.cm;
import com.ironsource.fm;
import com.ironsource.ig;
import com.ironsource.ln;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sq;
import java.util.concurrent.Executor;
import ji.a;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class RewardedAdLoader {
    public static final RewardedAdLoader INSTANCE = new RewardedAdLoader();

    /* renamed from: a */
    private static final Executor f40925a = ig.f24794a.c();

    private RewardedAdLoader() {
    }

    public static final void a(cm loadTask) {
        r.g(loadTask, "$loadTask");
        loadTask.start();
    }

    public static final void loadAd(RewardedAdRequest adRequest, RewardedAdLoaderListener listener) {
        r.g(adRequest, "adRequest");
        r.g(listener, "listener");
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: " + adRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(f40925a, new sq(adRequest, listener, ln.f25202e.a(IronSource.AD_UNIT.REWARDED_VIDEO), null, 8, null));
    }

    public final void internalLoadAd$mediationsdk_release(Executor executor, fm loadTaskProvider) {
        r.g(executor, "executor");
        r.g(loadTaskProvider, "loadTaskProvider");
        executor.execute(new a(loadTaskProvider.a()));
    }
}
