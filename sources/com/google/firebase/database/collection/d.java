package com.google.firebase.database.collection;

import com.google.firebase.database.collection.b;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: ImmutableSortedSet.java */
/* loaded from: classes2.dex */
public class d<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T, Void> f18565a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImmutableSortedSet.java */
    /* loaded from: classes2.dex */
    public static class a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        final Iterator<Map.Entry<T, Void>> f18566a;

        public a(Iterator<Map.Entry<T, Void>> it2) {
            this.f18566a = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18566a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f18566a.next().getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f18566a.remove();
        }
    }

    public d(List<T> list, Comparator<T> comparator) {
        this.f18565a = b.a.b(list, Collections.emptyMap(), b.a.d(), comparator);
    }

    public T a() {
        return this.f18565a.d();
    }

    public T b() {
        return this.f18565a.e();
    }

    public d<T> c(T t10) {
        return new d<>(this.f18565a.f(t10, null));
    }

    public boolean contains(T t10) {
        return this.f18565a.a(t10);
    }

    public Iterator<T> d(T t10) {
        return new a(this.f18565a.g(t10));
    }

    public d<T> e(T t10) {
        b<T, Void> h10 = this.f18565a.h(t10);
        if (h10 == this.f18565a) {
            return this;
        }
        return new d<>(h10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        return this.f18565a.equals(((d) obj).f18565a);
    }

    public d<T> f(d<T> dVar) {
        d<T> dVar2;
        if (size() < dVar.size()) {
            dVar2 = dVar;
            dVar = this;
        } else {
            dVar2 = this;
        }
        Iterator<T> it2 = dVar.iterator();
        while (it2.hasNext()) {
            dVar2 = dVar2.c(it2.next());
        }
        return dVar2;
    }

    public int hashCode() {
        return this.f18565a.hashCode();
    }

    public boolean isEmpty() {
        return this.f18565a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.f18565a.iterator());
    }

    public int size() {
        return this.f18565a.size();
    }

    private d(b<T, Void> bVar) {
        this.f18565a = bVar;
    }
}
