package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.p1;
import androidx.core.view.g1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StartCompoundLayout.java */
/* loaded from: classes3.dex */
public class a0 extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final TextInputLayout f17906a;

    /* renamed from: b  reason: collision with root package name */
    private final TextView f17907b;

    /* renamed from: c  reason: collision with root package name */
    private CharSequence f17908c;

    /* renamed from: d  reason: collision with root package name */
    private final CheckableImageButton f17909d;

    /* renamed from: e  reason: collision with root package name */
    private ColorStateList f17910e;

    /* renamed from: f  reason: collision with root package name */
    private PorterDuff.Mode f17911f;

    /* renamed from: g  reason: collision with root package name */
    private int f17912g;

    /* renamed from: h  reason: collision with root package name */
    private ImageView.ScaleType f17913h;

    /* renamed from: i  reason: collision with root package name */
    private View.OnLongClickListener f17914i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f17915j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(TextInputLayout textInputLayout, p1 p1Var) {
        super(textInputLayout.getContext());
        this.f17906a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f17909d = checkableImageButton;
        u.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f17907b = appCompatTextView;
        i(p1Var);
        h(p1Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void B() {
        int i10;
        boolean z10;
        int i11 = 8;
        if (this.f17908c != null && !this.f17915j) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        if (this.f17909d.getVisibility() != 0 && i10 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i11 = 0;
        }
        setVisibility(i11);
        this.f17907b.setVisibility(i10);
        this.f17906a.l0();
    }

    private void h(p1 p1Var) {
        this.f17907b.setVisibility(8);
        this.f17907b.setId(R$id.textinput_prefix_text);
        this.f17907b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        g1.r0(this.f17907b, 1);
        n(p1Var.n(R$styleable.TextInputLayout_prefixTextAppearance, 0));
        int i10 = R$styleable.TextInputLayout_prefixTextColor;
        if (p1Var.s(i10)) {
            o(p1Var.c(i10));
        }
        m(p1Var.p(R$styleable.TextInputLayout_prefixText));
    }

    private void i(p1 p1Var) {
        if (hb.c.i(getContext())) {
            androidx.core.view.a0.c((ViewGroup.MarginLayoutParams) this.f17909d.getLayoutParams(), 0);
        }
        t(null);
        u(null);
        int i10 = R$styleable.TextInputLayout_startIconTint;
        if (p1Var.s(i10)) {
            this.f17910e = hb.c.b(getContext(), p1Var, i10);
        }
        int i11 = R$styleable.TextInputLayout_startIconTintMode;
        if (p1Var.s(i11)) {
            this.f17911f = com.google.android.material.internal.u.f(p1Var.k(i11, -1), null);
        }
        int i12 = R$styleable.TextInputLayout_startIconDrawable;
        if (p1Var.s(i12)) {
            r(p1Var.g(i12));
            int i13 = R$styleable.TextInputLayout_startIconContentDescription;
            if (p1Var.s(i13)) {
                q(p1Var.p(i13));
            }
            p(p1Var.a(R$styleable.TextInputLayout_startIconCheckable, true));
        }
        s(p1Var.f(R$styleable.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size)));
        int i14 = R$styleable.TextInputLayout_startIconScaleType;
        if (p1Var.s(i14)) {
            v(u.b(p1Var.k(i14, -1)));
        }
    }

    void A() {
        int G;
        EditText editText = this.f17906a.f17854d;
        if (editText == null) {
            return;
        }
        if (j()) {
            G = 0;
        } else {
            G = g1.G(editText);
        }
        g1.E0(this.f17907b, G, editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence a() {
        return this.f17908c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f17907b.getTextColors();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextView c() {
        return this.f17907b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence d() {
        return this.f17909d.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable e() {
        return this.f17909d.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f17912g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageView.ScaleType g() {
        return this.f17913h;
    }

    boolean j() {
        if (this.f17909d.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(boolean z10) {
        this.f17915j = z10;
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        u.d(this.f17906a, this.f17909d, this.f17910e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.f17908c = charSequence2;
        this.f17907b.setText(charSequence);
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i10) {
        androidx.core.widget.n.o(this.f17907b, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ColorStateList colorStateList) {
        this.f17907b.setTextColor(colorStateList);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(boolean z10) {
        this.f17909d.setCheckable(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(CharSequence charSequence) {
        if (d() != charSequence) {
            this.f17909d.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Drawable drawable) {
        this.f17909d.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f17906a, this.f17909d, this.f17910e, this.f17911f);
            y(true);
            l();
            return;
        }
        y(false);
        t(null);
        u(null);
        q(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i10) {
        if (i10 >= 0) {
            if (i10 != this.f17912g) {
                this.f17912g = i10;
                u.g(this.f17909d, i10);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(View.OnClickListener onClickListener) {
        u.h(this.f17909d, onClickListener, this.f17914i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(View.OnLongClickListener onLongClickListener) {
        this.f17914i = onLongClickListener;
        u.i(this.f17909d, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(ImageView.ScaleType scaleType) {
        this.f17913h = scaleType;
        u.j(this.f17909d, scaleType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        if (this.f17910e != colorStateList) {
            this.f17910e = colorStateList;
            u.a(this.f17906a, this.f17909d, colorStateList, this.f17911f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        if (this.f17911f != mode) {
            this.f17911f = mode;
            u.a(this.f17906a, this.f17909d, this.f17910e, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(boolean z10) {
        int i10;
        if (j() != z10) {
            CheckableImageButton checkableImageButton = this.f17909d;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            checkableImageButton.setVisibility(i10);
            A();
            B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(androidx.core.view.accessibility.y yVar) {
        if (this.f17907b.getVisibility() == 0) {
            yVar.n0(this.f17907b);
            yVar.C0(this.f17907b);
            return;
        }
        yVar.C0(this.f17909d);
    }
}
