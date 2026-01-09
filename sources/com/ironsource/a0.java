package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.q1;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public abstract class a0 implements AdapterAdListener, NetworkInitializationListener {

    /* renamed from: a */
    private final w2 f23210a;

    /* renamed from: b */
    private final b0 f23211b;

    /* renamed from: c */
    private final h0 f23212c;

    /* renamed from: d */
    private WeakReference<e0> f23213d;

    /* renamed from: e */
    private f0 f23214e;

    /* renamed from: f */
    private final BaseAdAdapter<?, ?> f23215f;

    /* renamed from: g */
    private ib f23216g;

    /* renamed from: h */
    private ir f23217h;

    /* renamed from: i */
    private boolean f23218i;

    /* renamed from: j */
    private boolean f23219j;

    /* renamed from: k */
    private boolean f23220k;

    /* renamed from: l */
    private boolean f23221l;

    /* renamed from: m */
    private final AdData f23222m;

    /* renamed from: n */
    private final m5 f23223n;

    /* renamed from: o */
    private final m5 f23224o;

    /* renamed from: p */
    private final boolean f23225p;

    /* renamed from: q */
    private final String f23226q;

    /* renamed from: r */
    private final int f23227r;

    /* renamed from: s */
    private final String f23228s;

    /* renamed from: t */
    private final IronSource.AD_UNIT f23229t;

    /* renamed from: u */
    private final int f23230u;

    /* renamed from: v */
    private final i0 f23231v;

    /* loaded from: classes4.dex */
    public static final class a extends ir {
        a() {
            a0.this = r1;
        }

        @Override // com.ironsource.ir
        public void a() {
            long a10 = ib.a(a0.this.f23216g);
            IronLog ironLog = IronLog.INTERNAL;
            a0 a0Var = a0.this;
            ironLog.verbose(a0Var.a("Load duration = " + a10 + ", isBidder = " + a0.this.t()));
            a0.this.f23221l = true;
            a0.this.f().e().e().a(a10, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, false);
            a0.this.f().e().e().a(a10, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out", false);
            a0 a0Var2 = a0.this;
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("time out");
            kotlin.jvm.internal.r.f(buildLoadFailedError, "buildLoadFailedError(errorMessage)");
            a0Var2.a(buildLoadFailedError);
        }
    }

    public a0(w2 adTools, b0 instanceData, h0 adInstancePayload, e0 listener) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f23210a = adTools;
        this.f23211b = instanceData;
        this.f23212c = adInstancePayload;
        this.f23213d = new WeakReference<>(listener);
        this.f23222m = instanceData.g();
        this.f23223n = instanceData.n();
        this.f23224o = instanceData.p();
        this.f23225p = instanceData.j().j();
        this.f23226q = instanceData.r();
        this.f23227r = instanceData.s();
        this.f23228s = instanceData.w();
        this.f23229t = instanceData.h();
        this.f23230u = instanceData.v();
        this.f23231v = instanceData.t();
        BaseAdAdapter<?, ?> a10 = a(instanceData);
        this.f23215f = a10;
        adTools.e().a(new c0(adTools, instanceData, a10));
        adTools.e().a(new u4(instanceData.k()));
    }

    private final void A() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        try {
            F();
            z();
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "unexpected error while calling adapter.loadAd() - " + th2.getMessage();
            IronLog.INTERNAL.error(a(str));
            this.f23210a.e().h().g(str);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    private final void B() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        this.f23210a.e().a().a(k());
        e0 e0Var = this.f23213d.get();
        if (e0Var != null) {
            e0Var.a(this);
        }
    }

    private final void C() {
        gv h10;
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        f0 f0Var = null;
        ironLog.verbose(a(this, (String) null, 1, (Object) null));
        G();
        if (this.f23221l) {
            c();
            h10 = this.f23210a.e().h();
            str = "instance load success after it was already failed";
        } else if (this.f23219j) {
            h10 = this.f23210a.e().h();
            str = "instance load success after it was already loaded";
        } else {
            this.f23219j = true;
            long a10 = ib.a(this.f23216g);
            ironLog.verbose(a("Load duration = " + a10));
            this.f23210a.e().e().a(a10, false);
            a(q1.a.LoadedSuccessfully);
            f0 f0Var2 = this.f23214e;
            if (f0Var2 == null) {
                kotlin.jvm.internal.r.x("loadListener");
            } else {
                f0Var = f0Var2;
            }
            f0Var.a(this);
            return;
        }
        h10.f(str);
    }

    private final void D() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        if (this.f23220k) {
            this.f23210a.e().h().f("instance opened after it was already opened");
            return;
        }
        this.f23220k = true;
        this.f23210a.e().a().g(k());
        a(q1.a.ShowedSuccessfully);
        e0 e0Var = this.f23213d.get();
        if (e0Var != null) {
            e0Var.b(this);
        }
    }

    private final void E() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        G();
        if (this.f23221l) {
            return;
        }
        A();
    }

    private final void F() {
        G();
        a a10 = a();
        this.f23217h = a10;
        if (a10 != null) {
            this.f23210a.a((ir) a10, TimeUnit.SECONDS.toMillis(n()));
        }
    }

    private final void G() {
        ir irVar = this.f23217h;
        if (irVar != null) {
            this.f23210a.b(irVar);
            this.f23217h = null;
        }
    }

    private final a a() {
        return new a();
    }

    private final int n() {
        Integer f10 = this.f23211b.n().f();
        if (f10 != null && f10.intValue() > 0) {
            return f10.intValue();
        }
        return this.f23211b.i().h();
    }

    public abstract void a(j0 j0Var);

    public void b() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        G();
        this.f23210a.e().e().a(this.f23230u);
    }

    public void c() {
    }

    public final IronSource.AD_UNIT d() {
        return this.f23229t;
    }

    public LevelPlayAdInfo e() {
        String uuid = this.f23211b.i().b().b().toString();
        kotlin.jvm.internal.r.f(uuid, "instanceData.adUnitData.…roperties.adId.toString()");
        String c10 = this.f23211b.i().b().c();
        String ad_unit = this.f23211b.h().toString();
        kotlin.jvm.internal.r.f(ad_unit, "instanceData.adFormat.toString()");
        return new LevelPlayAdInfo(uuid, c10, ad_unit, this.f23211b.n().a(k()), this.f23211b.n().d(), null, null, 96, null);
    }

    public final m5 l() {
        return this.f23224o;
    }

    public final b0 m() {
        return this.f23211b;
    }

    public final String o() {
        return this.f23226q;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        a(new pw(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i10, String errorMessage) {
        kotlin.jvm.internal.r.g(adapterErrorType, "adapterErrorType");
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
        a(new qw(this, adapterErrorType, i10, errorMessage));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        a(new tw(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        a(new uw(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i10, String str) {
        a(new rw(this, i10, str));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        a(new sw(this));
    }

    public final String p() {
        return this.f23228s;
    }

    public final int q() {
        return this.f23227r;
    }

    public final i0 r() {
        return this.f23231v;
    }

    public final int s() {
        return this.f23230u;
    }

    public final boolean t() {
        return this.f23225p;
    }

    public final boolean u() {
        return this.f23221l;
    }

    public final boolean v() {
        return this.f23219j;
    }

    public final boolean w() {
        return this.f23218i;
    }

    public final boolean x() {
        return this.f23220k;
    }

    public boolean y() {
        return this.f23219j;
    }

    protected abstract void z();

    public static final void b(a0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.B();
    }

    public static final void c(a0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.C();
    }

    public static final void d(a0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.D();
    }

    public static final void e(a0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.E();
    }

    public final w2 f() {
        return this.f23210a;
    }

    public final BaseAdAdapter<?, ?> g() {
        return this.f23215f;
    }

    public final m5 h() {
        return this.f23223n;
    }

    public final AdData i() {
        return this.f23222m;
    }

    public final Placement j() {
        return this.f23211b.i().b().e();
    }

    public final String k() {
        return this.f23211b.i().l();
    }

    private final BaseAdAdapter<?, ?> a(b0 b0Var) {
        return b0Var.i().e().p() ? this.f23212c.b() : this.f23210a.a(b0Var);
    }

    public static /* synthetic */ String a(a0 a0Var, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return a0Var.a(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
    }

    public final String a(String str) {
        return this.f23210a.a(str, this.f23228s);
    }

    private final void a(int i10, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i10 + ", " + str));
        G();
        this.f23221l = true;
        a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i10, str, ib.a(this.f23216g));
        a(new IronSourceError(i10, str));
    }

    public static final void a(a0 this$0, int i10, String str) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a(i10, str);
    }

    public static final void a(a0 this$0, AdapterErrorType adapterErrorType, int i10, String errorMessage) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adapterErrorType, "$adapterErrorType");
        kotlin.jvm.internal.r.g(errorMessage, "$errorMessage");
        this$0.a(adapterErrorType, i10, errorMessage);
    }

    /* JADX WARN: Type inference failed for: r4v9, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    public final void a(f0 listener) {
        kotlin.jvm.internal.r.g(listener, "listener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a(this, (String) null, 1, (Object) null));
        this.f23214e = listener;
        this.f23218i = true;
        try {
            this.f23210a.e().e().a(false);
            this.f23216g = new ib();
            F();
            BaseAdAdapter<?, ?> baseAdAdapter = this.f23215f;
            kotlin.jvm.internal.r.d(baseAdAdapter);
            ?? networkAdapter = baseAdAdapter.getNetworkAdapter();
            if (networkAdapter != 0) {
                networkAdapter.init(this.f23211b.g(), ContextProvider.getInstance().getApplicationContext(), this);
            } else {
                String str = "loadAd - network adapter not available " + this.f23228s;
                ironLog.error(a(str));
                a(a2.c(this.f23211b.h()), str);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str2 = "loadAd - exception = " + th2.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str2));
            this.f23210a.e().h().g(str2);
            a(a2.c(this.f23211b.h()), str2);
        }
    }

    private final void a(AdapterErrorType adapterErrorType, int i10, String str) {
        long a10 = ib.a(this.f23216g);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + a10 + ", error = " + i10 + ", " + str));
        G();
        if (this.f23221l) {
            c();
            this.f23210a.e().h().f("instance load failed after it was already failed");
        } else if (this.f23219j) {
            this.f23210a.e().h().f("instance load failed after it was already loaded");
        } else {
            this.f23221l = true;
            c();
            a(adapterErrorType, i10, str, a10);
            a(new IronSourceError(i10, str));
        }
    }

    private final void a(AdapterErrorType adapterErrorType, int i10, String str, long j10) {
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
            this.f23210a.e().e().a(j10, i10);
        } else {
            this.f23210a.e().e().a(j10, i10, str, false);
        }
    }

    public final void a(IronSourceError ironSourceError) {
        a(q1.a.FailedToLoad);
        f0 f0Var = this.f23214e;
        if (f0Var == null) {
            kotlin.jvm.internal.r.x("loadListener");
            f0Var = null;
        }
        f0Var.a(ironSourceError, this);
    }

    public final void a(q1.a performance) {
        kotlin.jvm.internal.r.g(performance, "performance");
        this.f23211b.a(performance);
    }

    public final void a(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        this.f23210a.a(callback);
    }

    public final void a(boolean z10) {
        this.f23210a.e().a().a(z10);
    }
}
