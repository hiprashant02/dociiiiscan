package io.grpc.internal;

import io.grpc.ConnectivityState;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.p;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
/* compiled from: OobChannel.java */
/* loaded from: classes5.dex */
final class j1 extends io.grpc.n0 implements io.grpc.c0<Object> {

    /* renamed from: j  reason: collision with root package name */
    private static final Logger f45790j = Logger.getLogger(j1.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private u0 f45791a;

    /* renamed from: b  reason: collision with root package name */
    private final io.grpc.d0 f45792b;

    /* renamed from: c  reason: collision with root package name */
    private final String f45793c;

    /* renamed from: d  reason: collision with root package name */
    private final z f45794d;

    /* renamed from: e  reason: collision with root package name */
    private final Executor f45795e;

    /* renamed from: f  reason: collision with root package name */
    private final ScheduledExecutorService f45796f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f45797g;

    /* renamed from: h  reason: collision with root package name */
    private final m f45798h;

    /* renamed from: i  reason: collision with root package name */
    private final p.e f45799i;

    @Override // io.grpc.d
    public String a() {
        return this.f45793c;
    }

    @Override // io.grpc.i0
    public io.grpc.d0 c() {
        return this.f45792b;
    }

    @Override // io.grpc.d
    public <RequestT, ResponseT> io.grpc.f<RequestT, ResponseT> h(MethodDescriptor<RequestT, ResponseT> methodDescriptor, io.grpc.c cVar) {
        Executor e10;
        if (cVar.e() == null) {
            e10 = this.f45795e;
        } else {
            e10 = cVar.e();
        }
        return new p(methodDescriptor, e10, cVar, this.f45799i, this.f45796f, this.f45798h, null);
    }

    @Override // io.grpc.n0
    public ConnectivityState j(boolean z10) {
        u0 u0Var = this.f45791a;
        if (u0Var == null) {
            return ConnectivityState.IDLE;
        }
        return u0Var.M();
    }

    @Override // io.grpc.n0
    public io.grpc.n0 l() {
        this.f45797g = true;
        this.f45794d.b(Status.f45254u.q("OobChannel.shutdownNow() called"));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0 m() {
        return this.f45791a;
    }

    public String toString() {
        return com.google.common.base.i.c(this).c("logId", this.f45792b.d()).d("authority", this.f45793c).toString();
    }
}
