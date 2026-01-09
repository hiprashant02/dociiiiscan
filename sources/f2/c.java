package f2;
/* compiled from: NetworkState.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f42485a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f42486b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f42487c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f42488d;

    public c(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f42485a = z10;
        this.f42486b = z11;
        this.f42487c = z12;
        this.f42488d = z13;
    }

    public final boolean a() {
        return this.f42485a;
    }

    public final boolean b() {
        return this.f42487c;
    }

    public final boolean c() {
        return this.f42488d;
    }

    public final boolean d() {
        return this.f42486b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f42485a == cVar.f42485a && this.f42486b == cVar.f42486b && this.f42487c == cVar.f42487c && this.f42488d == cVar.f42488d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    public int hashCode() {
        boolean z10 = this.f42485a;
        int i10 = 1;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        ?? r22 = this.f42486b;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r23 = this.f42487c;
        int i14 = r23;
        if (r23 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        boolean z11 = this.f42488d;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        return i15 + i10;
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f42485a + ", isValidated=" + this.f42486b + ", isMetered=" + this.f42487c + ", isNotRoaming=" + this.f42488d + ')';
    }
}
