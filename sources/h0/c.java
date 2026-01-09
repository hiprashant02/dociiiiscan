package h0;

import android.opengl.EGLSurface;
/* compiled from: AutoValue_OutputSurface.java */
/* loaded from: classes.dex */
final class c extends f {

    /* renamed from: a  reason: collision with root package name */
    private final EGLSurface f44106a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44107b;

    /* renamed from: c  reason: collision with root package name */
    private final int f44108c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface != null) {
            this.f44106a = eGLSurface;
            this.f44107b = i10;
            this.f44108c = i11;
            return;
        }
        throw new NullPointerException("Null eglSurface");
    }

    @Override // h0.f
    public EGLSurface a() {
        return this.f44106a;
    }

    @Override // h0.f
    public int b() {
        return this.f44108c;
    }

    @Override // h0.f
    public int c() {
        return this.f44107b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f44106a.equals(fVar.a()) && this.f44107b == fVar.c() && this.f44108c == fVar.b()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f44106a.hashCode() ^ 1000003) * 1000003) ^ this.f44107b) * 1000003) ^ this.f44108c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f44106a + ", width=" + this.f44107b + ", height=" + this.f44108c + "}";
    }
}
