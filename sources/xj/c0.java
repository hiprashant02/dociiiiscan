package xj;
/* compiled from: UShort.kt */
/* loaded from: classes5.dex */
public final class c0 implements Comparable<c0> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f54834b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final short f54835a;

    /* compiled from: UShort.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    private /* synthetic */ c0(short s10) {
        this.f54835a = s10;
    }

    public static final /* synthetic */ c0 a(short s10) {
        return new c0(s10);
    }

    public static boolean c(short s10, Object obj) {
        if (!(obj instanceof c0) || s10 != ((c0) obj).f()) {
            return false;
        }
        return true;
    }

    public static int d(short s10) {
        return Short.hashCode(s10);
    }

    public static String e(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(c0 c0Var) {
        return kotlin.jvm.internal.r.i(f() & 65535, c0Var.f() & 65535);
    }

    public boolean equals(Object obj) {
        return c(this.f54835a, obj);
    }

    public final /* synthetic */ short f() {
        return this.f54835a;
    }

    public int hashCode() {
        return d(this.f54835a);
    }

    public String toString() {
        return e(this.f54835a);
    }

    public static short b(short s10) {
        return s10;
    }
}
