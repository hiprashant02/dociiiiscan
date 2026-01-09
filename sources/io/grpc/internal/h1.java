package io.grpc.internal;

import io.grpc.Status;
import java.io.InputStream;
/* compiled from: NoopClientStream.java */
/* loaded from: classes5.dex */
public class h1 implements q {

    /* renamed from: a  reason: collision with root package name */
    public static final h1 f45768a = new h1();

    @Override // io.grpc.internal.c2
    public boolean isReady() {
        return false;
    }

    @Override // io.grpc.internal.q
    public void k(t0 t0Var) {
        t0Var.a("noop");
    }

    @Override // io.grpc.internal.c2
    public void flush() {
    }

    @Override // io.grpc.internal.c2
    public void h() {
    }

    @Override // io.grpc.internal.q
    public void l() {
    }

    @Override // io.grpc.internal.c2
    public void a(io.grpc.m mVar) {
    }

    @Override // io.grpc.internal.c2
    public void b(int i10) {
    }

    @Override // io.grpc.internal.q
    public void c(int i10) {
    }

    @Override // io.grpc.internal.q
    public void d(int i10) {
    }

    @Override // io.grpc.internal.q
    public void e(Status status) {
    }

    @Override // io.grpc.internal.q
    public void f(io.grpc.s sVar) {
    }

    @Override // io.grpc.internal.c2
    public void g(InputStream inputStream) {
    }

    @Override // io.grpc.internal.q
    public void i(boolean z10) {
    }

    @Override // io.grpc.internal.q
    public void j(String str) {
    }

    @Override // io.grpc.internal.q
    public void n(io.grpc.q qVar) {
    }

    @Override // io.grpc.internal.q
    public void o(ClientStreamListener clientStreamListener) {
    }
}
