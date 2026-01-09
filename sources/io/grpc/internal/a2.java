package io.grpc.internal;

import io.grpc.internal.MessageDeframer;
import io.grpc.internal.d2;
import java.io.Closeable;
/* compiled from: SquelchLateMessagesAvailableDeframerListener.java */
/* loaded from: classes5.dex */
final class a2 extends j0 {

    /* renamed from: a  reason: collision with root package name */
    private final MessageDeframer.b f45626a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f45627b;

    public a2(MessageDeframer.b bVar) {
        this.f45626a = bVar;
    }

    @Override // io.grpc.internal.j0, io.grpc.internal.MessageDeframer.b
    public void a(d2.a aVar) {
        if (this.f45627b) {
            if (aVar instanceof Closeable) {
                GrpcUtil.e((Closeable) aVar);
                return;
            }
            return;
        }
        super.a(aVar);
    }

    @Override // io.grpc.internal.j0, io.grpc.internal.MessageDeframer.b
    public void c(Throwable th2) {
        this.f45627b = true;
        super.c(th2);
    }

    @Override // io.grpc.internal.j0, io.grpc.internal.MessageDeframer.b
    public void d(boolean z10) {
        this.f45627b = true;
        super.d(z10);
    }

    @Override // io.grpc.internal.j0
    protected MessageDeframer.b e() {
        return this.f45626a;
    }
}
