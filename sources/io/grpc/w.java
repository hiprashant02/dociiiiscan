package io.grpc;

import io.grpc.f;
/* compiled from: ForwardingClientCall.java */
/* loaded from: classes5.dex */
public abstract class w<ReqT, RespT> extends t0<ReqT, RespT> {
    @Override // io.grpc.t0, io.grpc.f
    public /* bridge */ /* synthetic */ void a(String str, Throwable th2) {
        super.a(str, th2);
    }

    @Override // io.grpc.t0, io.grpc.f
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // io.grpc.t0, io.grpc.f
    public /* bridge */ /* synthetic */ void c(int i10) {
        super.c(i10);
    }

    @Override // io.grpc.f
    public void d(ReqT reqt) {
        f().d(reqt);
    }

    @Override // io.grpc.f
    public void e(f.a<RespT> aVar, p0 p0Var) {
        f().e(aVar, p0Var);
    }

    @Override // io.grpc.t0
    protected abstract f<ReqT, RespT> f();

    @Override // io.grpc.t0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
