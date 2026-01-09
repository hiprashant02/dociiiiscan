package com.theartofdev.edmodo.cropper;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CropImageAnimation.java */
/* loaded from: classes4.dex */
public final class d extends Animation implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f40830a;

    /* renamed from: b  reason: collision with root package name */
    private final CropOverlayView f40831b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f40832c = new float[8];

    /* renamed from: d  reason: collision with root package name */
    private final float[] f40833d = new float[8];

    /* renamed from: e  reason: collision with root package name */
    private final RectF f40834e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private final RectF f40835f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    private final float[] f40836g = new float[9];

    /* renamed from: h  reason: collision with root package name */
    private final float[] f40837h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    private final RectF f40838i = new RectF();

    /* renamed from: j  reason: collision with root package name */
    private final float[] f40839j = new float[8];

    /* renamed from: k  reason: collision with root package name */
    private final float[] f40840k = new float[9];

    public d(ImageView imageView, CropOverlayView cropOverlayView) {
        this.f40830a = imageView;
        this.f40831b = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    public void a(float[] fArr, Matrix matrix) {
        System.arraycopy(fArr, 0, this.f40833d, 0, 8);
        this.f40835f.set(this.f40831b.getCropWindowRect());
        matrix.getValues(this.f40837h);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.f40838i;
        RectF rectF2 = this.f40834e;
        float f11 = rectF2.left;
        RectF rectF3 = this.f40835f;
        rectF.left = f11 + ((rectF3.left - f11) * f10);
        float f12 = rectF2.top;
        rectF.top = f12 + ((rectF3.top - f12) * f10);
        float f13 = rectF2.right;
        rectF.right = f13 + ((rectF3.right - f13) * f10);
        float f14 = rectF2.bottom;
        rectF.bottom = f14 + ((rectF3.bottom - f14) * f10);
        this.f40831b.setCropWindowRect(rectF);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            fArr = this.f40839j;
            if (i11 >= fArr.length) {
                break;
            }
            float f15 = this.f40832c[i11];
            fArr[i11] = f15 + ((this.f40833d[i11] - f15) * f10);
            i11++;
        }
        this.f40831b.s(fArr, this.f40830a.getWidth(), this.f40830a.getHeight());
        while (true) {
            float[] fArr2 = this.f40840k;
            if (i10 < fArr2.length) {
                float f16 = this.f40836g[i10];
                fArr2[i10] = f16 + ((this.f40837h[i10] - f16) * f10);
                i10++;
            } else {
                Matrix imageMatrix = this.f40830a.getImageMatrix();
                imageMatrix.setValues(this.f40840k);
                this.f40830a.setImageMatrix(imageMatrix);
                this.f40830a.invalidate();
                this.f40831b.invalidate();
                return;
            }
        }
    }

    public void b(float[] fArr, Matrix matrix) {
        reset();
        System.arraycopy(fArr, 0, this.f40832c, 0, 8);
        this.f40834e.set(this.f40831b.getCropWindowRect());
        matrix.getValues(this.f40836g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f40830a.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
