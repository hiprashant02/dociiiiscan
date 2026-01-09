package com.bykv.vk.openvk.preload.a.b;

import com.ironsource.b9;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: LinkedTreeMap.java */
/* loaded from: classes.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: d  reason: collision with root package name */
    private static final Comparator<Comparable> f10219d = new Comparator<Comparable>() { // from class: com.bykv.vk.openvk.preload.a.b.g.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: i  reason: collision with root package name */
    private static /* synthetic */ boolean f10220i = true;

    /* renamed from: a  reason: collision with root package name */
    int f10221a;

    /* renamed from: b  reason: collision with root package name */
    int f10222b;

    /* renamed from: c  reason: collision with root package name */
    final d<K, V> f10223c;

    /* renamed from: e  reason: collision with root package name */
    private Comparator<? super K> f10224e;

    /* renamed from: f  reason: collision with root package name */
    private d<K, V> f10225f;

    /* renamed from: g  reason: collision with root package name */
    private g<K, V>.a f10226g;

    /* renamed from: h  reason: collision with root package name */
    private g<K, V>.b f10227h;

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes.dex */
    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if ((obj instanceof Map.Entry) && g.this.a((Map.Entry) obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new g<K, V>.c<Map.Entry<K, V>>() { // from class: com.bykv.vk.openvk.preload.a.b.g.a.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> a10;
            if (!(obj instanceof Map.Entry) || (a10 = g.this.a((Map.Entry) obj)) == null) {
                return false;
            }
            g.this.a((d) a10, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g.this.f10221a;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes.dex */
    final class b extends AbstractSet<K> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new g<K, V>.c<K>() { // from class: com.bykv.vk.openvk.preload.a.b.g.b.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public final K next() {
                    return a().f10241f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (g.this.a(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g.this.f10221a;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes.dex */
    abstract class c<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        private d<K, V> f10232a;

        /* renamed from: b  reason: collision with root package name */
        private d<K, V> f10233b = null;

        /* renamed from: c  reason: collision with root package name */
        private int f10234c;

        c() {
            this.f10232a = g.this.f10223c.f10239d;
            this.f10234c = g.this.f10222b;
        }

        final d<K, V> a() {
            d<K, V> dVar = this.f10232a;
            g gVar = g.this;
            if (dVar != gVar.f10223c) {
                if (gVar.f10222b == this.f10234c) {
                    this.f10232a = dVar.f10239d;
                    this.f10233b = dVar;
                    return dVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f10232a != g.this.f10223c) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.f10233b;
            if (dVar != null) {
                g.this.a((d) dVar, true);
                this.f10233b = null;
                this.f10234c = g.this.f10222b;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public g() {
        this(f10219d);
    }

    private d<K, V> a(K k10, boolean z10) {
        int i10;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f10224e;
        d<K, V> dVar2 = this.f10225f;
        if (dVar2 != null) {
            Comparable comparable = comparator == f10219d ? (Comparable) k10 : null;
            while (true) {
                if (comparable != null) {
                    i10 = comparable.compareTo(dVar2.f10241f);
                } else {
                    i10 = comparator.compare(k10, (K) dVar2.f10241f);
                }
                if (i10 != 0) {
                    d<K, V> dVar3 = i10 < 0 ? dVar2.f10237b : dVar2.f10238c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            i10 = 0;
        }
        if (z10) {
            d<K, V> dVar4 = this.f10223c;
            if (dVar2 == null) {
                if (comparator == f10219d && !(k10 instanceof Comparable)) {
                    throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
                }
                dVar = new d<>(dVar2, k10, dVar4, dVar4.f10240e);
                this.f10225f = dVar;
            } else {
                dVar = new d<>(dVar2, k10, dVar4, dVar4.f10240e);
                if (i10 < 0) {
                    dVar2.f10237b = dVar;
                } else {
                    dVar2.f10238c = dVar;
                }
                b(dVar2, true);
            }
            this.f10221a++;
            this.f10222b++;
            return dVar;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d<K, V> b(Object obj) {
        if (obj != 0) {
            try {
                return a((g<K, V>) obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f10225f = null;
        this.f10221a = 0;
        this.f10222b++;
        d<K, V> dVar = this.f10223c;
        dVar.f10240e = dVar;
        dVar.f10239d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (b(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.a aVar = this.f10226g;
        if (aVar != null) {
            return aVar;
        }
        g<K, V>.a aVar2 = new a();
        this.f10226g = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> b10 = b(obj);
        if (b10 != null) {
            return b10.f10242g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        g<K, V>.b bVar = this.f10227h;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.f10227h = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v10) {
        if (k10 != null) {
            d<K, V> a10 = a((g<K, V>) k10, true);
            V v11 = a10.f10242g;
            a10.f10242g = v10;
            return v11;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> a10 = a(obj);
        if (a10 != null) {
            return a10.f10242g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f10221a;
    }

    private g(Comparator<? super K> comparator) {
        this.f10221a = 0;
        this.f10222b = 0;
        this.f10223c = new d<>();
        this.f10224e = comparator == null ? f10219d : comparator;
    }

    private void b(d<K, V> dVar, boolean z10) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f10237b;
            d<K, V> dVar3 = dVar.f10238c;
            int i10 = dVar2 != null ? dVar2.f10243h : 0;
            int i11 = dVar3 != null ? dVar3.f10243h : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                d<K, V> dVar4 = dVar3.f10237b;
                d<K, V> dVar5 = dVar3.f10238c;
                int i13 = (dVar4 != null ? dVar4.f10243h : 0) - (dVar5 != null ? dVar5.f10243h : 0);
                if (i13 != -1 && (i13 != 0 || z10)) {
                    if (!f10220i && i13 != 1) {
                        throw new AssertionError();
                    }
                    b((d) dVar3);
                    a((d) dVar);
                } else {
                    a((d) dVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                d<K, V> dVar6 = dVar2.f10237b;
                d<K, V> dVar7 = dVar2.f10238c;
                int i14 = (dVar6 != null ? dVar6.f10243h : 0) - (dVar7 != null ? dVar7.f10243h : 0);
                if (i14 != 1 && (i14 != 0 || z10)) {
                    if (!f10220i && i14 != -1) {
                        throw new AssertionError();
                    }
                    a((d) dVar2);
                    b((d) dVar);
                } else {
                    b((d) dVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                dVar.f10243h = i10 + 1;
                if (z10) {
                    return;
                }
            } else if (!f10220i && i12 != -1 && i12 != 1) {
                throw new AssertionError();
            } else {
                dVar.f10243h = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            dVar = dVar.f10236a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes.dex */
    public static final class d<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        d<K, V> f10236a;

        /* renamed from: b  reason: collision with root package name */
        d<K, V> f10237b;

        /* renamed from: c  reason: collision with root package name */
        d<K, V> f10238c;

        /* renamed from: d  reason: collision with root package name */
        d<K, V> f10239d;

        /* renamed from: e  reason: collision with root package name */
        d<K, V> f10240e;

        /* renamed from: f  reason: collision with root package name */
        final K f10241f;

        /* renamed from: g  reason: collision with root package name */
        V f10242g;

        /* renamed from: h  reason: collision with root package name */
        int f10243h;

        d() {
            this.f10241f = null;
            this.f10240e = this;
            this.f10239d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f10241f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v10 = this.f10242g;
                    if (v10 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v10.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f10241f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f10242g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int hashCode;
            K k10 = this.f10241f;
            int i10 = 0;
            if (k10 == null) {
                hashCode = 0;
            } else {
                hashCode = k10.hashCode();
            }
            V v10 = this.f10242g;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = this.f10242g;
            this.f10242g = v10;
            return v11;
        }

        public final String toString() {
            return this.f10241f + b9.i.f23662b + this.f10242g;
        }

        d(d<K, V> dVar, K k10, d<K, V> dVar2, d<K, V> dVar3) {
            this.f10236a = dVar;
            this.f10241f = k10;
            this.f10243h = 1;
            this.f10239d = dVar2;
            this.f10240e = dVar3;
            dVar3.f10239d = this;
            dVar2.f10240e = this;
        }
    }

    final d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> b10 = b(entry.getKey());
        boolean z10 = false;
        if (b10 != null) {
            V v10 = b10.f10242g;
            Object value = entry.getValue();
            if (v10 == value || (v10 != null && v10.equals(value))) {
                z10 = true;
            }
        }
        if (z10) {
            return b10;
        }
        return null;
    }

    final void a(d<K, V> dVar, boolean z10) {
        int i10;
        if (z10) {
            d<K, V> dVar2 = dVar.f10240e;
            dVar2.f10239d = dVar.f10239d;
            dVar.f10239d.f10240e = dVar2;
        }
        d<K, V> dVar3 = dVar.f10237b;
        d<K, V> dVar4 = dVar.f10238c;
        d<K, V> dVar5 = dVar.f10236a;
        int i11 = 0;
        if (dVar3 != null && dVar4 != null) {
            if (dVar3.f10243h > dVar4.f10243h) {
                d<K, V> dVar6 = dVar3.f10238c;
                while (true) {
                    d<K, V> dVar7 = dVar6;
                    dVar4 = dVar3;
                    dVar3 = dVar7;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar6 = dVar3.f10238c;
                }
            } else {
                while (true) {
                    d<K, V> dVar8 = dVar4.f10237b;
                    if (dVar8 == null) {
                        break;
                    }
                    dVar4 = dVar8;
                }
            }
            a((d) dVar4, false);
            d<K, V> dVar9 = dVar.f10237b;
            if (dVar9 != null) {
                i10 = dVar9.f10243h;
                dVar4.f10237b = dVar9;
                dVar9.f10236a = dVar4;
                dVar.f10237b = null;
            } else {
                i10 = 0;
            }
            d<K, V> dVar10 = dVar.f10238c;
            if (dVar10 != null) {
                i11 = dVar10.f10243h;
                dVar4.f10238c = dVar10;
                dVar10.f10236a = dVar4;
                dVar.f10238c = null;
            }
            dVar4.f10243h = Math.max(i10, i11) + 1;
            a(dVar, dVar4);
            return;
        }
        if (dVar3 != null) {
            a(dVar, dVar3);
            dVar.f10237b = null;
        } else if (dVar4 != null) {
            a(dVar, dVar4);
            dVar.f10238c = null;
        } else {
            a(dVar, (d) null);
        }
        b(dVar5, false);
        this.f10221a--;
        this.f10222b++;
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f10237b;
        d<K, V> dVar3 = dVar.f10238c;
        d<K, V> dVar4 = dVar2.f10237b;
        d<K, V> dVar5 = dVar2.f10238c;
        dVar.f10237b = dVar5;
        if (dVar5 != null) {
            dVar5.f10236a = dVar;
        }
        a(dVar, dVar2);
        dVar2.f10238c = dVar;
        dVar.f10236a = dVar2;
        int max = Math.max(dVar3 != null ? dVar3.f10243h : 0, dVar5 != null ? dVar5.f10243h : 0) + 1;
        dVar.f10243h = max;
        dVar2.f10243h = Math.max(max, dVar4 != null ? dVar4.f10243h : 0) + 1;
    }

    final d<K, V> a(Object obj) {
        d<K, V> b10 = b(obj);
        if (b10 != null) {
            a((d) b10, true);
        }
        return b10;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f10236a;
        dVar.f10236a = null;
        if (dVar2 != null) {
            dVar2.f10236a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.f10237b == dVar) {
                dVar3.f10237b = dVar2;
                return;
            } else if (!f10220i && dVar3.f10238c != dVar) {
                throw new AssertionError();
            } else {
                dVar3.f10238c = dVar2;
                return;
            }
        }
        this.f10225f = dVar2;
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f10237b;
        d<K, V> dVar3 = dVar.f10238c;
        d<K, V> dVar4 = dVar3.f10237b;
        d<K, V> dVar5 = dVar3.f10238c;
        dVar.f10238c = dVar4;
        if (dVar4 != null) {
            dVar4.f10236a = dVar;
        }
        a(dVar, dVar3);
        dVar3.f10237b = dVar;
        dVar.f10236a = dVar3;
        int max = Math.max(dVar2 != null ? dVar2.f10243h : 0, dVar4 != null ? dVar4.f10243h : 0) + 1;
        dVar.f10243h = max;
        dVar3.f10243h = Math.max(max, dVar5 != null ? dVar5.f10243h : 0) + 1;
    }
}
