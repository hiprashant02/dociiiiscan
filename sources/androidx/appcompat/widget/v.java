package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$styleable;
/* compiled from: AppCompatSeekBarHelper.java */
/* loaded from: classes.dex */
class v extends s {

    /* renamed from: d  reason: collision with root package name */
    private final SeekBar f1775d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1776e;

    /* renamed from: f  reason: collision with root package name */
    private ColorStateList f1777f;

    /* renamed from: g  reason: collision with root package name */
    private PorterDuff.Mode f1778g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1779h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1780i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(SeekBar seekBar) {
        super(seekBar);
        this.f1777f = null;
        this.f1778g = null;
        this.f1779h = false;
        this.f1780i = false;
        this.f1775d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1776e;
        if (drawable != null) {
            if (this.f1779h || this.f1780i) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(drawable.mutate());
                this.f1776e = r10;
                if (this.f1779h) {
                    androidx.core.graphics.drawable.a.o(r10, this.f1777f);
                }
                if (this.f1780i) {
                    androidx.core.graphics.drawable.a.p(this.f1776e, this.f1778g);
                }
                if (this.f1776e.isStateful()) {
                    this.f1776e.setState(this.f1775d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.s
    public void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Context context = this.f1775d.getContext();
        int[] iArr = R$styleable.AppCompatSeekBar;
        p1 v10 = p1.v(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.f1775d;
        androidx.core.view.g1.n0(seekBar, seekBar.getContext(), iArr, attributeSet, v10.r(), i10, 0);
        Drawable h10 = v10.h(R$styleable.AppCompatSeekBar_android_thumb);
        if (h10 != null) {
            this.f1775d.setThumb(h10);
        }
        j(v10.g(R$styleable.AppCompatSeekBar_tickMark));
        int i11 = R$styleable.AppCompatSeekBar_tickMarkTintMode;
        if (v10.s(i11)) {
            this.f1778g = q0.e(v10.k(i11, -1), this.f1778g);
            this.f1780i = true;
        }
        int i12 = R$styleable.AppCompatSeekBar_tickMarkTint;
        if (v10.s(i12)) {
            this.f1777f = v10.c(i12);
            this.f1779h = true;
        }
        v10.w();
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        int i10;
        if (this.f1776e != null) {
            int max = this.f1775d.getMax();
            int i11 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1776e.getIntrinsicWidth();
                int intrinsicHeight = this.f1776e.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i10 = intrinsicWidth / 2;
                } else {
                    i10 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i11 = intrinsicHeight / 2;
                }
                this.f1776e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f1775d.getWidth() - this.f1775d.getPaddingLeft()) - this.f1775d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1775d.getPaddingLeft(), this.f1775d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1776e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f1776e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1775d.getDrawableState())) {
            this.f1775d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f1776e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1776e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1776e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1775d);
            androidx.core.graphics.drawable.a.m(drawable, androidx.core.view.g1.B(this.f1775d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1775d.getDrawableState());
            }
            f();
        }
        this.f1775d.invalidate();
    }
}
