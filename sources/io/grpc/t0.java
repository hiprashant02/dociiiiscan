package io.grpc;
/* compiled from: PartialForwardingClientCall.java */
/* loaded from: classes5.dex */
abstract class t0<ReqT, RespT> extends f<ReqT, RespT> {
    @Override // io.grpc.f
    public void a(String str, Throwable th2) {
        f().a(str, th2);
    }

    @Override // io.grpc.f
    public void b() {
        f().b();
    }

    @Override // io.grpc.f
    public void c(int i10) {
        f().c(i10);
    }

    protected abstract f<?, ?> f();

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", f()).toString();
    }
}
