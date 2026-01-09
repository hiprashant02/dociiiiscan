package io.grpc.internal;

import io.grpc.Status;
/* compiled from: ManagedClientTransport.java */
/* loaded from: classes5.dex */
public interface e1 extends r {

    /* compiled from: ManagedClientTransport.java */
    /* loaded from: classes5.dex */
    public interface a {
        void a(Status status);

        void b();

        void c(boolean z10);

        void d();
    }

    void b(Status status);

    void f(Status status);

    Runnable g(a aVar);
}
