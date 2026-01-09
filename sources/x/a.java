package x;

import android.graphics.Bitmap;
import x.i;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* loaded from: classes.dex */
public final class a extends i.b {

    /* renamed from: a  reason: collision with root package name */
    private final f0.b0<Bitmap> f54454a;

    /* renamed from: b  reason: collision with root package name */
    private final int f54455b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(f0.b0<Bitmap> b0Var, int i10) {
        if (b0Var != null) {
            this.f54454a = b0Var;
            this.f54455b = i10;
            return;
        }
        throw new NullPointerException("Null packet");
    }

    @Override // x.i.b
    int a() {
        return this.f54455b;
    }

    @Override // x.i.b
    f0.b0<Bitmap> b() {
        return this.f54454a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i.b)) {
            return false;
        }
        i.b bVar = (i.b) obj;
        if (this.f54454a.equals(bVar.b()) && this.f54455b == bVar.a()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f54454a.hashCode() ^ 1000003) * 1000003) ^ this.f54455b;
    }

    public String toString() {
        return "In{packet=" + this.f54454a + ", jpegQuality=" + this.f54455b + "}";
    }
}
