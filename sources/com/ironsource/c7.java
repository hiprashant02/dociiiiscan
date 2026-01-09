package com.ironsource;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.environment.ContextProvider;
import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.yu;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class c7 implements cm, a6 {

    /* renamed from: a */
    private final BannerAdRequest f23797a;

    /* renamed from: b */
    private final AdSize f23798b;

    /* renamed from: c */
    private final l5 f23799c;

    /* renamed from: d */
    private final dm f23800d;

    /* renamed from: e */
    private final wn f23801e;

    /* renamed from: f */
    private final q3 f23802f;

    /* renamed from: g */
    private final t0<BannerAdView> f23803g;

    /* renamed from: h */
    private final d6 f23804h;

    /* renamed from: i */
    private final yu.c f23805i;

    /* renamed from: j */
    private final Executor f23806j;

    /* renamed from: k */
    private ib f23807k;

    /* renamed from: l */
    private yu f23808l;

    /* renamed from: m */
    private w4 f23809m;

    /* renamed from: n */
    private boolean f23810n;

    /* loaded from: classes4.dex */
    public static final class a implements yu.a {
        a() {
            c7.this = r1;
        }

        @Override // com.ironsource.yu.a
        public void a() {
            c7.this.a(wb.f28234a.s());
        }
    }

    public c7(BannerAdRequest adRequest, AdSize size, l5 auctionResponseFetcher, dm loadTaskConfig, wn networkLoadApi, q3 analytics, t0<BannerAdView> adLoadTaskListener, d6 adLayoutFactory, yu.c timerFactory, Executor taskFinishedExecutor) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(size, "size");
        kotlin.jvm.internal.r.g(auctionResponseFetcher, "auctionResponseFetcher");
        kotlin.jvm.internal.r.g(loadTaskConfig, "loadTaskConfig");
        kotlin.jvm.internal.r.g(networkLoadApi, "networkLoadApi");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(adLoadTaskListener, "adLoadTaskListener");
        kotlin.jvm.internal.r.g(adLayoutFactory, "adLayoutFactory");
        kotlin.jvm.internal.r.g(timerFactory, "timerFactory");
        kotlin.jvm.internal.r.g(taskFinishedExecutor, "taskFinishedExecutor");
        this.f23797a = adRequest;
        this.f23798b = size;
        this.f23799c = auctionResponseFetcher;
        this.f23800d = loadTaskConfig;
        this.f23801e = networkLoadApi;
        this.f23802f = analytics;
        this.f23803g = adLoadTaskListener;
        this.f23804h = adLayoutFactory;
        this.f23805i = timerFactory;
        this.f23806j = taskFinishedExecutor;
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> a10 = qc.f26831a.a(bundle);
        for (String str : a10.keySet()) {
            String valueOf = String.valueOf(a10.get(str));
            j3.c.a aVar = j3.c.f24894a;
            aVar.a(new m3.l(str + cc.T + valueOf)).a(this.f23802f);
        }
    }

    @Override // com.ironsource.a6
    public void onBannerLoadFail(String description) {
        kotlin.jvm.internal.r.g(description, "description");
        a(wb.f28234a.c(description));
    }

    @Override // com.ironsource.a6
    public void onBannerLoadSuccess(sj adInstance, wg adContainer) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        this.f23806j.execute(new xw(this, adInstance, adContainer));
    }

    @Override // com.ironsource.cm
    public void start() {
        Map<String, String> m10;
        this.f23807k = new ib();
        this.f23802f.a(new m3.s(this.f23800d.f()), new m3.n(this.f23800d.g().b()), new m3.c(this.f23798b), new m3.b(this.f23797a.getAdId$mediationsdk_release()));
        j3.c.f24894a.a().a(this.f23802f);
        a(this.f23797a.getExtraParams());
        long h10 = this.f23800d.h();
        yu.c cVar = this.f23805i;
        yu.b bVar = new yu.b();
        bVar.b(h10);
        xj.e0 e0Var = xj.e0.f54843a;
        yu a10 = cVar.a(bVar);
        this.f23808l = a10;
        if (a10 != null) {
            a10.a(new a());
        }
        Object a11 = this.f23799c.a();
        Throwable e10 = xj.p.e(a11);
        if (e10 != null) {
            kotlin.jvm.internal.r.e(e10, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.error.ISException");
            a(((rg) e10).a());
            a11 = null;
        }
        i5 i5Var = (i5) a11;
        if (i5Var == null) {
            return;
        }
        q3 q3Var = this.f23802f;
        String b10 = i5Var.b();
        if (b10 != null) {
            q3Var.a(new m3.d(b10));
        }
        JSONObject f10 = i5Var.f();
        if (f10 != null) {
            q3Var.a(new m3.m(f10));
        }
        String a12 = i5Var.a();
        if (a12 != null) {
            q3Var.a(new m3.g(a12));
        }
        xi g10 = this.f23800d.g();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        ug ugVar = new ug(AdapterUtils.dpToPixels(applicationContext, this.f23798b.getWidth()), AdapterUtils.dpToPixels(applicationContext, this.f23798b.getHeight()), this.f23798b.getSizeDescription());
        lo loVar = new lo();
        loVar.a(this);
        Map<String, String> a13 = new pn().a();
        Map<String, String> a14 = qc.f26831a.a(this.f23797a.getExtraParams());
        tj a15 = new tj(this.f23797a.getProviderName$mediationsdk_release().value(), loVar).a(g10.b(xi.Bidder)).a(ugVar).b(this.f23800d.i()).a(this.f23797a.getAdId$mediationsdk_release());
        m10 = yj.m0.m(a13, a14);
        sj adInstance = a15.a(m10).a();
        yn ynVar = new yn(i5Var, this.f23800d.j());
        this.f23809m = new w4(new wi(this.f23797a.getInstanceId(), g10.b(), i5Var.a()), new com.ironsource.mediationsdk.d(), i5Var.c());
        j3.d.f24903a.c().a(this.f23802f);
        wn wnVar = this.f23801e;
        kotlin.jvm.internal.r.f(adInstance, "adInstance");
        wnVar.a(adInstance, ynVar);
    }

    public /* synthetic */ c7(BannerAdRequest bannerAdRequest, AdSize adSize, l5 l5Var, dm dmVar, wn wnVar, q3 q3Var, t0 t0Var, d6 d6Var, yu.c cVar, Executor executor, int i10, kotlin.jvm.internal.j jVar) {
        this(bannerAdRequest, adSize, l5Var, dmVar, wnVar, q3Var, t0Var, d6Var, (i10 & 256) != 0 ? new yu.d() : cVar, (i10 & 512) != 0 ? ig.f24794a.c() : executor);
    }

    public static final void a(c7 this$0, IronSourceError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        if (this$0.f23810n) {
            return;
        }
        this$0.f23810n = true;
        yu yuVar = this$0.f23808l;
        if (yuVar != null) {
            yuVar.cancel();
        }
        j3.c.a aVar = j3.c.f24894a;
        m3.j jVar = new m3.j(error.getErrorCode());
        m3.k kVar = new m3.k(error.getErrorMessage());
        ib ibVar = this$0.f23807k;
        if (ibVar == null) {
            kotlin.jvm.internal.r.x("taskStartedTime");
            ibVar = null;
        }
        aVar.a(jVar, kVar, new m3.f(ib.a(ibVar))).a(this$0.f23802f);
        w4 w4Var = this$0.f23809m;
        if (w4Var != null) {
            w4Var.a("onBannerLoadFail");
        }
        this$0.f23803g.onAdLoadFailed(error);
    }

    public static final void a(c7 this$0, sj adInstance, wg adContainer) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInstance, "$adInstance");
        kotlin.jvm.internal.r.g(adContainer, "$adContainer");
        if (this$0.f23810n) {
            return;
        }
        this$0.f23810n = true;
        yu yuVar = this$0.f23808l;
        if (yuVar != null) {
            yuVar.cancel();
        }
        ib ibVar = this$0.f23807k;
        if (ibVar == null) {
            kotlin.jvm.internal.r.x("taskStartedTime");
            ibVar = null;
        }
        j3.c.f24894a.a(new m3.f(ib.a(ibVar))).a(this$0.f23802f);
        w4 w4Var = this$0.f23809m;
        if (w4Var != null) {
            w4Var.b("onBannerLoadSuccess");
        }
        d6 d6Var = this$0.f23804h;
        w4 w4Var2 = this$0.f23809m;
        kotlin.jvm.internal.r.d(w4Var2);
        this$0.f23803g.a(d6Var.a(adInstance, adContainer, w4Var2));
    }

    public final void a(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f23806j.execute(new yw(this, error));
    }
}
