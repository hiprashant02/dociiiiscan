package zj;

import com.ironsource.cc;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: MapBuilder.kt */
/* loaded from: classes5.dex */
public final class d<K, V> implements Map<K, V>, Serializable, kk.d {

    /* renamed from: n  reason: collision with root package name */
    public static final a f56778n = new a(null);

    /* renamed from: o  reason: collision with root package name */
    private static final d f56779o;

    /* renamed from: a  reason: collision with root package name */
    private K[] f56780a;

    /* renamed from: b  reason: collision with root package name */
    private V[] f56781b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f56782c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f56783d;

    /* renamed from: e  reason: collision with root package name */
    private int f56784e;

    /* renamed from: f  reason: collision with root package name */
    private int f56785f;

    /* renamed from: g  reason: collision with root package name */
    private int f56786g;

    /* renamed from: h  reason: collision with root package name */
    private int f56787h;

    /* renamed from: i  reason: collision with root package name */
    private int f56788i;

    /* renamed from: j  reason: collision with root package name */
    private zj.f<K> f56789j;

    /* renamed from: k  reason: collision with root package name */
    private g<V> f56790k;

    /* renamed from: l  reason: collision with root package name */
    private zj.e<K, V> f56791l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f56792m;

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i10) {
            int b10;
            b10 = ok.g.b(i10, 1);
            return Integer.highestOneBit(b10 * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        public final d e() {
            return d.f56779o;
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class b<K, V> extends C0796d<K, V> implements Iterator<Map.Entry<K, V>>, kk.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d<K, V> map) {
            super(map);
            r.g(map, "map");
        }

        @Override // java.util.Iterator
        /* renamed from: i */
        public c<K, V> next() {
            a();
            if (b() < ((d) d()).f56785f) {
                int b10 = b();
                g(b10 + 1);
                h(b10);
                c<K, V> cVar = new c<>(d(), c());
                f();
                return cVar;
            }
            throw new NoSuchElementException();
        }

        public final void j(StringBuilder sb2) {
            r.g(sb2, "sb");
            if (b() < ((d) d()).f56785f) {
                int b10 = b();
                g(b10 + 1);
                h(b10);
                Object obj = ((d) d()).f56780a[c()];
                if (obj == d()) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(obj);
                }
                sb2.append(cc.T);
                Object[] objArr = ((d) d()).f56781b;
                r.d(objArr);
                Object obj2 = objArr[c()];
                if (obj2 == d()) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(obj2);
                }
                f();
                return;
            }
            throw new NoSuchElementException();
        }

        public final int k() {
            int i10;
            if (b() < ((d) d()).f56785f) {
                int b10 = b();
                g(b10 + 1);
                h(b10);
                Object obj = ((d) d()).f56780a[c()];
                int i11 = 0;
                if (obj != null) {
                    i10 = obj.hashCode();
                } else {
                    i10 = 0;
                }
                Object[] objArr = ((d) d()).f56781b;
                r.d(objArr);
                Object obj2 = objArr[c()];
                if (obj2 != null) {
                    i11 = obj2.hashCode();
                }
                int i12 = i10 ^ i11;
                f();
                return i12;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class c<K, V> implements Map.Entry<K, V>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final d<K, V> f56793a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56794b;

        /* renamed from: c  reason: collision with root package name */
        private final int f56795c;

        public c(d<K, V> map, int i10) {
            r.g(map, "map");
            this.f56793a = map;
            this.f56794b = i10;
            this.f56795c = ((d) map).f56787h;
        }

        private final void a() {
            if (((d) this.f56793a).f56787h == this.f56795c) {
                return;
            }
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (r.b(entry.getKey(), getKey()) && r.b(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            a();
            return (K) ((d) this.f56793a).f56780a[this.f56794b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            a();
            Object[] objArr = ((d) this.f56793a).f56781b;
            r.d(objArr);
            return (V) objArr[this.f56794b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int i10;
            K key = getKey();
            int i11 = 0;
            if (key != null) {
                i10 = key.hashCode();
            } else {
                i10 = 0;
            }
            V value = getValue();
            if (value != null) {
                i11 = value.hashCode();
            }
            return i10 ^ i11;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            a();
            this.f56793a.m();
            Object[] k10 = this.f56793a.k();
            int i10 = this.f56794b;
            V v11 = (V) k10[i10];
            k10[i10] = v10;
            return v11;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append(cc.T);
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* renamed from: zj.d$d  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0796d<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final d<K, V> f56796a;

        /* renamed from: b  reason: collision with root package name */
        private int f56797b;

        /* renamed from: c  reason: collision with root package name */
        private int f56798c;

        /* renamed from: d  reason: collision with root package name */
        private int f56799d;

        public C0796d(d<K, V> map) {
            r.g(map, "map");
            this.f56796a = map;
            this.f56798c = -1;
            this.f56799d = ((d) map).f56787h;
            f();
        }

        public final void a() {
            if (((d) this.f56796a).f56787h == this.f56799d) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        public final int b() {
            return this.f56797b;
        }

        public final int c() {
            return this.f56798c;
        }

        public final d<K, V> d() {
            return this.f56796a;
        }

        public final void f() {
            while (this.f56797b < ((d) this.f56796a).f56785f) {
                int[] iArr = ((d) this.f56796a).f56782c;
                int i10 = this.f56797b;
                if (iArr[i10] < 0) {
                    this.f56797b = i10 + 1;
                } else {
                    return;
                }
            }
        }

        public final void g(int i10) {
            this.f56797b = i10;
        }

        public final void h(int i10) {
            this.f56798c = i10;
        }

        public final boolean hasNext() {
            if (this.f56797b < ((d) this.f56796a).f56785f) {
                return true;
            }
            return false;
        }

        public final void remove() {
            boolean z10;
            a();
            if (this.f56798c != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f56796a.m();
                this.f56796a.K(this.f56798c);
                this.f56798c = -1;
                this.f56799d = ((d) this.f56796a).f56787h;
                return;
            }
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class e<K, V> extends C0796d<K, V> implements Iterator<K>, kk.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d<K, V> map) {
            super(map);
            r.g(map, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            a();
            if (b() < ((d) d()).f56785f) {
                int b10 = b();
                g(b10 + 1);
                h(b10);
                K k10 = (K) ((d) d()).f56780a[c()];
                f();
                return k10;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class f<K, V> extends C0796d<K, V> implements Iterator<V>, kk.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d<K, V> map) {
            super(map);
            r.g(map, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            a();
            if (b() < ((d) d()).f56785f) {
                int b10 = b();
                g(b10 + 1);
                h(b10);
                Object[] objArr = ((d) d()).f56781b;
                r.d(objArr);
                V v10 = (V) objArr[c()];
                f();
                return v10;
            }
            throw new NoSuchElementException();
        }
    }

    static {
        d dVar = new d(0);
        dVar.f56792m = true;
        f56779o = dVar;
    }

    private d(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f56780a = kArr;
        this.f56781b = vArr;
        this.f56782c = iArr;
        this.f56783d = iArr2;
        this.f56784e = i10;
        this.f56785f = i11;
        this.f56786g = f56778n.d(y());
    }

    private final int C(K k10) {
        int i10;
        if (k10 != null) {
            i10 = k10.hashCode();
        } else {
            i10 = 0;
        }
        return (i10 * (-1640531527)) >>> this.f56786g;
    }

    private final boolean E(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        s(collection.size());
        for (Map.Entry<? extends K, ? extends V> entry : collection) {
            if (F(entry)) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean F(Map.Entry<? extends K, ? extends V> entry) {
        int j10 = j(entry.getKey());
        V[] k10 = k();
        if (j10 >= 0) {
            k10[j10] = entry.getValue();
            return true;
        }
        int i10 = (-j10) - 1;
        if (!r.b(entry.getValue(), k10[i10])) {
            k10[i10] = entry.getValue();
            return true;
        }
        return false;
    }

    private final boolean G(int i10) {
        int C = C(this.f56780a[i10]);
        int i11 = this.f56784e;
        while (true) {
            int[] iArr = this.f56783d;
            if (iArr[C] == 0) {
                iArr[C] = i10 + 1;
                this.f56782c[i10] = C;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            int i12 = C - 1;
            if (C == 0) {
                C = y() - 1;
            } else {
                C = i12;
            }
        }
    }

    private final void H() {
        this.f56787h++;
    }

    private final void I(int i10) {
        H();
        int i11 = 0;
        if (this.f56785f > size()) {
            n(false);
        }
        this.f56783d = new int[i10];
        this.f56786g = f56778n.d(i10);
        while (i11 < this.f56785f) {
            int i12 = i11 + 1;
            if (G(i11)) {
                i11 = i12;
            } else {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(int i10) {
        zj.c.f(this.f56780a, i10);
        V[] vArr = this.f56781b;
        if (vArr != null) {
            zj.c.f(vArr, i10);
        }
        L(this.f56782c[i10]);
        this.f56782c[i10] = -1;
        this.f56788i = size() - 1;
        H();
    }

    private final void L(int i10) {
        int d10;
        d10 = ok.g.d(this.f56784e * 2, y() / 2);
        int i11 = d10;
        int i12 = 0;
        int i13 = i10;
        do {
            int i14 = i10 - 1;
            if (i10 == 0) {
                i10 = y() - 1;
            } else {
                i10 = i14;
            }
            i12++;
            if (i12 > this.f56784e) {
                this.f56783d[i13] = 0;
                return;
            }
            int[] iArr = this.f56783d;
            int i15 = iArr[i10];
            if (i15 == 0) {
                iArr[i13] = 0;
                return;
            }
            if (i15 < 0) {
                iArr[i13] = -1;
            } else {
                int i16 = i15 - 1;
                if (((C(this.f56780a[i16]) - i10) & (y() - 1)) >= i12) {
                    this.f56783d[i13] = i15;
                    this.f56782c[i16] = i13;
                }
                i11--;
            }
            i13 = i10;
            i12 = 0;
            i11--;
        } while (i11 >= 0);
        this.f56783d[i13] = -1;
    }

    private final boolean O(int i10) {
        int w10 = w();
        int i11 = this.f56785f;
        int i12 = w10 - i11;
        int size = i11 - size();
        if (i12 < i10 && i12 + size >= i10 && size >= w() / 4) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V[] k() {
        V[] vArr = this.f56781b;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) zj.c.d(w());
        this.f56781b = vArr2;
        return vArr2;
    }

    private final void n(boolean z10) {
        int i10;
        V[] vArr = this.f56781b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f56785f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f56782c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f56780a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f56783d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        zj.c.g(this.f56780a, i12, i10);
        if (vArr != null) {
            zj.c.g(vArr, i12, this.f56785f);
        }
        this.f56785f = i12;
    }

    private final boolean q(Map<?, ?> map) {
        if (size() == map.size() && o(map.entrySet())) {
            return true;
        }
        return false;
    }

    private final void r(int i10) {
        V[] vArr;
        if (i10 >= 0) {
            if (i10 > w()) {
                int e10 = yj.c.f55355a.e(w(), i10);
                this.f56780a = (K[]) zj.c.e(this.f56780a, e10);
                V[] vArr2 = this.f56781b;
                if (vArr2 != null) {
                    vArr = (V[]) zj.c.e(vArr2, e10);
                } else {
                    vArr = null;
                }
                this.f56781b = vArr;
                int[] copyOf = Arrays.copyOf(this.f56782c, e10);
                r.f(copyOf, "copyOf(...)");
                this.f56782c = copyOf;
                int c10 = f56778n.c(e10);
                if (c10 > y()) {
                    I(c10);
                    return;
                }
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    private final void s(int i10) {
        if (O(i10)) {
            n(true);
        } else {
            r(this.f56785f + i10);
        }
    }

    private final int u(K k10) {
        int C = C(k10);
        int i10 = this.f56784e;
        while (true) {
            int i11 = this.f56783d[C];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (r.b(this.f56780a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            int i13 = C - 1;
            if (C == 0) {
                C = y() - 1;
            } else {
                C = i13;
            }
        }
    }

    private final int v(V v10) {
        int i10 = this.f56785f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f56782c[i10] >= 0) {
                V[] vArr = this.f56781b;
                r.d(vArr);
                if (r.b(vArr[i10], v10)) {
                    return i10;
                }
            }
        }
    }

    private final int y() {
        return this.f56783d.length;
    }

    public int A() {
        return this.f56788i;
    }

    public Collection<V> B() {
        g<V> gVar = this.f56790k;
        if (gVar == null) {
            g<V> gVar2 = new g<>(this);
            this.f56790k = gVar2;
            return gVar2;
        }
        return gVar;
    }

    public final e<K, V> D() {
        return new e<>(this);
    }

    public final boolean J(Map.Entry<? extends K, ? extends V> entry) {
        r.g(entry, "entry");
        m();
        int u10 = u(entry.getKey());
        if (u10 < 0) {
            return false;
        }
        V[] vArr = this.f56781b;
        r.d(vArr);
        if (!r.b(vArr[u10], entry.getValue())) {
            return false;
        }
        K(u10);
        return true;
    }

    public final boolean M(K k10) {
        m();
        int u10 = u(k10);
        if (u10 < 0) {
            return false;
        }
        K(u10);
        return true;
    }

    public final boolean N(V v10) {
        m();
        int v11 = v(v10);
        if (v11 < 0) {
            return false;
        }
        K(v11);
        return true;
    }

    public final f<K, V> P() {
        return new f<>(this);
    }

    @Override // java.util.Map
    public void clear() {
        m();
        int i10 = this.f56785f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f56782c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f56783d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        zj.c.g(this.f56780a, 0, this.f56785f);
        V[] vArr = this.f56781b;
        if (vArr != null) {
            zj.c.g(vArr, 0, this.f56785f);
        }
        this.f56788i = 0;
        this.f56785f = 0;
        H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (u(obj) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        if (v(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return x();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof Map) || !q((Map) obj))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V get(Object obj) {
        int u10 = u(obj);
        if (u10 < 0) {
            return null;
        }
        V[] vArr = this.f56781b;
        r.d(vArr);
        return vArr[u10];
    }

    @Override // java.util.Map
    public int hashCode() {
        b<K, V> t10 = t();
        int i10 = 0;
        while (t10.hasNext()) {
            i10 += t10.k();
        }
        return i10;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final int j(K k10) {
        int d10;
        m();
        while (true) {
            int C = C(k10);
            d10 = ok.g.d(this.f56784e * 2, y() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.f56783d[C];
                if (i11 <= 0) {
                    if (this.f56785f >= w()) {
                        s(1);
                    } else {
                        int i12 = this.f56785f;
                        int i13 = i12 + 1;
                        this.f56785f = i13;
                        this.f56780a[i12] = k10;
                        this.f56782c[i12] = C;
                        this.f56783d[C] = i13;
                        this.f56788i = size() + 1;
                        H();
                        if (i10 > this.f56784e) {
                            this.f56784e = i10;
                        }
                        return i12;
                    }
                } else if (r.b(this.f56780a[i11 - 1], k10)) {
                    return -i11;
                } else {
                    i10++;
                    if (i10 > d10) {
                        I(y() * 2);
                        break;
                    }
                    int i14 = C - 1;
                    if (C == 0) {
                        C = y() - 1;
                    } else {
                        C = i14;
                    }
                }
            }
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return z();
    }

    public final Map<K, V> l() {
        m();
        this.f56792m = true;
        if (size() > 0) {
            return this;
        }
        d dVar = f56779o;
        r.e(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    public final void m() {
        if (!this.f56792m) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final boolean o(Collection<?> m10) {
        r.g(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!p((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean p(Map.Entry<? extends K, ? extends V> entry) {
        r.g(entry, "entry");
        int u10 = u(entry.getKey());
        if (u10 < 0) {
            return false;
        }
        V[] vArr = this.f56781b;
        r.d(vArr);
        return r.b(vArr[u10], entry.getValue());
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        m();
        int j10 = j(k10);
        V[] k11 = k();
        if (j10 < 0) {
            int i10 = (-j10) - 1;
            V v11 = k11[i10];
            k11[i10] = v10;
            return v11;
        }
        k11[j10] = v10;
        return null;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        r.g(from, "from");
        m();
        E(from.entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V remove(Object obj) {
        m();
        int u10 = u(obj);
        if (u10 < 0) {
            return null;
        }
        V[] vArr = this.f56781b;
        r.d(vArr);
        V v10 = vArr[u10];
        K(u10);
        return v10;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return A();
    }

    public final b<K, V> t() {
        return new b<>(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        b<K, V> t10 = t();
        int i10 = 0;
        while (t10.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            t10.j(sb2);
            i10++;
        }
        sb2.append("}");
        String sb3 = sb2.toString();
        r.f(sb3, "toString(...)");
        return sb3;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return B();
    }

    public final int w() {
        return this.f56780a.length;
    }

    public Set<Map.Entry<K, V>> x() {
        zj.e<K, V> eVar = this.f56791l;
        if (eVar == null) {
            zj.e<K, V> eVar2 = new zj.e<>(this);
            this.f56791l = eVar2;
            return eVar2;
        }
        return eVar;
    }

    public Set<K> z() {
        zj.f<K> fVar = this.f56789j;
        if (fVar == null) {
            zj.f<K> fVar2 = new zj.f<>(this);
            this.f56789j = fVar2;
            return fVar2;
        }
        return fVar;
    }

    public d() {
        this(8);
    }

    public d(int i10) {
        this(zj.c.d(i10), null, new int[i10], new int[f56778n.c(i10)], 2, 0);
    }
}
