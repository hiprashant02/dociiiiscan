package io.grpc.internal;

import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import io.grpc.internal.x1;
import io.grpc.k0;
import io.grpc.q0;
import java.util.List;
import java.util.Map;
/* compiled from: AutoConfiguredLoadBalancerFactory.java */
/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.m0 f45783a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45784b;

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes5.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        private final k0.d f45785a;

        /* renamed from: b  reason: collision with root package name */
        private io.grpc.k0 f45786b;

        /* renamed from: c  reason: collision with root package name */
        private io.grpc.l0 f45787c;

        b(k0.d dVar) {
            this.f45785a = dVar;
            io.grpc.l0 d10 = j.this.f45783a.d(j.this.f45784b);
            this.f45787c = d10;
            if (d10 != null) {
                this.f45786b = d10.a(dVar);
                return;
            }
            throw new IllegalStateException("Could not find policy '" + j.this.f45784b + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
        }

        public io.grpc.k0 a() {
            return this.f45786b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b(Status status) {
            a().b(status);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c() {
            a().d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f45786b.e();
            this.f45786b = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Status e(k0.g gVar) {
            List<io.grpc.u> a10 = gVar.a();
            io.grpc.a b10 = gVar.b();
            x1.b bVar = (x1.b) gVar.c();
            if (bVar == null) {
                try {
                    j jVar = j.this;
                    bVar = new x1.b(jVar.d(jVar.f45784b, "using default policy"), null);
                } catch (f e10) {
                    this.f45785a.e(ConnectivityState.TRANSIENT_FAILURE, new d(Status.f45253t.q(e10.getMessage())));
                    this.f45786b.e();
                    this.f45787c = null;
                    this.f45786b = new e();
                    return Status.f45239f;
                }
            }
            if (this.f45787c == null || !bVar.f46161a.b().equals(this.f45787c.b())) {
                this.f45785a.e(ConnectivityState.CONNECTING, new c());
                this.f45786b.e();
                io.grpc.l0 l0Var = bVar.f46161a;
                this.f45787c = l0Var;
                io.grpc.k0 k0Var = this.f45786b;
                this.f45786b = l0Var.a(this.f45785a);
                this.f45785a.b().b(ChannelLogger.ChannelLogLevel.INFO, "Load balancer changed from {0} to {1}", k0Var.getClass().getSimpleName(), this.f45786b.getClass().getSimpleName());
            }
            Object obj = bVar.f46162b;
            if (obj != null) {
                this.f45785a.b().b(ChannelLogger.ChannelLogLevel.DEBUG, "Load-balancing config: {0}", bVar.f46162b);
            }
            io.grpc.k0 a11 = a();
            if (gVar.a().isEmpty() && !a11.a()) {
                Status status = Status.f45254u;
                return status.q("NameResolver returned no usable address. addrs=" + a10 + ", attrs=" + b10);
            }
            a11.c(k0.g.d().b(gVar.a()).c(b10).d(obj).a());
            return Status.f45239f;
        }
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes5.dex */
    private static final class c extends k0.i {
        private c() {
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            return k0.e.g();
        }

        public String toString() {
            return com.google.common.base.i.b(c.class).toString();
        }
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes5.dex */
    private static final class d extends k0.i {

        /* renamed from: a  reason: collision with root package name */
        private final Status f45789a;

        d(Status status) {
            this.f45789a = status;
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            return k0.e.f(this.f45789a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes5.dex */
    public static final class f extends Exception {
        private f(String str) {
            super(str);
        }
    }

    public j(String str) {
        this(io.grpc.m0.b(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.grpc.l0 d(String str, String str2) {
        io.grpc.l0 d10 = this.f45783a.d(str);
        if (d10 != null) {
            return d10;
        }
        throw new f("Trying to load '" + str + "' because " + str2 + ", but it's unavailable");
    }

    public b e(k0.d dVar) {
        return new b(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q0.c f(Map<String, ?> map) {
        List<x1.a> A;
        if (map != null) {
            try {
                A = x1.A(x1.g(map));
            } catch (RuntimeException e10) {
                return q0.c.b(Status.f45241h.q("can't parse load balancer configuration").p(e10));
            }
        } else {
            A = null;
        }
        if (A == null || A.isEmpty()) {
            return null;
        }
        return x1.y(A, this.f45783a);
    }

    j(io.grpc.m0 m0Var, String str) {
        this.f45783a = (io.grpc.m0) com.google.common.base.o.o(m0Var, "registry");
        this.f45784b = (String) com.google.common.base.o.o(str, "defaultPolicy");
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes5.dex */
    private static final class e extends io.grpc.k0 {
        private e() {
        }

        @Override // io.grpc.k0
        public void e() {
        }

        @Override // io.grpc.k0
        public void b(Status status) {
        }

        @Override // io.grpc.k0
        public void c(k0.g gVar) {
        }
    }
}
