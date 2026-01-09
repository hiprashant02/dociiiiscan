package io.grpc.internal;

import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FailingClientTransport.java */
/* loaded from: classes5.dex */
public class e0 implements r {

    /* renamed from: a  reason: collision with root package name */
    final Status f45704a;

    /* renamed from: b  reason: collision with root package name */
    private final ClientStreamListener.RpcProgress f45705b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(Status status, ClientStreamListener.RpcProgress rpcProgress) {
        com.google.common.base.o.e(!status.o(), "error must not be OK");
        this.f45704a = status;
        this.f45705b = rpcProgress;
    }

    @Override // io.grpc.i0
    public io.grpc.d0 c() {
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // io.grpc.internal.r
    public q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
        return new d0(this.f45704a, this.f45705b, jVarArr);
    }
}
