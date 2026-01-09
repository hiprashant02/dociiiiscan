package androidx.camera.core;

import android.graphics.Matrix;
/* compiled from: AutoValue_ImmutableImageInfo.java */
/* loaded from: classes.dex */
final class h extends l1 {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.i2 f2809a;

    /* renamed from: b  reason: collision with root package name */
    private final long f2810b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2811c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f2812d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(androidx.camera.core.impl.i2 i2Var, long j10, int i10, Matrix matrix) {
        if (i2Var != null) {
            this.f2809a = i2Var;
            this.f2810b = j10;
            this.f2811c = i10;
            if (matrix != null) {
                this.f2812d = matrix;
                return;
            }
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        throw new NullPointerException("Null tagBundle");
    }

    @Override // androidx.camera.core.l1, androidx.camera.core.e1
    public long a() {
        return this.f2810b;
    }

    @Override // androidx.camera.core.l1, androidx.camera.core.e1
    public androidx.camera.core.impl.i2 c() {
        return this.f2809a;
    }

    @Override // androidx.camera.core.l1, androidx.camera.core.e1
    public int d() {
        return this.f2811c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        if (this.f2809a.equals(l1Var.c()) && this.f2810b == l1Var.a() && this.f2811c == l1Var.d() && this.f2812d.equals(l1Var.f())) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.l1
    public Matrix f() {
        return this.f2812d;
    }

    public int hashCode() {
        long j10 = this.f2810b;
        return ((((((this.f2809a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f2811c) * 1000003) ^ this.f2812d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f2809a + ", timestamp=" + this.f2810b + ", rotationDegrees=" + this.f2811c + ", sensorToBufferTransformMatrix=" + this.f2812d + "}";
    }
}
