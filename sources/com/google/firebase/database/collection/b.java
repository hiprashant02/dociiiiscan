package com.google.firebase.database.collection;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: ImmutableSortedMap.java */
/* loaded from: classes2.dex */
public abstract class b<K, V> implements Iterable<Map.Entry<K, V>> {
    public abstract boolean a(K k10);

    public abstract V b(K k10);

    public abstract Comparator<K> c();

    public abstract K d();

    public abstract K e();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!c().equals(bVar.c()) || size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it2 = iterator();
        Iterator<Map.Entry<K, V>> it3 = bVar.iterator();
        while (it2.hasNext()) {
            if (!it2.next().equals(it3.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract b<K, V> f(K k10, V v10);

    public abstract Iterator<Map.Entry<K, V>> g(K k10);

    public abstract b<K, V> h(K k10);

    public int hashCode() {
        int hashCode = c().hashCode();
        Iterator<Map.Entry<K, V>> it2 = iterator();
        while (it2.hasNext()) {
            hashCode = (hashCode * 31) + it2.next().hashCode();
        }
        return hashCode;
    }

    public abstract boolean isEmpty();

    @Override // java.lang.Iterable
    public abstract Iterator<Map.Entry<K, V>> iterator();

    public abstract int size();

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        Iterator<Map.Entry<K, V>> it2 = iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append("(");
            sb2.append(next.getKey());
            sb2.append("=>");
            sb2.append(next.getValue());
            sb2.append(")");
        }
        sb2.append("};");
        return sb2.toString();
    }

    /* compiled from: ImmutableSortedMap.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a */
        private static final InterfaceC0356a f18562a = new ic.a();

        /* compiled from: ImmutableSortedMap.java */
        /* renamed from: com.google.firebase.database.collection.b$a$a */
        /* loaded from: classes2.dex */
        public interface InterfaceC0356a<C, D> {
            D a(C c10);
        }

        public static <A, B, C> b<A, C> b(List<A> list, Map<B, C> map, InterfaceC0356a<A, B> interfaceC0356a, Comparator<A> comparator) {
            if (list.size() < 25) {
                return com.google.firebase.database.collection.a.l(list, map, interfaceC0356a, comparator);
            }
            return i.i(list, map, interfaceC0356a, comparator);
        }

        public static <K, V> b<K, V> c(Comparator<K> comparator) {
            return new com.google.firebase.database.collection.a(comparator);
        }

        public static <A> InterfaceC0356a<A, A> d() {
            return f18562a;
        }

        public static /* synthetic */ Object e(Object obj) {
            return obj;
        }
    }
}
