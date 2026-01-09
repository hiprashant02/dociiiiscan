package i2;
/* compiled from: SystemIdInfo.kt */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final String f44762a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44763b;

    /* renamed from: c  reason: collision with root package name */
    public final int f44764c;

    public i(String workSpecId, int i10, int i11) {
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        this.f44762a = workSpecId;
        this.f44763b = i10;
        this.f44764c = i11;
    }

    public final int a() {
        return this.f44763b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (kotlin.jvm.internal.r.b(this.f44762a, iVar.f44762a) && this.f44763b == iVar.f44763b && this.f44764c == iVar.f44764c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.f44762a.hashCode() * 31) + Integer.hashCode(this.f44763b)) * 31) + Integer.hashCode(this.f44764c);
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f44762a + ", generation=" + this.f44763b + ", systemId=" + this.f44764c + ')';
    }
}
