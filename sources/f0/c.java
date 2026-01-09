package f0;

import f0.v0;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* loaded from: classes.dex */
public final class c extends v0.b {

    /* renamed from: a  reason: collision with root package name */
    private final n0 f42338a;

    /* renamed from: b  reason: collision with root package name */
    private final List<h0.e> f42339b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(n0 n0Var, List<h0.e> list) {
        if (n0Var != null) {
            this.f42338a = n0Var;
            if (list != null) {
                this.f42339b = list;
                return;
            }
            throw new NullPointerException("Null outConfigs");
        }
        throw new NullPointerException("Null surfaceEdge");
    }

    @Override // f0.v0.b
    public List<h0.e> a() {
        return this.f42339b;
    }

    @Override // f0.v0.b
    public n0 b() {
        return this.f42338a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0.b)) {
            return false;
        }
        v0.b bVar = (v0.b) obj;
        if (this.f42338a.equals(bVar.b()) && this.f42339b.equals(bVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42338a.hashCode() ^ 1000003) * 1000003) ^ this.f42339b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f42338a + ", outConfigs=" + this.f42339b + "}";
    }
}
