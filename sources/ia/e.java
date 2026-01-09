package ia;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import ia.u;
import java.util.concurrent.Executor;
import pa.m0;
import pa.n0;
import pa.u0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DaggerTransportRuntimeComponent.java */
/* loaded from: classes2.dex */
public final class e extends u {

    /* renamed from: a  reason: collision with root package name */
    private vj.a<Executor> f45102a;

    /* renamed from: b  reason: collision with root package name */
    private vj.a<Context> f45103b;

    /* renamed from: c  reason: collision with root package name */
    private vj.a f45104c;

    /* renamed from: d  reason: collision with root package name */
    private vj.a f45105d;

    /* renamed from: e  reason: collision with root package name */
    private vj.a f45106e;

    /* renamed from: f  reason: collision with root package name */
    private vj.a<String> f45107f;

    /* renamed from: g  reason: collision with root package name */
    private vj.a<m0> f45108g;

    /* renamed from: h  reason: collision with root package name */
    private vj.a<SchedulerConfig> f45109h;

    /* renamed from: i  reason: collision with root package name */
    private vj.a<oa.u> f45110i;

    /* renamed from: j  reason: collision with root package name */
    private vj.a<na.c> f45111j;

    /* renamed from: k  reason: collision with root package name */
    private vj.a<oa.o> f45112k;

    /* renamed from: l  reason: collision with root package name */
    private vj.a<oa.s> f45113l;

    /* renamed from: m  reason: collision with root package name */
    private vj.a<t> f45114m;

    /* compiled from: DaggerTransportRuntimeComponent.java */
    /* loaded from: classes2.dex */
    private static final class b implements u.a {

        /* renamed from: a  reason: collision with root package name */
        private Context f45115a;

        private b() {
        }

        @Override // ia.u.a
        /* renamed from: b */
        public b a(Context context) {
            this.f45115a = (Context) com.google.android.datatransport.runtime.dagger.internal.d.b(context);
            return this;
        }

        @Override // ia.u.a
        public u build() {
            com.google.android.datatransport.runtime.dagger.internal.d.a(this.f45115a, Context.class);
            return new e(this.f45115a);
        }
    }

    public static u.a d() {
        return new b();
    }

    private void f(Context context) {
        this.f45102a = com.google.android.datatransport.runtime.dagger.internal.a.a(k.a());
        com.google.android.datatransport.runtime.dagger.internal.b a10 = com.google.android.datatransport.runtime.dagger.internal.c.a(context);
        this.f45103b = a10;
        ja.h a11 = ja.h.a(a10, ra.c.a(), ra.d.a());
        this.f45104c = a11;
        this.f45105d = com.google.android.datatransport.runtime.dagger.internal.a.a(ja.j.a(this.f45103b, a11));
        this.f45106e = u0.a(this.f45103b, pa.g.a(), pa.i.a());
        this.f45107f = com.google.android.datatransport.runtime.dagger.internal.a.a(pa.h.a(this.f45103b));
        this.f45108g = com.google.android.datatransport.runtime.dagger.internal.a.a(n0.a(ra.c.a(), ra.d.a(), pa.j.a(), this.f45106e, this.f45107f));
        na.g b10 = na.g.b(ra.c.a());
        this.f45109h = b10;
        na.i a12 = na.i.a(this.f45103b, this.f45108g, b10, ra.d.a());
        this.f45110i = a12;
        vj.a<Executor> aVar = this.f45102a;
        vj.a aVar2 = this.f45105d;
        vj.a<m0> aVar3 = this.f45108g;
        this.f45111j = na.d.a(aVar, aVar2, a12, aVar3, aVar3);
        vj.a<Context> aVar4 = this.f45103b;
        vj.a aVar5 = this.f45105d;
        vj.a<m0> aVar6 = this.f45108g;
        this.f45112k = oa.p.a(aVar4, aVar5, aVar6, this.f45110i, this.f45102a, aVar6, ra.c.a(), ra.d.a(), this.f45108g);
        vj.a<Executor> aVar7 = this.f45102a;
        vj.a<m0> aVar8 = this.f45108g;
        this.f45113l = oa.t.a(aVar7, aVar8, this.f45110i, aVar8);
        this.f45114m = com.google.android.datatransport.runtime.dagger.internal.a.a(v.a(ra.c.a(), ra.d.a(), this.f45111j, this.f45112k, this.f45113l));
    }

    @Override // ia.u
    pa.d b() {
        return this.f45108g.get();
    }

    @Override // ia.u
    t c() {
        return this.f45114m.get();
    }

    private e(Context context) {
        f(context);
    }
}
