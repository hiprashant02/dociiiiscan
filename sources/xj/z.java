package xj;
/* compiled from: ULong.kt */
/* loaded from: classes5.dex */
public final class z implements Comparable<z> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f54880b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final long f54881a;

    /* compiled from: ULong.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    private /* synthetic */ z(long j10) {
        this.f54881a = j10;
    }

    public static final /* synthetic */ z a(long j10) {
        return new z(j10);
    }

    public static boolean c(long j10, Object obj) {
        if (!(obj instanceof z) || j10 != ((z) obj).f()) {
            return false;
        }
        return true;
    }

    public static int d(long j10) {
        return Long.hashCode(j10);
    }

    public static String e(long j10) {
        return g0.c(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(z zVar) {
        return g0.b(f(), zVar.f());
    }

    public boolean equals(Object obj) {
        return c(this.f54881a, obj);
    }

    public final /* synthetic */ long f() {
        return this.f54881a;
    }

    public int hashCode() {
        return d(this.f54881a);
    }

    public String toString() {
        return e(this.f54881a);
    }

    public static long b(long j10) {
        return j10;
    }
}
