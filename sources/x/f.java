package x;

import androidx.camera.core.i1;
import x.p0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* loaded from: classes.dex */
public final class f extends p0.b {

    /* renamed from: a  reason: collision with root package name */
    private final q0 f54485a;

    /* renamed from: b  reason: collision with root package name */
    private final i1 f54486b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(q0 q0Var, i1 i1Var) {
        if (q0Var != null) {
            this.f54485a = q0Var;
            if (i1Var != null) {
                this.f54486b = i1Var;
                return;
            }
            throw new NullPointerException("Null imageProxy");
        }
        throw new NullPointerException("Null processingRequest");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.p0.b
    public i1 a() {
        return this.f54486b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.p0.b
    public q0 b() {
        return this.f54485a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0.b)) {
            return false;
        }
        p0.b bVar = (p0.b) obj;
        if (this.f54485a.equals(bVar.b()) && this.f54486b.equals(bVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f54485a.hashCode() ^ 1000003) * 1000003) ^ this.f54486b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f54485a + ", imageProxy=" + this.f54486b + "}";
    }
}
