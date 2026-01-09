package x;

import androidx.camera.core.i1;
import x.x;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_Image2JpegBytes_In.java */
/* loaded from: classes.dex */
public final class c extends x.a {

    /* renamed from: a  reason: collision with root package name */
    private final f0.b0<i1> f54469a;

    /* renamed from: b  reason: collision with root package name */
    private final int f54470b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(f0.b0<i1> b0Var, int i10) {
        if (b0Var != null) {
            this.f54469a = b0Var;
            this.f54470b = i10;
            return;
        }
        throw new NullPointerException("Null packet");
    }

    @Override // x.x.a
    int a() {
        return this.f54470b;
    }

    @Override // x.x.a
    f0.b0<i1> b() {
        return this.f54469a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x.a)) {
            return false;
        }
        x.a aVar = (x.a) obj;
        if (this.f54469a.equals(aVar.b()) && this.f54470b == aVar.a()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f54469a.hashCode() ^ 1000003) * 1000003) ^ this.f54470b;
    }

    public String toString() {
        return "In{packet=" + this.f54469a + ", jpegQuality=" + this.f54470b + "}";
    }
}
