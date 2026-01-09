package zendesk.classic.messaging;

import android.content.res.Resources;
import android.os.Handler;
import com.squareup.picasso.Picasso;
import zendesk.classic.messaging.f;
import zendesk.classic.messaging.ui.MessagingCellPropsFactory;
/* compiled from: DaggerMessagingActivityComponent.java */
/* loaded from: classes5.dex */
final class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DaggerMessagingActivityComponent.java */
    /* loaded from: classes5.dex */
    public static final class b implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private androidx.appcompat.app.d f56112a;

        /* renamed from: b  reason: collision with root package name */
        private n f56113b;

        private b() {
        }

        @Override // zendesk.classic.messaging.f.a
        public f build() {
            dagger.internal.d.a(this.f56112a, androidx.appcompat.app.d.class);
            dagger.internal.d.a(this.f56113b, n.class);
            return new c(this.f56113b, this.f56112a);
        }

        @Override // zendesk.classic.messaging.f.a
        /* renamed from: c */
        public b a(androidx.appcompat.app.d dVar) {
            this.f56112a = (androidx.appcompat.app.d) dagger.internal.d.b(dVar);
            return this;
        }

        @Override // zendesk.classic.messaging.f.a
        /* renamed from: d */
        public b b(n nVar) {
            this.f56113b = (n) dagger.internal.d.b(nVar);
            return this;
        }
    }

    /* compiled from: DaggerMessagingActivityComponent.java */
    /* loaded from: classes5.dex */
    private static final class c implements f {

        /* renamed from: a  reason: collision with root package name */
        private final n f56114a;

        /* renamed from: b  reason: collision with root package name */
        private final c f56115b;

        /* renamed from: c  reason: collision with root package name */
        private vj.a<Resources> f56116c;

        /* renamed from: d  reason: collision with root package name */
        private vj.a<MessagingCellPropsFactory> f56117d;

        /* renamed from: e  reason: collision with root package name */
        private vj.a<ip.a> f56118e;

        /* renamed from: f  reason: collision with root package name */
        private vj.a<x> f56119f;

        /* renamed from: g  reason: collision with root package name */
        private vj.a<zendesk.classic.messaging.e> f56120g;

        /* renamed from: h  reason: collision with root package name */
        private vj.a<Picasso> f56121h;

        /* renamed from: i  reason: collision with root package name */
        private vj.a f56122i;

        /* renamed from: j  reason: collision with root package name */
        private vj.a<n> f56123j;

        /* renamed from: k  reason: collision with root package name */
        private vj.a<Boolean> f56124k;

        /* renamed from: l  reason: collision with root package name */
        private vj.a<zendesk.classic.messaging.ui.q> f56125l;

        /* renamed from: m  reason: collision with root package name */
        private vj.a<androidx.appcompat.app.d> f56126m;

        /* renamed from: n  reason: collision with root package name */
        private vj.a<zendesk.belvedere.e> f56127n;

        /* renamed from: o  reason: collision with root package name */
        private vj.a<hp.d> f56128o;

        /* renamed from: p  reason: collision with root package name */
        private vj.a<zendesk.belvedere.a> f56129p;

        /* renamed from: q  reason: collision with root package name */
        private vj.a<hp.f> f56130q;

        /* renamed from: r  reason: collision with root package name */
        private vj.a<zendesk.classic.messaging.ui.m> f56131r;

        /* renamed from: s  reason: collision with root package name */
        private vj.a f56132s;

        /* renamed from: t  reason: collision with root package name */
        private vj.a<Handler> f56133t;

        /* renamed from: u  reason: collision with root package name */
        private vj.a<hp.q> f56134u;

        /* renamed from: v  reason: collision with root package name */
        private vj.a<zendesk.classic.messaging.ui.u> f56135v;

        /* renamed from: w  reason: collision with root package name */
        private vj.a<r> f56136w;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DaggerMessagingActivityComponent.java */
        /* renamed from: zendesk.classic.messaging.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0772a implements vj.a<hp.d> {

            /* renamed from: a  reason: collision with root package name */
            private final n f56137a;

            C0772a(n nVar) {
                this.f56137a = nVar;
            }

            @Override // vj.a
            /* renamed from: a */
            public hp.d get() {
                return (hp.d) dagger.internal.d.d(this.f56137a.a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DaggerMessagingActivityComponent.java */
        /* loaded from: classes5.dex */
        public static final class b implements vj.a<zendesk.belvedere.a> {

            /* renamed from: a  reason: collision with root package name */
            private final n f56138a;

            b(n nVar) {
                this.f56138a = nVar;
            }

            @Override // vj.a
            /* renamed from: a */
            public zendesk.belvedere.a get() {
                return (zendesk.belvedere.a) dagger.internal.d.d(this.f56138a.f());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DaggerMessagingActivityComponent.java */
        /* renamed from: zendesk.classic.messaging.a$c$c  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0773c implements vj.a<x> {

            /* renamed from: a  reason: collision with root package name */
            private final n f56139a;

            C0773c(n nVar) {
                this.f56139a = nVar;
            }

            @Override // vj.a
            /* renamed from: a */
            public x get() {
                return (x) dagger.internal.d.d(this.f56139a.b());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DaggerMessagingActivityComponent.java */
        /* loaded from: classes5.dex */
        public static final class d implements vj.a<Picasso> {

            /* renamed from: a  reason: collision with root package name */
            private final n f56140a;

            d(n nVar) {
                this.f56140a = nVar;
            }

            @Override // vj.a
            /* renamed from: a */
            public Picasso get() {
                return (Picasso) dagger.internal.d.d(this.f56140a.d());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DaggerMessagingActivityComponent.java */
        /* loaded from: classes5.dex */
        public static final class e implements vj.a<Resources> {

            /* renamed from: a  reason: collision with root package name */
            private final n f56141a;

            e(n nVar) {
                this.f56141a = nVar;
            }

            @Override // vj.a
            /* renamed from: a */
            public Resources get() {
                return (Resources) dagger.internal.d.d(this.f56141a.c());
            }
        }

        private void b(n nVar, androidx.appcompat.app.d dVar) {
            e eVar = new e(nVar);
            this.f56116c = eVar;
            this.f56117d = dagger.internal.a.a(zendesk.classic.messaging.ui.t.a(eVar));
            this.f56118e = dagger.internal.a.a(i.a());
            this.f56119f = new C0773c(nVar);
            this.f56120g = dagger.internal.a.a(hp.h.a(this.f56118e));
            d dVar2 = new d(nVar);
            this.f56121h = dVar2;
            this.f56122i = dagger.internal.a.a(zendesk.classic.messaging.ui.e.a(dVar2));
            dagger.internal.b a10 = dagger.internal.c.a(nVar);
            this.f56123j = a10;
            this.f56124k = dagger.internal.a.a(k.a(a10));
            this.f56125l = dagger.internal.a.a(zendesk.classic.messaging.ui.r.a(this.f56117d, this.f56118e, this.f56119f, this.f56120g, this.f56122i, zendesk.classic.messaging.ui.c.a(), this.f56124k));
            dagger.internal.b a11 = dagger.internal.c.a(dVar);
            this.f56126m = a11;
            this.f56127n = dagger.internal.a.a(h.b(a11));
            this.f56128o = new C0772a(nVar);
            this.f56129p = new b(nVar);
            vj.a<hp.f> a12 = dagger.internal.a.a(hp.g.a(this.f56119f, this.f56120g));
            this.f56130q = a12;
            this.f56131r = dagger.internal.a.a(zendesk.classic.messaging.ui.n.a(this.f56119f, this.f56120g, this.f56127n, this.f56129p, this.f56128o, a12));
            this.f56132s = zendesk.classic.messaging.ui.l.a(this.f56126m, this.f56127n, this.f56128o);
            vj.a<Handler> a13 = dagger.internal.a.a(j.a());
            this.f56133t = a13;
            vj.a<hp.q> a14 = dagger.internal.a.a(hp.r.a(this.f56119f, a13, this.f56120g));
            this.f56134u = a14;
            this.f56135v = dagger.internal.a.a(zendesk.classic.messaging.ui.v.a(this.f56126m, this.f56119f, this.f56127n, this.f56128o, this.f56131r, this.f56132s, a14));
            this.f56136w = dagger.internal.a.a(s.a(this.f56126m, this.f56119f, this.f56118e));
        }

        private MessagingActivity c(MessagingActivity messagingActivity) {
            l.f(messagingActivity, (x) dagger.internal.d.d(this.f56114a.b()));
            l.b(messagingActivity, this.f56125l.get());
            l.e(messagingActivity, (Picasso) dagger.internal.d.d(this.f56114a.d()));
            l.a(messagingActivity, this.f56120g.get());
            l.c(messagingActivity, this.f56135v.get());
            l.d(messagingActivity, this.f56136w.get());
            return messagingActivity;
        }

        @Override // zendesk.classic.messaging.f
        public void a(MessagingActivity messagingActivity) {
            c(messagingActivity);
        }

        private c(n nVar, androidx.appcompat.app.d dVar) {
            this.f56115b = this;
            this.f56114a = nVar;
            b(nVar, dVar);
        }
    }

    public static f.a a() {
        return new b();
    }
}
