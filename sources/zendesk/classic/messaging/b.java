package zendesk.classic.messaging;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.Picasso;
import java.util.List;
import zendesk.classic.messaging.n;
/* compiled from: DaggerMessagingComponent.java */
/* loaded from: classes5.dex */
final class b {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DaggerMessagingComponent.java */
    /* renamed from: zendesk.classic.messaging.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0774b implements n.a {

        /* renamed from: a  reason: collision with root package name */
        private Context f56145a;

        /* renamed from: b  reason: collision with root package name */
        private List<zendesk.classic.messaging.c> f56146b;

        /* renamed from: c  reason: collision with root package name */
        private o f56147c;

        private C0774b() {
        }

        @Override // zendesk.classic.messaging.n.a
        public n build() {
            dagger.internal.d.a(this.f56145a, Context.class);
            dagger.internal.d.a(this.f56146b, List.class);
            dagger.internal.d.a(this.f56147c, o.class);
            return new c(this.f56145a, this.f56146b, this.f56147c);
        }

        @Override // zendesk.classic.messaging.n.a
        /* renamed from: d */
        public C0774b c(Context context) {
            this.f56145a = (Context) dagger.internal.d.b(context);
            return this;
        }

        @Override // zendesk.classic.messaging.n.a
        /* renamed from: e */
        public C0774b a(List<zendesk.classic.messaging.c> list) {
            this.f56146b = (List) dagger.internal.d.b(list);
            return this;
        }

        @Override // zendesk.classic.messaging.n.a
        /* renamed from: f */
        public C0774b b(o oVar) {
            this.f56147c = (o) dagger.internal.d.b(oVar);
            return this;
        }
    }

    /* compiled from: DaggerMessagingComponent.java */
    /* loaded from: classes5.dex */
    private static final class c implements n {

        /* renamed from: a  reason: collision with root package name */
        private final o f56148a;

        /* renamed from: b  reason: collision with root package name */
        private final c f56149b;

        /* renamed from: c  reason: collision with root package name */
        private vj.a<Context> f56150c;

        /* renamed from: d  reason: collision with root package name */
        private vj.a<Picasso> f56151d;

        /* renamed from: e  reason: collision with root package name */
        private vj.a<Resources> f56152e;

        /* renamed from: f  reason: collision with root package name */
        private vj.a<List<zendesk.classic.messaging.c>> f56153f;

        /* renamed from: g  reason: collision with root package name */
        private vj.a<o> f56154g;

        /* renamed from: h  reason: collision with root package name */
        private vj.a<b0> f56155h;

        /* renamed from: i  reason: collision with root package name */
        private vj.a<t> f56156i;

        /* renamed from: j  reason: collision with root package name */
        private vj.a<p> f56157j;

        /* renamed from: k  reason: collision with root package name */
        private vj.a<v> f56158k;

        /* renamed from: l  reason: collision with root package name */
        private vj.a<x> f56159l;

        /* renamed from: m  reason: collision with root package name */
        private vj.a<zendesk.belvedere.a> f56160m;

        /* renamed from: n  reason: collision with root package name */
        private vj.a<hp.d> f56161n;

        private void g(Context context, List<zendesk.classic.messaging.c> list, o oVar) {
            dagger.internal.b a10 = dagger.internal.c.a(context);
            this.f56150c = a10;
            this.f56151d = dagger.internal.a.a(hp.n.a(a10));
            this.f56152e = dagger.internal.a.a(hp.o.a(this.f56150c));
            this.f56153f = dagger.internal.c.a(list);
            this.f56154g = dagger.internal.c.a(oVar);
            c0 a11 = c0.a(this.f56150c);
            this.f56155h = a11;
            vj.a<t> a12 = dagger.internal.a.a(u.a(this.f56150c, a11));
            this.f56156i = a12;
            vj.a<p> a13 = dagger.internal.a.a(q.a(a12));
            this.f56157j = a13;
            vj.a<v> a14 = dagger.internal.a.a(w.a(this.f56152e, this.f56153f, this.f56154g, a13));
            this.f56158k = a14;
            this.f56159l = dagger.internal.a.a(y.a(a14));
            this.f56160m = dagger.internal.a.a(hp.m.b(this.f56150c));
            this.f56161n = dagger.internal.a.a(hp.e.a());
        }

        @Override // zendesk.classic.messaging.n
        public hp.d a() {
            return this.f56161n.get();
        }

        @Override // zendesk.classic.messaging.n
        public x b() {
            return this.f56159l.get();
        }

        @Override // zendesk.classic.messaging.n
        public Resources c() {
            return this.f56152e.get();
        }

        @Override // zendesk.classic.messaging.n
        public Picasso d() {
            return this.f56151d.get();
        }

        @Override // zendesk.classic.messaging.n
        public o e() {
            return this.f56148a;
        }

        @Override // zendesk.classic.messaging.n
        public zendesk.belvedere.a f() {
            return this.f56160m.get();
        }

        private c(Context context, List<zendesk.classic.messaging.c> list, o oVar) {
            this.f56149b = this;
            this.f56148a = oVar;
            g(context, list, oVar);
        }
    }

    public static n.a a() {
        return new C0774b();
    }
}
