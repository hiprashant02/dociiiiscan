package io.grpc.internal;

import io.grpc.ConnectivityState;
import io.grpc.MethodDescriptor;
/* compiled from: ForwardingManagedChannel.java */
/* loaded from: classes5.dex */
abstract class k0 extends io.grpc.n0 {

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.n0 f45800a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(io.grpc.n0 n0Var) {
        this.f45800a = n0Var;
    }

    @Override // io.grpc.d
    public String a() {
        return this.f45800a.a();
    }

    @Override // io.grpc.d
    public <RequestT, ResponseT> io.grpc.f<RequestT, ResponseT> h(MethodDescriptor<RequestT, ResponseT> methodDescriptor, io.grpc.c cVar) {
        return this.f45800a.h(methodDescriptor, cVar);
    }

    @Override // io.grpc.n0
    public void i() {
        this.f45800a.i();
    }

    @Override // io.grpc.n0
    public ConnectivityState j(boolean z10) {
        return this.f45800a.j(z10);
    }

    @Override // io.grpc.n0
    public void k(ConnectivityState connectivityState, Runnable runnable) {
        this.f45800a.k(connectivityState, runnable);
    }

    @Override // io.grpc.n0
    public io.grpc.n0 l() {
        return this.f45800a.l();
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", this.f45800a).toString();
    }
}
