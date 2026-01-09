package com.google.android.datatransport.runtime.dagger.internal;
/* compiled from: InstanceFactory.java */
/* loaded from: classes2.dex */
public final class c<T> implements b<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final c<Object> f16582b = new c<>(null);

    /* renamed from: a  reason: collision with root package name */
    private final T f16583a;

    private c(T t10) {
        this.f16583a = t10;
    }

    public static <T> b<T> a(T t10) {
        return new c(d.c(t10, "instance cannot be null"));
    }

    @Override // vj.a
    public T get() {
        return this.f16583a;
    }
}
