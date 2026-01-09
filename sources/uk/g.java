package uk;
/* compiled from: Channel.kt */
/* loaded from: classes5.dex */
public final class g<T> {

    /* renamed from: b  reason: collision with root package name */
    public static final b f53805b = new b(null);

    /* renamed from: c  reason: collision with root package name */
    private static final c f53806c = new c();

    /* renamed from: a  reason: collision with root package name */
    private final Object f53807a;

    /* compiled from: Channel.kt */
    /* loaded from: classes5.dex */
    public static final class a extends c {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f53808a;

        public a(Throwable th2) {
            this.f53808a = th2;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof a) && kotlin.jvm.internal.r.b(this.f53808a, ((a) obj).f53808a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            Throwable th2 = this.f53808a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // uk.g.c
        public String toString() {
            return "Closed(" + this.f53808a + ')';
        }
    }

    /* compiled from: Channel.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final <E> Object a(Throwable th2) {
            return g.c(new a(th2));
        }

        public final <E> Object b() {
            return g.c(g.f53806c);
        }

        public final <E> Object c(E e10) {
            return g.c(e10);
        }
    }

    /* compiled from: Channel.kt */
    /* loaded from: classes5.dex */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ g(Object obj) {
        this.f53807a = obj;
    }

    public static final /* synthetic */ g b(Object obj) {
        return new g(obj);
    }

    public static boolean d(Object obj, Object obj2) {
        if (!(obj2 instanceof g) || !kotlin.jvm.internal.r.b(obj, ((g) obj2).k())) {
            return false;
        }
        return true;
    }

    public static final Throwable e(Object obj) {
        a aVar;
        if (obj instanceof a) {
            aVar = (a) obj;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f53808a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    public static int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean h(Object obj) {
        return obj instanceof a;
    }

    public static final boolean i(Object obj) {
        return !(obj instanceof c);
    }

    public static String j(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f53807a, obj);
    }

    public int hashCode() {
        return g(this.f53807a);
    }

    public final /* synthetic */ Object k() {
        return this.f53807a;
    }

    public String toString() {
        return j(this.f53807a);
    }

    public static <T> Object c(Object obj) {
        return obj;
    }
}
