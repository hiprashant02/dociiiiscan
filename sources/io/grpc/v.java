package io.grpc;

import io.grpc.v;
import java.util.concurrent.TimeUnit;
/* compiled from: ForwardingChannelBuilder.java */
/* loaded from: classes5.dex */
public abstract class v<T extends v<T>> extends o0<T> {
    protected abstract o0<?> e();

    @Override // io.grpc.o0
    /* renamed from: f */
    public T c(long j10, TimeUnit timeUnit) {
        e().c(j10, timeUnit);
        return g();
    }

    @Override // io.grpc.o0
    /* renamed from: h */
    public T d() {
        e().d();
        return g();
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", e()).toString();
    }

    protected final T g() {
        return this;
    }
}
