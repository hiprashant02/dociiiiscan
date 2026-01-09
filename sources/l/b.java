package l;

import com.ironsource.b9;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* compiled from: SafeIterableMap.java */
/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    c<K, V> f48209a;

    /* renamed from: b  reason: collision with root package name */
    private c<K, V> f48210b;

    /* renamed from: c  reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f48211c = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private int f48212d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f48216d;
        }

        @Override // l.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f48215c;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: l.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0617b<K, V> extends e<K, V> {
        C0617b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f48215c;
        }

        @Override // l.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f48216d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f48213a;

        /* renamed from: b  reason: collision with root package name */
        final V f48214b;

        /* renamed from: c  reason: collision with root package name */
        c<K, V> f48215c;

        /* renamed from: d  reason: collision with root package name */
        c<K, V> f48216d;

        c(K k10, V v10) {
            this.f48213a = k10;
            this.f48214b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f48213a.equals(cVar.f48213a) && this.f48214b.equals(cVar.f48214b)) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f48213a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f48214b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f48213a.hashCode() ^ this.f48214b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f48213a + b9.i.f23662b + this.f48214b;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private c<K, V> f48217a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f48218b = true;

        d() {
        }

        @Override // l.b.f
        void a(c<K, V> cVar) {
            boolean z10;
            c<K, V> cVar2 = this.f48217a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f48216d;
                this.f48217a = cVar3;
                if (cVar3 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f48218b = z10;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f48218b) {
                this.f48218b = false;
                this.f48217a = b.this.f48209a;
            } else {
                c<K, V> cVar2 = this.f48217a;
                if (cVar2 != null) {
                    cVar = cVar2.f48215c;
                } else {
                    cVar = null;
                }
                this.f48217a = cVar;
            }
            return this.f48217a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f48218b) {
                if (b.this.f48209a != null) {
                    return true;
                }
                return false;
            }
            c<K, V> cVar = this.f48217a;
            if (cVar != null && cVar.f48215c != null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        c<K, V> f48220a;

        /* renamed from: b  reason: collision with root package name */
        c<K, V> f48221b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f48220a = cVar2;
            this.f48221b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f48221b;
            c<K, V> cVar2 = this.f48220a;
            if (cVar != cVar2 && cVar2 != null) {
                return c(cVar);
            }
            return null;
        }

        @Override // l.b.f
        public void a(c<K, V> cVar) {
            if (this.f48220a == cVar && cVar == this.f48221b) {
                this.f48221b = null;
                this.f48220a = null;
            }
            c<K, V> cVar2 = this.f48220a;
            if (cVar2 == cVar) {
                this.f48220a = b(cVar2);
            }
            if (this.f48221b == cVar) {
                this.f48221b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* renamed from: d */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f48221b;
            this.f48221b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f48221b != null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f48209a;
    }

    protected c<K, V> b(K k10) {
        c<K, V> cVar = this.f48209a;
        while (cVar != null && !cVar.f48213a.equals(k10)) {
            cVar = cVar.f48215c;
        }
        return cVar;
    }

    public b<K, V>.d c() {
        b<K, V>.d dVar = new d();
        this.f48211c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<K, V> d() {
        return this.f48210b;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0617b c0617b = new C0617b(this.f48210b, this.f48209a);
        this.f48211c.put(c0617b, Boolean.FALSE);
        return c0617b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c<K, V> e(K k10, V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f48212d++;
        c<K, V> cVar2 = this.f48210b;
        if (cVar2 == null) {
            this.f48209a = cVar;
            this.f48210b = cVar;
            return cVar;
        }
        cVar2.f48215c = cVar;
        cVar.f48216d = cVar2;
        this.f48210b = cVar;
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it2 = iterator();
        Iterator<Map.Entry<K, V>> it3 = bVar.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            Map.Entry<K, V> next2 = it3.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        if (!it2.hasNext() && !it3.hasNext()) {
            return true;
        }
        return false;
    }

    public V f(K k10, V v10) {
        c<K, V> b10 = b(k10);
        if (b10 != null) {
            return b10.f48214b;
        }
        e(k10, v10);
        return null;
    }

    public V g(K k10) {
        c<K, V> b10 = b(k10);
        if (b10 == null) {
            return null;
        }
        this.f48212d--;
        if (!this.f48211c.isEmpty()) {
            for (f<K, V> fVar : this.f48211c.keySet()) {
                fVar.a(b10);
            }
        }
        c<K, V> cVar = b10.f48216d;
        if (cVar != null) {
            cVar.f48215c = b10.f48215c;
        } else {
            this.f48209a = b10.f48215c;
        }
        c<K, V> cVar2 = b10.f48215c;
        if (cVar2 != null) {
            cVar2.f48216d = cVar;
        } else {
            this.f48210b = cVar;
        }
        b10.f48215c = null;
        b10.f48216d = null;
        return b10.f48214b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it2 = iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10 += it2.next().hashCode();
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f48209a, this.f48210b);
        this.f48211c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f48212d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b9.i.f23666d);
        Iterator<Map.Entry<K, V>> it2 = iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().toString());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(b9.i.f23668e);
        return sb2.toString();
    }
}
