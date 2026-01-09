package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
/* compiled from: RoundRectDrawable.java */
/* loaded from: classes.dex */
class d extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private float f3600a;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f3602c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f3603d;

    /* renamed from: e  reason: collision with root package name */
    private float f3604e;

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f3607h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuffColorFilter f3608i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f3609j;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3605f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f3606g = true;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f3610k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f3601b = new Paint(5);

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(ColorStateList colorStateList, float f10) {
        this.f3600a = f10;
        e(colorStateList);
        this.f3602c = new RectF();
        this.f3603d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f3607h = colorStateList;
        this.f3601b.setColor(colorStateList.getColorForState(getState(), this.f3607h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f3602c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f3603d.set(rect);
        if (this.f3605f) {
            float b10 = e.b(this.f3604e, this.f3600a, this.f3606g);
            this.f3603d.inset((int) Math.ceil(e.a(this.f3604e, this.f3600a, this.f3606g)), (int) Math.ceil(b10));
            this.f3602c.set(this.f3603d);
        }
    }

    public ColorStateList b() {
        return this.f3607h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f3604e;
    }

    public float d() {
        return this.f3600a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f3601b;
        if (this.f3608i != null && paint.getColorFilter() == null) {
            paint.setColorFilter(this.f3608i);
            z10 = true;
        } else {
            z10 = false;
        }
        RectF rectF = this.f3602c;
        float f10 = this.f3600a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f3604e && this.f3605f == z10 && this.f3606g == z11) {
            return;
        }
        this.f3604e = f10;
        this.f3605f = z10;
        this.f3606g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f3603d, this.f3600a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(float f10) {
        if (f10 == this.f3600a) {
            return;
        }
        this.f3600a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3609j;
        if ((colorStateList2 != null && colorStateList2.isStateful()) || (((colorStateList = this.f3607h) != null && colorStateList.isStateful()) || super.isStateful())) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3607h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState != this.f3601b.getColor()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f3601b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3609j;
        if (colorStateList2 != null && (mode = this.f3610k) != null) {
            this.f3608i = a(colorStateList2, mode);
            return true;
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f3601b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3601b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3609j = colorStateList;
        this.f3608i = a(colorStateList, this.f3610k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3610k = mode;
        this.f3608i = a(this.f3609j, mode);
        invalidateSelf();
    }
}
