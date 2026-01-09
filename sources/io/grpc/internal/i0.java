package io.grpc.internal;

import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.e1;
import io.grpc.internal.r;
import java.util.concurrent.Executor;
/* compiled from: ForwardingConnectionClientTransport.java */
/* loaded from: classes5.dex */
abstract class i0 implements u {
    protected abstract u a();

    @Override // io.grpc.internal.e1
    public void b(Status status) {
        a().b(status);
    }

    @Override // io.grpc.i0
    public io.grpc.d0 c() {
        return a().c();
    }

    @Override // io.grpc.internal.r
    public void d(r.a aVar, Executor executor) {
        a().d(aVar, executor);
    }

    @Override // io.grpc.internal.r
    public q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
        return a().e(methodDescriptor, p0Var, cVar, jVarArr);
    }

    @Override // io.grpc.internal.e1
    public void f(Status status) {
        a().f(status);
    }

    @Override // io.grpc.internal.e1
    public Runnable g(e1.a aVar) {
        return a().g(aVar);
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", a()).toString();
    }
}
