package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import hb.c;
import kb.d;
import kb.e;
import kb.g;
import kb.j;
import kb.k;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: MaterialCardViewHelper.java */
/* loaded from: classes3.dex */
public class b {
    private static final Drawable A;

    /* renamed from: z */
    private static final double f16976z = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    private final MaterialCardView f16977a;

    /* renamed from: c */
    private final g f16979c;

    /* renamed from: d */
    private final g f16980d;

    /* renamed from: e */
    private int f16981e;

    /* renamed from: f */
    private int f16982f;

    /* renamed from: g */
    private int f16983g;

    /* renamed from: h */
    private int f16984h;

    /* renamed from: i */
    private Drawable f16985i;

    /* renamed from: j */
    private Drawable f16986j;

    /* renamed from: k */
    private ColorStateList f16987k;

    /* renamed from: l */
    private ColorStateList f16988l;

    /* renamed from: m */
    private k f16989m;

    /* renamed from: n */
    private ColorStateList f16990n;

    /* renamed from: o */
    private Drawable f16991o;

    /* renamed from: p */
    private LayerDrawable f16992p;

    /* renamed from: q */
    private g f16993q;

    /* renamed from: r */
    private g f16994r;

    /* renamed from: t */
    private boolean f16996t;

    /* renamed from: u */
    private ValueAnimator f16997u;

    /* renamed from: v */
    private final TimeInterpolator f16998v;

    /* renamed from: w */
    private final int f16999w;

    /* renamed from: x */
    private final int f17000x;

    /* renamed from: b */
    private final Rect f16978b = new Rect();

    /* renamed from: s */
    private boolean f16995s = false;

    /* renamed from: y */
    private float f17001y = 0.0f;

