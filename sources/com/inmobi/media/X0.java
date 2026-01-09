package com.inmobi.media;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;
/* loaded from: classes4.dex */
public final class X0 extends Animation {

    /* renamed from: b  reason: collision with root package name */
    public final float f22063b;

    /* renamed from: c  reason: collision with root package name */
    public final float f22064c;

    /* renamed from: e  reason: collision with root package name */
    public Camera f22066e;

    /* renamed from: a  reason: collision with root package name */
    public final float f22062a = 90.0f;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22065d = true;

    public X0(float f10, float f11) {
        this.f22063b = f10;
        this.f22064c = f11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation t10) {
        kotlin.jvm.internal.r.g(t10, "t");
        float f11 = ((this.f22062a - 0.0f) * f10) + 0.0f;
        float f12 = this.f22063b;
        float f13 = this.f22064c;
        Camera camera = this.f22066e;
        Matrix matrix = t10.getMatrix();
        if (camera != null) {
            camera.save();
            if (this.f22065d) {
                camera.translate(0.0f, 0.0f, f10 * 0.0f);
            } else {
                camera.translate(0.0f, 0.0f, (1.0f - f10) * 0.0f);
            }
            camera.rotateY(f11);
            camera.getMatrix(matrix);
            camera.restore();
        }
        matrix.preTranslate(-f12, -f13);
        matrix.postTranslate(f12, f13);
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i10, int i11, int i12, int i13) {
        super.initialize(i10, i11, i12, i13);
        this.f22066e = new Camera();
    }
}
