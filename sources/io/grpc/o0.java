package io.grpc;

import io.grpc.o0;
import java.util.concurrent.TimeUnit;
/* compiled from: ManagedChannelBuilder.java */
/* loaded from: classes5.dex */
public abstract class o0<T extends o0<T>> {
    public static o0<?> b(String str) {
        return ManagedChannelProvider.d().a(str);
    }

    public abstract n0 a();

    public T c(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public T d() {
        throw new UnsupportedOperationException();
    }
}
