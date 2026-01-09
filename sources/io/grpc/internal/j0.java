package io.grpc.internal;

import io.grpc.internal.MessageDeframer;
import io.grpc.internal.d2;
/* compiled from: ForwardingDeframerListener.java */
/* loaded from: classes5.dex */
abstract class j0 implements MessageDeframer.b {
    @Override // io.grpc.internal.MessageDeframer.b
    public void a(d2.a aVar) {
        e().a(aVar);
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void b(int i10) {
        e().b(i10);
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void c(Throwable th2) {
        e().c(th2);
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void d(boolean z10) {
        e().d(z10);
    }

    protected abstract MessageDeframer.b e();
}
