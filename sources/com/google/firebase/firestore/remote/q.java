package com.google.firebase.firestore.remote;

import io.grpc.Status;
import io.grpc.p0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IncomingStreamObserver.java */
/* loaded from: classes2.dex */
public interface q<RespT> {
    void a(Status status);

    void b();

    void c(p0 p0Var);

    void d(RespT respt);
}
