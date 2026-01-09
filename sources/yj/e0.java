package yj;
/* compiled from: IndexedValue.kt */
/* loaded from: classes5.dex */
public final class e0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f55364a;

    /* renamed from: b  reason: collision with root package name */
    private final T f55365b;

    public e0(int i10, T t10) {
        this.f55364a = i10;
        this.f55365b = t10;
    }

    public final int a() {
        return this.f55364a;
    }

    public final T b() {
        return this.f55365b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (this.f55364a == e0Var.f55364a && kotlin.jvm.internal.r.b(this.f55365b, e0Var.f55365b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f55364a) * 31;
        T t10 = this.f55365b;
        if (t10 == null) {
            hashCode = 0;
        } else {
            hashCode = t10.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "IndexedValue(index=" + this.f55364a + ", value=" + this.f55365b + ')';
    }
}
