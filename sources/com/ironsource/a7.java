package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o2;
/* loaded from: classes4.dex */
public final class a7 {

    /* renamed from: a */
    private final o2 f23261a;

    /* renamed from: b */
    private final i2 f23262b;

    /* renamed from: c */
    private final f6 f23263c;

    /* renamed from: d */
    private final xj.j f23264d;

    /* renamed from: e */
    private final xj.j f23265e;

    /* renamed from: f */
    private final boolean f23266f;

    /* renamed from: g */
    private final boolean f23267g;

    /* renamed from: h */
    private final boolean f23268h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class a extends kotlin.jvm.internal.s implements jk.a<xl> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a() {
            super(0);
            a7.this = r1;
        }

        @Override // jk.a
        /* renamed from: a */
        public final xl invoke() {
            return new xl(new vw(a7.this), com.ironsource.lifecycle.b.d(), new zu());
        }

        public static final void a(a7 this$0) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            this$0.f23263c.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class b extends kotlin.jvm.internal.s implements jk.a<xl> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b() {
            super(0);
            a7.this = r1;
        }

        @Override // jk.a
        /* renamed from: a */
        public final xl invoke() {
            return new xl(new ww(a7.this), com.ironsource.lifecycle.b.d(), new zu());
        }

        public static final void a(a7 this$0) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            this$0.f23263c.f();
        }
    }

    public a7(o2 loadingData, i2 interactionData, f6 mListener) {
        xj.j a10;
        xj.j a11;
        boolean z10;
        boolean z11;
        kotlin.jvm.internal.r.g(loadingData, "loadingData");
        kotlin.jvm.internal.r.g(interactionData, "interactionData");
        kotlin.jvm.internal.r.g(mListener, "mListener");
        this.f23261a = loadingData;
        this.f23262b = interactionData;
        this.f23263c = mListener;
        a10 = xj.l.a(new a());
        this.f23264d = a10;
        a11 = xj.l.a(new b());
        this.f23265e = a11;
        if (loadingData.b() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23266f = z10;
        if (interactionData.b() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f23267g = z11;
        this.f23268h = loadingData.a() == o2.a.MANUAL_WITH_LOAD_ON_SHOW;
    }

    private final xl c() {
        return (xl) this.f23264d.getValue();
    }

    private final xl d() {
        return (xl) this.f23265e.getValue();
    }

    private final void f() {
        if (!this.f23268h) {
            return;
        }
        c().b();
    }

    private final void g() {
        if (!this.f23268h) {
            return;
        }
        d().b();
    }

    public final void b() {
        IronLog.INTERNAL.verbose();
        g();
    }

    public final void e() {
        IronLog.INTERNAL.verbose();
        b(this.f23262b.b());
    }

    public final void h() {
        if (!this.f23266f) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
            return;
        }
        IronLog.INTERNAL.verbose();
        a(this.f23261a.b());
    }

    private final void b(long j10) {
        if (this.f23268h && this.f23267g) {
            d().a(j10);
        }
    }

    public final void a() {
        IronLog.INTERNAL.verbose();
        f();
    }

    private final void a(long j10) {
        if (this.f23268h && this.f23266f) {
            c().a(j10);
        }
    }
}
