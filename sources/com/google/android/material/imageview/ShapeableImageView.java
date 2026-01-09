package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.R$style;
import kb.g;
import kb.k;
import kb.l;
import kb.n;
/* loaded from: classes3.dex */
public class ShapeableImageView extends AppCompatImageView implements n {

    /* renamed from: s  reason: collision with root package name */
    private static final int f17387s = R$style.Widget_MaterialComponents_ShapeableImageView;

    /* renamed from: a  reason: collision with root package name */
    private final l f17388a;

    /* renamed from: b  reason: collision with root package name */
    private final RectF f17389b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f17390c;

    /* renamed from: d  reason: collision with root package name */
    private final Paint f17391d;

    /* renamed from: e  reason: collision with root package name */
    private final Paint f17392e;

    /* renamed from: f  reason: collision with root package name */
    private final Path f17393f;

    /* renamed from: g  reason: collision with root package name */
    private ColorStateList f17394g;

    /* renamed from: h  reason: collision with root package name */
    private g f17395h;

    /* renamed from: i  reason: collision with root package name */
    private k f17396i;

    /* renamed from: j  reason: collision with root package name */
    private float f17397j;

    /* renamed from: k  reason: collision with root package name */
    private Path f17398k;

    /* renamed from: l  reason: collision with root package name */
    private int f17399l;

    /* renamed from: m  reason: collision with root package name */
    private int f17400m;

    /* renamed from: n  reason: collision with root package name */
    private int f17401n;

    /* renamed from: o  reason: collision with root package name */
    private int f17402o;

    /* renamed from: p  reason: collision with root package name */
    private int f17403p;

    /* renamed from: q  reason: collision with root package name */
    private int f17404q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f17405r;

    /* loaded from: classes3.dex */
    class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f17406a = new Rect();

        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f17396i == null) {
                return;
            }
            if (ShapeableImageView.this.f17395h == null) {
                ShapeableImageView.this.f17395h = new g(ShapeableImageView.this.f17396i);
            }
            ShapeableImageView.this.f17389b.round(this.f17406a);
            ShapeableImageView.this.f17395h.setBounds(this.f17406a);
            ShapeableImageView.this.f17395h.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void g(Canvas canvas) {
        if (this.f17394g == null) {
            return;
        }
        this.f17391d.setStrokeWidth(this.f17397j);
        int colorForState = this.f17394g.getColorForState(getDrawableState(), this.f17394g.getDefaultColor());
        if (this.f17397j > 0.0f && colorForState != 0) {
            this.f17391d.setColor(colorForState);
            canvas.drawPath(this.f17393f, this.f17391d);
        }
    }

    private boolean h() {
        if (this.f17403p == Integer.MIN_VALUE && this.f17404q == Integer.MIN_VALUE) {
            return false;
        }
        return true;
    }

    private boolean i() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void j(int i10, int i11) {
        this.f17389b.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        this.f17388a.d(this.f17396i, 1.0f, this.f17389b, this.f17393f);
        this.f17398k.rewind();
        this.f17398k.addPath(this.f17393f);
        this.f17390c.set(0.0f, 0.0f, i10, i11);
        this.f17398k.addRect(this.f17390c, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f17402o;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.f17404q;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (i()) {
            return this.f17399l;
        }
        return this.f17401n;
    }

    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (h()) {
            if (i() && (i11 = this.f17404q) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!i() && (i10 = this.f17403p) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f17399l;
    }

    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (h()) {
            if (i() && (i11 = this.f17403p) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!i() && (i10 = this.f17404q) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f17401n;
    }

    public final int getContentPaddingStart() {
        int i10 = this.f17403p;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (i()) {
            return this.f17401n;
        }
        return this.f17399l;
    }

    public int getContentPaddingTop() {
        return this.f17400m;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public k getShapeAppearanceModel() {
        return this.f17396i;
    }

    public ColorStateList getStrokeColor() {
        return this.f17394g;
    }

    public float getStrokeWidth() {
        return this.f17397j;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f17398k, this.f17392e);
        g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f17405r || !isLayoutDirectionResolved()) {
            return;
        }
        this.f17405r = true;
        if (!isPaddingRelative() && !h()) {
            setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
        } else {
            setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        j(i10, i11);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10 + getContentPaddingLeft(), i11 + getContentPaddingTop(), i12 + getContentPaddingRight(), i13 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10 + getContentPaddingStart(), i11 + getContentPaddingTop(), i12 + getContentPaddingEnd(), i13 + getContentPaddingBottom());
    }

    @Override // kb.n
    public void setShapeAppearanceModel(k kVar) {
        this.f17396i = kVar;
        g gVar = this.f17395h;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f17394g = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(g.a.a(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.f17397j != f10) {
            this.f17397j = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ShapeableImageView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r0 = com.google.android.material.imageview.ShapeableImageView.f17387s
            android.content.Context r7 = nb.a.c(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            kb.l r7 = kb.l.k()
            r6.f17388a = r7
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r6.f17393f = r7
            r7 = 0
            r6.f17405r = r7
            android.content.Context r1 = r6.getContext()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r6.f17392e = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r4 = -1
            r2.setColor(r4)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r5)
            r2.setXfermode(r4)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f17389b = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f17390c = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r6.f17398k = r2
            int[] r2 = com.google.android.material.R$styleable.ShapeableImageView
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r8, r2, r9, r0)
            r4 = 2
            r5 = 0
            r6.setLayerType(r4, r5)
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_strokeColor
            android.content.res.ColorStateList r4 = hb.c.a(r1, r2, r4)
            r6.f17394g = r4
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_strokeWidth
            int r4 = r2.getDimensionPixelSize(r4, r7)
            float r4 = (float) r4
            r6.f17397j = r4
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_contentPadding
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.f17399l = r7
            r6.f17400m = r7
            r6.f17401n = r7
            r6.f17402o = r7
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_contentPaddingLeft
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f17399l = r4
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_contentPaddingTop
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f17400m = r4
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_contentPaddingRight
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f17401n = r4
            int r4 = com.google.android.material.R$styleable.ShapeableImageView_contentPaddingBottom
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.f17402o = r7
            int r7 = com.google.android.material.R$styleable.ShapeableImageView_contentPaddingStart
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.f17403p = r7
            int r7 = com.google.android.material.R$styleable.ShapeableImageView_contentPaddingEnd
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.f17404q = r7
            r2.recycle()
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r6.f17391d = r7
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r2)
            r7.setAntiAlias(r3)
            kb.k$b r7 = kb.k.e(r1, r8, r9, r0)
            kb.k r7 = r7.m()
            r6.f17396i = r7
            com.google.android.material.imageview.ShapeableImageView$a r7 = new com.google.android.material.imageview.ShapeableImageView$a
            r7.<init>()
            r6.setOutlineProvider(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.imageview.ShapeableImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
