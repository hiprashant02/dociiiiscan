package io.grpc;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: NameResolver.java */
/* loaded from: classes5.dex */
public abstract class q0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public class a extends e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f46520a;

        a(f fVar) {
            this.f46520a = fVar;
        }

        @Override // io.grpc.q0.e, io.grpc.q0.f
        public void a(Status status) {
            this.f46520a.a(status);
        }

        @Override // io.grpc.q0.e
        public void c(g gVar) {
            this.f46520a.b(gVar.a(), gVar.b());
        }
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f46522a;

        /* renamed from: b  reason: collision with root package name */
        private final v0 f46523b;

        /* renamed from: c  reason: collision with root package name */
        private final y0 f46524c;

        /* renamed from: d  reason: collision with root package name */
        private final h f46525d;

        /* renamed from: e  reason: collision with root package name */
        private final ScheduledExecutorService f46526e;

        /* renamed from: f  reason: collision with root package name */
        private final ChannelLogger f46527f;

        /* renamed from: g  reason: collision with root package name */
        private final Executor f46528g;

        /* compiled from: NameResolver.java */
        /* loaded from: classes5.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Integer f46529a;

            /* renamed from: b  reason: collision with root package name */
            private v0 f46530b;

            /* renamed from: c  reason: collision with root package name */
            private y0 f46531c;

            /* renamed from: d  reason: collision with root package name */
            private h f46532d;

            /* renamed from: e  reason: collision with root package name */
            private ScheduledExecutorService f46533e;

            /* renamed from: f  reason: collision with root package name */
            private ChannelLogger f46534f;

            /* renamed from: g  reason: collision with root package name */
            private Executor f46535g;

            a() {
            }

            public b a() {
                return new b(this.f46529a, this.f46530b, this.f46531c, this.f46532d, this.f46533e, this.f46534f, this.f46535g, null);
            }

            public a b(ChannelLogger channelLogger) {
                this.f46534f = (ChannelLogger) com.google.common.base.o.n(channelLogger);
                return this;
            }

            public a c(int i10) {
                this.f46529a = Integer.valueOf(i10);
                return this;
            }

            public a d(Executor executor) {
                this.f46535g = executor;
                return this;
            }

            public a e(v0 v0Var) {
                this.f46530b = (v0) com.google.common.base.o.n(v0Var);
                return this;
            }

            public a f(ScheduledExecutorService scheduledExecutorService) {
                this.f46533e = (ScheduledExecutorService) com.google.common.base.o.n(scheduledExecutorService);
                return this;
            }

            public a g(h hVar) {
                this.f46532d = (h) com.google.common.base.o.n(hVar);
                return this;
            }

            public a h(y0 y0Var) {
                this.f46531c = (y0) com.google.common.base.o.n(y0Var);
                return this;
            }
        }

        /* synthetic */ b(Integer num, v0 v0Var, y0 y0Var, h hVar, ScheduledExecutorService scheduledExecutorService, ChannelLogger channelLogger, Executor executor, a aVar) {
            this(num, v0Var, y0Var, hVar, scheduledExecutorService, channelLogger, executor);
        }

        public static a f() {
            return new a();
        }

        public int a() {
            return this.f46522a;
        }

        public Executor b() {
            return this.f46528g;
        }

        public v0 c() {
            return this.f46523b;
        }

        public h d() {
            return this.f46525d;
        }

        public y0 e() {
            return this.f46524c;
        }

        public String toString() {
            return com.google.common.base.i.c(this).b("defaultPort", this.f46522a).d("proxyDetector", this.f46523b).d("syncContext", this.f46524c).d("serviceConfigParser", this.f46525d).d("scheduledExecutorService", this.f46526e).d("channelLogger", this.f46527f).d("executor", this.f46528g).toString();
        }

        private b(Integer num, v0 v0Var, y0 y0Var, h hVar, ScheduledExecutorService scheduledExecutorService, ChannelLogger channelLogger, Executor executor) {
            this.f46522a = ((Integer) com.google.common.base.o.o(num, "defaultPort not set")).intValue();
            this.f46523b = (v0) com.google.common.base.o.o(v0Var, "proxyDetector not set");
            this.f46524c = (y0) com.google.common.base.o.o(y0Var, "syncContext not set");
            this.f46525d = (h) com.google.common.base.o.o(hVar, "serviceConfigParser not set");
            this.f46526e = scheduledExecutorService;
            this.f46527f = channelLogger;
            this.f46528g = executor;
        }
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public static abstract class d {
        public abstract String a();

        public abstract q0 b(URI uri, b bVar);
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public static abstract class e implements f {
        @Override // io.grpc.q0.f
        public abstract void a(Status status);

        @Override // io.grpc.q0.f
        @Deprecated
        public final void b(List<u> list, io.grpc.a aVar) {
            c(g.d().b(list).c(aVar).a());
        }

        public abstract void c(g gVar);
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public interface f {
        void a(Status status);

        void b(List<u> list, io.grpc.a aVar);
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        private final List<u> f46538a;

        /* renamed from: b  reason: collision with root package name */
        private final io.grpc.a f46539b;

        /* renamed from: c  reason: collision with root package name */
        private final c f46540c;

        /* compiled from: NameResolver.java */
        /* loaded from: classes5.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private List<u> f46541a = Collections.emptyList();

            /* renamed from: b  reason: collision with root package name */
            private io.grpc.a f46542b = io.grpc.a.f45270c;

            /* renamed from: c  reason: collision with root package name */
            private c f46543c;

            a() {
            }

            public g a() {
                return new g(this.f46541a, this.f46542b, this.f46543c);
            }

            public a b(List<u> list) {
                this.f46541a = list;
                return this;
            }

            public a c(io.grpc.a aVar) {
                this.f46542b = aVar;
                return this;
            }

            public a d(c cVar) {
                this.f46543c = cVar;
                return this;
            }
        }

        g(List<u> list, io.grpc.a aVar, c cVar) {
            this.f46538a = Collections.unmodifiableList(new ArrayList(list));
            this.f46539b = (io.grpc.a) com.google.common.base.o.o(aVar, "attributes");
            this.f46540c = cVar;
        }

        public static a d() {
            return new a();
        }

        public List<u> a() {
            return this.f46538a;
        }

        public io.grpc.a b() {
            return this.f46539b;
        }

        public c c() {
            return this.f46540c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (!com.google.common.base.k.a(this.f46538a, gVar.f46538a) || !com.google.common.base.k.a(this.f46539b, gVar.f46539b) || !com.google.common.base.k.a(this.f46540c, gVar.f46540c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f46538a, this.f46539b, this.f46540c);
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("addresses", this.f46538a).d("attributes", this.f46539b).d("serviceConfig", this.f46540c).toString();
        }
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public static abstract class h {
        public abstract c a(Map<String, ?> map);
    }

    public abstract String a();

    public abstract void c();

    public void d(e eVar) {
        e(eVar);
    }

    public void e(f fVar) {
        if (fVar instanceof e) {
            d((e) fVar);
        } else {
            d(new a(fVar));
        }
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes5.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Status f46536a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f46537b;

        private c(Object obj) {
            this.f46537b = com.google.common.base.o.o(obj, "config");
            this.f46536a = null;
        }

        public static c a(Object obj) {
            return new c(obj);
        }

        public static c b(Status status) {
            return new c(status);
        }

        public Object c() {
            return this.f46537b;
        }

        public Status d() {
            return this.f46536a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (com.google.common.base.k.a(this.f46536a, cVar.f46536a) && com.google.common.base.k.a(this.f46537b, cVar.f46537b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f46536a, this.f46537b);
        }

        public String toString() {
            if (this.f46537b != null) {
                return com.google.common.base.i.c(this).d("config", this.f46537b).toString();
            }
            return com.google.common.base.i.c(this).d("error", this.f46536a).toString();
        }

        private c(Status status) {
            this.f46537b = null;
            this.f46536a = (Status) com.google.common.base.o.o(status, "status");
            com.google.common.base.o.j(!status.o(), "cannot use OK status: %s", status);
        }
    }

    public void b() {
    }
}
