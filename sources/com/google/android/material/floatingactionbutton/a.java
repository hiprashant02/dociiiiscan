package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kb.k;
import kb.l;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BorderDrawable.java */
/* loaded from: classes3.dex */
public class a extends Drawable {

    /* renamed from: b  reason: collision with root package name */
    private final Paint f17317b;

    /* renamed from: h  reason: collision with root package name */
    float f17323h;

    /* renamed from: i  reason: collision with root package name */
    private int f17324i;

    /* renamed from: j  reason: collision with root package name */
    private int f17325j;

    /* renamed from: k  reason: collision with root package name */
    private int f17326k;

    /* renamed from: l  reason: collision with root package name */
    private int f17327l;

    /* renamed from: m  reason: collision with root package name */
    private int f17328m;

    /* renamed from: o  reason: collision with root package name */
    private k f17330o;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f17331p;

    /* renamed from: a  reason: collision with root package name */
    private final l f17316a = l.k();

    /* renamed from: c  reason: collision with root package name */
    private final Path f17318c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f17319d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final RectF f17320e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private final RectF f17321f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    private final b f17322g = new b();

    /* renamed from: n  reason: collision with root package name */
    private boolean f17329n = true;

    /* compiled from: BorderDrawable.java */
    /* loaded from: classes3.dex */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(k kVar) {
        this.f17330o = kVar;
        Paint paint = new Paint(1);
        this.f17317b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        Rect rect = this.f17319d;
        copyBounds(rect);
        float height = this.f17323h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{androidx.core.graphics.a.g(this.f17324i, this.f17328m), androidx.core.graphics.a.g(this.f17325j, this.f17328m), androidx.core.graphics.a.g(androidx.core.graphics.a.k(this.f17325j, 0), this.f17328m), androidx.core.graphics.a.g(androidx.core.graphics.a.k(this.f17327l, 0), this.f17328m), androidx.core.graphics.a.g(this.f17327l, this.f17328m), androidx.core.graphics.a.g(this.f17326k, this.f17328m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f17321f.set(getBounds());
        return this.f17321f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f17328m = colorStateList.getColorForState(getState(), this.f17328m);
        }
        this.f17331p = colorStateList;
        this.f17329n = true;
        invalidateSelf();
    }

    public void d(float f10) {
        if (this.f17323h != f10) {
            this.f17323h = f10;
            this.f17317b.setStrokeWidth(f10 * 1.3333f);
            this.f17329n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f17329n) {
            this.f17317b.setShader(a());
            this.f17329n = false;
        }
        float strokeWidth = this.f17317b.getStrokeWidth() / 2.0f;
        copyBounds(this.f17319d);
        this.f17320e.set(this.f17319d);
        float min = Math.min(this.f17330o.r().a(b()), this.f17320e.width() / 2.0f);
        if (this.f17330o.u(b())) {
            this.f17320e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f17320e, min, min, this.f17317b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i10, int i11, int i12, int i13) {
        this.f17324i = i10;
        this.f17325j = i11;
        this.f17326k = i12;
        this.f17327l = i13;
    }

    public void f(k kVar) {
        this.f17330o = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f17322g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f17323h > 0.0f) {
            return -3;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f17330o.u(b())) {
            outline.setRoundRect(getBounds(), this.f17330o.r().a(b()));
            return;
        }
        copyBounds(this.f17319d);
        this.f17320e.set(this.f17319d);
        this.f17316a.d(this.f17330o, 1.0f, this.f17320e, this.f17318c);
        cb.b.f(outline, this.f17318c);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (this.f17330o.u(b())) {
            int round = Math.round(this.f17323h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f17331p;
        if ((colorStateList != null && colorStateList.isStateful()) || super.isStateful()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f17329n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f17331p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f17328m)) != this.f17328m) {
            this.f17329n = true;
            this.f17328m = colorForState;
        }
        if (this.f17329n) {
            invalidateSelf();
        }
        return this.f17329n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f17317b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17317b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
