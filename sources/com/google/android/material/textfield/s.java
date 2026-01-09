package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.p1;
import androidx.core.view.accessibility.c;
import androidx.core.view.g1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EndCompoundLayout.java */
/* loaded from: classes3.dex */
public class s extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    final TextInputLayout f17956a;

    /* renamed from: b  reason: collision with root package name */
    private final FrameLayout f17957b;

    /* renamed from: c  reason: collision with root package name */
    private final CheckableImageButton f17958c;

    /* renamed from: d  reason: collision with root package name */
    private ColorStateList f17959d;

    /* renamed from: e  reason: collision with root package name */
    private PorterDuff.Mode f17960e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnLongClickListener f17961f;

    /* renamed from: g  reason: collision with root package name */
    private final CheckableImageButton f17962g;

    /* renamed from: h  reason: collision with root package name */
    private final d f17963h;

    /* renamed from: i  reason: collision with root package name */
    private int f17964i;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashSet<TextInputLayout.h> f17965j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f17966k;

    /* renamed from: l  reason: collision with root package name */
    private PorterDuff.Mode f17967l;

    /* renamed from: m  reason: collision with root package name */
    private int f17968m;

    /* renamed from: n  reason: collision with root package name */
    private ImageView.ScaleType f17969n;

    /* renamed from: o  reason: collision with root package name */
    private View.OnLongClickListener f17970o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f17971p;

    /* renamed from: q  reason: collision with root package name */
    private final TextView f17972q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f17973r;

    /* renamed from: s  reason: collision with root package name */
    private EditText f17974s;

    /* renamed from: t  reason: collision with root package name */
    private final AccessibilityManager f17975t;

    /* renamed from: u  reason: collision with root package name */
    private c.b f17976u;

    /* renamed from: v  reason: collision with root package name */
    private final TextWatcher f17977v;

    /* renamed from: w  reason: collision with root package name */
    private final TextInputLayout.g f17978w;

    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes3.dex */
    class a extends com.google.android.material.internal.r {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            s.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.r, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            s.this.m().b(charSequence, i10, i11, i12);
        }
    }

    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes3.dex */
    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout) {
            if (s.this.f17974s == textInputLayout.getEditText()) {
                return;
            }
            if (s.this.f17974s != null) {
                s.this.f17974s.removeTextChangedListener(s.this.f17977v);
                if (s.this.f17974s.getOnFocusChangeListener() == s.this.m().e()) {
                    s.this.f17974s.setOnFocusChangeListener(null);
                }
            }
            s.this.f17974s = textInputLayout.getEditText();
            if (s.this.f17974s != null) {
                s.this.f17974s.addTextChangedListener(s.this.f17977v);
            }
            s.this.m().n(s.this.f17974s);
            s sVar = s.this;
            sVar.g0(sVar.m());
        }
    }

    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes3.dex */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            s.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            s.this.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes3.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<t> f17982a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private final s f17983b;

        /* renamed from: c  reason: collision with root package name */
        private final int f17984c;

        /* renamed from: d  reason: collision with root package name */
        private final int f17985d;

        d(s sVar, p1 p1Var) {
            this.f17983b = sVar;
            this.f17984c = p1Var.n(R$styleable.TextInputLayout_endIconDrawable, 0);
            this.f17985d = p1Var.n(R$styleable.TextInputLayout_passwordToggleDrawable, 0);
        }

        private t b(int i10) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                return new q(this.f17983b);
                            }
                            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
                        }
                        return new f(this.f17983b);
                    }
                    return new z(this.f17983b, this.f17985d);
                }
                return new x(this.f17983b);
            }
            return new g(this.f17983b);
        }

        t c(int i10) {
            t tVar = this.f17982a.get(i10);
            if (tVar == null) {
                t b10 = b(i10);
                this.f17982a.append(i10, b10);
                return b10;
            }
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(TextInputLayout textInputLayout, p1 p1Var) {
        super(textInputLayout.getContext());
        this.f17964i = 0;
        this.f17965j = new LinkedHashSet<>();
        this.f17977v = new a();
        b bVar = new b();
        this.f17978w = bVar;
        this.f17975t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f17956a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f17957b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton i10 = i(this, from, R$id.text_input_error_icon);
        this.f17958c = i10;
        CheckableImageButton i11 = i(frameLayout, from, R$id.text_input_end_icon);
        this.f17962g = i11;
        this.f17963h = new d(this, p1Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f17972q = appCompatTextView;
        B(p1Var);
        A(p1Var);
        C(p1Var);
        frameLayout.addView(i11);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(i10);
        textInputLayout.h(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void A(p1 p1Var) {
        int i10 = R$styleable.TextInputLayout_passwordToggleEnabled;
        if (!p1Var.s(i10)) {
            int i11 = R$styleable.TextInputLayout_endIconTint;
            if (p1Var.s(i11)) {
                this.f17966k = hb.c.b(getContext(), p1Var, i11);
            }
            int i12 = R$styleable.TextInputLayout_endIconTintMode;
            if (p1Var.s(i12)) {
                this.f17967l = com.google.android.material.internal.u.f(p1Var.k(i12, -1), null);
            }
        }
        int i13 = R$styleable.TextInputLayout_endIconMode;
        if (p1Var.s(i13)) {
            T(p1Var.k(i13, 0));
            int i14 = R$styleable.TextInputLayout_endIconContentDescription;
            if (p1Var.s(i14)) {
                P(p1Var.p(i14));
            }
            N(p1Var.a(R$styleable.TextInputLayout_endIconCheckable, true));
        } else if (p1Var.s(i10)) {
            int i15 = R$styleable.TextInputLayout_passwordToggleTint;
            if (p1Var.s(i15)) {
                this.f17966k = hb.c.b(getContext(), p1Var, i15);
            }
            int i16 = R$styleable.TextInputLayout_passwordToggleTintMode;
            if (p1Var.s(i16)) {
                this.f17967l = com.google.android.material.internal.u.f(p1Var.k(i16, -1), null);
            }
            T(p1Var.a(i10, false) ? 1 : 0);
            P(p1Var.p(R$styleable.TextInputLayout_passwordToggleContentDescription));
        }
        S(p1Var.f(R$styleable.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size)));
        int i17 = R$styleable.TextInputLayout_endIconScaleType;
        if (p1Var.s(i17)) {
            W(u.b(p1Var.k(i17, -1)));
        }
    }

    private void B(p1 p1Var) {
        int i10 = R$styleable.TextInputLayout_errorIconTint;
        if (p1Var.s(i10)) {
            this.f17959d = hb.c.b(getContext(), p1Var, i10);
        }
        int i11 = R$styleable.TextInputLayout_errorIconTintMode;
        if (p1Var.s(i11)) {
            this.f17960e = com.google.android.material.internal.u.f(p1Var.k(i11, -1), null);
        }
        int i12 = R$styleable.TextInputLayout_errorIconDrawable;
        if (p1Var.s(i12)) {
            b0(p1Var.g(i12));
        }
        this.f17958c.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        g1.A0(this.f17958c, 2);
        this.f17958c.setClickable(false);
        this.f17958c.setPressable(false);
        this.f17958c.setFocusable(false);
    }

    private void C(p1 p1Var) {
        this.f17972q.setVisibility(8);
        this.f17972q.setId(R$id.textinput_suffix_text);
        this.f17972q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        g1.r0(this.f17972q, 1);
        p0(p1Var.n(R$styleable.TextInputLayout_suffixTextAppearance, 0));
        int i10 = R$styleable.TextInputLayout_suffixTextColor;
        if (p1Var.s(i10)) {
            q0(p1Var.c(i10));
        }
        o0(p1Var.p(R$styleable.TextInputLayout_suffixText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        AccessibilityManager accessibilityManager;
        c.b bVar = this.f17976u;
        if (bVar != null && (accessibilityManager = this.f17975t) != null) {
            androidx.core.view.accessibility.c.b(accessibilityManager, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f17976u != null && this.f17975t != null && g1.S(this)) {
            androidx.core.view.accessibility.c.a(this.f17975t, this.f17976u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(t tVar) {
        if (this.f17974s == null) {
            return;
        }
        if (tVar.e() != null) {
            this.f17974s.setOnFocusChangeListener(tVar.e());
        }
        if (tVar.g() != null) {
            this.f17962g.setOnFocusChangeListener(tVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R$layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        u.e(checkableImageButton);
        if (hb.c.i(getContext())) {
            androidx.core.view.a0.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i10) {
        Iterator<TextInputLayout.h> it2 = this.f17965j.iterator();
        while (it2.hasNext()) {
            it2.next().a(this.f17956a, i10);
        }
    }

    private void r0(t tVar) {
        tVar.s();
        this.f17976u = tVar.h();
        g();
    }

    private void s0(t tVar) {
        L();
        this.f17976u = null;
        tVar.u();
    }

    private int t(t tVar) {
        int i10 = this.f17963h.f17984c;
        if (i10 == 0) {
            return tVar.d();
        }
        return i10;
    }

    private void t0(boolean z10) {
        if (z10 && n() != null) {
            Drawable mutate = androidx.core.graphics.drawable.a.r(n()).mutate();
            androidx.core.graphics.drawable.a.n(mutate, this.f17956a.getErrorCurrentTextColors());
            this.f17962g.setImageDrawable(mutate);
            return;
        }
        u.a(this.f17956a, this.f17962g, this.f17966k, this.f17967l);
    }

    private void u0() {
        int i10;
        boolean z10;
        boolean z11;
        FrameLayout frameLayout = this.f17957b;
        int i11 = 8;
        if (this.f17962g.getVisibility() == 0 && !F()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        frameLayout.setVisibility(i10);
        if (this.f17971p != null && !this.f17973r) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!E() && !F() && z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            i11 = 0;
        }
        setVisibility(i11);
    }

    private void v0() {
        boolean z10;
        int i10 = 0;
        if (s() != null && this.f17956a.M() && this.f17956a.a0()) {
            z10 = true;
        } else {
            z10 = false;
        }
        CheckableImageButton checkableImageButton = this.f17958c;
        if (!z10) {
            i10 = 8;
        }
        checkableImageButton.setVisibility(i10);
        u0();
        w0();
        if (!z()) {
            this.f17956a.l0();
        }
    }

    private void x0() {
        int i10;
        int visibility = this.f17972q.getVisibility();
        boolean z10 = false;
        if (this.f17971p != null && !this.f17973r) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        if (visibility != i10) {
            t m10 = m();
            if (i10 == 0) {
                z10 = true;
            }
            m10.q(z10);
        }
        u0();
        this.f17972q.setVisibility(i10);
        this.f17956a.l0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        if (z() && this.f17962g.isChecked()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E() {
        if (this.f17957b.getVisibility() == 0 && this.f17962g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F() {
        if (this.f17958c.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(boolean z10) {
        this.f17973r = z10;
        x0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        v0();
        J();
        I();
        if (m().t()) {
            t0(this.f17956a.a0());
        }
    }

    void I() {
        u.d(this.f17956a, this.f17962g, this.f17966k);
    }

    void J() {
        u.d(this.f17956a, this.f17958c, this.f17959d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z10) {
        boolean z11;
        boolean isActivated;
        boolean isChecked;
        t m10 = m();
        boolean z12 = true;
        if (m10.l() && (isChecked = this.f17962g.isChecked()) != m10.m()) {
            this.f17962g.setChecked(!isChecked);
            z11 = true;
        } else {
            z11 = false;
        }
        if (m10.j() && (isActivated = this.f17962g.isActivated()) != m10.k()) {
            M(!isActivated);
        } else {
            z12 = z11;
        }
        if (z10 || z12) {
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(boolean z10) {
        this.f17962g.setActivated(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z10) {
        this.f17962g.setCheckable(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(int i10) {
        CharSequence charSequence;
        if (i10 != 0) {
            charSequence = getResources().getText(i10);
        } else {
            charSequence = null;
        }
        P(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f17962g.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = g.a.b(getContext(), i10);
        } else {
            drawable = null;
        }
        R(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(Drawable drawable) {
        this.f17962g.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f17956a, this.f17962g, this.f17966k, this.f17967l);
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(int i10) {
        if (i10 >= 0) {
            if (i10 != this.f17968m) {
                this.f17968m = i10;
                u.g(this.f17962g, i10);
                u.g(this.f17958c, i10);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(int i10) {
        boolean z10;
        if (this.f17964i == i10) {
            return;
        }
        s0(m());
        int i11 = this.f17964i;
        this.f17964i = i10;
        j(i11);
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Z(z10);
        t m10 = m();
        Q(t(m10));
        O(m10.c());
        N(m10.l());
        if (m10.i(this.f17956a.getBoxBackgroundMode())) {
            r0(m10);
            U(m10.f());
            EditText editText = this.f17974s;
            if (editText != null) {
                m10.n(editText);
                g0(m10);
            }
            u.a(this.f17956a, this.f17962g, this.f17966k, this.f17967l);
            K(true);
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f17956a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(View.OnClickListener onClickListener) {
        u.h(this.f17962g, onClickListener, this.f17970o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(View.OnLongClickListener onLongClickListener) {
        this.f17970o = onLongClickListener;
        u.i(this.f17962g, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(ImageView.ScaleType scaleType) {
        this.f17969n = scaleType;
        u.j(this.f17962g, scaleType);
        u.j(this.f17958c, scaleType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(ColorStateList colorStateList) {
        if (this.f17966k != colorStateList) {
            this.f17966k = colorStateList;
            u.a(this.f17956a, this.f17962g, colorStateList, this.f17967l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(PorterDuff.Mode mode) {
        if (this.f17967l != mode) {
            this.f17967l = mode;
            u.a(this.f17956a, this.f17962g, this.f17966k, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(boolean z10) {
        int i10;
        if (E() != z10) {
            CheckableImageButton checkableImageButton = this.f17962g;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            checkableImageButton.setVisibility(i10);
            u0();
            w0();
            this.f17956a.l0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = g.a.b(getContext(), i10);
        } else {
            drawable = null;
        }
        b0(drawable);
        J();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(Drawable drawable) {
        this.f17958c.setImageDrawable(drawable);
        v0();
        u.a(this.f17956a, this.f17958c, this.f17959d, this.f17960e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(View.OnClickListener onClickListener) {
        u.h(this.f17958c, onClickListener, this.f17961f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(View.OnLongClickListener onLongClickListener) {
        this.f17961f = onLongClickListener;
        u.i(this.f17958c, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e0(ColorStateList colorStateList) {
        if (this.f17959d != colorStateList) {
            this.f17959d = colorStateList;
            u.a(this.f17956a, this.f17958c, colorStateList, this.f17960e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f0(PorterDuff.Mode mode) {
        if (this.f17960e != mode) {
            this.f17960e = mode;
            u.a(this.f17956a, this.f17958c, this.f17959d, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.f17962g.performClick();
        this.f17962g.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h0(int i10) {
        CharSequence charSequence;
        if (i10 != 0) {
            charSequence = getResources().getText(i10);
        } else {
            charSequence = null;
        }
        i0(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i0(CharSequence charSequence) {
        this.f17962g.setContentDescription(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j0(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = g.a.b(getContext(), i10);
        } else {
            drawable = null;
        }
        k0(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton k() {
        if (F()) {
            return this.f17958c;
        }
        if (z() && E()) {
            return this.f17962g;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k0(Drawable drawable) {
        this.f17962g.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence l() {
        return this.f17962g.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l0(boolean z10) {
        if (z10 && this.f17964i != 1) {
            T(1);
        } else if (!z10) {
            T(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t m() {
        return this.f17963h.c(this.f17964i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m0(ColorStateList colorStateList) {
        this.f17966k = colorStateList;
        u.a(this.f17956a, this.f17962g, colorStateList, this.f17967l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable n() {
        return this.f17962g.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n0(PorterDuff.Mode mode) {
        this.f17967l = mode;
        u.a(this.f17956a, this.f17962g, this.f17966k, mode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int o() {
        return this.f17968m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o0(CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.f17971p = charSequence2;
        this.f17972q.setText(charSequence);
        x0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int p() {
        return this.f17964i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0(int i10) {
        androidx.core.widget.n.o(this.f17972q, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageView.ScaleType q() {
        return this.f17969n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q0(ColorStateList colorStateList) {
        this.f17972q.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton r() {
        return this.f17962g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable s() {
        return this.f17958c.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence u() {
        return this.f17962g.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable v() {
        return this.f17962g.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w() {
        return this.f17971p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w0() {
        int i10;
        if (this.f17956a.f17854d == null) {
            return;
        }
        if (!E() && !F()) {
            i10 = g1.F(this.f17956a.f17854d);
        } else {
            i10 = 0;
        }
        g1.E0(this.f17972q, getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.f17956a.f17854d.getPaddingTop(), i10, this.f17956a.f17854d.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList x() {
        return this.f17972q.getTextColors();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextView y() {
        return this.f17972q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z() {
        if (this.f17964i != 0) {
            return true;
        }
        return false;
    }
}
