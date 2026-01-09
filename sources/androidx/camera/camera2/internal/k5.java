package androidx.camera.camera2.internal;

import com.ironsource.b9;
/* compiled from: ZoomStateImpl.java */
/* loaded from: classes.dex */
class k5 implements androidx.camera.core.v2 {

    /* renamed from: a  reason: collision with root package name */
    private float f2363a;

    /* renamed from: b  reason: collision with root package name */
    private final float f2364b;

    /* renamed from: c  reason: collision with root package name */
    private final float f2365c;

    /* renamed from: d  reason: collision with root package name */
    private float f2366d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k5(float f10, float f11) {
        this.f2364b = f10;
        this.f2365c = f11;
    }

    private float e(float f10) {
        float f11 = this.f2364b;
        float f12 = this.f2365c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    @Override // androidx.camera.core.v2
    public float a() {
        return this.f2364b;
    }

    @Override // androidx.camera.core.v2
    public float b() {
        return this.f2366d;
    }

    @Override // androidx.camera.core.v2
    public float c() {
        return this.f2365c;
    }

    @Override // androidx.camera.core.v2
    public float d() {
        return this.f2363a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(float f10) {
        if (f10 <= this.f2364b && f10 >= this.f2365c) {
            this.f2363a = f10;
            this.f2366d = e(f10);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f2365c + " , " + this.f2364b + b9.i.f23668e);
    }
}
