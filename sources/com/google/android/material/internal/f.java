package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
/* compiled from: FadeThroughDrawable.java */
/* loaded from: classes3.dex */
public class f extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f17485a;

    /* renamed from: b  reason: collision with root package name */
    private final Drawable f17486b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f17487c;

    /* renamed from: d  reason: collision with root package name */
    private float f17488d;

    public void a(float f10) {
        if (this.f17488d != f10) {
            this.f17488d = f10;
            g.a(f10, this.f17487c);
            this.f17485a.setAlpha((int) (this.f17487c[0] * 255.0f));
            this.f17486b.setAlpha((int) (this.f17487c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f17485a.draw(canvas);
        this.f17486b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f17485a.getIntrinsicHeight(), this.f17486b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f17485a.getIntrinsicWidth(), this.f17486b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f17485a.getMinimumHeight(), this.f17486b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f17485a.getMinimumWidth(), this.f17486b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f17485a.isStateful() && !this.f17486b.isStateful()) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f17488d <= 0.5f) {
            this.f17485a.setAlpha(i10);
            this.f17486b.setAlpha(0);
        } else {
            this.f17485a.setAlpha(0);
            this.f17486b.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f17485a.setBounds(i10, i11, i12, i13);
        this.f17486b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17485a.setColorFilter(colorFilter);
        this.f17486b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        boolean state = this.f17485a.setState(iArr);
        boolean state2 = this.f17486b.setState(iArr);
        if (!state && !state2) {
            return false;
        }
        return true;
    }
}
