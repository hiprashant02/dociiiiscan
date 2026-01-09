package io.grpc.internal;

import io.grpc.MethodDescriptor;
import java.util.concurrent.Executor;
/* compiled from: ClientTransport.java */
/* loaded from: classes5.dex */
public interface r extends io.grpc.c0<Object> {

    /* compiled from: ClientTransport.java */
    /* loaded from: classes5.dex */
    public interface a {
        void a(Throwable th2);

        void b(long j10);
    }

    void d(a aVar, Executor executor);

    q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr);
}
