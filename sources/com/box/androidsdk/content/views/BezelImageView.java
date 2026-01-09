package com.box.androidsdk.content.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.box.sdk.android.R$styleable;
/* loaded from: classes.dex */
public class BezelImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Paint f9435a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f9436b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f9437c;

    /* renamed from: d  reason: collision with root package name */
    private RectF f9438d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f9439e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f9440f;

    /* renamed from: g  reason: collision with root package name */
    private ColorMatrixColorFilter f9441g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9442h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9443i;

    /* renamed from: j  reason: collision with root package name */
    private Bitmap f9444j;

    /* renamed from: k  reason: collision with root package name */
    private int f9445k;

    /* renamed from: l  reason: collision with root package name */
    private int f9446l;

    public BezelImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9439e;
        if (drawable != null && drawable.isStateful()) {
            this.f9439e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f9440f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f9440f.setState(getDrawableState());
        }
        if (isDuplicateParentStateEnabled()) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable != this.f9439e && drawable != this.f9440f) {
            super.invalidateDrawable(drawable);
        } else {
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        Rect rect = this.f9437c;
        if (rect == null) {
            return;
        }
        int width = rect.width();
        int height = this.f9437c.height();
        if (width != 0 && height != 0) {
            if (!this.f9443i || width != this.f9445k || height != this.f9446l) {
                if (width == this.f9445k && height == this.f9446l) {
                    this.f9444j.eraseColor(0);
                } else {
                    this.f9444j.recycle();
                    this.f9444j = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    this.f9445k = width;
                    this.f9446l = height;
                }
                Canvas canvas2 = new Canvas(this.f9444j);
                if (this.f9440f != null) {
                    int save = canvas2.save();
                    this.f9440f.draw(canvas2);
                    Paint paint = this.f9436b;
                    if (this.f9442h && isPressed()) {
                        colorMatrixColorFilter = this.f9441g;
                    } else {
                        colorMatrixColorFilter = null;
                    }
                    paint.setColorFilter(colorMatrixColorFilter);
                    canvas2.saveLayer(this.f9438d, this.f9436b, 12);
                    super.onDraw(canvas2);
                    canvas2.restoreToCount(save);
                } else if (this.f9442h && isPressed()) {
                    int save2 = canvas2.save();
                    canvas2.drawRect(0.0f, 0.0f, this.f9445k, this.f9446l, this.f9435a);
                    this.f9436b.setColorFilter(this.f9441g);
                    canvas2.saveLayer(this.f9438d, this.f9436b, 12);
                    super.onDraw(canvas2);
                    canvas2.restoreToCount(save2);
                } else {
                    super.onDraw(canvas2);
                }
                Drawable drawable = this.f9439e;
                if (drawable != null) {
                    drawable.draw(canvas2);
                }
            }
            Bitmap bitmap = this.f9444j;
            Rect rect2 = this.f9437c;
            canvas.drawBitmap(bitmap, rect2.left, rect2.top, (Paint) null);
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        this.f9437c = new Rect(0, 0, i12 - i10, i13 - i11);
        this.f9438d = new RectF(this.f9437c);
        Drawable drawable = this.f9439e;
        if (drawable != null) {
            drawable.setBounds(this.f9437c);
        }
        Drawable drawable2 = this.f9440f;
        if (drawable2 != null) {
            drawable2.setBounds(this.f9437c);
        }
        if (frame) {
            this.f9443i = false;
        }
        return frame;
    }

    @Override // android.widget.ImageView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f9439e && drawable != this.f9440f && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public BezelImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9442h = false;
        this.f9443i = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BezelImageView, i10, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.BezelImageView_maskDrawable);
        this.f9440f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R$styleable.BezelImageView_borderDrawable);
        this.f9439e = drawable2;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        this.f9442h = obtainStyledAttributes.getBoolean(R$styleable.BezelImageView_desaturateOnPress, this.f9442h);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f9435a = paint;
        paint.setColor(-16777216);
        Paint paint2 = new Paint();
        this.f9436b = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f9444j = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        if (this.f9442h) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            this.f9441g = new ColorMatrixColorFilter(colorMatrix);
        }
    }
}
