package io.grpc.internal;

import io.grpc.q0;
/* compiled from: ForwardingNameResolver.java */
/* loaded from: classes5.dex */
abstract class l0 extends io.grpc.q0 {

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.q0 f45826a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(io.grpc.q0 q0Var) {
        com.google.common.base.o.o(q0Var, "delegate can not be null");
        this.f45826a = q0Var;
    }

    @Override // io.grpc.q0
    public void b() {
        this.f45826a.b();
    }

    @Override // io.grpc.q0
    public void c() {
        this.f45826a.c();
    }

    @Override // io.grpc.q0
    public void d(q0.e eVar) {
        this.f45826a.d(eVar);
    }

    @Override // io.grpc.q0
    @Deprecated
    public void e(q0.f fVar) {
        this.f45826a.e(fVar);
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", this.f45826a).toString();
    }
}
