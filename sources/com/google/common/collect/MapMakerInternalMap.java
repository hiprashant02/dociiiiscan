package com.google.common.collect;

import com.facebook.spectrum.image.ImageSize;
import com.google.common.collect.MapMakerInternalMap.h;
import com.google.common.collect.MapMakerInternalMap.m;
import com.google.common.primitives.Ints;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class MapMakerInternalMap<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* renamed from: j  reason: collision with root package name */
    static final y<Object, Object, d> f18273j = new a();

    /* renamed from: a  reason: collision with root package name */
    final transient int f18274a;

    /* renamed from: b  reason: collision with root package name */
    final transient int f18275b;

    /* renamed from: c  reason: collision with root package name */
    final transient m<K, V, E, S>[] f18276c;

    /* renamed from: d  reason: collision with root package name */
    final int f18277d;

    /* renamed from: e  reason: collision with root package name */
    final com.google.common.base.e<Object> f18278e;

    /* renamed from: f  reason: collision with root package name */
    final transient i<K, V, E, S> f18279f;

    /* renamed from: g  reason: collision with root package name */
    transient Set<K> f18280g;

    /* renamed from: h  reason: collision with root package name */
    transient Collection<V> f18281h;

    /* renamed from: i  reason: collision with root package name */
    transient Set<Map.Entry<K, V>> f18282i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    public static abstract class Strength {
        public static final Strength STRONG = new AnonymousClass1("STRONG", 0);
        public static final Strength WEAK = new AnonymousClass2("WEAK", 1);
        private static final /* synthetic */ Strength[] $VALUES = $values();

        /* renamed from: com.google.common.collect.MapMakerInternalMap$Strength$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends Strength {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.c();
            }
        }

        /* renamed from: com.google.common.collect.MapMakerInternalMap$Strength$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends Strength {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.f();
            }
        }

        private static /* synthetic */ Strength[] $values() {
            return new Strength[]{STRONG, WEAK};
        }

        private Strength(String str, int i10) {
        }

        public static Strength valueOf(String str) {
            return (Strength) Enum.valueOf(Strength.class, str);
        }

        public static Strength[] values() {
            return (Strength[]) $VALUES.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract com.google.common.base.e<Object> defaultEquivalence();

        /* synthetic */ Strength(String str, int i10, a aVar) {
            this(str, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public final class a0 extends com.google.common.collect.b<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f18283a;

        /* renamed from: b  reason: collision with root package name */
        V f18284b;

        a0(K k10, V v10) {
            this.f18283a = k10;
            this.f18284b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!this.f18283a.equals(entry.getKey()) || !this.f18284b.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.f18283a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return this.f18284b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f18283a.hashCode() ^ this.f18284b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) MapMakerInternalMap.this.put(this.f18283a, v10);
            this.f18284b = v10;
            return v11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {

        /* renamed from: a  reason: collision with root package name */
        final K f18286a;

        /* renamed from: b  reason: collision with root package name */
        final int f18287b;

        b(K k10, int i10) {
            this.f18286a = k10;
            this.f18287b = i10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            return this.f18287b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final K getKey() {
            return this.f18286a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public E getNext() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {

        /* renamed from: a  reason: collision with root package name */
        final int f18288a;

        c(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(k10, referenceQueue);
            this.f18288a = i10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            return this.f18288a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final K getKey() {
            return get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public E getNext() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class d implements h<Object, Object, d> {
        private d() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* renamed from: a */
        public d getNext() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public int getHash() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* loaded from: classes3.dex */
    final class e extends MapMakerInternalMap<K, V, E, S>.g<Map.Entry<K, V>> {
        e(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: f */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    /* loaded from: classes3.dex */
    final class f extends l<Map.Entry<K, V>> {
        f() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = MapMakerInternalMap.this.get(key)) == null || !MapMakerInternalMap.this.n().d(entry.getValue(), obj2)) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || !MapMakerInternalMap.this.remove(key, entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public abstract class g<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        int f18290a;

        /* renamed from: b  reason: collision with root package name */
        int f18291b = -1;

        /* renamed from: c  reason: collision with root package name */
        m<K, V, E, S> f18292c;

        /* renamed from: d  reason: collision with root package name */
        AtomicReferenceArray<E> f18293d;

        /* renamed from: e  reason: collision with root package name */
        E f18294e;

        /* renamed from: f  reason: collision with root package name */
        MapMakerInternalMap<K, V, E, S>.a0 f18295f;

        /* renamed from: g  reason: collision with root package name */
        MapMakerInternalMap<K, V, E, S>.a0 f18296g;

        g() {
            this.f18290a = MapMakerInternalMap.this.f18276c.length - 1;
            a();
        }

        final void a() {
            this.f18295f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i10 = this.f18290a;
                if (i10 >= 0) {
                    m<K, V, E, S>[] mVarArr = MapMakerInternalMap.this.f18276c;
                    this.f18290a = i10 - 1;
                    m<K, V, E, S> mVar = mVarArr[i10];
                    this.f18292c = mVar;
                    if (mVar.f18300b != 0) {
                        AtomicReferenceArray<E> atomicReferenceArray = this.f18292c.f18303e;
                        this.f18293d = atomicReferenceArray;
                        this.f18291b = atomicReferenceArray.length() - 1;
                        if (e()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        boolean b(E e10) {
            try {
                Object key = e10.getKey();
                Object d10 = MapMakerInternalMap.this.d(e10);
                if (d10 != null) {
                    this.f18295f = new a0(key, d10);
                    this.f18292c.r();
                    return true;
                }
                this.f18292c.r();
                return false;
            } catch (Throwable th2) {
                this.f18292c.r();
                throw th2;
            }
        }

        MapMakerInternalMap<K, V, E, S>.a0 c() {
            MapMakerInternalMap<K, V, E, S>.a0 a0Var = this.f18295f;
            if (a0Var != null) {
                this.f18296g = a0Var;
                a();
                return this.f18296g;
            }
            throw new NoSuchElementException();
        }

        boolean d() {
            E e10 = this.f18294e;
            if (e10 == null) {
                return false;
            }
            while (true) {
                this.f18294e = (E) e10.getNext();
                E e11 = this.f18294e;
                if (e11 != null) {
                    if (b(e11)) {
                        return true;
                    }
                    e10 = this.f18294e;
                } else {
                    return false;
                }
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f18291b;
                if (i10 >= 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f18293d;
                    this.f18291b = i10 - 1;
                    E e10 = atomicReferenceArray.get(i10);
                    this.f18294e = e10;
                    if (e10 != null && (b(e10) || d())) {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f18295f != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z10;
            if (this.f18296g != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.collect.d.c(z10);
            MapMakerInternalMap.this.remove(this.f18296g.getKey());
            this.f18296g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface h<K, V, E extends h<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface i<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> {
        S a(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i10);

        E b(S s10, E e10, E e11);

        Strength c();

        void d(S s10, E e10, V v10);

        E e(S s10, K k10, int i10, E e10);
    }

    /* loaded from: classes3.dex */
    final class j extends MapMakerInternalMap<K, V, E, S>.g<K> {
        j(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    /* loaded from: classes3.dex */
    final class k extends l<K> {
        k() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (MapMakerInternalMap.this.remove(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* loaded from: classes3.dex */
    private static abstract class l<E> extends AbstractSet<E> {
        private l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return MapMakerInternalMap.l(this).toArray();
        }

        /* synthetic */ l(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.l(this).toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class n<K, V> extends b<K, V, n<K, V>> {

        /* renamed from: c  reason: collision with root package name */
        private volatile V f18305c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public static final class a<K, V> implements i<K, V, n<K, V>, o<K, V>> {

            /* renamed from: a  reason: collision with root package name */
            private static final a<?, ?> f18306a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f18306a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: f */
            public n<K, V> b(o<K, V> oVar, n<K, V> nVar, n<K, V> nVar2) {
                n<K, V> e10 = e(oVar, nVar.f18286a, nVar.f18287b, nVar2);
                ((n) e10).f18305c = ((n) nVar).f18305c;
                return e10;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: h */
            public n<K, V> e(o<K, V> oVar, K k10, int i10, n<K, V> nVar) {
                if (nVar == null) {
                    return new n<>(k10, i10, null);
                }
                return new b(k10, i10, nVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: i */
            public o<K, V> a(MapMakerInternalMap<K, V, n<K, V>, o<K, V>> mapMakerInternalMap, int i10) {
                return new o<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: j */
            public void d(o<K, V> oVar, n<K, V> nVar, V v10) {
                ((n) nVar).f18305c = v10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes3.dex */
        public static final class b<K, V> extends n<K, V> {

            /* renamed from: d  reason: collision with root package name */
            private final n<K, V> f18307d;

            b(K k10, int i10, n<K, V> nVar) {
                super(k10, i10, null);
                this.f18307d = nVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
            /* renamed from: c */
            public n<K, V> getNext() {
                return this.f18307d;
            }
        }

        /* synthetic */ n(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f18305c;
        }

        private n(K k10, int i10) {
            super(k10, i10);
            this.f18305c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class p<K, V> extends b<K, V, p<K, V>> implements x<K, V, p<K, V>> {

        /* renamed from: c  reason: collision with root package name */
        private volatile y<K, V, p<K, V>> f18308c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public static final class a<K, V> implements i<K, V, p<K, V>, q<K, V>> {

            /* renamed from: a  reason: collision with root package name */
            private static final a<?, ?> f18309a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f18309a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: f */
            public p<K, V> b(q<K, V> qVar, p<K, V> pVar, p<K, V> pVar2) {
                if (m.n(pVar)) {
                    return null;
                }
                p<K, V> e10 = e(qVar, pVar.f18286a, pVar.f18287b, pVar2);
                ((p) e10).f18308c = ((p) pVar).f18308c.a(((q) qVar).f18311g, e10);
                return e10;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: h */
            public p<K, V> e(q<K, V> qVar, K k10, int i10, p<K, V> pVar) {
                if (pVar == null) {
                    return new p<>(k10, i10, null);
                }
                return new b(k10, i10, pVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: i */
            public q<K, V> a(MapMakerInternalMap<K, V, p<K, V>, q<K, V>> mapMakerInternalMap, int i10) {
                return new q<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: j */
            public void d(q<K, V> qVar, p<K, V> pVar, V v10) {
                y yVar = ((p) pVar).f18308c;
                ((p) pVar).f18308c = new z(((q) qVar).f18311g, v10, pVar);
                yVar.clear();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes3.dex */
        public static final class b<K, V> extends p<K, V> {

            /* renamed from: d  reason: collision with root package name */
            private final p<K, V> f18310d;

            b(K k10, int i10, p<K, V> pVar) {
                super(k10, i10, null);
                this.f18310d = pVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
            /* renamed from: c */
            public p<K, V> getNext() {
                return this.f18310d;
            }
        }

        /* synthetic */ p(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f18308c.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.x
        public final y<K, V, p<K, V>> getValueReference() {
            return this.f18308c;
        }

        private p(K k10, int i10) {
            super(k10, i10);
            this.f18308c = MapMakerInternalMap.m();
        }
    }

    /* loaded from: classes3.dex */
    final class r extends MapMakerInternalMap<K, V, E, S>.g<V> {
        r(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    /* loaded from: classes3.dex */
    final class s extends AbstractCollection<V> {
        s() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new r(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return MapMakerInternalMap.l(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.l(this).toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class t<K, V> extends c<K, V, t<K, V>> {

        /* renamed from: b  reason: collision with root package name */
        private volatile V f18313b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public static final class a<K, V> implements i<K, V, t<K, V>, u<K, V>> {

            /* renamed from: a  reason: collision with root package name */
            private static final a<?, ?> f18314a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f18314a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: f */
            public t<K, V> b(u<K, V> uVar, t<K, V> tVar, t<K, V> tVar2) {
                K key = tVar.getKey();
                if (key == null) {
                    return null;
                }
                t<K, V> e10 = e(uVar, key, tVar.f18288a, tVar2);
                ((t) e10).f18313b = ((t) tVar).f18313b;
                return e10;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: h */
            public t<K, V> e(u<K, V> uVar, K k10, int i10, t<K, V> tVar) {
                if (tVar == null) {
                    return new t<>(((u) uVar).f18316g, k10, i10, null);
                }
                return new b(((u) uVar).f18316g, k10, i10, tVar, null);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: i */
            public u<K, V> a(MapMakerInternalMap<K, V, t<K, V>, u<K, V>> mapMakerInternalMap, int i10) {
                return new u<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: j */
            public void d(u<K, V> uVar, t<K, V> tVar, V v10) {
                ((t) tVar).f18313b = v10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes3.dex */
        public static final class b<K, V> extends t<K, V> {

            /* renamed from: c  reason: collision with root package name */
            private final t<K, V> f18315c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i10, t tVar, a aVar) {
                this(referenceQueue, obj, i10, tVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
            /* renamed from: c */
            public t<K, V> getNext() {
                return this.f18315c;
            }

            private b(ReferenceQueue<K> referenceQueue, K k10, int i10, t<K, V> tVar) {
                super(referenceQueue, k10, i10, null);
                this.f18315c = tVar;
            }
        }

        /* synthetic */ t(ReferenceQueue referenceQueue, Object obj, int i10, a aVar) {
            this(referenceQueue, obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f18313b;
        }

        private t(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(referenceQueue, k10, i10);
            this.f18313b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class v<K, V> extends c<K, V, v<K, V>> implements x<K, V, v<K, V>> {

        /* renamed from: b  reason: collision with root package name */
        private volatile y<K, V, v<K, V>> f18317b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public static final class a<K, V> implements i<K, V, v<K, V>, w<K, V>> {

            /* renamed from: a  reason: collision with root package name */
            private static final a<?, ?> f18318a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f18318a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: f */
            public v<K, V> b(w<K, V> wVar, v<K, V> vVar, v<K, V> vVar2) {
                K key = vVar.getKey();
                if (key == null || m.n(vVar)) {
                    return null;
                }
                v<K, V> e10 = e(wVar, key, vVar.f18288a, vVar2);
                ((v) e10).f18317b = ((v) vVar).f18317b.a(((w) wVar).f18321h, e10);
                return e10;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: h */
            public v<K, V> e(w<K, V> wVar, K k10, int i10, v<K, V> vVar) {
                if (vVar == null) {
                    return new v<>(((w) wVar).f18320g, k10, i10);
                }
                return new b(((w) wVar).f18320g, k10, i10, vVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: i */
            public w<K, V> a(MapMakerInternalMap<K, V, v<K, V>, w<K, V>> mapMakerInternalMap, int i10) {
                return new w<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            /* renamed from: j */
            public void d(w<K, V> wVar, v<K, V> vVar, V v10) {
                y yVar = ((v) vVar).f18317b;
                ((v) vVar).f18317b = new z(((w) wVar).f18321h, v10, vVar);
                yVar.clear();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes3.dex */
        public static final class b<K, V> extends v<K, V> {

            /* renamed from: c  reason: collision with root package name */
            private final v<K, V> f18319c;

            b(ReferenceQueue<K> referenceQueue, K k10, int i10, v<K, V> vVar) {
                super(referenceQueue, k10, i10);
                this.f18319c = vVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
            /* renamed from: c */
            public v<K, V> getNext() {
                return this.f18319c;
            }
        }

        v(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(referenceQueue, k10, i10);
            this.f18317b = MapMakerInternalMap.m();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f18317b.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.x
        public final y<K, V, v<K, V>> getValueReference() {
            return this.f18317b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface x<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        y<K, V, E> getValueReference();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface y<K, V, E extends h<K, V, E>> {
        y<K, V, E> a(ReferenceQueue<V> referenceQueue, E e10);

        void clear();

        V get();

        E getEntry();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class z<K, V, E extends h<K, V, E>> extends WeakReference<V> implements y<K, V, E> {
        @Weak

        /* renamed from: a  reason: collision with root package name */
        final E f18322a;

        z(ReferenceQueue<V> referenceQueue, V v10, E e10) {
            super(v10, referenceQueue);
            this.f18322a = e10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.y
        public y<K, V, E> a(ReferenceQueue<V> referenceQueue, E e10) {
            return new z(referenceQueue, get(), e10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.y
        public E getEntry() {
            return this.f18322a;
        }
    }

    private MapMakerInternalMap(MapMaker mapMaker, i<K, V, E, S> iVar) {
        this.f18277d = Math.min(mapMaker.a(), (int) ImageSize.MAX_IMAGE_SIDE_DIMENSION);
        this.f18278e = mapMaker.c();
        this.f18279f = iVar;
        int min = Math.min(mapMaker.b(), 1073741824);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f18277d) {
            i12++;
            i13 <<= 1;
        }
        this.f18275b = 32 - i12;
        this.f18274a = i13 - 1;
        this.f18276c = g(i13);
        int i14 = min / i13;
        while (i11 < (i13 * i14 < min ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            m<K, V, E, S>[] mVarArr = this.f18276c;
            if (i10 < mVarArr.length) {
                mVarArr[i10] = c(i11);
                i10++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> MapMakerInternalMap<K, V, ? extends h<K, V, ?>, ?> b(MapMaker mapMaker) {
        Strength d10 = mapMaker.d();
        Strength strength = Strength.STRONG;
        if (d10 == strength && mapMaker.e() == strength) {
            return new MapMakerInternalMap<>(mapMaker, n.a.g());
        }
        if (mapMaker.d() == strength && mapMaker.e() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, p.a.g());
        }
        Strength d11 = mapMaker.d();
        Strength strength2 = Strength.WEAK;
        if (d11 == strength2 && mapMaker.e() == strength) {
            return new MapMakerInternalMap<>(mapMaker, t.a.g());
        }
        if (mapMaker.d() == strength2 && mapMaker.e() == strength2) {
            return new MapMakerInternalMap<>(mapMaker, v.a.g());
        }
        throw new AssertionError();
    }

    static int j(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> l(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.a(arrayList, collection.iterator());
        return arrayList;
    }

    static <K, V, E extends h<K, V, E>> y<K, V, E> m() {
        return (y<K, V, E>) f18273j;
    }

    m<K, V, E, S> c(int i10) {
        return (S) this.f18279f.a(this, i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (m<K, V, E, S> mVar : this.f18276c) {
            mVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int f10 = f(obj);
        return k(f10).c(obj, f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.common.collect.MapMakerInternalMap$m] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.collect.MapMakerInternalMap$m<K, V, E extends com.google.common.collect.MapMakerInternalMap$h<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$m<K, V, E, S>>[]] */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        m<K, V, E, S>[] mVarArr = this.f18276c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = mVarArr.length;
            long j11 = 0;
            for (int i11 = z10; i11 < length; i11++) {
                ?? r11 = mVarArr[i11];
                int i12 = r11.f18300b;
                AtomicReferenceArray<E> atomicReferenceArray = r11.f18303e;
                for (int i13 = z10; i13 < atomicReferenceArray.length(); i13++) {
                    for (E e10 = atomicReferenceArray.get(i13); e10 != null; e10 = e10.getNext()) {
                        Object l10 = r11.l(e10);
                        if (l10 != null && n().d(obj, l10)) {
                            return true;
                        }
                    }
                }
                j11 += r11.f18301c;
                z10 = false;
            }
            if (j11 == j10) {
                return false;
            }
            i10++;
            j10 = j11;
            z10 = false;
        }
        return z10;
    }

    V d(E e10) {
        if (e10.getKey() == null) {
            return null;
        }
        return (V) e10.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f18282i;
        if (set == null) {
            f fVar = new f();
            this.f18282i = fVar;
            return fVar;
        }
        return set;
    }

    int f(Object obj) {
        return j(this.f18278e.e(obj));
    }

    final m<K, V, E, S>[] g(int i10) {
        return new m[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int f10 = f(obj);
        return k(f10).h(obj, f10);
    }

    void h(E e10) {
        int hash = e10.getHash();
        k(hash).u(e10, hash);
    }

    void i(y<K, V, E> yVar) {
        E entry = yVar.getEntry();
        int hash = entry.getHash();
        k(hash).v((K) entry.getKey(), hash, yVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        m<K, V, E, S>[] mVarArr = this.f18276c;
        long j10 = 0;
        for (int i10 = 0; i10 < mVarArr.length; i10++) {
            if (mVarArr[i10].f18300b != 0) {
                return false;
            }
            j10 += mVarArr[i10].f18301c;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < mVarArr.length; i11++) {
            if (mVarArr[i11].f18300b != 0) {
                return false;
            }
            j10 -= mVarArr[i11].f18301c;
        }
        if (j10 != 0) {
            return false;
        }
        return true;
    }

    m<K, V, E, S> k(int i10) {
        return this.f18276c[(i10 >>> this.f18275b) & this.f18274a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f18280g;
        if (set == null) {
            k kVar = new k();
            this.f18280g = kVar;
            return kVar;
        }
        return set;
    }

    com.google.common.base.e<Object> n() {
        return this.f18279f.c().defaultEquivalence();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v10);
        int f10 = f(k10);
        return k(f10).t(k10, f10, v10, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k10, V v10) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v10);
        int f10 = f(k10);
        return k(f10).t(k10, f10, v10, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int f10 = f(obj);
        return k(f10).w(obj, f10);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k10, V v10, V v11) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v11);
        if (v10 == null) {
            return false;
        }
        int f10 = f(k10);
        return k(f10).A(k10, f10, v10, v11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (m<K, V, E, S> mVar : this.f18276c) {
            j10 += mVar.f18300b;
        }
        return Ints.c(j10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f18281h;
        if (collection == null) {
            s sVar = new s();
            this.f18281h = sVar;
            return sVar;
        }
        return collection;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int f10 = f(obj);
        return k(f10).x(obj, f10, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k10, V v10) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v10);
        int f10 = f(k10);
        return k(f10).z(k10, f10, v10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a implements y<Object, Object, d> {
        a() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.y
        /* renamed from: c */
        public d getEntry() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.y
        public Object get() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.y
        public void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.y
        /* renamed from: b */
        public y<Object, Object, d> a(ReferenceQueue<Object> referenceQueue, d dVar) {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static abstract class m<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {
        @Weak

        /* renamed from: a  reason: collision with root package name */
        final MapMakerInternalMap<K, V, E, S> f18299a;

        /* renamed from: b  reason: collision with root package name */
        volatile int f18300b;

        /* renamed from: c  reason: collision with root package name */
        int f18301c;

        /* renamed from: d  reason: collision with root package name */
        int f18302d;

        /* renamed from: e  reason: collision with root package name */
        volatile AtomicReferenceArray<E> f18303e;

        /* renamed from: f  reason: collision with root package name */
        final AtomicInteger f18304f = new AtomicInteger();

        m(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i10) {
            this.f18299a = mapMakerInternalMap;
            m(q(i10));
        }

        static <K, V, E extends h<K, V, E>> boolean n(E e10) {
            if (e10.getValue() == null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        boolean A(K k10, int i10, V v10, V v11) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVar = e10; hVar != null; hVar = hVar.getNext()) {
                    Object key = hVar.getKey();
                    if (hVar.getHash() == i10 && key != null && this.f18299a.f18278e.d(k10, key)) {
                        Object value = hVar.getValue();
                        if (value == null) {
                            if (n(hVar)) {
                                this.f18301c++;
                                atomicReferenceArray.set(length, y(e10, hVar));
                                this.f18300b--;
                            }
                            return false;
                        } else if (!this.f18299a.n().d(v10, value)) {
                            return false;
                        } else {
                            this.f18301c++;
                            E(hVar, v11);
                            return true;
                        }
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void B() {
            C();
        }

        void C() {
            if (tryLock()) {
                try {
                    p();
                    this.f18304f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract S D();

        void E(E e10, V v10) {
            this.f18299a.f18279f.d(D(), e10, v10);
        }

        void F() {
            if (tryLock()) {
                try {
                    p();
                } finally {
                    unlock();
                }
            }
        }

        void a() {
            if (this.f18300b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    o();
                    this.f18304f.set(0);
                    this.f18301c++;
                    this.f18300b = 0;
                } finally {
                    unlock();
                }
            }
        }

        <T> void b(ReferenceQueue<T> referenceQueue) {
            do {
            } while (referenceQueue.poll() != null);
        }

        boolean c(Object obj, int i10) {
            try {
                boolean z10 = false;
                if (this.f18300b == 0) {
                    return false;
                }
                E k10 = k(obj, i10);
                if (k10 != null) {
                    if (k10.getValue() != null) {
                        z10 = true;
                    }
                }
                return z10;
            } finally {
                r();
            }
        }

        E d(E e10, E e11) {
            return this.f18299a.f18279f.b(D(), e10, e11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void e(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> poll = referenceQueue.poll();
                if (poll != null) {
                    this.f18299a.h((h) poll);
                    i10++;
                } else {
                    return;
                }
            } while (i10 != 16);
        }

        void f(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> poll = referenceQueue.poll();
                if (poll != null) {
                    this.f18299a.i((y) poll);
                    i10++;
                } else {
                    return;
                }
            } while (i10 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void g() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f18300b;
            AtomicReferenceArray<E> atomicReferenceArray2 = (AtomicReferenceArray<E>) q(length << 1);
            this.f18302d = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E e10 = atomicReferenceArray.get(i11);
                if (e10 != null) {
                    h next = e10.getNext();
                    int hash = e10.getHash() & length2;
                    if (next == null) {
                        atomicReferenceArray2.set(hash, e10);
                    } else {
                        h hVar = e10;
                        while (next != null) {
                            int hash2 = next.getHash() & length2;
                            if (hash2 != hash) {
                                hVar = next;
                                hash = hash2;
                            }
                            next = next.getNext();
                        }
                        atomicReferenceArray2.set(hash, hVar);
                        while (e10 != hVar) {
                            int hash3 = e10.getHash() & length2;
                            h d10 = d(e10, (h) atomicReferenceArray2.get(hash3));
                            if (d10 != null) {
                                atomicReferenceArray2.set(hash3, d10);
                            } else {
                                i10--;
                            }
                            e10 = e10.getNext();
                        }
                    }
                }
            }
            this.f18303e = atomicReferenceArray2;
            this.f18300b = i10;
        }

        V h(Object obj, int i10) {
            try {
                E k10 = k(obj, i10);
                if (k10 == null) {
                    r();
                    return null;
                }
                V v10 = (V) k10.getValue();
                if (v10 == null) {
                    F();
                }
                return v10;
            } finally {
                r();
            }
        }

        E i(Object obj, int i10) {
            if (this.f18300b != 0) {
                for (E j10 = j(i10); j10 != null; j10 = (E) j10.getNext()) {
                    if (j10.getHash() == i10) {
                        Object key = j10.getKey();
                        if (key == null) {
                            F();
                        } else if (this.f18299a.f18278e.d(obj, key)) {
                            return j10;
                        }
                    }
                }
                return null;
            }
            return null;
        }

        E j(int i10) {
            AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
            return atomicReferenceArray.get(i10 & (atomicReferenceArray.length() - 1));
        }

        E k(Object obj, int i10) {
            return i(obj, i10);
        }

        V l(E e10) {
            if (e10.getKey() == null) {
                F();
                return null;
            }
            V v10 = (V) e10.getValue();
            if (v10 == null) {
                F();
                return null;
            }
            return v10;
        }

        void m(AtomicReferenceArray<E> atomicReferenceArray) {
            this.f18302d = (atomicReferenceArray.length() * 3) / 4;
            this.f18303e = atomicReferenceArray;
        }

        AtomicReferenceArray<E> q(int i10) {
            return new AtomicReferenceArray<>(i10);
        }

        void r() {
            if ((this.f18304f.incrementAndGet() & 63) == 0) {
                B();
            }
        }

        void s() {
            C();
        }

        /* JADX WARN: Multi-variable type inference failed */
        V t(K k10, int i10, V v10, boolean z10) {
            lock();
            try {
                s();
                int i11 = this.f18300b + 1;
                if (i11 > this.f18302d) {
                    g();
                    i11 = this.f18300b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVar = e10; hVar != null; hVar = hVar.getNext()) {
                    Object key = hVar.getKey();
                    if (hVar.getHash() == i10 && key != null && this.f18299a.f18278e.d(k10, key)) {
                        V v11 = (V) hVar.getValue();
                        if (v11 == null) {
                            this.f18301c++;
                            E(hVar, v10);
                            this.f18300b = this.f18300b;
                            return null;
                        } else if (z10) {
                            return v11;
                        } else {
                            this.f18301c++;
                            E(hVar, v10);
                            return v11;
                        }
                    }
                }
                this.f18301c++;
                E e11 = this.f18299a.f18279f.e(D(), k10, i10, e10);
                E(e11, v10);
                atomicReferenceArray.set(length, e11);
                this.f18300b = i11;
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        boolean u(E e10, int i10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                int length = i10 & (atomicReferenceArray.length() - 1);
                E e11 = atomicReferenceArray.get(length);
                for (h hVar = e11; hVar != null; hVar = hVar.getNext()) {
                    if (hVar == e10) {
                        this.f18301c++;
                        atomicReferenceArray.set(length, y(e11, hVar));
                        this.f18300b--;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        boolean v(K k10, int i10, y<K, V, E> yVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVar = e10; hVar != null; hVar = hVar.getNext()) {
                    Object key = hVar.getKey();
                    if (hVar.getHash() == i10 && key != null && this.f18299a.f18278e.d(k10, key)) {
                        if (((x) hVar).getValueReference() != yVar) {
                            return false;
                        }
                        this.f18301c++;
                        atomicReferenceArray.set(length, y(e10, hVar));
                        this.f18300b--;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        V w(Object obj, int i10) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVar = e10; hVar != null; hVar = hVar.getNext()) {
                    Object key = hVar.getKey();
                    if (hVar.getHash() == i10 && key != null && this.f18299a.f18278e.d(obj, key)) {
                        V v10 = (V) hVar.getValue();
                        if (v10 == null && !n(hVar)) {
                            return null;
                        }
                        this.f18301c++;
                        atomicReferenceArray.set(length, y(e10, hVar));
                        this.f18300b--;
                        return v10;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
            if (r8.f18299a.n().d(r11, r4.getValue()) == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
            if (n(r4) == false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
            r8.f18301c++;
            r0.set(r1, y(r3, r4));
            r8.f18300b--;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
            return false;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean x(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.s()     // Catch: java.lang.Throwable -> L69
                java.util.concurrent.atomic.AtomicReferenceArray<E extends com.google.common.collect.MapMakerInternalMap$h<K, V, E>> r0 = r8.f18303e     // Catch: java.lang.Throwable -> L69
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L69
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L69
                com.google.common.collect.MapMakerInternalMap$h r3 = (com.google.common.collect.MapMakerInternalMap.h) r3     // Catch: java.lang.Throwable -> L69
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L65
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L69
                int r7 = r4.getHash()     // Catch: java.lang.Throwable -> L69
                if (r7 != r10) goto L60
                if (r6 == 0) goto L60
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$m<K, V, E, S>> r7 = r8.f18299a     // Catch: java.lang.Throwable -> L69
                com.google.common.base.e<java.lang.Object> r7 = r7.f18278e     // Catch: java.lang.Throwable -> L69
                boolean r6 = r7.d(r9, r6)     // Catch: java.lang.Throwable -> L69
                if (r6 == 0) goto L60
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L69
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$m<K, V, E, S>> r10 = r8.f18299a     // Catch: java.lang.Throwable -> L69
                com.google.common.base.e r10 = r10.n()     // Catch: java.lang.Throwable -> L69
                boolean r9 = r10.d(r11, r9)     // Catch: java.lang.Throwable -> L69
                if (r9 == 0) goto L41
                r5 = r2
                goto L47
            L41:
                boolean r9 = n(r4)     // Catch: java.lang.Throwable -> L69
                if (r9 == 0) goto L5c
            L47:
                int r9 = r8.f18301c     // Catch: java.lang.Throwable -> L69
                int r9 = r9 + r2
                r8.f18301c = r9     // Catch: java.lang.Throwable -> L69
                com.google.common.collect.MapMakerInternalMap$h r9 = r8.y(r3, r4)     // Catch: java.lang.Throwable -> L69
                int r10 = r8.f18300b     // Catch: java.lang.Throwable -> L69
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L69
                r8.f18300b = r10     // Catch: java.lang.Throwable -> L69
                r8.unlock()
                return r5
            L5c:
                r8.unlock()
                return r5
            L60:
                com.google.common.collect.MapMakerInternalMap$h r4 = r4.getNext()     // Catch: java.lang.Throwable -> L69
                goto L16
            L65:
                r8.unlock()
                return r5
            L69:
                r9 = move-exception
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.m.x(java.lang.Object, int, java.lang.Object):boolean");
        }

        E y(E e10, E e11) {
            int i10 = this.f18300b;
            E e12 = (E) e11.getNext();
            while (e10 != e11) {
                E d10 = d(e10, e12);
                if (d10 != null) {
                    e12 = d10;
                } else {
                    i10--;
                }
                e10 = (E) e10.getNext();
            }
            this.f18300b = i10;
            return e12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        V z(K k10, int i10, V v10) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f18303e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVar = e10; hVar != null; hVar = hVar.getNext()) {
                    Object key = hVar.getKey();
                    if (hVar.getHash() == i10 && key != null && this.f18299a.f18278e.d(k10, key)) {
                        V v11 = (V) hVar.getValue();
                        if (v11 == null) {
                            if (n(hVar)) {
                                this.f18301c++;
                                atomicReferenceArray.set(length, y(e10, hVar));
                                this.f18300b--;
                            }
                            return null;
                        }
                        this.f18301c++;
                        E(hVar, v10);
                        return v11;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        void o() {
        }

        void p() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class o<K, V> extends m<K, V, n<K, V>, o<K, V>> {
        o(MapMakerInternalMap<K, V, n<K, V>, o<K, V>> mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.m
        /* renamed from: G */
        public o<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class q<K, V> extends m<K, V, p<K, V>, q<K, V>> {

        /* renamed from: g  reason: collision with root package name */
        private final ReferenceQueue<V> f18311g;

        q(MapMakerInternalMap<K, V, p<K, V>, q<K, V>> mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.f18311g = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        void o() {
            b((ReferenceQueue<V>) this.f18311g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        void p() {
            f(this.f18311g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.m
        /* renamed from: H */
        public q<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class u<K, V> extends m<K, V, t<K, V>, u<K, V>> {

        /* renamed from: g  reason: collision with root package name */
        private final ReferenceQueue<K> f18316g;

        u(MapMakerInternalMap<K, V, t<K, V>, u<K, V>> mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.f18316g = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        void o() {
            b((ReferenceQueue<K>) this.f18316g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        void p() {
            e(this.f18316g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.m
        /* renamed from: H */
        public u<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class w<K, V> extends m<K, V, v<K, V>, w<K, V>> {

        /* renamed from: g  reason: collision with root package name */
        private final ReferenceQueue<K> f18320g;

        /* renamed from: h  reason: collision with root package name */
        private final ReferenceQueue<V> f18321h;

        w(MapMakerInternalMap<K, V, v<K, V>, w<K, V>> mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.f18320g = new ReferenceQueue<>();
            this.f18321h = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        void o() {
            b((ReferenceQueue<K>) this.f18320g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        void p() {
            e(this.f18320g);
            f(this.f18321h);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.m
        /* renamed from: I */
        public w<K, V> D() {
            return this;
        }
    }
}
