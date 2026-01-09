package d3;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
/* compiled from: LruArrayPool.java */
/* loaded from: classes.dex */
public final class i implements d3.b {

    /* renamed from: a  reason: collision with root package name */
    private final g<a, Object> f41285a = new g<>();

    /* renamed from: b  reason: collision with root package name */
    private final b f41286b = new b();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f41287c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, d3.a<?>> f41288d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final int f41289e;

    /* renamed from: f  reason: collision with root package name */
    private int f41290f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f41291a;

        /* renamed from: b  reason: collision with root package name */
        int f41292b;

        /* renamed from: c  reason: collision with root package name */
        private Class<?> f41293c;

        a(b bVar) {
            this.f41291a = bVar;
        }

        @Override // d3.m
        public void a() {
            this.f41291a.c(this);
        }

        void b(int i10, Class<?> cls) {
            this.f41292b = i10;
            this.f41293c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f41292b != aVar.f41292b || this.f41293c != aVar.f41293c) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i10;
            int i11 = this.f41292b * 31;
            Class<?> cls = this.f41293c;
            if (cls != null) {
                i10 = cls.hashCode();
            } else {
                i10 = 0;
            }
            return i11 + i10;
        }

        public String toString() {
            return "Key{size=" + this.f41292b + "array=" + this.f41293c + '}';
        }
    }

    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // d3.c
        /* renamed from: d */
        public a a() {
            return new a(this);
        }

        a e(int i10, Class<?> cls) {
            a b10 = b();
            b10.b(i10, cls);
            return b10;
        }
    }

    public i(int i10) {
        this.f41289e = i10;
    }

    private void f(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> m10 = m(cls);
        Integer num = m10.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                m10.remove(Integer.valueOf(i10));
                return;
            } else {
                m10.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void g() {
        h(this.f41289e);
    }

    private void h(int i10) {
        while (this.f41290f > i10) {
            Object f10 = this.f41285a.f();
            t3.k.d(f10);
            d3.a i11 = i(f10);
            this.f41290f -= i11.b(f10) * i11.a();
            f(i11.b(f10), f10.getClass());
            if (Log.isLoggable(i11.getTag(), 2)) {
                Log.v(i11.getTag(), "evicted: " + i11.b(f10));
            }
        }
    }

    private <T> d3.a<T> i(T t10) {
        return j(t10.getClass());
    }

    private <T> d3.a<T> j(Class<T> cls) {
        h hVar = (d3.a<T>) this.f41288d.get(cls);
        if (hVar == null) {
            if (cls.equals(int[].class)) {
                hVar = new h();
            } else if (cls.equals(byte[].class)) {
                hVar = new f();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f41288d.put(cls, hVar);
        }
        return hVar;
    }

    private <T> T k(a aVar) {
        return (T) this.f41285a.a(aVar);
    }

    private <T> T l(a aVar, Class<T> cls) {
        d3.a<T> j10 = j(cls);
        T t10 = (T) k(aVar);
        if (t10 != null) {
            this.f41290f -= j10.b(t10) * j10.a();
            f(j10.b(t10), cls);
        }
        if (t10 == null) {
            if (Log.isLoggable(j10.getTag(), 2)) {
                Log.v(j10.getTag(), "Allocated " + aVar.f41292b + " bytes");
            }
            return j10.newArray(aVar.f41292b);
        }
        return t10;
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f41287c.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f41287c.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    private boolean n() {
        int i10 = this.f41290f;
        if (i10 != 0 && this.f41289e / i10 < 2) {
            return false;
        }
        return true;
    }

    private boolean o(int i10) {
        if (i10 <= this.f41289e / 2) {
            return true;
        }
        return false;
    }

    private boolean p(int i10, Integer num) {
        if (num != null && (n() || num.intValue() <= i10 * 8)) {
            return true;
        }
        return false;
    }

    @Override // d3.b
    public synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                h(this.f41289e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // d3.b
    public synchronized void b() {
        h(0);
    }

    @Override // d3.b
    public synchronized <T> T c(int i10, Class<T> cls) {
        a e10;
        Integer ceilingKey = m(cls).ceilingKey(Integer.valueOf(i10));
        if (p(i10, ceilingKey)) {
            e10 = this.f41286b.e(ceilingKey.intValue(), cls);
        } else {
            e10 = this.f41286b.e(i10, cls);
        }
        return (T) l(e10, cls);
    }

    @Override // d3.b
    public synchronized <T> T d(int i10, Class<T> cls) {
        return (T) l(this.f41286b.e(i10, cls), cls);
    }

    @Override // d3.b
    public synchronized <T> void e(T t10) {
        Class<?> cls = t10.getClass();
        d3.a<T> j10 = j(cls);
        int b10 = j10.b(t10);
        int a10 = j10.a() * b10;
        if (!o(a10)) {
            return;
        }
        a e10 = this.f41286b.e(b10, cls);
        this.f41285a.d(e10, t10);
        NavigableMap<Integer, Integer> m10 = m(cls);
        Integer num = m10.get(Integer.valueOf(e10.f41292b));
        Integer valueOf = Integer.valueOf(e10.f41292b);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        m10.put(valueOf, Integer.valueOf(i10));
        this.f41290f += a10;
        g();
    }
}
