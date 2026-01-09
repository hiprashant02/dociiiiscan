package io.grpc.internal;

import io.grpc.Status;
/* loaded from: classes5.dex */
public interface ClientStreamListener extends d2 {

    /* loaded from: classes5.dex */
    public enum RpcProgress {
        PROCESSED,
        REFUSED,
        DROPPED,
        MISCARRIED
    }

    void b(io.grpc.p0 p0Var);

    void c(Status status, RpcProgress rpcProgress, io.grpc.p0 p0Var);
}
