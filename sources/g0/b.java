package g0;

import f0.n0;
import g0.r;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* loaded from: classes.dex */
public final class b extends r.b {

    /* renamed from: a  reason: collision with root package name */
    private final n0 f42667a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f42668b;

    /* renamed from: c  reason: collision with root package name */
    private final List<d> f42669c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(n0 n0Var, n0 n0Var2, List<d> list) {
        if (n0Var != null) {
            this.f42667a = n0Var;
            if (n0Var2 != null) {
                this.f42668b = n0Var2;
                if (list != null) {
                    this.f42669c = list;
                    return;
                }
                throw new NullPointerException("Null outConfigs");
            }
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        throw new NullPointerException("Null primarySurfaceEdge");
    }

    @Override // g0.r.b
    public List<d> a() {
        return this.f42669c;
    }

    @Override // g0.r.b
    public n0 b() {
        return this.f42667a;
    }

    @Override // g0.r.b
    public n0 c() {
        return this.f42668b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r.b)) {
            return false;
        }
        r.b bVar = (r.b) obj;
        if (this.f42667a.equals(bVar.b()) && this.f42668b.equals(bVar.c()) && this.f42669c.equals(bVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f42667a.hashCode() ^ 1000003) * 1000003) ^ this.f42668b.hashCode()) * 1000003) ^ this.f42669c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f42667a + ", secondarySurfaceEdge=" + this.f42668b + ", outConfigs=" + this.f42669c + "}";
    }
}
