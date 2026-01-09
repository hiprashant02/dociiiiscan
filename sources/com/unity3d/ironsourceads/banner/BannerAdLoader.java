package com.unity3d.ironsourceads.banner;

import com.ironsource.cm;
import com.ironsource.f7;
import com.ironsource.fm;
import com.ironsource.ig;
import com.ironsource.ln;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import hi.a;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class BannerAdLoader {
    public static final BannerAdLoader INSTANCE = new BannerAdLoader();

    /* renamed from: a */
    private static final Executor f40893a = ig.f24794a.c();

    private BannerAdLoader() {
    }

    public static final void a(cm loadTask) {
        r.g(loadTask, "$loadTask");
        loadTask.start();
    }

    public static final void loadAd(BannerAdRequest adRequest, BannerAdLoaderListener listener) {
        r.g(adRequest, "adRequest");
        r.g(listener, "listener");
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: " + adRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(f40893a, new f7(adRequest, listener, ln.f25202e.a(IronSource.AD_UNIT.BANNER), null, 8, null));
    }

    public final void internalLoadAd$mediationsdk_release(Executor executor, fm loadTaskProvider) {
        r.g(executor, "executor");
        r.g(loadTaskProvider, "loadTaskProvider");
        executor.execute(new a(loadTaskProvider.a()));
    }
}
