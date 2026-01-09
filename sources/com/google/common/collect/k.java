package com.google.common.collect;

import com.google.common.collect.i;
import com.google.j2objc.annotations.RetainedWith;
import com.ironsource.b9;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
/* compiled from: ImmutableMap.java */
/* loaded from: classes3.dex */
public abstract class k<K, V> implements Map<K, V>, Serializable {

    /* renamed from: d  reason: collision with root package name */
    static final Map.Entry<?, ?>[] f18339d = new Map.Entry[0];
    @RetainedWith

    /* renamed from: a  reason: collision with root package name */
    private transient l<Map.Entry<K, V>> f18340a;
    @RetainedWith

    /* renamed from: b  reason: collision with root package name */
    private transient l<K> f18341b;
    @RetainedWith

    /* renamed from: c  reason: collision with root package name */
    private transient i<V> f18342c;

    /* compiled from: ImmutableMap.java */
    /* loaded from: classes3.dex */
    public static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        Comparator<? super V> f18343a;

        /* renamed from: b  reason: collision with root package name */
        Object[] f18344b;

        /* renamed from: c  reason: collision with root package name */
        int f18345c = 0;

        /* renamed from: d  reason: collision with root package name */
        boolean f18346d = false;

        /* renamed from: e  reason: collision with root package name */
        C0347a f18347e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ImmutableMap.java */
        /* renamed from: com.google.common.collect.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0347a {

            /* renamed from: a  reason: collision with root package name */
            private final Object f18348a;

            /* renamed from: b  reason: collision with root package name */
            private final Object f18349b;

            /* renamed from: c  reason: collision with root package name */
            private final Object f18350c;

            /* JADX INFO: Access modifiers changed from: package-private */
            public C0347a(Object obj, Object obj2, Object obj3) {
                this.f18348a = obj;
                this.f18349b = obj2;
                this.f18350c = obj3;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f18348a + b9.i.f23662b + this.f18349b + " and " + this.f18348a + b9.i.f23662b + this.f18350c);
            }
        }

        a(int i10) {
            this.f18344b = new Object[i10 * 2];
        }

        private k<K, V> b(boolean z10) {
            Object[] objArr;
            C0347a c0347a;
            C0347a c0347a2;
            if (z10 && (c0347a2 = this.f18347e) != null) {
                throw c0347a2.a();
            }
            int i10 = this.f18345c;
            if (this.f18343a == null) {
                objArr = this.f18344b;
            } else {
                if (this.f18346d) {
                    this.f18344b = Arrays.copyOf(this.f18344b, i10 * 2);
                }
                objArr = this.f18344b;
                if (!z10) {
                    objArr = e(objArr, this.f18345c);
                    if (objArr.length < this.f18344b.length) {
                        i10 = objArr.length >>> 1;
                    }
                }
                i(objArr, i10, this.f18343a);
            }
            this.f18346d = true;
            v l10 = v.l(i10, objArr, this);
            if (z10 && (c0347a = this.f18347e) != null) {
                throw c0347a.a();
            }
            return l10;
        }

        private void d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f18344b;
            if (i11 > objArr.length) {
                this.f18344b = Arrays.copyOf(objArr, i.b.a(objArr.length, i11));
                this.f18346d = false;
            }
        }

        private Object[] e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 = i14 + 1;
                    i12 = i15 + 1;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static <V> void i(Object[] objArr, int i10, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, s.b(comparator).d(Maps.c()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public k<K, V> a() {
            return c();
        }

        public k<K, V> c() {
            return b(true);
        }

        public a<K, V> f(K k10, V v10) {
            d(this.f18345c + 1);
            d.a(k10, v10);
            Object[] objArr = this.f18344b;
            int i10 = this.f18345c;
            objArr[i10 * 2] = k10;
            objArr[(i10 * 2) + 1] = v10;
            this.f18345c = i10 + 1;
            return this;
        }

        public a<K, V> g(Map.Entry<? extends K, ? extends V> entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a<K, V> h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                d(this.f18345c + ((Collection) iterable).size());
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                g(entry);
            }
            return this;
        }
    }

    public static <K, V> k<K, V> a(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        int i10;
        if (iterable instanceof Collection) {
            i10 = ((Collection) iterable).size();
        } else {
            i10 = 4;
        }
        a aVar = new a(i10);
        aVar.h(iterable);
        return aVar.a();
    }

    public static <K, V> k<K, V> b(Map<? extends K, ? extends V> map) {
        if ((map instanceof k) && !(map instanceof SortedMap)) {
            k<K, V> kVar = (k) map;
            if (!kVar.h()) {
                return kVar;
            }
        }
        return a(map.entrySet());
    }

    public static <K, V> k<K, V> j() {
        return (k<K, V>) v.f18358h;
    }

    abstract l<Map.Entry<K, V>> c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract l<K> d();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return Maps.a(this, obj);
    }

    abstract i<V> f();

    @Override // java.util.Map
    /* renamed from: g */
    public l<Map.Entry<K, V>> entrySet() {
        l<Map.Entry<K, V>> lVar = this.f18340a;
        if (lVar == null) {
            l<Map.Entry<K, V>> c10 = c();
            this.f18340a = c10;
            return c10;
        }
        return lVar;
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        if (v11 != null) {
            return v11;
        }
        return v10;
    }

    abstract boolean h();

    @Override // java.util.Map
    public int hashCode() {
        return z.b(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i */
    public l<K> keySet() {
        l<K> lVar = this.f18341b;
        if (lVar == null) {
            l<K> d10 = d();
            this.f18341b = d10;
            return d10;
        }
        return lVar;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    /* renamed from: k */
    public i<V> values() {
        i<V> iVar = this.f18342c;
        if (iVar == null) {
            i<V> f10 = f();
            this.f18342c = f10;
            return f10;
        }
        return iVar;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.b(this);
    }
}
