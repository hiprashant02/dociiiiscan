package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.u;
import hb.c;
import ib.b;
import kb.g;
import kb.k;
import kb.n;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MaterialButtonHelper.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: u  reason: collision with root package name */
    private static final boolean f16945u = true;

    /* renamed from: v  reason: collision with root package name */
    private static final boolean f16946v = false;

    /* renamed from: a  reason: collision with root package name */
    private final MaterialButton f16947a;

    /* renamed from: b  reason: collision with root package name */
    private k f16948b;

    /* renamed from: c  reason: collision with root package name */
    private int f16949c;

    /* renamed from: d  reason: collision with root package name */
    private int f16950d;

    /* renamed from: e  reason: collision with root package name */
    private int f16951e;

    /* renamed from: f  reason: collision with root package name */
    private int f16952f;

    /* renamed from: g  reason: collision with root package name */
    private int f16953g;

    /* renamed from: h  reason: collision with root package name */
    private int f16954h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuff.Mode f16955i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f16956j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f16957k;

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f16958l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f16959m;

    /* renamed from: q  reason: collision with root package name */
    private boolean f16963q;

    /* renamed from: s  reason: collision with root package name */
    private LayerDrawable f16965s;

    /* renamed from: t  reason: collision with root package name */
    private int f16966t;

    /* renamed from: n  reason: collision with root package name */
    private boolean f16960n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f16961o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f16962p = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f16964r = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(MaterialButton materialButton, k kVar) {
        this.f16947a = materialButton;
        this.f16948b = kVar;
    }

    private void G(int i10, int i11) {
        int G = g1.G(this.f16947a);
        int paddingTop = this.f16947a.getPaddingTop();
        int F = g1.F(this.f16947a);
        int paddingBottom = this.f16947a.getPaddingBottom();
        int i12 = this.f16951e;
        int i13 = this.f16952f;
        this.f16952f = i11;
        this.f16951e = i10;
        if (!this.f16961o) {
            H();
        }
        g1.E0(this.f16947a, G, (paddingTop + i10) - i12, F, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f16947a.setInternalBackground(a());
        g f10 = f();
        if (f10 != null) {
            f10.a0(this.f16966t);
            f10.setState(this.f16947a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f16946v && !this.f16961o) {
            int G = g1.G(this.f16947a);
            int paddingTop = this.f16947a.getPaddingTop();
            int F = g1.F(this.f16947a);
            int paddingBottom = this.f16947a.getPaddingBottom();
            H();
            g1.E0(this.f16947a, G, paddingTop, F, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void J() {
        int i10;
        g f10 = f();
        g n10 = n();
        if (f10 != null) {
            f10.i0(this.f16954h, this.f16957k);
            if (n10 != null) {
                float f11 = this.f16954h;
                if (this.f16960n) {
                    i10 = ab.a.d(this.f16947a, R$attr.colorSurface);
                } else {
                    i10 = 0;
                }
                n10.h0(f11, i10);
            }
        }
    }

    private InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f16949c, this.f16951e, this.f16950d, this.f16952f);
    }

    private Drawable a() {
        int i10;
        g gVar = new g(this.f16948b);
        gVar.Q(this.f16947a.getContext());
        androidx.core.graphics.drawable.a.o(gVar, this.f16956j);
        PorterDuff.Mode mode = this.f16955i;
        if (mode != null) {
            androidx.core.graphics.drawable.a.p(gVar, mode);
        }
        gVar.i0(this.f16954h, this.f16957k);
        g gVar2 = new g(this.f16948b);
        gVar2.setTint(0);
        float f10 = this.f16954h;
        if (this.f16960n) {
            i10 = ab.a.d(this.f16947a, R$attr.colorSurface);
        } else {
            i10 = 0;
        }
        gVar2.h0(f10, i10);
        if (f16945u) {
            g gVar3 = new g(this.f16948b);
            this.f16959m = gVar3;
            androidx.core.graphics.drawable.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.d(this.f16958l), K(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f16959m);
            this.f16965s = rippleDrawable;
            return rippleDrawable;
        }
        ib.a aVar = new ib.a(this.f16948b);
        this.f16959m = aVar;
        androidx.core.graphics.drawable.a.o(aVar, b.d(this.f16958l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f16959m});
        this.f16965s = layerDrawable;
        return K(layerDrawable);
    }

    private g g(boolean z10) {
        LayerDrawable layerDrawable = this.f16965s;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 0) {
            if (f16945u) {
                return (g) ((LayerDrawable) ((InsetDrawable) this.f16965s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
            }
            return (g) this.f16965s.getDrawable(!z10 ? 1 : 0);
        }
        return null;
    }

    private g n() {
        return g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(boolean z10) {
        this.f16960n = z10;
        J();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(ColorStateList colorStateList) {
        if (this.f16957k != colorStateList) {
            this.f16957k = colorStateList;
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(int i10) {
        if (this.f16954h != i10) {
            this.f16954h = i10;
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(ColorStateList colorStateList) {
        if (this.f16956j != colorStateList) {
            this.f16956j = colorStateList;
            if (f() != null) {
                androidx.core.graphics.drawable.a.o(f(), this.f16956j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(PorterDuff.Mode mode) {
        if (this.f16955i != mode) {
            this.f16955i = mode;
            if (f() != null && this.f16955i != null) {
                androidx.core.graphics.drawable.a.p(f(), this.f16955i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(boolean z10) {
        this.f16964r = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f16953g;
    }

    public int c() {
        return this.f16952f;
    }

    public int d() {
        return this.f16951e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f16965s;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 1) {
            if (this.f16965s.getNumberOfLayers() > 2) {
                return (n) this.f16965s.getDrawable(2);
            }
            return (n) this.f16965s.getDrawable(1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g f() {
        return g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList h() {
        return this.f16958l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k i() {
        return this.f16948b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        return this.f16957k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f16954h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList l() {
        return this.f16956j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode m() {
        return this.f16955i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f16961o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f16963q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return this.f16964r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TypedArray typedArray) {
        this.f16949c = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        this.f16950d = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        this.f16951e = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        this.f16952f = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        int i10 = R$styleable.MaterialButton_cornerRadius;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.f16953g = dimensionPixelSize;
            z(this.f16948b.w(dimensionPixelSize));
            this.f16962p = true;
        }
        this.f16954h = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        this.f16955i = u.f(typedArray.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f16956j = c.a(this.f16947a.getContext(), typedArray, R$styleable.MaterialButton_backgroundTint);
        this.f16957k = c.a(this.f16947a.getContext(), typedArray, R$styleable.MaterialButton_strokeColor);
        this.f16958l = c.a(this.f16947a.getContext(), typedArray, R$styleable.MaterialButton_rippleColor);
        this.f16963q = typedArray.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        this.f16966t = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        this.f16964r = typedArray.getBoolean(R$styleable.MaterialButton_toggleCheckedStateOnClick, true);
        int G = g1.G(this.f16947a);
        int paddingTop = this.f16947a.getPaddingTop();
        int F = g1.F(this.f16947a);
        int paddingBottom = this.f16947a.getPaddingBottom();
        if (typedArray.hasValue(R$styleable.MaterialButton_android_background)) {
            t();
        } else {
            H();
        }
        g1.E0(this.f16947a, G + this.f16949c, paddingTop + this.f16951e, F + this.f16950d, paddingBottom + this.f16952f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        this.f16961o = true;
        this.f16947a.setSupportBackgroundTintList(this.f16956j);
        this.f16947a.setSupportBackgroundTintMode(this.f16955i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(boolean z10) {
        this.f16963q = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i10) {
        if (!this.f16962p || this.f16953g != i10) {
            this.f16953g = i10;
            this.f16962p = true;
            z(this.f16948b.w(i10));
        }
    }

    public void w(int i10) {
        G(this.f16951e, i10);
    }

    public void x(int i10) {
        G(i10, this.f16952f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(ColorStateList colorStateList) {
        if (this.f16958l != colorStateList) {
            this.f16958l = colorStateList;
            boolean z10 = f16945u;
            if (z10 && (this.f16947a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f16947a.getBackground()).setColor(b.d(colorStateList));
            } else if (!z10 && (this.f16947a.getBackground() instanceof ib.a)) {
                ((ib.a) this.f16947a.getBackground()).setTintList(b.d(colorStateList));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(k kVar) {
        this.f16948b = kVar;
        I(kVar);
    }
}
