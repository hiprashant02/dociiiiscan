package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
/* compiled from: Ordering.java */
/* loaded from: classes3.dex */
public abstract class s<T> implements Comparator<T> {
    public static <T> s<T> b(Comparator<T> comparator) {
        if (comparator instanceof s) {
            return (s) comparator;
        }
        return new f(comparator);
    }

    public static <C extends Comparable> s<C> c() {
        return q.f18354a;
    }

    public <U extends T> s<U> a(Comparator<? super U> comparator) {
        return new g(this, (Comparator) com.google.common.base.o.n(comparator));
    }

    @Override // java.util.Comparator
    public abstract int compare(T t10, T t11);

    public <F> s<F> d(com.google.common.base.g<F, ? extends T> gVar) {
        return new c(gVar, this);
    }

    public <S extends T> s<S> e() {
        return new y(this);
    }

    public <E extends T> List<E> f(Iterable<E> iterable) {
        Object[] b10 = m.b(iterable);
        Arrays.sort(b10, this);
        return n.g(Arrays.asList(b10));
    }
}
