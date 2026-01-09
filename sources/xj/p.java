package xj;

import java.io.Serializable;
/* compiled from: Result.kt */
/* loaded from: classes5.dex */
public final class p<T> implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final a f54856b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Object f54857a;

    /* compiled from: Result.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: Result.kt */
    /* loaded from: classes5.dex */
    public static final class b implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f54858a;

        public b(Throwable exception) {
            kotlin.jvm.internal.r.g(exception, "exception");
            this.f54858a = exception;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof b) && kotlin.jvm.internal.r.b(this.f54858a, ((b) obj).f54858a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f54858a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f54858a + ')';
        }
    }

    private /* synthetic */ p(Object obj) {
        this.f54857a = obj;
    }

    public static final /* synthetic */ p a(Object obj) {
        return new p(obj);
    }

    public static boolean c(Object obj, Object obj2) {
        if (!(obj2 instanceof p) || !kotlin.jvm.internal.r.b(obj, ((p) obj2).j())) {
            return false;
        }
        return true;
    }

    public static final boolean d(Object obj, Object obj2) {
        return kotlin.jvm.internal.r.b(obj, obj2);
    }

    public static final Throwable e(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f54858a;
        }
        return null;
    }

    public static int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean g(Object obj) {
        return obj instanceof b;
    }

    public static final boolean h(Object obj) {
        return !(obj instanceof b);
    }

    public static String i(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f54857a, obj);
    }

    public int hashCode() {
        return f(this.f54857a);
    }

    public final /* synthetic */ Object j() {
        return this.f54857a;
    }

    public String toString() {
        return i(this.f54857a);
    }

    public static <T> Object b(Object obj) {
        return obj;
    }
}
