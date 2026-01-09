package io.grpc.internal;

import io.grpc.Status;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: StatsTraceContext.java */
/* loaded from: classes5.dex */
public final class b2 {

    /* renamed from: c  reason: collision with root package name */
    public static final b2 f45655c = new b2(new io.grpc.x0[0]);

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.x0[] f45656a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f45657b = new AtomicBoolean(false);

    b2(io.grpc.x0[] x0VarArr) {
        this.f45656a = x0VarArr;
    }

    public static b2 h(io.grpc.j[] jVarArr, io.grpc.a aVar, io.grpc.p0 p0Var) {
        b2 b2Var = new b2(jVarArr);
        for (io.grpc.j jVar : jVarArr) {
            jVar.m(aVar, p0Var);
        }
        return b2Var;
    }

    public void a() {
        for (io.grpc.x0 x0Var : this.f45656a) {
            ((io.grpc.j) x0Var).j();
        }
    }

    public void b(io.grpc.p0 p0Var) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            ((io.grpc.j) x0Var).k(p0Var);
        }
    }

    public void c() {
        for (io.grpc.x0 x0Var : this.f45656a) {
            ((io.grpc.j) x0Var).l();
        }
    }

    public void d(int i10) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.a(i10);
        }
    }

    public void e(int i10, long j10, long j11) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.b(i10, j10, j11);
        }
    }

    public void f(long j10) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.c(j10);
        }
    }

    public void g(long j10) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.d(j10);
        }
    }

    public void i(int i10) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.e(i10);
        }
    }

    public void j(int i10, long j10, long j11) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.f(i10, j10, j11);
        }
    }

    public void k(long j10) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.g(j10);
        }
    }

    public void l(long j10) {
        for (io.grpc.x0 x0Var : this.f45656a) {
            x0Var.h(j10);
        }
    }

    public void m(Status status) {
        if (this.f45657b.compareAndSet(false, true)) {
            for (io.grpc.x0 x0Var : this.f45656a) {
                x0Var.i(status);
            }
        }
    }
}
