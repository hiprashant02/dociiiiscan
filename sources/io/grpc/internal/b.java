package io.grpc.internal;

import io.grpc.o0;
/* compiled from: AbstractManagedChannelImplBuilder.java */
/* loaded from: classes5.dex */
public abstract class b<T extends io.grpc.o0<T>> extends io.grpc.o0<T> {

    /* renamed from: a  reason: collision with root package name */
    protected int f45628a = 4194304;

    @Override // io.grpc.o0
    public io.grpc.n0 a() {
        return e().a();
    }

    protected abstract io.grpc.o0<?> e();

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", e()).toString();
    }
}
