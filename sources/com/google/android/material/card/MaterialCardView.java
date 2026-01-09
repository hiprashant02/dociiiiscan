package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import kb.h;
import kb.k;
import kb.n;
/* loaded from: classes3.dex */
public class MaterialCardView extends CardView implements Checkable, n {

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f16967n = {16842911};

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f16968o = {16842912};

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f16969p = {R$attr.state_dragged};

    /* renamed from: q  reason: collision with root package name */
    private static final int f16970q = R$style.Widget_MaterialComponents_CardView;

    /* renamed from: j  reason: collision with root package name */
    private final b f16971j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f16972k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f16973l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f16974m;

    /* loaded from: classes3.dex */
    public interface a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    private void f() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f16971j.k();
        }
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f16971j.l().getBounds());
        return rectF;
    }

    public boolean g() {
        b bVar = this.f16971j;
        if (bVar != null && bVar.F()) {
            return true;
        }
        return false;
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f16971j.m();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f16971j.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f16971j.o();
    }

    public int getCheckedIconGravity() {
        return this.f16971j.p();
    }

    public int getCheckedIconMargin() {
        return this.f16971j.q();
    }

    public int getCheckedIconSize() {
        return this.f16971j.r();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f16971j.s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f16971j.C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f16971j.C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f16971j.C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f16971j.C().top;
    }

    public float getProgress() {
        return this.f16971j.w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f16971j.u();
    }

    public ColorStateList getRippleColor() {
        return this.f16971j.x();
    }

    public k getShapeAppearanceModel() {
        return this.f16971j.y();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f16971j.z();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f16971j.A();
    }

    public int getStrokeWidth() {
        return this.f16971j.B();
    }

    public boolean h() {
        return this.f16974m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i10, int i11, int i12, int i13) {
        super.d(i10, i11, i12, i13);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f16973l;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.f(this, this.f16971j.l());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (g()) {
            View.mergeDrawableStates(onCreateDrawableState, f16967n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f16968o);
        }
        if (h()) {
            View.mergeDrawableStates(onCreateDrawableState, f16969p);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f16971j.K(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f16972k) {
            if (!this.f16971j.E()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f16971j.L(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f16971j.M(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.f16971j.h0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f16971j.N(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f16971j.O(z10);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f16973l != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f16971j.R(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.f16971j.p() != i10) {
            this.f16971j.S(i10);
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f16971j.T(i10);
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f16971j.T(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f16971j.R(g.a.b(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f16971j.U(i10);
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f16971j.U(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f16971j.V(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        b bVar = this.f16971j;
        if (bVar != null) {
            bVar.f0();
        }
    }

    public void setDragged(boolean z10) {
        if (this.f16974m != z10) {
            this.f16974m = z10;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f16971j.j0();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.f16971j.j0();
        this.f16971j.g0();
    }

    public void setProgress(float f10) {
        this.f16971j.X(f10);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        this.f16971j.W(f10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f16971j.Y(colorStateList);
    }

    public void setRippleColorResource(int i10) {
        this.f16971j.Y(g.a.a(getContext(), i10));
    }

    @Override // kb.n
    public void setShapeAppearanceModel(k kVar) {
        setClipToOutline(kVar.u(getBoundsAsRectF()));
        this.f16971j.Z(kVar);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        this.f16971j.b0(i10);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.f16971j.j0();
        this.f16971j.g0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (g() && isEnabled()) {
            this.f16973l = !this.f16973l;
            refreshDrawableState();
            f();
            this.f16971j.Q(this.f16973l, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r6 = com.google.android.material.card.MaterialCardView.f16970q
            android.content.Context r8 = nb.a.c(r8, r9, r10, r6)
            r7.<init>(r8, r9, r10)
            r8 = 0
            r7.f16973l = r8
            r7.f16974m = r8
            r0 = 1
            r7.f16972k = r0
            android.content.Context r0 = r7.getContext()
            int[] r2 = com.google.android.material.R$styleable.MaterialCardView
            int[] r5 = new int[r8]
            r1 = r9
            r3 = r10
            r4 = r6
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            com.google.android.material.card.b r0 = new com.google.android.material.card.b
            r0.<init>(r7, r9, r10, r6)
            r7.f16971j = r0
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r0.M(r9)
            int r9 = super.getContentPaddingLeft()
            int r10 = super.getContentPaddingTop()
            int r1 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r0.c0(r9, r10, r1, r2)
            r0.J(r8)
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f16971j.M(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f16971j.a0(colorStateList);
        invalidate();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
