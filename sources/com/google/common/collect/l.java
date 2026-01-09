package com.google.common.collect;

import com.google.common.collect.i;
import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
/* compiled from: ImmutableSet.java */
/* loaded from: classes3.dex */
public abstract class l<E> extends i<E> implements Set<E> {
    @RetainedWith

    /* renamed from: b  reason: collision with root package name */
    private transient j<E> f18351b;

    /* compiled from: ImmutableSet.java */
    /* loaded from: classes3.dex */
    public static class a<E> extends i.a<E> {

        /* renamed from: d  reason: collision with root package name */
        Object[] f18352d;

        /* renamed from: e  reason: collision with root package name */
        private int f18353e;

        public a() {
            super(4);
        }

        private void e(E e10) {
            Objects.requireNonNull(this.f18352d);
            int length = this.f18352d.length - 1;
            int hashCode = e10.hashCode();
            int a10 = h.a(hashCode);
            while (true) {
                int i10 = a10 & length;
                Object[] objArr = this.f18352d;
                Object obj = objArr[i10];
                if (obj == null) {
                    objArr[i10] = e10;
                    this.f18353e += hashCode;
                    super.b(e10);
                    return;
                } else if (obj.equals(e10)) {
                    return;
                } else {
                    a10 = i10 + 1;
                }
            }
        }

        public a<E> d(E e10) {
            com.google.common.base.o.n(e10);
            if (this.f18352d != null && l.k(this.f18332b) <= this.f18352d.length) {
                e(e10);
                return this;
            }
            this.f18352d = null;
            super.b(e10);
            return this;
        }

        public l<E> f() {
            l<E> l10;
            Object[] objArr;
            int i10 = this.f18332b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (this.f18352d == null || l.k(i10) != this.f18352d.length) {
                        l10 = l.l(this.f18332b, this.f18331a);
                        this.f18332b = l10.size();
                    } else {
                        if (l.s(this.f18332b, this.f18331a.length)) {
                            objArr = Arrays.copyOf(this.f18331a, this.f18332b);
                        } else {
                            objArr = this.f18331a;
                        }
                        int i11 = this.f18353e;
                        Object[] objArr2 = this.f18352d;
                        l10 = new w<>(objArr, i11, objArr2, objArr2.length - 1, this.f18332b);
                    }
                    this.f18333c = true;
                    this.f18352d = null;
                    return l10;
                }
                Object obj = this.f18331a[0];
                Objects.requireNonNull(obj);
                return l.q(obj);
            }
            return l.p();
        }
    }

    public static <E> a<E> j() {
        return new a<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(int i10) {
        int max = Math.max(i10, 2);
        boolean z10 = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z10 = false;
        }
        com.google.common.base.o.e(z10, "collection too large");
        return 1073741824;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> l<E> l(int i10, Object... objArr) {
        if (i10 != 0) {
            if (i10 != 1) {
                int k10 = k(i10);
                Object[] objArr2 = new Object[k10];
                int i11 = k10 - 1;
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < i10; i14++) {
                    Object a10 = r.a(objArr[i14], i14);
                    int hashCode = a10.hashCode();
                    int a11 = h.a(hashCode);
                    while (true) {
                        int i15 = a11 & i11;
                        Object obj = objArr2[i15];
                        if (obj == null) {
                            objArr[i13] = a10;
                            objArr2[i15] = a10;
                            i12 += hashCode;
                            i13++;
                            break;
                        } else if (obj.equals(a10)) {
                            break;
                        } else {
                            a11++;
                        }
                    }
                }
                Arrays.fill(objArr, i13, i10, (Object) null);
                if (i13 == 1) {
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    return new a0(obj2);
                } else if (k(i13) < k10 / 2) {
                    return l(i13, objArr);
                } else {
                    if (s(i13, objArr.length)) {
                        objArr = Arrays.copyOf(objArr, i13);
                    }
                    return new w(objArr, i12, objArr2, i11, i13);
                }
            }
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return q(obj3);
        }
        return p();
    }

    public static <E> l<E> m(Collection<? extends E> collection) {
        if ((collection instanceof l) && !(collection instanceof SortedSet)) {
            l<E> lVar = (l) collection;
            if (!lVar.e()) {
                return lVar;
            }
        }
        Object[] array = collection.toArray();
        return l(array.length, array);
    }

    public static <E> l<E> p() {
        return w.f18373i;
    }

    public static <E> l<E> q(E e10) {
        return new a0(e10);
    }

    public static <E> l<E> r(E e10, E e11, E e12) {
        return l(3, e10, e11, e12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(int i10, int i11) {
        if (i10 < (i11 >> 1) + (i11 >> 2)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof l) && o() && ((l) obj).o() && hashCode() != obj.hashCode()) {
            return false;
        }
        return z.a(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public abstract f0<E> iterator();

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return z.b(this);
    }

    public j<E> i() {
        j<E> jVar = this.f18351b;
        if (jVar == null) {
            j<E> n10 = n();
            this.f18351b = n10;
            return n10;
        }
        return jVar;
    }

    j<E> n() {
        return j.g(toArray());
    }

    boolean o() {
        return false;
    }
}
