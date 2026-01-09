package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.shimmer.a;
/* loaded from: classes2.dex */
public class ShimmerFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f15922a;

    /* renamed from: b  reason: collision with root package name */
    private final b f15923b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f15924c;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15922a = new Paint();
        this.f15923b = new b();
        this.f15924c = true;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        a.b c0313a;
        setWillNotDraw(false);
        this.f15923b.setCallback(this);
        if (attributeSet == null) {
            b(new a.C0313a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShimmerFrameLayout, 0, 0);
        try {
            int i10 = R$styleable.ShimmerFrameLayout_shimmer_colored;
            if (obtainStyledAttributes.hasValue(i10) && obtainStyledAttributes.getBoolean(i10, false)) {
                c0313a = new a.c();
            } else {
                c0313a = new a.C0313a();
            }
            b(c0313a.c(obtainStyledAttributes).a());
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public ShimmerFrameLayout b(a aVar) {
        this.f15923b.d(aVar);
        if (aVar != null && aVar.f15939o) {
            setLayerType(2, this.f15922a);
        } else {
            setLayerType(0, null);
        }
        return this;
    }

    public void c() {
        this.f15923b.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f15924c) {
            this.f15923b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15923b.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f15923b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f15923b) {
            return false;
        }
        return true;
    }
}
