package com.ironsource;

import com.ironsource.i7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.List;
/* loaded from: classes4.dex */
public final class xu extends i7 implements m2, y1 {

    /* renamed from: d */
    private final o1 f28405d;

    /* renamed from: e */
    private final w6 f28406e;

    /* renamed from: f */
    private final j7 f28407f;

    /* renamed from: g */
    private final n6 f28408g;

    /* renamed from: h */
    private fv f28409h;

    /* renamed from: i */
    private final w3 f28410i;

    /* renamed from: j */
    private final vv f28411j;

    /* renamed from: k */
    private final lm f28412k;

    /* renamed from: l */
    private a f28413l;

    /* renamed from: m */
    private a f28414m;

    /* renamed from: n */
    private boolean f28415n;

    /* renamed from: o */
    private boolean f28416o;

    /* renamed from: p */
    private t1 f28417p;

    /* renamed from: q */
    private IronSourceError f28418q;

    /* loaded from: classes4.dex */
    public final class a {

        /* renamed from: a */
        private final l6 f28419a;

        /* renamed from: b */
        public t1 f28420b;

        /* renamed from: c */
        private boolean f28421c;

        /* renamed from: d */
        final /* synthetic */ xu f28422d;

        public a(xu xuVar, n6 bannerAdUnitFactory, boolean z10) {
            kotlin.jvm.internal.r.g(bannerAdUnitFactory, "bannerAdUnitFactory");
            this.f28422d = xuVar;
            this.f28419a = bannerAdUnitFactory.a(z10);
            this.f28421c = true;
        }

        public final t1 a() {
            t1 t1Var = this.f28420b;
            if (t1Var != null) {
                return t1Var;
            }
            kotlin.jvm.internal.r.x("adUnitCallback");
            return null;
        }

        public final l6 b() {
            return this.f28419a;
        }

        public final boolean c() {
            return this.f28421c;
        }

        public final boolean d() {
            return this.f28419a.d().a();
        }

        public final void e() {
            this.f28419a.a((m2) this.f28422d);
        }

        public final void a(t1 t1Var) {
            kotlin.jvm.internal.r.g(t1Var, "<set-?>");
            this.f28420b = t1Var;
        }

        public final void b(boolean z10) {
            this.f28421c = z10;
        }

        public final void a(boolean z10) {
            this.f28419a.a(z10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu(o1 adTools, w6 bannerContainer, i7.b config, j6 bannerAdProperties, j7 bannerStrategyListener, n6 bannerAdUnitFactory) {
        super(config, bannerAdProperties);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(bannerContainer, "bannerContainer");
        kotlin.jvm.internal.r.g(config, "config");
        kotlin.jvm.internal.r.g(bannerAdProperties, "bannerAdProperties");
        kotlin.jvm.internal.r.g(bannerStrategyListener, "bannerStrategyListener");
        kotlin.jvm.internal.r.g(bannerAdUnitFactory, "bannerAdUnitFactory");
        this.f28405d = adTools;
        this.f28406e = bannerContainer;
        this.f28407f = bannerStrategyListener;
        this.f28408g = bannerAdUnitFactory;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(o1.a(adTools, "refresh interval: " + d() + ", auto refresh: " + e(), (String) null, 2, (Object) null));
        this.f28410i = new w3(adTools.b());
        this.f28411j = new vv(bannerContainer);
        this.f28412k = new lm(e() ^ true);
        this.f28414m = new a(this, bannerAdUnitFactory, true);
        this.f28416o = true;
    }

    private final void k() {
        this.f28407f.c(this.f28418q);
        this.f28417p = null;
        this.f28418q = null;
    }

    private final void l() {
        this.f28416o = false;
        this.f28414m.b().a(this.f28406e.getViewBinder(), this);
        this.f28407f.a(this.f28414m.a());
        a aVar = this.f28413l;
        if (aVar != null) {
            aVar.a(false);
        }
        this.f28413l = this.f28414m;
        i();
        a(this.f28411j, this.f28410i, this.f28412k);
    }

    @Override // com.ironsource.m2
    public void a(IronSourceError ironSourceError) {
        this.f28414m.b(false);
        this.f28418q = ironSourceError;
        if (this.f28416o) {
            k();
            a(this.f28410i, this.f28412k);
        } else if (this.f28415n) {
            k();
            i();
            a(this.f28410i, this.f28412k);
        }
    }

    @Override // com.ironsource.i7
    public void c() {
        this.f28410i.e();
        this.f28411j.e();
        fv fvVar = this.f28409h;
        if (fvVar != null) {
            fvVar.c();
        }
        this.f28409h = null;
        a aVar = this.f28413l;
        if (aVar != null) {
            aVar.a(true);
        }
        this.f28414m.a(true);
    }

    @Override // com.ironsource.i7
    public void f() {
        this.f28414m.e();
    }

    @Override // com.ironsource.i7
    public void g() {
        if (e()) {
            this.f28412k.e();
        }
    }

    @Override // com.ironsource.i7
    public void h() {
        if (e()) {
            this.f28412k.f();
        }
    }

    public static final void a(xu this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f28415n = true;
        if (this$0.f28414m.d()) {
            this$0.l();
            return;
        }
        this$0.k();
        if (this$0.f28414m.c()) {
            return;
        }
        this$0.i();
        this$0.a(this$0.f28410i, this$0.f28412k);
    }

    private final void i() {
        if (e()) {
            a aVar = new a(this, this.f28408g, false);
            this.f28414m = aVar;
            aVar.e();
        }
    }

    private final void j() {
        this.f28405d.a(new n20(this));
    }

    @Override // com.ironsource.y1
    public void b() {
        this.f28407f.f();
    }

    @Override // com.ironsource.m2
    public void c(t1 adUnitCallback) {
        kotlin.jvm.internal.r.g(adUnitCallback, "adUnitCallback");
        this.f28414m.a(adUnitCallback);
        this.f28414m.b(false);
        if (this.f28415n || this.f28416o) {
            l();
        }
    }

    public static final void a(xu this$0, hp[] triggers) {
        List L;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(triggers, "$triggers");
        this$0.f28415n = false;
        fv fvVar = this$0.f28409h;
        if (fvVar != null) {
            fvVar.c();
        }
        o1 o1Var = this$0.f28405d;
        l20 l20Var = new l20(this$0);
        long d10 = this$0.d();
        L = yj.n.L(triggers);
        this$0.f28409h = new fv(o1Var, l20Var, d10, L);
    }

    @Override // com.ironsource.y1
    public void b(IronSourceError ironSourceError) {
        this.f28407f.d(ironSourceError);
    }

    private final void a(hp... hpVarArr) {
        this.f28405d.c(new m20(this, hpVarArr));
    }

    public static final void b(xu this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.j();
    }
}
