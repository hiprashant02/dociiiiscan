package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import androidx.core.util.i;
import com.google.android.material.R$color;
import java.util.ArrayList;
import kb.g;
import kb.k;
/* compiled from: FloatingActionButtonImplLollipop.java */
/* loaded from: classes3.dex */
class c extends b {
    private StateListAnimator O;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatingActionButtonImplLollipop.java */
    /* loaded from: classes3.dex */
    public static class a extends g {
        a(k kVar) {
            super(kVar);
        }

        @Override // kb.g, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(FloatingActionButton floatingActionButton, jb.b bVar) {
        super(floatingActionButton, bVar);
    }

    private StateListAnimator i0(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(b.I, j0(f10, f12));
        stateListAnimator.addState(b.J, j0(f10, f11));
        stateListAnimator.addState(b.K, j0(f10, f11));
        stateListAnimator.addState(b.L, j0(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f17355w, "elevation", f10).setDuration(0L));
        if (Build.VERSION.SDK_INT <= 24) {
            FloatingActionButton floatingActionButton = this.f17355w;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f17355w, View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(b.D);
        stateListAnimator.addState(b.M, animatorSet);
        stateListAnimator.addState(b.N, j0(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator j0(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f17355w, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f17355w, View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(b.D);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void B() {
        e0();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void E(float f10, float f11, float f12) {
        if (this.f17355w.getStateListAnimator() == this.O) {
            StateListAnimator i02 = i0(f10, f11, f12);
            this.O = i02;
            this.f17355w.setStateListAnimator(i02);
        }
        if (Y()) {
            e0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.b
    boolean J() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void U(ColorStateList colorStateList) {
        Drawable drawable = this.f17335c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(ib.b.d(colorStateList));
        } else {
            super.U(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.b
    boolean Y() {
        if (!this.f17356x.b() && a0()) {
            return false;
        }
        return true;
    }

    com.google.android.material.floatingactionbutton.a h0(int i10, ColorStateList colorStateList) {
        Context context = this.f17355w.getContext();
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a((k) i.g(this.f17333a));
        aVar.e(androidx.core.content.b.getColor(context, R$color.design_fab_stroke_top_outer_color), androidx.core.content.b.getColor(context, R$color.design_fab_stroke_top_inner_color), androidx.core.content.b.getColor(context, R$color.design_fab_stroke_end_inner_color), androidx.core.content.b.getColor(context, R$color.design_fab_stroke_end_outer_color));
        aVar.d(i10);
        aVar.c(colorStateList);
        return aVar;
    }

    g k0() {
        return new a((k) i.g(this.f17333a));
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public float m() {
        return this.f17355w.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void r(Rect rect) {
        if (this.f17356x.b()) {
            super.r(rect);
        } else if (!a0()) {
            int sizeDimension = (this.f17343k - this.f17355w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable drawable;
        g k02 = k0();
        this.f17334b = k02;
        k02.setTintList(colorStateList);
        if (mode != null) {
            this.f17334b.setTintMode(mode);
        }
        this.f17334b.Q(this.f17355w.getContext());
        if (i10 > 0) {
            this.f17336d = h0(i10, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) i.g(this.f17336d), (Drawable) i.g(this.f17334b)});
        } else {
            this.f17336d = null;
            drawable = this.f17334b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(ib.b.d(colorStateList2), drawable, null);
        this.f17335c = rippleDrawable;
        this.f17337e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void c0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void z() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void D(int[] iArr) {
    }
}
