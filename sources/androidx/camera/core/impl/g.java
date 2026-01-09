package androidx.camera.core.impl;
/* compiled from: AutoValue_OutputSurfaceConfiguration.java */
/* loaded from: classes.dex */
final class g extends o1 {

    /* renamed from: a  reason: collision with root package name */
    private final n1 f2932a;

    /* renamed from: b  reason: collision with root package name */
    private final n1 f2933b;

    /* renamed from: c  reason: collision with root package name */
    private final n1 f2934c;

    /* renamed from: d  reason: collision with root package name */
    private final n1 f2935d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(n1 n1Var, n1 n1Var2, n1 n1Var3, n1 n1Var4) {
        if (n1Var != null) {
            this.f2932a = n1Var;
            if (n1Var2 != null) {
                this.f2933b = n1Var2;
                this.f2934c = n1Var3;
                this.f2935d = n1Var4;
                return;
            }
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        throw new NullPointerException("Null previewOutputSurface");
    }

    @Override // androidx.camera.core.impl.o1
    public n1 b() {
        return this.f2934c;
    }

    @Override // androidx.camera.core.impl.o1
    public n1 c() {
        return this.f2933b;
    }

    @Override // androidx.camera.core.impl.o1
    public n1 d() {
        return this.f2935d;
    }

    @Override // androidx.camera.core.impl.o1
    public n1 e() {
        return this.f2932a;
    }

    public boolean equals(Object obj) {
        n1 n1Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        if (this.f2932a.equals(o1Var.e()) && this.f2933b.equals(o1Var.c()) && ((n1Var = this.f2934c) != null ? n1Var.equals(o1Var.b()) : o1Var.b() == null)) {
            n1 n1Var2 = this.f2935d;
            if (n1Var2 == null) {
                if (o1Var.d() == null) {
                    return true;
                }
            } else if (n1Var2.equals(o1Var.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((this.f2932a.hashCode() ^ 1000003) * 1000003) ^ this.f2933b.hashCode()) * 1000003;
        n1 n1Var = this.f2934c;
        int i10 = 0;
        if (n1Var == null) {
            hashCode = 0;
        } else {
            hashCode = n1Var.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        n1 n1Var2 = this.f2935d;
        if (n1Var2 != null) {
            i10 = n1Var2.hashCode();
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f2932a + ", imageCaptureOutputSurface=" + this.f2933b + ", imageAnalysisOutputSurface=" + this.f2934c + ", postviewOutputSurface=" + this.f2935d + "}";
    }
}
