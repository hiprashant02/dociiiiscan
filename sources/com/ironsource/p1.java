package com.ironsource;

import com.ironsource.e2;
import com.ironsource.j1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.vt;
import java.lang.ref.WeakReference;
import kotlin.time.DurationUnit;
import rk.a;
/* loaded from: classes4.dex */
public abstract class p1 {

    /* renamed from: a */
    private final w1 f26570a;

    /* renamed from: b */
    private final me f26571b;

    /* renamed from: c */
    private final w2 f26572c;

    /* renamed from: d */
    private m2 f26573d;

    /* renamed from: e */
    private y1 f26574e;

    /* renamed from: f */
    private final zv f26575f;

    /* renamed from: g */
    private final WeakReference<k2> f26576g;

    /* renamed from: h */
    private ib f26577h;

    /* renamed from: i */
    private vt.a f26578i;

    /* renamed from: j */
    private final ac f26579j;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public class a implements e0 {
        public a() {
            p1.this = r1;
        }

        @Override // com.ironsource.e0
        public void a(a0 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            p1.this.f26579j.a().a(p1.this.h());
            k2 k2Var = (k2) p1.this.f26576g.get();
            if (k2Var != null) {
                k2Var.c();
            }
        }

        @Override // com.ironsource.e0
        public void b(a0 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            IronLog.INTERNAL.verbose(p1.this.a(instance.p()));
            p1.this.k().b(instance);
            p1.this.f26579j.a().g(p1.this.h());
            p1.this.f().m().b(p1.this.e().b().a());
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements gw {
        b() {
            p1.this = r1;
        }

        @Override // com.ironsource.gw
        public void a(int i10, String errorReason) {
            kotlin.jvm.internal.r.g(errorReason, "errorReason");
            p1.this.a(i10, errorReason);
        }

        @Override // com.ironsource.gw
        public void b(a0 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            p1.this.f26579j.e().a(ib.a(p1.this.f26577h), p1.this.e().u());
            m2 j10 = p1.this.j();
            if (j10 != null) {
                j10.c(new t1(p1.this, instance.e()));
            }
            p1.this.l();
        }

        @Override // com.ironsource.gw
        public void a(a0 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            p1.this.f().e().a().e(p1.this.h());
            m2 j10 = p1.this.j();
            if (j10 != null) {
                j10.b(new t1(p1.this, instance.e()));
            }
            p1.this.l();
        }
    }

    public p1(o1 adTools, w1 adUnitData, k2 listener, me taskScheduler) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(listener, "listener");
        kotlin.jvm.internal.r.g(taskScheduler, "taskScheduler");
        this.f26570a = adUnitData;
        this.f26571b = taskScheduler;
        w2 w2Var = new w2(adTools, adUnitData, e2.b.MEDIATION);
        this.f26572c = w2Var;
        this.f26575f = new zv(w2Var, adUnitData, c());
        this.f26576g = new WeakReference<>(listener);
        this.f26579j = w2Var.e();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adFormat = " + adUnitData.b().a() + ", adUnitId = " + adUnitData.b().c());
    }

    public final void l() {
        IronLog.INTERNAL.verbose(a("starting expiration scheduled task"));
        vt.a aVar = this.f26578i;
        if (aVar != null) {
            aVar.a();
        }
        long b10 = this.f26572c.b(this.f26570a.b().d());
        me meVar = this.f26571b;
        wz wzVar = new wz(this);
        a.C0692a c0692a = rk.a.f51954b;
        this.f26578i = meVar.a(wzVar, rk.c.s(b10, DurationUnit.MILLISECONDS));
    }

    protected abstract d0 a();

    public r1 b() {
        return new r1(this.f26570a.b());
    }

    public j1 d() {
        return this.f26575f.c() ? j1.b.f24874a : new j1.a(null, 1, null);
    }

    protected final w1 e() {
        return this.f26570a;
    }

    public final Placement g() {
        return this.f26570a.b().e();
    }

    protected final String h() {
        return this.f26570a.l();
    }

    public final y1 i() {
        return this.f26574e;
    }

    protected final m2 j() {
        return this.f26573d;
    }

    protected final zv k() {
        return this.f26575f;
    }

    public /* synthetic */ p1(o1 o1Var, w1 w1Var, k2 k2Var, me meVar, int i10, kotlin.jvm.internal.j jVar) {
        this(o1Var, w1Var, k2Var, (i10 & 8) != 0 ? new me(ne.a(o1Var.a())) : meVar);
    }

    private final b c() {
        return new b();
    }

    public static final void e(p1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        m2 m2Var = this$0.f26573d;
        if (m2Var != null) {
            m2Var.a();
        }
    }

    public final String a(String str) {
        return o1.a(this.f26572c, str, (String) null, 2, (Object) null);
    }

    public final w2 f() {
        return this.f26572c;
    }

    public final void a(int i10, String errorReason) {
        kotlin.jvm.internal.r.g(errorReason, "errorReason");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("errorCode = " + i10 + ", errorReason = " + errorReason));
        this.f26579j.e().a(ib.a(this.f26577h), i10, errorReason, this.f26570a.u());
        m2 m2Var = this.f26573d;
        if (m2Var != null) {
            m2Var.a(new IronSourceError(i10, errorReason));
        }
    }

    protected final void b(m2 m2Var) {
        this.f26573d = m2Var;
    }

    public final void a(j0 adInstancePresenter, y1 displayListener) {
        kotlin.jvm.internal.r.g(adInstancePresenter, "adInstancePresenter");
        kotlin.jvm.internal.r.g(displayListener, "displayListener");
        this.f26574e = displayListener;
        vt.a aVar = this.f26578i;
        if (aVar != null) {
            aVar.a();
        }
        this.f26575f.a(adInstancePresenter);
    }

    public final void a(m2 loadListener) {
        kotlin.jvm.internal.r.g(loadListener, "loadListener");
        IronLog.INTERNAL.verbose(o1.a(this.f26572c, (String) null, (String) null, 3, (Object) null));
        this.f26572c.a(b());
        this.f26573d = loadListener;
        this.f26579j.a(this.f26570a.u());
        this.f26577h = new ib();
        this.f26575f.a(a());
    }

    protected final void a(y1 y1Var) {
        this.f26574e = y1Var;
    }

    public final void a(boolean z10) {
        IronLog.INTERNAL.verbose(o1.a(this.f26572c, (String) null, (String) null, 3, (Object) null));
        this.f26575f.a();
        if (z10) {
            this.f26572c.e().e().a(this.f26572c.f());
        }
    }
}
