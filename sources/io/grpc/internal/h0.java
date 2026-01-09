package io.grpc.internal;

import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d2;
/* compiled from: ForwardingClientStreamListener.java */
/* loaded from: classes5.dex */
abstract class h0 implements ClientStreamListener {
    @Override // io.grpc.internal.d2
    public void a(d2.a aVar) {
        d().a(aVar);
    }

    @Override // io.grpc.internal.ClientStreamListener
    public void b(io.grpc.p0 p0Var) {
        d().b(p0Var);
    }

    @Override // io.grpc.internal.ClientStreamListener
    public void c(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
        d().c(status, rpcProgress, p0Var);
    }

    protected abstract ClientStreamListener d();

    @Override // io.grpc.internal.d2
    public void onReady() {
        d().onReady();
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", d()).toString();
    }
}
