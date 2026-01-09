package com.google.common.collect;

import com.google.common.collect.i;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* compiled from: ImmutableList.java */
/* loaded from: classes3.dex */
public abstract class j<E> extends i<E> implements List<E>, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    private static final g0<Object> f18334b = new b(u.f18355e, 0);

    /* compiled from: ImmutableList.java */
    /* loaded from: classes3.dex */
    public static final class a<E> extends i.a<E> {
        public a() {
            this(4);
        }

        public a<E> d(E e10) {
            super.b(e10);
            return this;
        }

        public j<E> e() {
            this.f18333c = true;
            return j.h(this.f18331a, this.f18332b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImmutableList.java */
    /* loaded from: classes3.dex */
    public static class b<E> extends com.google.common.collect.a<E> {

        /* renamed from: c  reason: collision with root package name */
        private final j<E> f18335c;

        b(j<E> jVar, int i10) {
            super(jVar.size(), i10);
            this.f18335c = jVar;
        }

        @Override // com.google.common.collect.a
        protected E a(int i10) {
            return this.f18335c.get(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImmutableList.java */
    /* loaded from: classes3.dex */
    public class c extends j<E> {

        /* renamed from: c  reason: collision with root package name */
        final transient int f18336c;

        /* renamed from: d  reason: collision with root package name */
        final transient int f18337d;

        c(int i10, int i11) {
            this.f18336c = i10;
            this.f18337d = i11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i
        public Object[] b() {
            return j.this.b();
        }

        @Override // com.google.common.collect.i
        int c() {
            return j.this.d() + this.f18336c + this.f18337d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i
        public int d() {
            return j.this.d() + this.f18336c;
        }

        @Override // java.util.List
        public E get(int i10) {
            com.google.common.base.o.l(i10, this.f18337d);
            return j.this.get(i10 + this.f18336c);
        }

        @Override // com.google.common.collect.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.j, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.j, java.util.List
        /* renamed from: m */
        public j<E> subList(int i10, int i11) {
            com.google.common.base.o.s(i10, i11, this.f18337d);
            j jVar = j.this;
            int i12 = this.f18336c;
            return jVar.subList(i10 + i12, i11 + i12);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f18337d;
        }

        @Override // com.google.common.collect.j, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> j<E> g(Object[] objArr) {
        return h(objArr, objArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> j<E> h(Object[] objArr, int i10) {
        if (i10 == 0) {
            return l();
        }
        return new u(objArr, i10);
    }

    public static <E> a<E> i() {
        return new a<>();
    }

    public static <E> j<E> l() {
        return (j<E>) u.f18355e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public int a(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return n.a(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* renamed from: f */
    public f0<E> iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return n.b(this, obj);
    }

    @Override // java.util.List
    /* renamed from: j */
    public g0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: k */
    public g0<E> listIterator(int i10) {
        com.google.common.base.o.q(i10, size());
        if (isEmpty()) {
            return (g0<E>) f18334b;
        }
        return new b(this, i10);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return n.d(this, obj);
    }

    @Override // java.util.List
    /* renamed from: m */
    public j<E> subList(int i10, int i11) {
        com.google.common.base.o.s(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        if (i12 == 0) {
            return l();
        }
        return n(i10, i11);
    }

    j<E> n(int i10, int i11) {
        return new c(i10, i11 - i10);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }
}
