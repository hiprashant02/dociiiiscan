package xj;
/* compiled from: UInt.kt */
/* loaded from: classes5.dex */
public final class x implements Comparable<x> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f54875b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f54876a;

    /* compiled from: UInt.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    private /* synthetic */ x(int i10) {
        this.f54876a = i10;
    }

    public static final /* synthetic */ x a(int i10) {
        return new x(i10);
    }

    public static boolean c(int i10, Object obj) {
        if (!(obj instanceof x) || i10 != ((x) obj).f()) {
            return false;
        }
        return true;
    }

    public static int d(int i10) {
        return Integer.hashCode(i10);
    }

    public static String e(int i10) {
        return String.valueOf(i10 & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(x xVar) {
        return g0.a(f(), xVar.f());
    }

    public boolean equals(Object obj) {
        return c(this.f54876a, obj);
    }

    public final /* synthetic */ int f() {
        return this.f54876a;
    }

    public int hashCode() {
        return d(this.f54876a);
    }

    public String toString() {
        return e(this.f54876a);
    }

    public static int b(int i10) {
        return i10;
    }
}
