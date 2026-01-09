package io.grpc.internal;
/* compiled from: FixedObjectPool.java */
/* loaded from: classes5.dex */
public final class f0<T> implements i1<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f45723a;

    public f0(T t10) {
        this.f45723a = (T) com.google.common.base.o.o(t10, "object");
    }

    @Override // io.grpc.internal.i1
    public T a() {
        return this.f45723a;
    }

    @Override // io.grpc.internal.i1
    public T b(Object obj) {
        return null;
    }
}
