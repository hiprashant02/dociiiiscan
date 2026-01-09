package hc;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: Component.java */
/* loaded from: classes2.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f44410a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<a0<? super T>> f44411b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<q> f44412c;

    /* renamed from: d  reason: collision with root package name */
    private final int f44413d;

    /* renamed from: e  reason: collision with root package name */
    private final int f44414e;

    /* renamed from: f  reason: collision with root package name */
    private final g<T> f44415f;

    /* renamed from: g  reason: collision with root package name */
    private final Set<Class<?>> f44416g;

    public static <T> b<T> c(a0<T> a0Var) {
        return new b<>(a0Var, new a0[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(a0<T> a0Var, a0<? super T>... a0VarArr) {
        return new b<>(a0Var, a0VarArr);
    }

    public static <T> b<T> e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> c<T> l(T t10, Class<T> cls) {
        return m(cls).f(new hc.b(t10)).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return e(cls).g();
    }

    @SafeVarargs
    public static <T> c<T> s(T t10, Class<T> cls, Class<? super T>... clsArr) {
        return f(cls, clsArr).f(new hc.a(t10)).d();
    }

    public Set<q> g() {
        return this.f44412c;
    }

    public g<T> h() {
        return this.f44415f;
    }

    public String i() {
        return this.f44410a;
    }

    public Set<a0<? super T>> j() {
        return this.f44411b;
    }

    public Set<Class<?>> k() {
        return this.f44416g;
    }

    public boolean n() {
        if (this.f44413d == 1) {
            return true;
        }
        return false;
    }

    public boolean o() {
        if (this.f44413d == 2) {
            return true;
        }
        return false;
    }

    public boolean p() {
        if (this.f44414e == 0) {
            return true;
        }
        return false;
    }

    public c<T> t(g<T> gVar) {
        return new c<>(this.f44410a, this.f44411b, this.f44412c, this.f44413d, this.f44414e, gVar, this.f44416g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f44411b.toArray()) + ">{" + this.f44413d + ", type=" + this.f44414e + ", deps=" + Arrays.toString(this.f44412c.toArray()) + "}";
    }

    /* compiled from: Component.java */
    /* loaded from: classes2.dex */
    public static class b<T> {

        /* renamed from: a  reason: collision with root package name */
        private String f44417a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<a0<? super T>> f44418b;

        /* renamed from: c  reason: collision with root package name */
        private final Set<q> f44419c;

        /* renamed from: d  reason: collision with root package name */
        private int f44420d;

        /* renamed from: e  reason: collision with root package name */
        private int f44421e;

        /* renamed from: f  reason: collision with root package name */
        private g<T> f44422f;

        /* renamed from: g  reason: collision with root package name */
        private final Set<Class<?>> f44423g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> g() {
            this.f44421e = 1;
            return this;
        }

        private b<T> i(int i10) {
            boolean z10;
            if (this.f44420d == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            z.d(z10, "Instantiation type has already been set.");
            this.f44420d = i10;
            return this;
        }

        private void j(a0<?> a0Var) {
            z.a(!this.f44418b.contains(a0Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            z.c(qVar, "Null dependency");
            j(qVar.c());
            this.f44419c.add(qVar);
            return this;
        }

        public b<T> c() {
            return i(1);
        }

        public c<T> d() {
            boolean z10;
            if (this.f44422f != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            z.d(z10, "Missing required property: factory.");
            return new c<>(this.f44417a, new HashSet(this.f44418b), new HashSet(this.f44419c), this.f44420d, this.f44421e, this.f44422f, this.f44423g);
        }

        public b<T> e() {
            return i(2);
        }

        public b<T> f(g<T> gVar) {
            this.f44422f = (g) z.c(gVar, "Null factory");
            return this;
        }

        public b<T> h(String str) {
            this.f44417a = str;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f44417a = null;
            HashSet hashSet = new HashSet();
            this.f44418b = hashSet;
            this.f44419c = new HashSet();
            this.f44420d = 0;
            this.f44421e = 0;
            this.f44423g = new HashSet();
            z.c(cls, "Null interface");
            hashSet.add(a0.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                z.c(cls2, "Null interface");
                this.f44418b.add(a0.b(cls2));
            }
        }

        @SafeVarargs
        private b(a0<T> a0Var, a0<? super T>... a0VarArr) {
            this.f44417a = null;
            HashSet hashSet = new HashSet();
            this.f44418b = hashSet;
            this.f44419c = new HashSet();
            this.f44420d = 0;
            this.f44421e = 0;
            this.f44423g = new HashSet();
            z.c(a0Var, "Null interface");
            hashSet.add(a0Var);
            for (a0<? super T> a0Var2 : a0VarArr) {
                z.c(a0Var2, "Null interface");
            }
            Collections.addAll(this.f44418b, a0VarArr);
        }
    }

    private c(String str, Set<a0<? super T>> set, Set<q> set2, int i10, int i11, g<T> gVar, Set<Class<?>> set3) {
        this.f44410a = str;
        this.f44411b = Collections.unmodifiableSet(set);
        this.f44412c = Collections.unmodifiableSet(set2);
        this.f44413d = i10;
        this.f44414e = i11;
        this.f44415f = gVar;
        this.f44416g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object q(Object obj, d dVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object r(Object obj, d dVar) {
        return obj;
    }
}
