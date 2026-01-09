package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.p4;
/* compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* loaded from: classes.dex */
final class e extends p4.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f2233a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2234b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f2235c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f2236d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i10, int i11, boolean z10, boolean z11) {
        this.f2233a = i10;
        this.f2234b = i11;
        this.f2235c = z10;
        this.f2236d = z11;
    }

    @Override // androidx.camera.camera2.internal.p4.b
    int a() {
        return this.f2233a;
    }

    @Override // androidx.camera.camera2.internal.p4.b
    int b() {
        return this.f2234b;
    }

    @Override // androidx.camera.camera2.internal.p4.b
    boolean c() {
        return this.f2235c;
    }

    @Override // androidx.camera.camera2.internal.p4.b
    boolean d() {
        return this.f2236d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p4.b)) {
            return false;
        }
        p4.b bVar = (p4.b) obj;
        if (this.f2233a == bVar.a() && this.f2234b == bVar.b() && this.f2235c == bVar.c() && this.f2236d == bVar.d()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11 = (((this.f2233a ^ 1000003) * 1000003) ^ this.f2234b) * 1000003;
        int i12 = 1231;
        if (this.f2235c) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i13 = (i11 ^ i10) * 1000003;
        if (!this.f2236d) {
            i12 = 1237;
        }
        return i13 ^ i12;
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f2233a + ", requiredMaxBitDepth=" + this.f2234b + ", previewStabilizationOn=" + this.f2235c + ", ultraHdrOn=" + this.f2236d + "}";
    }
}
