package com.ironsource;

import android.os.Bundle;
import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.yu;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ej implements cm, bd {

    /* renamed from: a */
    private final InterstitialAdRequest f24146a;

    /* renamed from: b */
    private final dm f24147b;

    /* renamed from: c */
    private final t0<InterstitialAd> f24148c;

    /* renamed from: d */
    private final l5 f24149d;

    /* renamed from: e */
    private final wn f24150e;

    /* renamed from: f */
    private final q3 f24151f;

    /* renamed from: g */
    private final c1<InterstitialAd> f24152g;

    /* renamed from: h */
    private final yu.c f24153h;

    /* renamed from: i */
    private final Executor f24154i;

    /* renamed from: j */
    private ib f24155j;

    /* renamed from: k */
    private yu f24156k;

    /* renamed from: l */
    private w4 f24157l;

    /* renamed from: m */
    private boolean f24158m;

    /* loaded from: classes4.dex */
    public static final class a implements yu.a {
        a() {
            ej.this = r1;
        }

        @Override // com.ironsource.yu.a
        public void a() {
            ej.this.a(wb.f28234a.s());
        }
    }

    public ej(InterstitialAdRequest adRequest, dm loadTaskConfig, t0<InterstitialAd> adLoadTaskListener, l5 auctionResponseFetcher, wn networkLoadApi, q3 analytics, c1<InterstitialAd> adObjectFactory, yu.c timerFactory, Executor taskFinishedExecutor) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(loadTaskConfig, "loadTaskConfig");
        kotlin.jvm.internal.r.g(adLoadTaskListener, "adLoadTaskListener");
        kotlin.jvm.internal.r.g(auctionResponseFetcher, "auctionResponseFetcher");
        kotlin.jvm.internal.r.g(networkLoadApi, "networkLoadApi");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(adObjectFactory, "adObjectFactory");
        kotlin.jvm.internal.r.g(timerFactory, "timerFactory");
        kotlin.jvm.internal.r.g(taskFinishedExecutor, "taskFinishedExecutor");
        this.f24146a = adRequest;
        this.f24147b = loadTaskConfig;
        this.f24148c = adLoadTaskListener;
        this.f24149d = auctionResponseFetcher;
        this.f24150e = networkLoadApi;
        this.f24151f = analytics;
        this.f24152g = adObjectFactory;
        this.f24153h = timerFactory;
        this.f24154i = taskFinishedExecutor;
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> a10 = qc.f26831a.a(bundle);
        for (String str : a10.keySet()) {
            String valueOf = String.valueOf(a10.get(str));
            j3.c.a aVar = j3.c.f24894a;
            aVar.a(new m3.l(str + cc.T + valueOf)).a(this.f24151f);
        }
    }

    @Override // com.ironsource.cm
    public void start() {
        Map<String, String> m10;
        this.f24155j = new ib();
        this.f24151f.a(new m3.s(this.f24147b.f()), new m3.n(this.f24147b.g().b()), new m3.b(this.f24146a.getAdId$mediationsdk_release()));
        j3.c.f24894a.a().a(this.f24151f);
        a(this.f24146a.getExtraParams());
        long h10 = this.f24147b.h();
        yu.c cVar = this.f24153h;
        yu.b bVar = new yu.b();
        bVar.b(h10);
        xj.e0 e0Var = xj.e0.f54843a;
        yu a10 = cVar.a(bVar);
        this.f24156k = a10;
        if (a10 != null) {
            a10.a(new a());
        }
        Object a11 = this.f24149d.a();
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
        q3 q3Var = this.f24151f;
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
        xi g10 = this.f24147b.g();
        ad adVar = new ad();
        adVar.a(this);
        Map<String, String> a13 = new pn().a();
        Map<String, String> a14 = qc.f26831a.a(this.f24146a.getExtraParams());
        tj a15 = new tj(this.f24146a.getProviderName$mediationsdk_release().value(), adVar).a(g10.b(xi.Bidder)).b(this.f24147b.i()).a(this.f24146a.getAdId$mediationsdk_release());
        m10 = yj.m0.m(a13, a14);
        sj adInstance = a15.a(m10).a();
        q3 q3Var2 = this.f24151f;
        String e11 = adInstance.e();
        kotlin.jvm.internal.r.f(e11, "adInstance.id");
        q3Var2.a(new m3.b(e11));
        yn ynVar = new yn(i5Var, this.f24147b.j());
        this.f24157l = new w4(new wi(this.f24146a.getInstanceId(), g10.b(), i5Var.a()), new com.ironsource.mediationsdk.d(), i5Var.c());
        j3.d.f24903a.c().a(this.f24151f);
        wn wnVar = this.f24150e;
        kotlin.jvm.internal.r.f(adInstance, "adInstance");
        wnVar.a(adInstance, ynVar);
    }

    public /* synthetic */ ej(InterstitialAdRequest interstitialAdRequest, dm dmVar, t0 t0Var, l5 l5Var, wn wnVar, q3 q3Var, c1 c1Var, yu.c cVar, Executor executor, int i10, kotlin.jvm.internal.j jVar) {
        this(interstitialAdRequest, dmVar, t0Var, l5Var, wnVar, q3Var, c1Var, (i10 & 128) != 0 ? new yu.d() : cVar, (i10 & 256) != 0 ? ig.f24794a.c() : executor);
    }

    public static final void a(ej this$0, IronSourceError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        if (this$0.f24158m) {
            return;
        }
        this$0.f24158m = true;
        yu yuVar = this$0.f24156k;
        if (yuVar != null) {
            yuVar.cancel();
        }
        j3.c.a aVar = j3.c.f24894a;
        m3.j jVar = new m3.j(error.getErrorCode());
        m3.k kVar = new m3.k(error.getErrorMessage());
        ib ibVar = this$0.f24155j;
        if (ibVar == null) {
            kotlin.jvm.internal.r.x("taskStartedTime");
            ibVar = null;
        }
        aVar.a(jVar, kVar, new m3.f(ib.a(ibVar))).a(this$0.f24151f);
        w4 w4Var = this$0.f24157l;
        if (w4Var != null) {
            w4Var.a("onAdInstanceDidFailToLoad");
        }
        this$0.f24148c.onAdLoadFailed(error);
    }

    public static final void a(ej this$0, sj adInstance) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInstance, "$adInstance");
        if (this$0.f24158m) {
            return;
        }
        this$0.f24158m = true;
        yu yuVar = this$0.f24156k;
        if (yuVar != null) {
            yuVar.cancel();
        }
        ib ibVar = this$0.f24155j;
        if (ibVar == null) {
            kotlin.jvm.internal.r.x("taskStartedTime");
            ibVar = null;
        }
        j3.c.f24894a.a(new m3.f(ib.a(ibVar))).a(this$0.f24151f);
        w4 w4Var = this$0.f24157l;
        if (w4Var != null) {
            w4Var.b("onAdInstanceDidLoad");
        }
        c1<InterstitialAd> c1Var = this$0.f24152g;
        w4 w4Var2 = this$0.f24157l;
        kotlin.jvm.internal.r.d(w4Var2);
        this$0.f24148c.a(c1Var.a(adInstance, w4Var2));
    }

    public final void a(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f24154i.execute(new hx(this, error));
    }

    @Override // com.ironsource.bd
    public void a(sj adInstance) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        this.f24154i.execute(new ix(this, adInstance));
    }

    @Override // com.ironsource.bd
    public void a(String description) {
        kotlin.jvm.internal.r.g(description, "description");
        a(wb.f28234a.c(description));
    }
}
