package kotlin.jvm.internal;
/* compiled from: PackageReference.kt */
/* loaded from: classes5.dex */
public final class x implements g {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f48072a;

    /* renamed from: b  reason: collision with root package name */
    private final String f48073b;

    public x(Class<?> jClass, String moduleName) {
        r.g(jClass, "jClass");
        r.g(moduleName, "moduleName");
        this.f48072a = jClass;
        this.f48073b = moduleName;
    }

    @Override // kotlin.jvm.internal.g
    public Class<?> a() {
        return this.f48072a;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof x) && r.b(a(), ((x) obj).a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a() + " (Kotlin reflection is not available)";
    }
}
