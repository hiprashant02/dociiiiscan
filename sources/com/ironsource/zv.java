package com.ironsource;

import com.ironsource.g0;
import com.ironsource.iw;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class zv implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private final w2 f28702a;

    /* renamed from: b  reason: collision with root package name */
    private final w1 f28703b;

    /* renamed from: c  reason: collision with root package name */
    private final gw f28704c;

    /* renamed from: d  reason: collision with root package name */
    private final bw f28705d;

    /* renamed from: e  reason: collision with root package name */
    private g0 f28706e;

    /* renamed from: f  reason: collision with root package name */
    private iw f28707f;

    /* renamed from: g  reason: collision with root package name */
    private final List<a0> f28708g;

    /* renamed from: h  reason: collision with root package name */
    private a0 f28709h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f28710i;

    /* loaded from: classes4.dex */
    public static final class a implements cw {
        a() {
        }

        @Override // com.ironsource.cw
        public void a(int i10, String errorReason) {
            kotlin.jvm.internal.r.g(errorReason, "errorReason");
            if (zv.this.f28710i) {
                return;
            }
            zv.this.f28704c.a(i10, errorReason);
        }

        @Override // com.ironsource.cw
        public void a(dw waterfallInstances) {
            kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
            if (zv.this.f28710i) {
                return;
            }
            zv.this.a(waterfallInstances);
        }
    }

    public zv(w2 adTools, w1 adUnitData, gw listener) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f28702a = adTools;
        this.f28703b = adUnitData;
        this.f28704c = listener;
        this.f28705d = bw.f23765d.a(adTools, adUnitData);
        this.f28708g = new ArrayList();
    }

    private final void c(a0 a0Var) {
        d(a0Var);
        b();
    }

    private final void d(a0 a0Var) {
        this.f28709h = a0Var;
        this.f28708g.remove(a0Var);
    }

    private final void e() {
        g0 g0Var = this.f28706e;
        iw iwVar = null;
        if (g0Var == null) {
            kotlin.jvm.internal.r.x("adInstanceLoadStrategy");
            g0Var = null;
        }
        g0.b d10 = g0Var.d();
        if (d10.e()) {
            this.f28704c.a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill");
        } else if (d10.f()) {
            iw iwVar2 = this.f28707f;
            if (iwVar2 == null) {
                kotlin.jvm.internal.r.x("waterfallReporter");
            } else {
                iwVar = iwVar2;
            }
            iwVar.a();
        } else {
            for (a0 a0Var : d10.a()) {
                a0Var.a(this);
            }
        }
    }

    public final void b() {
        IronLog.INTERNAL.verbose(o1.a(this.f28702a, "dispose", (String) null, 2, (Object) null));
        for (a0 a0Var : this.f28708g) {
            a0Var.c();
        }
        this.f28708g.clear();
        this.f28702a.e().h().a();
    }

    private final boolean d() {
        return this.f28709h != null;
    }

    public final void a() {
        this.f28710i = true;
        a0 a0Var = this.f28709h;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    public final void b(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        iw iwVar = this.f28707f;
        if (iwVar == null) {
            kotlin.jvm.internal.r.x("waterfallReporter");
            iwVar = null;
        }
        iwVar.a(instance, this.f28703b.l(), this.f28703b.o());
    }

    public final boolean c() {
        for (a0 a0Var : this.f28708g) {
            if (a0Var.y()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.f0
    public void a(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        if (this.f28710i || d()) {
            instance.c();
            return;
        }
        iw iwVar = this.f28707f;
        g0 g0Var = null;
        iw iwVar2 = null;
        if (iwVar == null) {
            kotlin.jvm.internal.r.x("waterfallReporter");
            iwVar = null;
        }
        iwVar.a(instance);
        this.f28708g.add(instance);
        if (this.f28708g.size() == 1) {
            iw iwVar3 = this.f28707f;
            if (iwVar3 == null) {
                kotlin.jvm.internal.r.x("waterfallReporter");
            } else {
                iwVar2 = iwVar3;
            }
            iwVar2.b(instance);
            this.f28704c.b(instance);
            return;
        }
        g0 g0Var2 = this.f28706e;
        if (g0Var2 == null) {
            kotlin.jvm.internal.r.x("adInstanceLoadStrategy");
        } else {
            g0Var = g0Var2;
        }
        if (g0Var.a(instance)) {
            this.f28704c.a(instance);
        }
    }

    public final void a(d0 adInstanceFactory) {
        kotlin.jvm.internal.r.g(adInstanceFactory, "adInstanceFactory");
        this.f28705d.a(adInstanceFactory, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(dw dwVar) {
        this.f28706e = g0.f24430c.a(this.f28703b, dwVar);
        iw.a aVar = iw.f24858c;
        w2 w2Var = this.f28702a;
        w1 w1Var = this.f28703b;
        yo a10 = this.f28705d.a();
        g0 g0Var = this.f28706e;
        if (g0Var == null) {
            kotlin.jvm.internal.r.x("adInstanceLoadStrategy");
            g0Var = null;
        }
        this.f28707f = aVar.a(w2Var, w1Var, a10, dwVar, g0Var);
        e();
    }

    public final void a(j0 adInstancePresenter) {
        kotlin.jvm.internal.r.g(adInstancePresenter, "adInstancePresenter");
        g0 g0Var = this.f28706e;
        iw iwVar = null;
        if (g0Var == null) {
            kotlin.jvm.internal.r.x("adInstanceLoadStrategy");
            g0Var = null;
        }
        g0.c c10 = g0Var.c();
        a0 c11 = c10.c();
        if (c11 != null) {
            c(c11);
            iw iwVar2 = this.f28707f;
            if (iwVar2 == null) {
                kotlin.jvm.internal.r.x("waterfallReporter");
            } else {
                iwVar = iwVar2;
            }
            iwVar.a(c10.c(), c10.d());
            c10.c().a(adInstancePresenter);
        }
    }

    @Override // com.ironsource.f0
    public void a(IronSourceError error, a0 instance) {
        kotlin.jvm.internal.r.g(error, "error");
        kotlin.jvm.internal.r.g(instance, "instance");
        if (this.f28710i) {
            return;
        }
        e();
    }
}
