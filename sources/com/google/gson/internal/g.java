package com.google.gson.internal;

import com.ironsource.b9;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
/* compiled from: LinkedTreeMap.java */
/* loaded from: classes2.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: i  reason: collision with root package name */
    private static final Comparator<Comparable> f20096i = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Comparator<? super K> f20097a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f20098b;

    /* renamed from: c  reason: collision with root package name */
    e<K, V> f20099c;

    /* renamed from: d  reason: collision with root package name */
    int f20100d;

    /* renamed from: e  reason: collision with root package name */
    int f20101e;

    /* renamed from: f  reason: collision with root package name */
    final e<K, V> f20102f;

    /* renamed from: g  reason: collision with root package name */
    private g<K, V>.b f20103g;

    /* renamed from: h  reason: collision with root package name */
    private g<K, V>.c f20104h;

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: LinkedTreeMap.java */
        /* loaded from: classes2.dex */
        class a extends g<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if ((obj instanceof Map.Entry) && g.this.c((Map.Entry) obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> c10;
            if (!(obj instanceof Map.Entry) || (c10 = g.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            g.this.g(c10, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f20100d;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    final class c extends AbstractSet<K> {

        /* compiled from: LinkedTreeMap.java */
        /* loaded from: classes2.dex */
        class a extends g<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f20118f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (g.this.h(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f20100d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f20109a;

        /* renamed from: b  reason: collision with root package name */
        e<K, V> f20110b = null;

        /* renamed from: c  reason: collision with root package name */
        int f20111c;

        d() {
            this.f20109a = g.this.f20102f.f20116d;
            this.f20111c = g.this.f20101e;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f20109a;
            g gVar = g.this;
            if (eVar != gVar.f20102f) {
                if (gVar.f20101e == this.f20111c) {
                    this.f20109a = eVar.f20116d;
                    this.f20110b = eVar;
                    return eVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f20109a != g.this.f20102f) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f20110b;
            if (eVar != null) {
                g.this.g(eVar, true);
                this.f20110b = null;
                this.f20111c = g.this.f20101e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public g() {
        this(f20096i, true);
    }

    private boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void f(e<K, V> eVar, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f20114b;
            e<K, V> eVar3 = eVar.f20115c;
            int i14 = 0;
            if (eVar2 != null) {
                i10 = eVar2.f20121i;
            } else {
                i10 = 0;
            }
            if (eVar3 != null) {
                i11 = eVar3.f20121i;
            } else {
                i11 = 0;
            }
            int i15 = i10 - i11;
            if (i15 == -2) {
                e<K, V> eVar4 = eVar3.f20114b;
                e<K, V> eVar5 = eVar3.f20115c;
                if (eVar5 != null) {
                    i13 = eVar5.f20121i;
                } else {
                    i13 = 0;
                }
                if (eVar4 != null) {
                    i14 = eVar4.f20121i;
                }
                int i16 = i14 - i13;
                if (i16 != -1 && (i16 != 0 || z10)) {
                    k(eVar3);
                    j(eVar);
                } else {
                    j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i15 == 2) {
                e<K, V> eVar6 = eVar2.f20114b;
                e<K, V> eVar7 = eVar2.f20115c;
                if (eVar7 != null) {
                    i12 = eVar7.f20121i;
                } else {
                    i12 = 0;
                }
                if (eVar6 != null) {
                    i14 = eVar6.f20121i;
                }
                int i17 = i14 - i12;
                if (i17 != 1 && (i17 != 0 || z10)) {
                    j(eVar2);
                    k(eVar);
                } else {
                    k(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i15 == 0) {
                eVar.f20121i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f20121i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f20113a;
        }
    }

    private void i(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f20113a;
        eVar.f20113a = null;
        if (eVar2 != null) {
            eVar2.f20113a = eVar3;
        }
        if (eVar3 != null) {
            if (eVar3.f20114b == eVar) {
                eVar3.f20114b = eVar2;
                return;
            } else {
                eVar3.f20115c = eVar2;
                return;
            }
        }
        this.f20099c = eVar2;
    }

    private void j(e<K, V> eVar) {
        int i10;
        int i11;
        e<K, V> eVar2 = eVar.f20114b;
        e<K, V> eVar3 = eVar.f20115c;
        e<K, V> eVar4 = eVar3.f20114b;
        e<K, V> eVar5 = eVar3.f20115c;
        eVar.f20115c = eVar4;
        if (eVar4 != null) {
            eVar4.f20113a = eVar;
        }
        i(eVar, eVar3);
        eVar3.f20114b = eVar;
        eVar.f20113a = eVar3;
        int i12 = 0;
        if (eVar2 != null) {
            i10 = eVar2.f20121i;
        } else {
            i10 = 0;
        }
        if (eVar4 != null) {
            i11 = eVar4.f20121i;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        eVar.f20121i = max;
        if (eVar5 != null) {
            i12 = eVar5.f20121i;
        }
        eVar3.f20121i = Math.max(max, i12) + 1;
    }

    private void k(e<K, V> eVar) {
        int i10;
        int i11;
        e<K, V> eVar2 = eVar.f20114b;
        e<K, V> eVar3 = eVar.f20115c;
        e<K, V> eVar4 = eVar2.f20114b;
        e<K, V> eVar5 = eVar2.f20115c;
        eVar.f20114b = eVar5;
        if (eVar5 != null) {
            eVar5.f20113a = eVar;
        }
        i(eVar, eVar2);
        eVar2.f20115c = eVar;
        eVar.f20113a = eVar2;
        int i12 = 0;
        if (eVar3 != null) {
            i10 = eVar3.f20121i;
        } else {
            i10 = 0;
        }
        if (eVar5 != null) {
            i11 = eVar5.f20121i;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        eVar.f20121i = max;
        if (eVar4 != null) {
            i12 = eVar4.f20121i;
        }
        eVar2.f20121i = Math.max(max, i12) + 1;
    }

    e<K, V> b(K k10, boolean z10) {
        int i10;
        e<K, V> eVar;
        Comparable comparable;
        e<K, V> eVar2;
        Comparator<? super K> comparator = this.f20097a;
        e<K, V> eVar3 = this.f20099c;
        if (eVar3 != null) {
            if (comparator == f20096i) {
                comparable = (Comparable) k10;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    i10 = comparable.compareTo(eVar3.f20118f);
                } else {
                    i10 = comparator.compare(k10, (K) eVar3.f20118f);
                }
                if (i10 == 0) {
                    return eVar3;
                }
                if (i10 < 0) {
                    eVar2 = eVar3.f20114b;
                } else {
                    eVar2 = eVar3.f20115c;
                }
                if (eVar2 == null) {
                    break;
                }
                eVar3 = eVar2;
            }
        } else {
            i10 = 0;
        }
        if (!z10) {
            return null;
        }
        e<K, V> eVar4 = this.f20102f;
        if (eVar3 == null) {
            if (comparator == f20096i && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(this.f20098b, eVar3, k10, eVar4, eVar4.f20117e);
            this.f20099c = eVar;
        } else {
            eVar = new e<>(this.f20098b, eVar3, k10, eVar4, eVar4.f20117e);
            if (i10 < 0) {
                eVar3.f20114b = eVar;
            } else {
                eVar3.f20115c = eVar;
            }
            f(eVar3, true);
        }
        this.f20100d++;
        this.f20101e++;
        return eVar;
    }

    e<K, V> c(Map.Entry<?, ?> entry) {
        boolean z10;
        e<K, V> d10 = d(entry.getKey());
        if (d10 != null && a(d10.f20120h, entry.getValue())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        return d10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f20099c = null;
        this.f20100d = 0;
        this.f20101e++;
        e<K, V> eVar = this.f20102f;
        eVar.f20117e = eVar;
        eVar.f20116d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (d(obj) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> d(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.b bVar = this.f20103g;
        if (bVar == null) {
            g<K, V>.b bVar2 = new b();
            this.f20103g = bVar2;
            return bVar2;
        }
        return bVar;
    }

    void g(e<K, V> eVar, boolean z10) {
        e<K, V> a10;
        int i10;
        if (z10) {
            e<K, V> eVar2 = eVar.f20117e;
            eVar2.f20116d = eVar.f20116d;
            eVar.f20116d.f20117e = eVar2;
        }
        e<K, V> eVar3 = eVar.f20114b;
        e<K, V> eVar4 = eVar.f20115c;
        e<K, V> eVar5 = eVar.f20113a;
        int i11 = 0;
        if (eVar3 != null && eVar4 != null) {
            if (eVar3.f20121i > eVar4.f20121i) {
                a10 = eVar3.b();
            } else {
                a10 = eVar4.a();
            }
            g(a10, false);
            e<K, V> eVar6 = eVar.f20114b;
            if (eVar6 != null) {
                i10 = eVar6.f20121i;
                a10.f20114b = eVar6;
                eVar6.f20113a = a10;
                eVar.f20114b = null;
            } else {
                i10 = 0;
            }
            e<K, V> eVar7 = eVar.f20115c;
            if (eVar7 != null) {
                i11 = eVar7.f20121i;
                a10.f20115c = eVar7;
                eVar7.f20113a = a10;
                eVar.f20115c = null;
            }
            a10.f20121i = Math.max(i10, i11) + 1;
            i(eVar, a10);
            return;
        }
        if (eVar3 != null) {
            i(eVar, eVar3);
            eVar.f20114b = null;
        } else if (eVar4 != null) {
            i(eVar, eVar4);
            eVar.f20115c = null;
        } else {
            i(eVar, null);
        }
        f(eVar5, false);
        this.f20100d--;
        this.f20101e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> d10 = d(obj);
        if (d10 != null) {
            return d10.f20120h;
        }
        return null;
    }

    e<K, V> h(Object obj) {
        e<K, V> d10 = d(obj);
        if (d10 != null) {
            g(d10, true);
        }
        return d10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        g<K, V>.c cVar = this.f20104h;
        if (cVar == null) {
            g<K, V>.c cVar2 = new c();
            this.f20104h = cVar2;
            return cVar2;
        }
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (k10 != null) {
            if (v10 == null && !this.f20098b) {
                throw new NullPointerException("value == null");
            }
            e<K, V> b10 = b(k10, true);
            V v11 = b10.f20120h;
            b10.f20120h = v10;
            return v11;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> h10 = h(obj);
        if (h10 != null) {
            return h10.f20120h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f20100d;
    }

    public g(boolean z10) {
        this(f20096i, z10);
    }

    public g(Comparator<? super K> comparator, boolean z10) {
        this.f20100d = 0;
        this.f20101e = 0;
        this.f20097a = comparator == null ? f20096i : comparator;
        this.f20098b = z10;
        this.f20102f = new e<>(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f20113a;

        /* renamed from: b  reason: collision with root package name */
        e<K, V> f20114b;

        /* renamed from: c  reason: collision with root package name */
        e<K, V> f20115c;

        /* renamed from: d  reason: collision with root package name */
        e<K, V> f20116d;

        /* renamed from: e  reason: collision with root package name */
        e<K, V> f20117e;

        /* renamed from: f  reason: collision with root package name */
        final K f20118f;

        /* renamed from: g  reason: collision with root package name */
        final boolean f20119g;

        /* renamed from: h  reason: collision with root package name */
        V f20120h;

        /* renamed from: i  reason: collision with root package name */
        int f20121i;

        e(boolean z10) {
            this.f20118f = null;
            this.f20119g = z10;
            this.f20117e = this;
            this.f20116d = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f20114b; eVar2 != null; eVar2 = eVar2.f20114b) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f20115c; eVar2 != null; eVar2 = eVar2.f20115c) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k10 = this.f20118f;
            if (k10 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k10.equals(entry.getKey())) {
                return false;
            }
            V v10 = this.f20120h;
            if (v10 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v10.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f20118f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f20120h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int hashCode;
            K k10 = this.f20118f;
            int i10 = 0;
            if (k10 == null) {
                hashCode = 0;
            } else {
                hashCode = k10.hashCode();
            }
            V v10 = this.f20120h;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            if (v10 == null && !this.f20119g) {
                throw new NullPointerException("value == null");
            }
            V v11 = this.f20120h;
            this.f20120h = v10;
            return v11;
        }

        public String toString() {
            return this.f20118f + b9.i.f23662b + this.f20120h;
        }

        e(boolean z10, e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f20113a = eVar;
            this.f20118f = k10;
            this.f20119g = z10;
            this.f20121i = 1;
            this.f20116d = eVar2;
            this.f20117e = eVar3;
            eVar3.f20116d = this;
            eVar2.f20117e = this;
        }
    }
}
