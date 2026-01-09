package com.google.common.cache;

import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import com.ironsource.b9;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {

    /* renamed from: l  reason: collision with root package name */
    static final Logger f18204l = Logger.getLogger(LocalCache.class.getName());

    /* renamed from: m  reason: collision with root package name */
    static final r<Object, Object> f18205m = new a();

    /* renamed from: n  reason: collision with root package name */
    static final Queue<?> f18206n = new b();

    /* renamed from: a  reason: collision with root package name */
    final int f18207a;

    /* renamed from: b  reason: collision with root package name */
    final int f18208b;

    /* renamed from: c  reason: collision with root package name */
    final j<K, V>[] f18209c;

    /* renamed from: d  reason: collision with root package name */
    final com.google.common.base.e<Object> f18210d;

    /* renamed from: e  reason: collision with root package name */
    final com.google.common.base.e<Object> f18211e;

    /* renamed from: f  reason: collision with root package name */
    final long f18212f;

    /* renamed from: g  reason: collision with root package name */
    final long f18213g;

    /* renamed from: h  reason: collision with root package name */
    final com.google.common.base.w f18214h;
    @RetainedWith

    /* renamed from: i  reason: collision with root package name */
    Set<K> f18215i;
    @RetainedWith

    /* renamed from: j  reason: collision with root package name */
    Collection<V> f18216j;
    @RetainedWith

    /* renamed from: k  reason: collision with root package name */
    Set<Map.Entry<K, V>> f18217k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    static abstract class EntryFactory {
        private static final /* synthetic */ EntryFactory[] $VALUES;
        static final int ACCESS_MASK = 1;
        public static final EntryFactory STRONG;
        public static final EntryFactory STRONG_ACCESS;
        public static final EntryFactory STRONG_ACCESS_WRITE;
        public static final EntryFactory STRONG_WRITE;
        public static final EntryFactory WEAK;
        public static final EntryFactory WEAK_ACCESS;
        public static final EntryFactory WEAK_ACCESS_WRITE;
        static final int WEAK_MASK = 4;
        public static final EntryFactory WEAK_WRITE;
        static final int WRITE_MASK = 2;
        static final EntryFactory[] factories;

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends EntryFactory {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                return new n(k10, i10, aVar);
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends EntryFactory {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
                com.google.common.cache.a<K, V> copyEntry = super.copyEntry(jVar, aVar, aVar2, k10);
                copyAccessEntry(aVar, copyEntry);
                return copyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                return new l(k10, i10, aVar);
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$3  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass3 extends EntryFactory {
            AnonymousClass3(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
                com.google.common.cache.a<K, V> copyEntry = super.copyEntry(jVar, aVar, aVar2, k10);
                copyWriteEntry(aVar, copyEntry);
                return copyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                return new p(k10, i10, aVar);
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$4  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass4 extends EntryFactory {
            AnonymousClass4(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
                com.google.common.cache.a<K, V> copyEntry = super.copyEntry(jVar, aVar, aVar2, k10);
                copyAccessEntry(aVar, copyEntry);
                copyWriteEntry(aVar, copyEntry);
                return copyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                return new m(k10, i10, aVar);
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$5  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass5 extends EntryFactory {
            AnonymousClass5(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                throw null;
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$6  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass6 extends EntryFactory {
            AnonymousClass6(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
                com.google.common.cache.a<K, V> copyEntry = super.copyEntry(jVar, aVar, aVar2, k10);
                copyAccessEntry(aVar, copyEntry);
                return copyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                throw null;
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$7  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass7 extends EntryFactory {
            AnonymousClass7(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
                com.google.common.cache.a<K, V> copyEntry = super.copyEntry(jVar, aVar, aVar2, k10);
                copyWriteEntry(aVar, copyEntry);
                return copyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                throw null;
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$EntryFactory$8  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass8 extends EntryFactory {
            AnonymousClass8(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
                com.google.common.cache.a<K, V> copyEntry = super.copyEntry(jVar, aVar, aVar2, k10);
                copyAccessEntry(aVar, copyEntry);
                copyWriteEntry(aVar, copyEntry);
                return copyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar) {
                throw null;
            }
        }

        private static /* synthetic */ EntryFactory[] $values() {
            return new EntryFactory[]{STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};
        }

        static {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1("STRONG", 0);
            STRONG = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2("STRONG_ACCESS", 1);
            STRONG_ACCESS = anonymousClass2;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3("STRONG_WRITE", 2);
            STRONG_WRITE = anonymousClass3;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4("STRONG_ACCESS_WRITE", 3);
            STRONG_ACCESS_WRITE = anonymousClass4;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5("WEAK", 4);
            WEAK = anonymousClass5;
            AnonymousClass6 anonymousClass6 = new AnonymousClass6("WEAK_ACCESS", 5);
            WEAK_ACCESS = anonymousClass6;
            AnonymousClass7 anonymousClass7 = new AnonymousClass7("WEAK_WRITE", 6);
            WEAK_WRITE = anonymousClass7;
            AnonymousClass8 anonymousClass8 = new AnonymousClass8("WEAK_ACCESS_WRITE", 7);
            WEAK_ACCESS_WRITE = anonymousClass8;
            $VALUES = $values();
            factories = new EntryFactory[]{anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7, anonymousClass8};
        }

        private EntryFactory(String str, int i10) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static EntryFactory getFactory(Strength strength, boolean z10, boolean z11) {
            int i10;
            int i11 = 0;
            if (strength == Strength.WEAK) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            int i12 = i10 | (z10 ? 1 : 0);
            if (z11) {
                i11 = 2;
            }
            return factories[i12 | i11];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        <K, V> void copyAccessEntry(com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2) {
            aVar2.setAccessTime(aVar.getAccessTime());
            LocalCache.b(aVar.getPreviousInAccessQueue(), aVar2);
            LocalCache.b(aVar2, aVar.getNextInAccessQueue());
            LocalCache.l(aVar);
        }

        <K, V> com.google.common.cache.a<K, V> copyEntry(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2, K k10) {
            return newEntry(jVar, k10, aVar.getHash(), aVar2);
        }

        <K, V> void copyWriteEntry(com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2) {
            aVar2.setWriteTime(aVar.getWriteTime());
            LocalCache.c(aVar.getPreviousInWriteQueue(), aVar2);
            LocalCache.c(aVar2, aVar.getNextInWriteQueue());
            LocalCache.m(aVar);
        }

        abstract <K, V> com.google.common.cache.a<K, V> newEntry(j<K, V> jVar, K k10, int i10, com.google.common.cache.a<K, V> aVar);

        /* synthetic */ EntryFactory(String str, int i10, a aVar) {
            this(str, i10);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    static abstract class Strength {
        public static final Strength STRONG = new AnonymousClass1("STRONG", 0);
        public static final Strength SOFT = new AnonymousClass2("SOFT", 1);
        public static final Strength WEAK = new AnonymousClass3("WEAK", 2);
        private static final /* synthetic */ Strength[] $VALUES = $values();

        /* renamed from: com.google.common.cache.LocalCache$Strength$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends Strength {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.c();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> r<K, V> referenceValue(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, V v10, int i10) {
                if (i10 == 1) {
                    return new o(v10);
                }
                return new z(v10, i10);
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$Strength$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends Strength {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.f();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> r<K, V> referenceValue(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, V v10, int i10) {
                if (i10 == 1) {
                    throw null;
                }
                throw null;
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$Strength$3  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass3 extends Strength {
            AnonymousClass3(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.f();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> r<K, V> referenceValue(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, V v10, int i10) {
                if (i10 == 1) {
                    throw null;
                }
                throw null;
            }
        }

        private static /* synthetic */ Strength[] $values() {
            return new Strength[]{STRONG, SOFT, WEAK};
        }

        private Strength(String str, int i10) {
        }

        public static Strength valueOf(String str) {
            return (Strength) Enum.valueOf(Strength.class, str);
        }

        public static Strength[] values() {
            return (Strength[]) $VALUES.clone();
        }

        abstract com.google.common.base.e<Object> defaultEquivalence();

        abstract <K, V> r<K, V> referenceValue(j<K, V> jVar, com.google.common.cache.a<K, V> aVar, V v10, int i10);

        /* synthetic */ Strength(String str, int i10, a aVar) {
            this(str, i10);
        }
    }

    /* loaded from: classes3.dex */
    class a implements r<Object, Object> {
        a() {
        }

        @Override // com.google.common.cache.LocalCache.r
        public Object get() {
            return null;
        }
    }

    /* loaded from: classes3.dex */
    static final class a0<K, V> extends w<K, V> {
    }

    /* loaded from: classes3.dex */
    class b extends AbstractQueue<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return com.google.common.collect.l.p().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public final class b0 implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f18218a;

        /* renamed from: b  reason: collision with root package name */
        V f18219b;

        b0(K k10, V v10) {
            this.f18218a = k10;
            this.f18219b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!this.f18218a.equals(entry.getKey()) || !this.f18219b.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f18218a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f18219b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f18218a.hashCode() ^ this.f18219b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) LocalCache.this.put(this.f18218a, v10);
            this.f18219b = v10;
            return v11;
        }

        public String toString() {
            return getKey() + b9.i.f23662b + getValue();
        }
    }

    /* loaded from: classes3.dex */
    abstract class c<T> extends AbstractSet<T> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.p(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.p(this).toArray(eArr);
        }
    }

    /* loaded from: classes3.dex */
    static abstract class d<K, V> implements com.google.common.cache.a<K, V> {
        d() {
        }

        @Override // com.google.common.cache.a
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public void setAccessTime(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public void setNextInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public void setNextInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public void setPreviousInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public void setPreviousInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public void setWriteTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes3.dex */
    final class e extends LocalCache<K, V>.g<Map.Entry<K, V>> {
        e(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: f */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    /* loaded from: classes3.dex */
    final class f extends LocalCache<K, V>.c<Map.Entry<K, V>> {
        f() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = LocalCache.this.get(key)) == null || !LocalCache.this.f18211e.d(entry.getValue(), obj2)) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || !LocalCache.this.remove(key, entry.getValue())) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public abstract class g<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        int f18223a;

        /* renamed from: b  reason: collision with root package name */
        int f18224b = -1;

        /* renamed from: c  reason: collision with root package name */
        AtomicReferenceArray<com.google.common.cache.a<K, V>> f18225c;

        /* renamed from: d  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18226d;

        /* renamed from: e  reason: collision with root package name */
        LocalCache<K, V>.b0 f18227e;

        /* renamed from: f  reason: collision with root package name */
        LocalCache<K, V>.b0 f18228f;

        g() {
            this.f18223a = LocalCache.this.f18209c.length - 1;
            a();
        }

        final void a() {
            int i10;
            this.f18227e = null;
            if (d() || e() || (i10 = this.f18223a) < 0) {
                return;
            }
            j<K, V>[] jVarArr = LocalCache.this.f18209c;
            this.f18223a = i10 - 1;
            j<K, V> jVar = jVarArr[i10];
            throw null;
        }

        boolean b(com.google.common.cache.a<K, V> aVar) {
            long a10 = LocalCache.this.f18214h.a();
            K key = aVar.getKey();
            Object g10 = LocalCache.this.g(aVar, a10);
            g10.getClass();
            this.f18227e = new b0(key, g10);
            throw null;
        }

        LocalCache<K, V>.b0 c() {
            LocalCache<K, V>.b0 b0Var = this.f18227e;
            if (b0Var != null) {
                this.f18228f = b0Var;
                a();
                return this.f18228f;
            }
            throw new NoSuchElementException();
        }

        boolean d() {
            com.google.common.cache.a<K, V> aVar = this.f18226d;
            if (aVar == null) {
                return false;
            }
            while (true) {
                this.f18226d = aVar.getNext();
                com.google.common.cache.a<K, V> aVar2 = this.f18226d;
                if (aVar2 != null) {
                    if (b(aVar2)) {
                        return true;
                    }
                    aVar = this.f18226d;
                } else {
                    return false;
                }
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f18224b;
                if (i10 >= 0) {
                    AtomicReferenceArray<com.google.common.cache.a<K, V>> atomicReferenceArray = this.f18225c;
                    this.f18224b = i10 - 1;
                    com.google.common.cache.a<K, V> aVar = atomicReferenceArray.get(i10);
                    this.f18226d = aVar;
                    if (aVar != null && (b(aVar) || d())) {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f18227e != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z10;
            if (this.f18228f != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.t(z10);
            LocalCache.this.remove(this.f18228f.getKey());
            this.f18228f = null;
        }
    }

    /* loaded from: classes3.dex */
    final class h extends LocalCache<K, V>.g<K> {
        h(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    /* loaded from: classes3.dex */
    final class i extends LocalCache<K, V>.c<K> {
        i() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new h(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (LocalCache.this.remove(obj) != null) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class j<K, V> extends ReentrantLock {
    }

    /* loaded from: classes3.dex */
    static class k<K, V> extends SoftReference<V> implements r<K, V> {
    }

    /* loaded from: classes3.dex */
    static final class l<K, V> extends n<K, V> {

        /* renamed from: e  reason: collision with root package name */
        volatile long f18231e;
        @Weak

        /* renamed from: f  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18232f;
        @Weak

        /* renamed from: g  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18233g;

        l(K k10, int i10, com.google.common.cache.a<K, V> aVar) {
            super(k10, i10, aVar);
            this.f18231e = Long.MAX_VALUE;
            this.f18232f = LocalCache.k();
            this.f18233g = LocalCache.k();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public long getAccessTime() {
            return this.f18231e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInAccessQueue() {
            return this.f18232f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInAccessQueue() {
            return this.f18233g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setAccessTime(long j10) {
            this.f18231e = j10;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setNextInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18232f = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setPreviousInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18233g = aVar;
        }
    }

    /* loaded from: classes3.dex */
    static final class m<K, V> extends n<K, V> {

        /* renamed from: e  reason: collision with root package name */
        volatile long f18234e;
        @Weak

        /* renamed from: f  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18235f;
        @Weak

        /* renamed from: g  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18236g;

        /* renamed from: h  reason: collision with root package name */
        volatile long f18237h;
        @Weak

        /* renamed from: i  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18238i;
        @Weak

        /* renamed from: j  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18239j;

        m(K k10, int i10, com.google.common.cache.a<K, V> aVar) {
            super(k10, i10, aVar);
            this.f18234e = Long.MAX_VALUE;
            this.f18235f = LocalCache.k();
            this.f18236g = LocalCache.k();
            this.f18237h = Long.MAX_VALUE;
            this.f18238i = LocalCache.k();
            this.f18239j = LocalCache.k();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public long getAccessTime() {
            return this.f18234e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInAccessQueue() {
            return this.f18235f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInWriteQueue() {
            return this.f18238i;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInAccessQueue() {
            return this.f18236g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInWriteQueue() {
            return this.f18239j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public long getWriteTime() {
            return this.f18237h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setAccessTime(long j10) {
            this.f18234e = j10;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setNextInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18235f = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setNextInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18238i = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setPreviousInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18236g = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setPreviousInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18239j = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setWriteTime(long j10) {
            this.f18237h = j10;
        }
    }

    /* loaded from: classes3.dex */
    static class n<K, V> extends d<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f18240a;

        /* renamed from: b  reason: collision with root package name */
        final int f18241b;

        /* renamed from: c  reason: collision with root package name */
        final com.google.common.cache.a<K, V> f18242c;

        /* renamed from: d  reason: collision with root package name */
        volatile r<K, V> f18243d = LocalCache.q();

        n(K k10, int i10, com.google.common.cache.a<K, V> aVar) {
            this.f18240a = k10;
            this.f18241b = i10;
            this.f18242c = aVar;
        }

        @Override // com.google.common.cache.a
        public int getHash() {
            return this.f18241b;
        }

        @Override // com.google.common.cache.a
        public K getKey() {
            return this.f18240a;
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNext() {
            return this.f18242c;
        }

        @Override // com.google.common.cache.a
        public r<K, V> getValueReference() {
            return this.f18243d;
        }
    }

    /* loaded from: classes3.dex */
    static class o<K, V> implements r<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final V f18244a;

        o(V v10) {
            this.f18244a = v10;
        }

        @Override // com.google.common.cache.LocalCache.r
        public V get() {
            return this.f18244a;
        }
    }

    /* loaded from: classes3.dex */
    static final class p<K, V> extends n<K, V> {

        /* renamed from: e  reason: collision with root package name */
        volatile long f18245e;
        @Weak

        /* renamed from: f  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18246f;
        @Weak

        /* renamed from: g  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18247g;

        p(K k10, int i10, com.google.common.cache.a<K, V> aVar) {
            super(k10, i10, aVar);
            this.f18245e = Long.MAX_VALUE;
            this.f18246f = LocalCache.k();
            this.f18247g = LocalCache.k();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInWriteQueue() {
            return this.f18246f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInWriteQueue() {
            return this.f18247g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public long getWriteTime() {
            return this.f18245e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setNextInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18246f = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setPreviousInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18247g = aVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.a
        public void setWriteTime(long j10) {
            this.f18245e = j10;
        }
    }

    /* loaded from: classes3.dex */
    final class q extends LocalCache<K, V>.g<V> {
        q(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface r<K, V> {
        V get();
    }

    /* loaded from: classes3.dex */
    final class s extends AbstractCollection<V> {
        s() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new q(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.p(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.p(this).toArray(eArr);
        }
    }

    /* loaded from: classes3.dex */
    static final class t<K, V> extends v<K, V> {

        /* renamed from: d  reason: collision with root package name */
        volatile long f18249d;
        @Weak

        /* renamed from: e  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18250e;
        @Weak

        /* renamed from: f  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18251f;

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public long getAccessTime() {
            return this.f18249d;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInAccessQueue() {
            return this.f18250e;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInAccessQueue() {
            return this.f18251f;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setAccessTime(long j10) {
            this.f18249d = j10;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setNextInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18250e = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setPreviousInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18251f = aVar;
        }
    }

    /* loaded from: classes3.dex */
    static final class u<K, V> extends v<K, V> {

        /* renamed from: d  reason: collision with root package name */
        volatile long f18252d;
        @Weak

        /* renamed from: e  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18253e;
        @Weak

        /* renamed from: f  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18254f;

        /* renamed from: g  reason: collision with root package name */
        volatile long f18255g;
        @Weak

        /* renamed from: h  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18256h;
        @Weak

        /* renamed from: i  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18257i;

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public long getAccessTime() {
            return this.f18252d;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInAccessQueue() {
            return this.f18253e;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInWriteQueue() {
            return this.f18256h;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInAccessQueue() {
            return this.f18254f;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInWriteQueue() {
            return this.f18257i;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public long getWriteTime() {
            return this.f18255g;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setAccessTime(long j10) {
            this.f18252d = j10;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setNextInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18253e = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setNextInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18256h = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setPreviousInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18254f = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setPreviousInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18257i = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setWriteTime(long j10) {
            this.f18255g = j10;
        }
    }

    /* loaded from: classes3.dex */
    static class v<K, V> extends WeakReference<K> implements com.google.common.cache.a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final int f18258a;

        /* renamed from: b  reason: collision with root package name */
        final com.google.common.cache.a<K, V> f18259b;

        /* renamed from: c  reason: collision with root package name */
        volatile r<K, V> f18260c;

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public int getHash() {
            return this.f18258a;
        }

        @Override // com.google.common.cache.a
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNext() {
            return this.f18259b;
        }

        public com.google.common.cache.a<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.a<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.a<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.a<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.a
        public r<K, V> getValueReference() {
            return this.f18260c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j10) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            throw new UnsupportedOperationException();
        }

        public void setWriteTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes3.dex */
    static class w<K, V> extends WeakReference<V> implements r<K, V> {
    }

    /* loaded from: classes3.dex */
    static final class x<K, V> extends v<K, V> {

        /* renamed from: d  reason: collision with root package name */
        volatile long f18261d;
        @Weak

        /* renamed from: e  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18262e;
        @Weak

        /* renamed from: f  reason: collision with root package name */
        com.google.common.cache.a<K, V> f18263f;

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getNextInWriteQueue() {
            return this.f18262e;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public com.google.common.cache.a<K, V> getPreviousInWriteQueue() {
            return this.f18263f;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public long getWriteTime() {
            return this.f18261d;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setNextInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18262e = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setPreviousInWriteQueue(com.google.common.cache.a<K, V> aVar) {
            this.f18263f = aVar;
        }

        @Override // com.google.common.cache.LocalCache.v, com.google.common.cache.a
        public void setWriteTime(long j10) {
            this.f18261d = j10;
        }
    }

    /* loaded from: classes3.dex */
    static final class y<K, V> extends k<K, V> {
    }

    /* loaded from: classes3.dex */
    static final class z<K, V> extends o<K, V> {

        /* renamed from: b  reason: collision with root package name */
        final int f18264b;

        z(V v10, int i10) {
            super(v10);
            this.f18264b = i10;
        }
    }

    static <K, V> void b(com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2) {
        aVar.setNextInAccessQueue(aVar2);
        aVar2.setPreviousInAccessQueue(aVar);
    }

    static <K, V> void c(com.google.common.cache.a<K, V> aVar, com.google.common.cache.a<K, V> aVar2) {
        aVar.setNextInWriteQueue(aVar2);
        aVar2.setPreviousInWriteQueue(aVar);
    }

    static <K, V> com.google.common.cache.a<K, V> k() {
        return NullEntry.INSTANCE;
    }

    static <K, V> void l(com.google.common.cache.a<K, V> aVar) {
        com.google.common.cache.a<K, V> k10 = k();
        aVar.setNextInAccessQueue(k10);
        aVar.setPreviousInAccessQueue(k10);
    }

    static <K, V> void m(com.google.common.cache.a<K, V> aVar) {
        com.google.common.cache.a<K, V> k10 = k();
        aVar.setNextInWriteQueue(k10);
        aVar.setPreviousInWriteQueue(k10);
    }

    static int n(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> p(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.a(arrayList, collection.iterator());
        return arrayList;
    }

    static <K, V> r<K, V> q() {
        return (r<K, V>) f18205m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j<K, V>[] jVarArr = this.f18209c;
        if (jVarArr.length <= 0) {
            return;
        }
        j<K, V> jVar = jVarArr[0];
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        o(h(obj));
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        this.f18214h.a();
        j<K, V>[] jVarArr = this.f18209c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            if (jVarArr.length <= 0) {
                if (0 == j10) {
                    break;
                }
                i10++;
                j10 = 0;
            } else {
                j<K, V> jVar = jVarArr[0];
                throw null;
            }
        }
        return false;
    }

    boolean d() {
        if (this.f18212f > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f18217k;
        if (set == null) {
            f fVar = new f();
            this.f18217k = fVar;
            return fVar;
        }
        return set;
    }

    boolean f() {
        if (this.f18213g > 0) {
            return true;
        }
        return false;
    }

    V g(com.google.common.cache.a<K, V> aVar, long j10) {
        V v10;
        if (aVar.getKey() == null || (v10 = aVar.getValueReference().get()) == null || i(aVar, j10)) {
            return null;
        }
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        o(h(obj));
        throw null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        if (v11 != null) {
            return v11;
        }
        return v10;
    }

    int h(Object obj) {
        return n(this.f18210d.e(obj));
    }

    boolean i(com.google.common.cache.a<K, V> aVar, long j10) {
        com.google.common.base.o.n(aVar);
        if (d() && j10 - aVar.getAccessTime() >= this.f18212f) {
            return true;
        }
        if (f() && j10 - aVar.getWriteTime() >= this.f18213g) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        j<K, V>[] jVarArr = this.f18209c;
        if (jVarArr.length <= 0) {
            if (0 == 0) {
                return true;
            }
            if (jVarArr.length <= 0) {
                if (0 != 0) {
                    return false;
                }
                return true;
            }
            j<K, V> jVar = jVarArr[0];
            throw null;
        }
        j<K, V> jVar2 = jVarArr[0];
        throw null;
    }

    long j() {
        j<K, V>[] jVarArr = this.f18209c;
        if (jVarArr.length <= 0) {
            return 0L;
        }
        j<K, V> jVar = jVarArr[0];
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f18215i;
        if (set == null) {
            i iVar = new i();
            this.f18215i = iVar;
            return iVar;
        }
        return set;
    }

    j<K, V> o(int i10) {
        j<K, V> jVar = this.f18209c[(i10 >>> this.f18208b) & this.f18207a];
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v10);
        o(h(k10));
        throw null;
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
        o(h(k10));
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        o(h(obj));
        throw null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k10, V v10, V v11) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v11);
        if (v10 == null) {
            return false;
        }
        o(h(k10));
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.c(j());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f18216j;
        if (collection == null) {
            s sVar = new s();
            this.f18216j = sVar;
            return sVar;
        }
        return collection;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        o(h(obj));
        throw null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k10, V v10) {
        com.google.common.base.o.n(k10);
        com.google.common.base.o.n(v10);
        o(h(k10));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public enum NullEntry implements com.google.common.cache.a<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.a
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.a
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.a
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.a
        public r<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.a
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.a
        public com.google.common.cache.a<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.a
        public void setAccessTime(long j10) {
        }

        @Override // com.google.common.cache.a
        public void setNextInAccessQueue(com.google.common.cache.a<Object, Object> aVar) {
        }

        @Override // com.google.common.cache.a
        public void setNextInWriteQueue(com.google.common.cache.a<Object, Object> aVar) {
        }

        @Override // com.google.common.cache.a
        public void setPreviousInAccessQueue(com.google.common.cache.a<Object, Object> aVar) {
        }

        @Override // com.google.common.cache.a
        public void setPreviousInWriteQueue(com.google.common.cache.a<Object, Object> aVar) {
        }

        public void setValueReference(r<Object, Object> rVar) {
        }

        @Override // com.google.common.cache.a
        public void setWriteTime(long j10) {
        }
    }
}
