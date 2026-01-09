package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
/* compiled from: ImmutableCollection.java */
/* loaded from: classes3.dex */
public abstract class i<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private static final Object[] f18330a = new Object[0];

    /* compiled from: ImmutableCollection.java */
    /* loaded from: classes3.dex */
    static abstract class a<E> extends b<E> {

        /* renamed from: a  reason: collision with root package name */
        Object[] f18331a;

        /* renamed from: b  reason: collision with root package name */
        int f18332b;

        /* renamed from: c  reason: collision with root package name */
        boolean f18333c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i10) {
            d.b(i10, "initialCapacity");
            this.f18331a = new Object[i10];
            this.f18332b = 0;
        }

        private void c(int i10) {
            Object[] objArr = this.f18331a;
            if (objArr.length < i10) {
                this.f18331a = Arrays.copyOf(objArr, b.a(objArr.length, i10));
                this.f18333c = false;
            } else if (this.f18333c) {
                this.f18331a = (Object[]) objArr.clone();
                this.f18333c = false;
            }
        }

        public a<E> b(E e10) {
            com.google.common.base.o.n(e10);
            c(this.f18332b + 1);
            Object[] objArr = this.f18331a;
            int i10 = this.f18332b;
            this.f18332b = i10 + 1;
            objArr[i10] = e10;
            return this;
        }
    }

    /* compiled from: ImmutableCollection.java */
    /* loaded from: classes3.dex */
    public static abstract class b<E> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static int a(int i10, int i11) {
            if (i11 >= 0) {
                int i12 = i10 + (i10 >> 1) + 1;
                if (i12 < i11) {
                    i12 = Integer.highestOneBit(i11 - 1) << 1;
                }
                if (i12 < 0) {
                    return Integer.MAX_VALUE;
                }
                return i12;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }

    int a(Object[] objArr, int i10) {
        f0<E> f10 = f();
        while (f10.hasNext()) {
            objArr[i10] = f10.next();
            i10++;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object[] b() {
        return null;
    }

    int c() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean e();

    public abstract f0<E> f();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f18330a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        com.google.common.base.o.n(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] b10 = b();
            if (b10 != null) {
                return (T[]) t.a(b10, d(), c(), tArr);
            }
            tArr = (T[]) r.d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        a(tArr, 0);
        return tArr;
    }
}
