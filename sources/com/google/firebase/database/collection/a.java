package com.google.firebase.database.collection;

import com.google.firebase.database.collection.b;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: ArraySortedMap.java */
/* loaded from: classes2.dex */
public class a<K, V> extends b<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final K[] f18555a;

    /* renamed from: b  reason: collision with root package name */
    private final V[] f18556b;

    /* renamed from: c  reason: collision with root package name */
    private final Comparator<K> f18557c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArraySortedMap.java */
    /* renamed from: com.google.firebase.database.collection.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0355a implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        int f18558a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f18559b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f18560c;

        C0355a(int i10, boolean z10) {
            this.f18559b = i10;
            this.f18560c = z10;
            this.f18558a = i10;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public Map.Entry<K, V> next() {
            int i10;
            Object obj = a.this.f18555a[this.f18558a];
            Object[] objArr = a.this.f18556b;
            int i11 = this.f18558a;
            Object obj2 = objArr[i11];
            if (this.f18560c) {
                i10 = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
            this.f18558a = i10;
            return new AbstractMap.SimpleImmutableEntry(obj, obj2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f18560c) {
                if (this.f18558a >= 0) {
                    return true;
                }
            } else if (this.f18558a < a.this.f18555a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
        }
    }

    public a(Comparator<K> comparator) {
        this.f18555a = (K[]) new Object[0];
        this.f18556b = (V[]) new Object[0];
        this.f18557c = comparator;
    }

    private static <T> T[] k(T[] tArr, int i10, T t10) {
        int length = tArr.length + 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i10);
        tArr2[i10] = t10;
        System.arraycopy(tArr, i10, tArr2, i10 + 1, (length - i10) - 1);
        return tArr2;
    }

    public static <A, B, C> a<A, C> l(List<A> list, Map<B, C> map, b.a.InterfaceC0356a<A, B> interfaceC0356a, Comparator<A> comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i10 = 0;
        for (A a10 : list) {
            objArr[i10] = a10;
            objArr2[i10] = map.get(interfaceC0356a.a(a10));
            i10++;
        }
        return new a<>(comparator, objArr, objArr2);
    }

    private int m(K k10) {
        int i10 = 0;
        for (K k11 : this.f18555a) {
            if (this.f18557c.compare(k10, k11) == 0) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private int n(K k10) {
        int i10 = 0;
        while (true) {
            K[] kArr = this.f18555a;
            if (i10 >= kArr.length || this.f18557c.compare(kArr[i10], k10) >= 0) {
                break;
            }
            i10++;
        }
        return i10;
    }

    private Iterator<Map.Entry<K, V>> o(int i10, boolean z10) {
        return new C0355a(i10, z10);
    }

    private static <T> T[] p(T[] tArr, int i10) {
        int length = tArr.length - 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i10);
        System.arraycopy(tArr, i10 + 1, tArr2, i10, length - i10);
        return tArr2;
    }

    private static <T> T[] q(T[] tArr, int i10, T t10) {
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        tArr2[i10] = t10;
        return tArr2;
    }

    @Override // com.google.firebase.database.collection.b
    public boolean a(K k10) {
        if (m(k10) != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.database.collection.b
    public V b(K k10) {
        int m10 = m(k10);
        if (m10 != -1) {
            return this.f18556b[m10];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.b
    public Comparator<K> c() {
        return this.f18557c;
    }

    @Override // com.google.firebase.database.collection.b
    public K d() {
        K[] kArr = this.f18555a;
        if (kArr.length > 0) {
            return kArr[kArr.length - 1];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.b
    public K e() {
        K[] kArr = this.f18555a;
        if (kArr.length > 0) {
            return kArr[0];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.b
    public b<K, V> f(K k10, V v10) {
        int m10 = m(k10);
        if (m10 != -1) {
            K[] kArr = this.f18555a;
            if (kArr[m10] == k10 && this.f18556b[m10] == v10) {
                return this;
            }
            return new a(this.f18557c, q(kArr, m10, k10), q(this.f18556b, m10, v10));
        } else if (this.f18555a.length > 25) {
            HashMap hashMap = new HashMap(this.f18555a.length + 1);
            int i10 = 0;
            while (true) {
                K[] kArr2 = this.f18555a;
                if (i10 < kArr2.length) {
                    hashMap.put(kArr2[i10], this.f18556b[i10]);
                    i10++;
                } else {
                    hashMap.put(k10, v10);
                    return i.j(hashMap, this.f18557c);
                }
            }
        } else {
            int n10 = n(k10);
            return new a(this.f18557c, k(this.f18555a, n10, k10), k(this.f18556b, n10, v10));
        }
    }

    @Override // com.google.firebase.database.collection.b
    public Iterator<Map.Entry<K, V>> g(K k10) {
        return o(n(k10), false);
    }

    @Override // com.google.firebase.database.collection.b
    public b<K, V> h(K k10) {
        int m10 = m(k10);
        if (m10 == -1) {
            return this;
        }
        return new a(this.f18557c, p(this.f18555a, m10), p(this.f18556b, m10));
    }

    @Override // com.google.firebase.database.collection.b
    public boolean isEmpty() {
        if (this.f18555a.length == 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.database.collection.b, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return o(0, false);
    }

    @Override // com.google.firebase.database.collection.b
    public int size() {
        return this.f18555a.length;
    }

    private a(Comparator<K> comparator, K[] kArr, V[] vArr) {
        this.f18555a = kArr;
        this.f18556b = vArr;
        this.f18557c = comparator;
    }
}