    /* compiled from: MaterialCardViewHelper.java */
    /* loaded from: classes3.dex */
    public class a extends InsetDrawable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
            b.this = r7;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        ColorDrawable colorDrawable;
        if (Build.VERSION.SDK_INT <= 28) {
            colorDrawable = new ColorDrawable();
        } else {
            colorDrawable = null;
        }
        A = colorDrawable;
    }

    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f16977a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i10, i11);
        this.f16979c = gVar;
        gVar.Q(materialCardView.getContext());
        gVar.g0(-12303292);
        k.b v10 = gVar.E().v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i10, R$style.CardView);
        int i12 = R$styleable.CardView_cardCornerRadius;
        if (obtainStyledAttributes.hasValue(i12)) {
            v10.o(obtainStyledAttributes.getDimension(i12, 0.0f));
        }
        this.f16980d = new g();
        Z(v10.m());
        this.f16998v = gb.a.g(materialCardView.getContext(), R$attr.motionEasingLinearInterpolator, ta.a.f52951a);
        this.f16999w = gb.a.f(materialCardView.getContext(), R$attr.motionDurationShort2, 300);
        this.f17000x = gb.a.f(materialCardView.getContext(), R$attr.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    private Drawable D(Drawable drawable) {
        int i10;
        int i11;
        if (this.f16977a.getUseCompatPadding()) {
            i11 = (int) Math.ceil(f());
            i10 = (int) Math.ceil(e());
        } else {
            i10 = 0;
            i11 = 0;
        }
        return new a(drawable, i10, i11, i10, i11);
    }

    private boolean G() {
        if ((this.f16983g & 80) == 80) {
            return true;
        }
        return false;
    }

    private boolean H() {
        if ((this.f16983g & 8388613) == 8388613) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f16986j.setAlpha((int) (255.0f * floatValue));
        this.f17001y = floatValue;
    }

    private float c() {
        return Math.max(Math.max(d(this.f16989m.q(), this.f16979c.J()), d(this.f16989m.s(), this.f16979c.K())), Math.max(d(this.f16989m.k(), this.f16979c.t()), d(this.f16989m.i(), this.f16979c.s())));
    }

    private float d(d dVar, float f10) {
        if (dVar instanceof j) {
            return (float) ((1.0d - f16976z) * f10);
        }
        if (dVar instanceof e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private boolean d0() {
        if (this.f16977a.getPreventCornerOverlap() && !g()) {
            return true;
        }
        return false;
    }

    private float e() {
        float f10;
        float maxCardElevation = this.f16977a.getMaxCardElevation();
        if (e0()) {
            f10 = c();
        } else {
            f10 = 0.0f;
        }
        return maxCardElevation + f10;
    }

    private boolean e0() {
        if (this.f16977a.getPreventCornerOverlap() && g() && this.f16977a.getUseCompatPadding()) {
            return true;
        }
        return false;
    }

    private float f() {
        float f10;
        float maxCardElevation = this.f16977a.getMaxCardElevation() * 1.5f;
        if (e0()) {
            f10 = c();
        } else {
            f10 = 0.0f;
        }
        return maxCardElevation + f10;
    }

    private boolean g() {
        if (this.f16979c.T()) {
            return true;
        }
        return false;
    }

    private Drawable h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        g j10 = j();
        this.f16993q = j10;
        j10.b0(this.f16987k);
        stateListDrawable.addState(new int[]{16842919}, this.f16993q);
        return stateListDrawable;
    }

    private Drawable i() {
        if (ib.b.f45143a) {
            this.f16994r = j();
            return new RippleDrawable(this.f16987k, null, this.f16994r);
        }
        return h();
    }

    private void i0(Drawable drawable) {
        if (this.f16977a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f16977a.getForeground()).setDrawable(drawable);
        } else {
            this.f16977a.setForeground(D(drawable));
        }
    }

    private g j() {
        return new g(this.f16989m);
    }

    private void k0() {
        Drawable drawable;
        if (ib.b.f45143a && (drawable = this.f16991o) != null) {
            ((RippleDrawable) drawable).setColor(this.f16987k);
            return;
        }
        g gVar = this.f16993q;
        if (gVar != null) {
            gVar.b0(this.f16987k);
        }
    }

    private Drawable t() {
        if (this.f16991o == null) {
            this.f16991o = i();
        }
        if (this.f16992p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f16991o, this.f16980d, this.f16986j});
            this.f16992p = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f16992p;
    }

    private float v() {
        if (this.f16977a.getPreventCornerOverlap() && this.f16977a.getUseCompatPadding()) {
            return (float) ((1.0d - f16976z) * this.f16977a.getCardViewRadius());
        }
        return 0.0f;
    }

    public ColorStateList A() {
        return this.f16990n;
    }

    public int B() {
        return this.f16984h;
    }

    public Rect C() {
        return this.f16978b;
    }

    public boolean E() {
        return this.f16995s;
    }

    public boolean F() {
        return this.f16996t;
    }

    public void J(TypedArray typedArray) {
        Drawable drawable;
        ColorStateList a10 = c.a(this.f16977a.getContext(), typedArray, R$styleable.MaterialCardView_strokeColor);
        this.f16990n = a10;
        if (a10 == null) {
            this.f16990n = ColorStateList.valueOf(-1);
        }
        this.f16984h = typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArray.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        this.f16996t = z10;
        this.f16977a.setLongClickable(z10);
        this.f16988l = c.a(this.f16977a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIconTint);
        R(c.e(this.f16977a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIcon));
        U(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0));
        T(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0));
        this.f16983g = typedArray.getInteger(R$styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList a11 = c.a(this.f16977a.getContext(), typedArray, R$styleable.MaterialCardView_rippleColor);
        this.f16987k = a11;
        if (a11 == null) {
            this.f16987k = ColorStateList.valueOf(ab.a.d(this.f16977a, R$attr.colorControlHighlight));
        }
        N(c.a(this.f16977a.getContext(), typedArray, R$styleable.MaterialCardView_cardForegroundColor));
        k0();
        h0();
        l0();
        this.f16977a.setBackgroundInternal(D(this.f16979c));
        if (this.f16977a.isClickable()) {
            drawable = t();
        } else {
            drawable = this.f16980d;
        }
        this.f16985i = drawable;
        this.f16977a.setForeground(D(drawable));
    }

    public void K(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (this.f16992p != null) {
            if (this.f16977a.getUseCompatPadding()) {
                i12 = (int) Math.ceil(f() * 2.0f);
                i13 = (int) Math.ceil(e() * 2.0f);
            } else {
                i12 = 0;
                i13 = 0;
            }
            if (H()) {
                i14 = ((i10 - this.f16981e) - this.f16982f) - i13;
            } else {
                i14 = this.f16981e;
            }
            if (G()) {
                i15 = this.f16981e;
            } else {
                i15 = ((i11 - this.f16981e) - this.f16982f) - i12;
            }
            int i20 = i15;
            if (H()) {
                i16 = this.f16981e;
            } else {
                i16 = ((i10 - this.f16981e) - this.f16982f) - i13;
            }
            if (G()) {
                i17 = ((i11 - this.f16981e) - this.f16982f) - i12;
            } else {
                i17 = this.f16981e;
            }
            int i21 = i17;
            if (g1.B(this.f16977a) == 1) {
                i19 = i16;
                i18 = i14;
            } else {
                i18 = i16;
                i19 = i14;
            }
            this.f16992p.setLayerInset(2, i19, i21, i18, i20);
        }
    }

    public void L(boolean z10) {
        this.f16995s = z10;
    }

    public void M(ColorStateList colorStateList) {
        this.f16979c.b0(colorStateList);
    }

    public void N(ColorStateList colorStateList) {
        g gVar = this.f16980d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.b0(colorStateList);
    }

    public void O(boolean z10) {
        this.f16996t = z10;
    }

    public void P(boolean z10) {
        Q(z10, false);
    }

    public void Q(boolean z10, boolean z11) {
        int i10;
        float f10;
        Drawable drawable = this.f16986j;
        if (drawable != null) {
            if (z11) {
                b(z10);
                return;
            }
            if (z10) {
                i10 = LoaderCallbackInterface.INIT_FAILED;
            } else {
                i10 = 0;
            }
            drawable.setAlpha(i10);
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            this.f17001y = f10;
        }
    }

    public void R(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
            this.f16986j = mutate;
            androidx.core.graphics.drawable.a.o(mutate, this.f16988l);
            P(this.f16977a.isChecked());
        } else {
            this.f16986j = A;
        }
        LayerDrawable layerDrawable = this.f16992p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, this.f16986j);
        }
    }

    public void S(int i10) {
        this.f16983g = i10;
        K(this.f16977a.getMeasuredWidth(), this.f16977a.getMeasuredHeight());
    }

    public void T(int i10) {
        this.f16981e = i10;
    }

    public void U(int i10) {
        this.f16982f = i10;
    }

    public void V(ColorStateList colorStateList) {
        this.f16988l = colorStateList;
        Drawable drawable = this.f16986j;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
        }
    }

    public void W(float f10) {
        Z(this.f16989m.w(f10));
        this.f16985i.invalidateSelf();
        if (e0() || d0()) {
            g0();
        }
        if (e0()) {
            j0();
        }
    }

    public void X(float f10) {
        this.f16979c.c0(f10);
        g gVar = this.f16980d;
        if (gVar != null) {
            gVar.c0(f10);
        }
        g gVar2 = this.f16994r;
        if (gVar2 != null) {
            gVar2.c0(f10);
        }
    }

    public void Y(ColorStateList colorStateList) {
        this.f16987k = colorStateList;
        k0();
    }

    public void Z(k kVar) {
        this.f16989m = kVar;
        this.f16979c.setShapeAppearanceModel(kVar);
        g gVar = this.f16979c;
        gVar.f0(!gVar.T());
        g gVar2 = this.f16980d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(kVar);
        }
        g gVar3 = this.f16994r;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(kVar);
        }
        g gVar4 = this.f16993q;
        if (gVar4 != null) {
            gVar4.setShapeAppearanceModel(kVar);
        }
    }

    public void a0(ColorStateList colorStateList) {
        if (this.f16990n == colorStateList) {
            return;
        }
        this.f16990n = colorStateList;
        l0();
    }

    public void b(boolean z10) {
        float f10;
        float f11;
        int i10;
        if (z10) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        if (z10) {
            f11 = 1.0f - this.f17001y;
        } else {
            f11 = this.f17001y;
        }
        ValueAnimator valueAnimator = this.f16997u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f16997u = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f17001y, f10);
        this.f16997u = ofFloat;
        ofFloat.addUpdateListener(new com.google.android.material.card.a(this));
        this.f16997u.setInterpolator(this.f16998v);
        ValueAnimator valueAnimator2 = this.f16997u;
        if (z10) {
            i10 = this.f16999w;
        } else {
            i10 = this.f17000x;
        }
        valueAnimator2.setDuration(i10 * f11);
        this.f16997u.start();
    }

    public void b0(int i10) {
        if (i10 == this.f16984h) {
            return;
        }
        this.f16984h = i10;
        l0();
    }

    public void c0(int i10, int i11, int i12, int i13) {
        this.f16978b.set(i10, i11, i12, i13);
        g0();
    }

    public void f0() {
        Drawable drawable;
        Drawable drawable2 = this.f16985i;
        if (this.f16977a.isClickable()) {
            drawable = t();
        } else {
            drawable = this.f16980d;
        }
        this.f16985i = drawable;
        if (drawable2 != drawable) {
            i0(drawable);
        }
    }

    public void g0() {
        boolean z10;
        float f10;
        if (!d0() && !e0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            f10 = c();
        } else {
            f10 = 0.0f;
        }
        int v10 = (int) (f10 - v());
        MaterialCardView materialCardView = this.f16977a;
        Rect rect = this.f16978b;
        materialCardView.i(rect.left + v10, rect.top + v10, rect.right + v10, rect.bottom + v10);
    }

    public void h0() {
        this.f16979c.a0(this.f16977a.getCardElevation());
    }

    public void j0() {
        if (!E()) {
            this.f16977a.setBackgroundInternal(D(this.f16979c));
        }
        this.f16977a.setForeground(D(this.f16985i));
    }

    public void k() {
        Drawable drawable = this.f16991o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f16991o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f16991o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    public g l() {
        return this.f16979c;
    }

    void l0() {
        this.f16980d.i0(this.f16984h, this.f16990n);
    }

    public ColorStateList m() {
        return this.f16979c.x();
    }

    public ColorStateList n() {
        return this.f16980d.x();
    }

    public Drawable o() {
        return this.f16986j;
    }

    public int p() {
        return this.f16983g;
    }

    public int q() {
        return this.f16981e;
    }

    public int r() {
        return this.f16982f;
    }

    public ColorStateList s() {
        return this.f16988l;
    }

    public float u() {
        return this.f16979c.J();
    }

    public float w() {
        return this.f16979c.y();
    }

    public ColorStateList x() {
        return this.f16987k;
    }

    public k y() {
        return this.f16989m;
    }

    public int z() {
        ColorStateList colorStateList = this.f16990n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
