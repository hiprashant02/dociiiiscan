package i2;
/* compiled from: WorkSpec.kt */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final String f44772a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44773b;

    public m(String workSpecId, int i10) {
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        this.f44772a = workSpecId;
        this.f44773b = i10;
    }

    public final int a() {
        return this.f44773b;
    }

    public final String b() {
        return this.f44772a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (kotlin.jvm.internal.r.b(this.f44772a, mVar.f44772a) && this.f44773b == mVar.f44773b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f44772a.hashCode() * 31) + Integer.hashCode(this.f44773b);
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f44772a + ", generation=" + this.f44773b + ')';
    }
}
