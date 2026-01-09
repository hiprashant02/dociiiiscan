package io.grpc.internal;

import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
/* compiled from: FailingClientStream.java */
/* loaded from: classes5.dex */
public final class d0 extends h1 {

    /* renamed from: b  reason: collision with root package name */
    private boolean f45686b;

    /* renamed from: c  reason: collision with root package name */
    private final Status f45687c;

    /* renamed from: d  reason: collision with root package name */
    private final ClientStreamListener.RpcProgress f45688d;

    /* renamed from: e  reason: collision with root package name */
    private final io.grpc.j[] f45689e;

    public d0(Status status, io.grpc.j[] jVarArr) {
        this(status, ClientStreamListener.RpcProgress.PROCESSED, jVarArr);
    }

    @Override // io.grpc.internal.h1, io.grpc.internal.q
    public void k(t0 t0Var) {
        t0Var.b("error", this.f45687c).b("progress", this.f45688d);
    }

    @Override // io.grpc.internal.h1, io.grpc.internal.q
    public void o(ClientStreamListener clientStreamListener) {
        com.google.common.base.o.u(!this.f45686b, "already started");
        this.f45686b = true;
        for (io.grpc.j jVar : this.f45689e) {
            jVar.i(this.f45687c);
        }
        clientStreamListener.c(this.f45687c, this.f45688d, new io.grpc.p0());
    }

    public d0(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.j[] jVarArr) {
        com.google.common.base.o.e(!status.o(), "error must not be OK");
        this.f45687c = status;
        this.f45688d = rpcProgress;
        this.f45689e = jVarArr;
    }
}
