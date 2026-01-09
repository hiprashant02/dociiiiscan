package io.grpc.internal;

import io.grpc.internal.y1;
/* compiled from: SharedResourcePool.java */
/* loaded from: classes5.dex */
public final class z1<T> implements i1<T> {

    /* renamed from: a  reason: collision with root package name */
    private final y1.d<T> f46240a;

    private z1(y1.d<T> dVar) {
        this.f46240a = dVar;
    }

    public static <T> z1<T> c(y1.d<T> dVar) {
        return new z1<>(dVar);
    }

    @Override // io.grpc.internal.i1
    public T a() {
        return (T) y1.d(this.f46240a);
    }

    @Override // io.grpc.internal.i1
    public T b(Object obj) {
        y1.f(this.f46240a, obj);
        return null;
    }
}
