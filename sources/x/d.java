package x;

import androidx.camera.core.d1;
import x.b0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_JpegBytes2Disk_In.java */
/* loaded from: classes.dex */
public final class d extends b0.a {

    /* renamed from: a  reason: collision with root package name */
    private final f0.b0<byte[]> f54473a;

    /* renamed from: b  reason: collision with root package name */
    private final d1.g f54474b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(f0.b0<byte[]> b0Var, d1.g gVar) {
        if (b0Var != null) {
            this.f54473a = b0Var;
            if (gVar != null) {
                this.f54474b = gVar;
                return;
            }
            throw new NullPointerException("Null outputFileOptions");
        }
        throw new NullPointerException("Null packet");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.b0.a
    public d1.g a() {
        return this.f54474b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.b0.a
    public f0.b0<byte[]> b() {
        return this.f54473a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a)) {
            return false;
        }
        b0.a aVar = (b0.a) obj;
        if (this.f54473a.equals(aVar.b()) && this.f54474b.equals(aVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f54473a.hashCode() ^ 1000003) * 1000003) ^ this.f54474b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f54473a + ", outputFileOptions=" + this.f54474b + "}";
    }
}
