package com.ironsource;

import com.ironsource.i7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.List;
/* loaded from: classes4.dex */
public final class wu extends i7 implements m2, y1 {

    /* renamed from: d */
    private final o1 f28302d;

    /* renamed from: e */
    private final w6 f28303e;

    /* renamed from: f */
    private final j7 f28304f;

    /* renamed from: g */
    private final n6 f28305g;

    /* renamed from: h */
    private fv f28306h;

    /* renamed from: i */
    private final w3 f28307i;

    /* renamed from: j */
    private final vv f28308j;

    /* renamed from: k */
    private final lm f28309k;

    /* renamed from: l */
    private a f28310l;

    /* renamed from: m */
    private a f28311m;

    /* loaded from: classes4.dex */
    public final class a {

        /* renamed from: a */
        private final l6 f28312a;

        /* renamed from: b */
        public t1 f28313b;

        /* renamed from: c */
        final /* synthetic */ wu f28314c;

        public a(wu wuVar, n6 bannerAdUnitFactory, boolean z10) {
            kotlin.jvm.internal.r.g(bannerAdUnitFactory, "bannerAdUnitFactory");
            this.f28314c = wuVar;
            this.f28312a = bannerAdUnitFactory.a(z10);
        }

        public final t1 a() {
            t1 t1Var = this.f28313b;
            if (t1Var != null) {
                return t1Var;
            }
            kotlin.jvm.internal.r.x("adUnitCallback");
            return null;
        }

        public final l6 b() {
            return this.f28312a;
        }

        public final j1 c() {
            return this.f28312a.d();
        }

        public final void d() {
            this.f28312a.a((m2) this.f28314c);
        }

        public final void a(t1 t1Var) {
            kotlin.jvm.internal.r.g(t1Var, "<set-?>");
            this.f28313b = t1Var;
        }

        public final void a(boolean z10) {
            this.f28312a.a(z10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(o1 adTools, w6 bannerContainer, i7.b config, j6 bannerAdProperties, j7 bannerStrategyListener, n6 bannerAdUnitFactory) {
        super(config, bannerAdProperties);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(bannerContainer, "bannerContainer");
        kotlin.jvm.internal.r.g(config, "config");
        kotlin.jvm.internal.r.g(bannerAdProperties, "bannerAdProperties");
        kotlin.jvm.internal.r.g(bannerStrategyListener, "bannerStrategyListener");
        kotlin.jvm.internal.r.g(bannerAdUnitFactory, "bannerAdUnitFactory");
        this.f28302d = adTools;
        this.f28303e = bannerContainer;
        this.f28304f = bannerStrategyListener;
        this.f28305g = bannerAdUnitFactory;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(o1.a(adTools, "refresh interval: " + d() + ", auto refresh: " + e(), (String) null, 2, (Object) null));
        this.f28307i = new w3(adTools.b());
        this.f28308j = new vv(bannerContainer);
        this.f28309k = new lm(e() ^ true);
        this.f28311m = new a(this, bannerAdUnitFactory, true);
    }

    @Override // com.ironsource.m2
    public void a(IronSourceError ironSourceError) {
        this.f28304f.c(ironSourceError);
        a(this.f28307i, this.f28309k);
    }

    @Override // com.ironsource.y1
    public void b() {
        this.f28304f.f();
    }

    @Override // com.ironsource.i7
    public void c() {
        this.f28307i.e();
        this.f28308j.e();
        fv fvVar = this.f28306h;
        if (fvVar != null) {
            fvVar.c();
        }
        this.f28306h = null;
        a aVar = this.f28310l;
        if (aVar != null) {
            aVar.a(true);
        }
        this.f28310l = null;
        this.f28311m.a(true);
    }

    @Override // com.ironsource.i7
    public void f() {
        this.f28311m.d();
    }

    @Override // com.ironsource.i7
    public void g() {
        if (e()) {
            this.f28309k.e();
        }
    }

    @Override // com.ironsource.i7
    public void h() {
        if (e()) {
            this.f28309k.f();
        }
    }

    private final void a(t1 t1Var) {
        this.f28311m.a(t1Var);
        this.f28311m.b().a(this.f28303e.getViewBinder(), this);
        this.f28304f.a(this.f28311m.a());
        a aVar = this.f28310l;
        if (aVar != null) {
            aVar.a(false);
        }
        this.f28310l = null;
    }

    private final void i() {
        this.f28310l = this.f28311m;
        a aVar = new a(this, this.f28305g, false);
        this.f28311m = aVar;
        aVar.d();
    }

    private final void j() {
        this.f28302d.a(new d20(this));
    }

    @Override // com.ironsource.y1
    public void b(IronSourceError ironSourceError) {
        this.f28304f.d(ironSourceError);
    }

    @Override // com.ironsource.m2
    public void c(t1 adUnitCallback) {
        kotlin.jvm.internal.r.g(adUnitCallback, "adUnitCallback");
        a(adUnitCallback);
        a(this.f28308j, this.f28307i, this.f28309k);
    }

    public static final void a(wu this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.i();
    }

    public static final void b(wu this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.j();
    }

    public static final void a(wu this$0, hp[] triggers) {
        List L;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(triggers, "$triggers");
        o1 o1Var = this$0.f28302d;
        c20 c20Var = new c20(this$0);
        long d10 = this$0.d();
        L = yj.n.L(triggers);
        this$0.f28306h = new fv(o1Var, c20Var, d10, L);
    }

    private final void a(hp... hpVarArr) {
        this.f28302d.c(new b20(this, hpVarArr));
    }
}
