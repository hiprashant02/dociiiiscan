package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
/* compiled from: ShimmerDrawable.java */
/* loaded from: classes2.dex */
public final class b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f15947a = new a();

    /* renamed from: b  reason: collision with root package name */
    private final Paint f15948b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f15949c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f15950d;

    /* renamed from: e  reason: collision with root package name */
    private ValueAnimator f15951e;

    /* renamed from: f  reason: collision with root package name */
    private com.facebook.shimmer.a f15952f;

    /* compiled from: ShimmerDrawable.java */
    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.invalidateSelf();
        }
    }

    public b() {
        Paint paint = new Paint();
        this.f15948b = paint;
        this.f15949c = new Rect();
        this.f15950d = new Matrix();
        paint.setAntiAlias(true);
    }

    private float c(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    private void f() {
        com.facebook.shimmer.a aVar;
        Shader radialGradient;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (width != 0 && height != 0 && (aVar = this.f15952f) != null) {
            int d10 = aVar.d(width);
            int a10 = this.f15952f.a(height);
            com.facebook.shimmer.a aVar2 = this.f15952f;
            boolean z10 = true;
            if (aVar2.f15931g != 1) {
                int i10 = aVar2.f15928d;
                if (i10 != 1 && i10 != 3) {
                    z10 = false;
                }
                if (z10) {
                    d10 = 0;
                }
                if (!z10) {
                    a10 = 0;
                }
                float f10 = a10;
                com.facebook.shimmer.a aVar3 = this.f15952f;
                radialGradient = new LinearGradient(0.0f, 0.0f, d10, f10, aVar3.f15926b, aVar3.f15925a, Shader.TileMode.CLAMP);
            } else {
                float f11 = a10 / 2.0f;
                float max = (float) (Math.max(d10, a10) / Math.sqrt(2.0d));
                com.facebook.shimmer.a aVar4 = this.f15952f;
                radialGradient = new RadialGradient(d10 / 2.0f, f11, max, aVar4.f15926b, aVar4.f15925a, Shader.TileMode.CLAMP);
            }
            this.f15948b.setShader(radialGradient);
        }
    }

    private void g() {
        boolean z10;
        if (this.f15952f == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f15951e;
        if (valueAnimator != null) {
            z10 = valueAnimator.isStarted();
            this.f15951e.cancel();
            this.f15951e.removeAllUpdateListeners();
        } else {
            z10 = false;
        }
        com.facebook.shimmer.a aVar = this.f15952f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, ((float) (aVar.f15945u / aVar.f15944t)) + 1.0f);
        this.f15951e = ofFloat;
        ofFloat.setRepeatMode(this.f15952f.f15943s);
        this.f15951e.setRepeatCount(this.f15952f.f15942r);
        ValueAnimator valueAnimator2 = this.f15951e;
        com.facebook.shimmer.a aVar2 = this.f15952f;
        valueAnimator2.setDuration(aVar2.f15944t + aVar2.f15945u);
        this.f15951e.addUpdateListener(this.f15947a);
        if (z10) {
            this.f15951e.start();
        }
    }

    public boolean a() {
        ValueAnimator valueAnimator = this.f15951e;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        com.facebook.shimmer.a aVar;
        ValueAnimator valueAnimator = this.f15951e;
        if (valueAnimator != null && !valueAnimator.isStarted() && (aVar = this.f15952f) != null && aVar.f15940p && getCallback() != null) {
            this.f15951e.start();
        }
    }

    public void d(com.facebook.shimmer.a aVar) {
        PorterDuff.Mode mode;
        this.f15952f = aVar;
        if (aVar != null) {
            Paint paint = this.f15948b;
            if (this.f15952f.f15941q) {
                mode = PorterDuff.Mode.DST_IN;
            } else {
                mode = PorterDuff.Mode.SRC_IN;
            }
            paint.setXfermode(new PorterDuffXfermode(mode));
        }
        f();
        g();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f10;
        float c10;
        float c11;
        if (this.f15952f != null && this.f15948b.getShader() != null) {
            float tan = (float) Math.tan(Math.toRadians(this.f15952f.f15938n));
            float height = this.f15949c.height() + (this.f15949c.width() * tan);
            float width = this.f15949c.width() + (tan * this.f15949c.height());
            ValueAnimator valueAnimator = this.f15951e;
            float f11 = 0.0f;
            if (valueAnimator != null) {
                f10 = valueAnimator.getAnimatedFraction();
            } else {
                f10 = 0.0f;
            }
            int i10 = this.f15952f.f15928d;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        c11 = c(-width, width, f10);
                    } else {
                        c10 = c(height, -height, f10);
                    }
                } else {
                    c11 = c(width, -width, f10);
                }
                f11 = c11;
                c10 = 0.0f;
            } else {
                c10 = c(-height, height, f10);
            }
            this.f15950d.reset();
            this.f15950d.setRotate(this.f15952f.f15938n, this.f15949c.width() / 2.0f, this.f15949c.height() / 2.0f);
            this.f15950d.postTranslate(f11, c10);
            this.f15948b.getShader().setLocalMatrix(this.f15950d);
            canvas.drawRect(this.f15949c, this.f15948b);
        }
    }

    public void e() {
        if (this.f15951e != null && a()) {
            this.f15951e.cancel();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        com.facebook.shimmer.a aVar = this.f15952f;
        if (aVar != null && (aVar.f15939o || aVar.f15941q)) {
            return -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f15949c.set(0, 0, rect.width(), rect.height());
        f();
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
