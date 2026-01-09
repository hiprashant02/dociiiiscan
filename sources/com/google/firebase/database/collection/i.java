package com.google.firebase.database.collection;

import com.google.firebase.database.collection.LLRBNode;
import com.google.firebase.database.collection.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: RBTreeSortedMap.java */
/* loaded from: classes2.dex */
public class i<K, V> extends com.google.firebase.database.collection.b<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private LLRBNode<K, V> f18573a;

    /* renamed from: b  reason: collision with root package name */
    private Comparator<K> f18574b;

    public static <A, B, C> i<A, C> i(List<A> list, Map<B, C> map, b.a.InterfaceC0356a<A, B> interfaceC0356a, Comparator<A> comparator) {
        return b.b(list, map, interfaceC0356a, comparator);
    }

    public static <A, B> i<A, B> j(Map<A, B> map, Comparator<A> comparator) {
        return b.b(new ArrayList(map.keySet()), map, b.a.d(), comparator);
    }

    private LLRBNode<K, V> k(K k10) {
        LLRBNode<K, V> lLRBNode = this.f18573a;
        while (!lLRBNode.isEmpty()) {
            int compare = this.f18574b.compare(k10, lLRBNode.getKey());
            if (compare < 0) {
                lLRBNode = lLRBNode.a();
            } else if (compare == 0) {
                return lLRBNode;
            } else {
                lLRBNode = lLRBNode.e();
            }
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.b
    public boolean a(K k10) {
        if (k(k10) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.database.collection.b
    public V b(K k10) {
        LLRBNode<K, V> k11 = k(k10);
        if (k11 != null) {
            return k11.getValue();
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.b
    public Comparator<K> c() {
        return this.f18574b;
    }

    @Override // com.google.firebase.database.collection.b
    public K d() {
        return this.f18573a.h().getKey();
    }

    @Override // com.google.firebase.database.collection.b
    public K e() {
        return this.f18573a.g().getKey();
    }

    @Override // com.google.firebase.database.collection.b
    public com.google.firebase.database.collection.b<K, V> f(K k10, V v10) {
        return new i(this.f18573a.c(k10, v10, this.f18574b).f(null, null, LLRBNode.Color.BLACK, null, null), this.f18574b);
    }

    @Override // com.google.firebase.database.collection.b
    public Iterator<Map.Entry<K, V>> g(K k10) {
        return new c(this.f18573a, k10, this.f18574b, false);
    }

    @Override // com.google.firebase.database.collection.b
    public com.google.firebase.database.collection.b<K, V> h(K k10) {
        if (!a(k10)) {
            return this;
        }
        return new i(this.f18573a.d(k10, this.f18574b).f(null, null, LLRBNode.Color.BLACK, null, null), this.f18574b);
    }

    @Override // com.google.firebase.database.collection.b
    public boolean isEmpty() {
        return this.f18573a.isEmpty();
    }

    @Override // com.google.firebase.database.collection.b, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new c(this.f18573a, null, this.f18574b, false);
    }

    @Override // com.google.firebase.database.collection.b
    public int size() {
        return this.f18573a.size();
    }

    private i(LLRBNode<K, V> lLRBNode, Comparator<K> comparator) {
        this.f18573a = lLRBNode;
        this.f18574b = comparator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RBTreeSortedMap.java */
    /* loaded from: classes2.dex */
    public static class b<A, B, C> {

        /* renamed from: a  reason: collision with root package name */
        private final List<A> f18575a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<B, C> f18576b;

        /* renamed from: c  reason: collision with root package name */
        private final b.a.InterfaceC0356a<A, B> f18577c;

        /* renamed from: d  reason: collision with root package name */
        private h<A, C> f18578d;

        /* renamed from: e  reason: collision with root package name */
        private h<A, C> f18579e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RBTreeSortedMap.java */
        /* renamed from: com.google.firebase.database.collection.i$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static class C0358b {

            /* renamed from: a  reason: collision with root package name */
            public boolean f18584a;

            /* renamed from: b  reason: collision with root package name */
            public int f18585b;

            C0358b() {
            }
        }

        private b(List<A> list, Map<B, C> map, b.a.InterfaceC0356a<A, B> interfaceC0356a) {
            this.f18575a = list;
            this.f18576b = map;
            this.f18577c = interfaceC0356a;
        }

        private LLRBNode<A, C> a(int i10, int i11) {
            if (i11 == 0) {
                return f.i();
            }
            if (i11 == 1) {
                A a10 = this.f18575a.get(i10);
                return new e(a10, d(a10), null, null);
            }
            int i12 = i11 / 2;
            int i13 = i10 + i12;
            LLRBNode<A, C> a11 = a(i10, i12);
            LLRBNode<A, C> a12 = a(i13 + 1, i12);
            A a13 = this.f18575a.get(i13);
            return new e(a13, d(a13), a11, a12);
        }

        public static <A, B, C> i<A, C> b(List<A> list, Map<B, C> map, b.a.InterfaceC0356a<A, B> interfaceC0356a, Comparator<A> comparator) {
            b bVar = new b(list, map, interfaceC0356a);
            Collections.sort(list, comparator);
            Iterator<C0358b> it2 = new a(list.size()).iterator();
            int size = list.size();
            while (it2.hasNext()) {
                C0358b next = it2.next();
                int i10 = next.f18585b;
                size -= i10;
                if (next.f18584a) {
                    bVar.c(LLRBNode.Color.BLACK, i10, size);
                } else {
                    bVar.c(LLRBNode.Color.BLACK, i10, size);
                    int i11 = next.f18585b;
                    size -= i11;
                    bVar.c(LLRBNode.Color.RED, i11, size);
                }
            }
            LLRBNode lLRBNode = bVar.f18578d;
            if (lLRBNode == null) {
                lLRBNode = f.i();
            }
            return new i<>(lLRBNode, comparator);
        }

        private void c(LLRBNode.Color color, int i10, int i11) {
            h<A, C> eVar;
            LLRBNode<A, C> a10 = a(i11 + 1, i10 - 1);
            A a11 = this.f18575a.get(i11);
            if (color == LLRBNode.Color.RED) {
                eVar = new g<>(a11, d(a11), null, a10);
            } else {
                eVar = new e<>(a11, d(a11), null, a10);
            }
            if (this.f18578d == null) {
                this.f18578d = eVar;
                this.f18579e = eVar;
                return;
            }
            this.f18579e.t(eVar);
            this.f18579e = eVar;
        }

        private C d(A a10) {
            return this.f18576b.get(this.f18577c.a(a10));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RBTreeSortedMap.java */
        /* loaded from: classes2.dex */
        public static class a implements Iterable<C0358b> {

            /* renamed from: a  reason: collision with root package name */
            private long f18580a;

            /* renamed from: b  reason: collision with root package name */
            private final int f18581b;

            public a(int i10) {
                int i11 = i10 + 1;
                int floor = (int) Math.floor(Math.log(i11) / Math.log(2.0d));
                this.f18581b = floor;
                this.f18580a = (((long) Math.pow(2.0d, floor)) - 1) & i11;
            }

            @Override // java.lang.Iterable
            public Iterator<C0358b> iterator() {
                return new C0357a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: RBTreeSortedMap.java */
            /* renamed from: com.google.firebase.database.collection.i$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0357a implements Iterator<C0358b> {

                /* renamed from: a  reason: collision with root package name */
                private int f18582a;

                C0357a() {
                    this.f18582a = a.this.f18581b - 1;
                }

                @Override // java.util.Iterator
                /* renamed from: a */
                public C0358b next() {
                    boolean z10;
                    C0358b c0358b = new C0358b();
                    if ((a.this.f18580a & (1 << this.f18582a)) == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    c0358b.f18584a = z10;
                    c0358b.f18585b = (int) Math.pow(2.0d, this.f18582a);
                    this.f18582a--;
                    return c0358b;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.f18582a >= 0) {
                        return true;
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public void remove() {
                }
            }
        }
    }
}
