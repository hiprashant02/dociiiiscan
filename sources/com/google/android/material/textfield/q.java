package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.accessibility.c;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.google.android.material.internal.CheckableImageButton;
/* compiled from: DropdownMenuEndIconDelegate.java */
/* loaded from: classes3.dex */
public class q extends t {

    /* renamed from: s */
    private static final boolean f17940s = true;

    /* renamed from: e */
    private final int f17941e;

    /* renamed from: f */
    private final int f17942f;

    /* renamed from: g */
    private final TimeInterpolator f17943g;

    /* renamed from: h */
    private AutoCompleteTextView f17944h;

    /* renamed from: i */
    private final View.OnClickListener f17945i;

    /* renamed from: j */
    private final View.OnFocusChangeListener f17946j;

    /* renamed from: k */
    private final c.b f17947k;

    /* renamed from: l */
    private boolean f17948l;

    /* renamed from: m */
    private boolean f17949m;

    /* renamed from: n */
    private boolean f17950n;

    /* renamed from: o */
    private long f17951o;

    /* renamed from: p */
    private AccessibilityManager f17952p;

    /* renamed from: q */
    private ValueAnimator f17953q;

    /* renamed from: r */
    private ValueAnimator f17954r;

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
            q.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            q.this.r();
            q.this.f17954r.start();
        }
    }

    public q(s sVar) {
        super(sVar);
        this.f17945i = new j(this);
        this.f17946j = new k(this);
        this.f17947k = new l(this);
        this.f17951o = Long.MAX_VALUE;
        Context context = sVar.getContext();
        int i10 = R$attr.motionDurationShort3;
        this.f17942f = gb.a.f(context, i10, 67);
        this.f17941e = gb.a.f(sVar.getContext(), i10, 50);
        this.f17943g = gb.a.g(sVar.getContext(), R$attr.motionEasingLinearInterpolator, ta.a.f52951a);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f17943g);
        ofFloat.setDuration(i10);
        ofFloat.addUpdateListener(new m(this));
        return ofFloat;
    }

    private void F() {
        this.f17954r = E(this.f17942f, 0.0f, 1.0f);
        ValueAnimator E = E(this.f17941e, 1.0f, 0.0f);
        this.f17953q = E;
        E.addListener(new a());
    }

    private boolean G() {
        long currentTimeMillis = System.currentTimeMillis() - this.f17951o;
        if (currentTimeMillis >= 0 && currentTimeMillis <= 300) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void H() {
        boolean isPopupShowing = this.f17944h.isPopupShowing();
        O(isPopupShowing);
        this.f17949m = isPopupShowing;
    }

    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        this.f17989d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public /* synthetic */ void J(View view) {
        Q();
    }

    public /* synthetic */ void K(View view, boolean z10) {
        this.f17948l = z10;
        r();
        if (!z10) {
            O(false);
            this.f17949m = false;
        }
    }

    public /* synthetic */ void L(boolean z10) {
        int i10;
        AutoCompleteTextView autoCompleteTextView = this.f17944h;
        if (autoCompleteTextView != null && !r.a(autoCompleteTextView)) {
            CheckableImageButton checkableImageButton = this.f17989d;
            if (z10) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            g1.A0(checkableImageButton, i10);
        }
    }

    public /* synthetic */ boolean M(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (G()) {
                this.f17949m = false;
            }
            Q();
            R();
        }
        return false;
    }

    public /* synthetic */ void N() {
        R();
        O(false);
    }

    private void O(boolean z10) {
        if (this.f17950n != z10) {
            this.f17950n = z10;
            this.f17954r.cancel();
            this.f17953q.start();
        }
    }

    private void P() {
        this.f17944h.setOnTouchListener(new o(this));
        if (f17940s) {
            this.f17944h.setOnDismissListener(new p(this));
        }
        this.f17944h.setThreshold(0);
    }

    private void Q() {
        if (this.f17944h == null) {
            return;
        }
        if (G()) {
            this.f17949m = false;
        }
        if (!this.f17949m) {
            if (f17940s) {
                O(!this.f17950n);
            } else {
                this.f17950n = !this.f17950n;
                r();
            }
            if (this.f17950n) {
                this.f17944h.requestFocus();
                this.f17944h.showDropDown();
                return;
            }
            this.f17944h.dismissDropDown();
            return;
        }
        this.f17949m = false;
    }

    private void R() {
        this.f17949m = true;
        this.f17951o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.t
    public void a(Editable editable) {
        if (this.f17952p.isTouchExplorationEnabled() && r.a(this.f17944h) && !this.f17989d.hasFocus()) {
            this.f17944h.dismissDropDown();
        }
        this.f17944h.post(new n(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public int c() {
        return R$string.exposed_dropdown_menu_content_description;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public int d() {
        if (f17940s) {
            return R$drawable.mtrl_dropdown_arrow;
        }
        return R$drawable.mtrl_ic_arrow_drop_down;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnFocusChangeListener e() {
        return this.f17946j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnClickListener f() {
        return this.f17945i;
    }

    @Override // com.google.android.material.textfield.t
    public c.b h() {
        return this.f17947k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean i(int i10) {
        if (i10 != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean k() {
        return this.f17948l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean l() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean m() {
        return this.f17950n;
    }

    @Override // com.google.android.material.textfield.t
    public void n(EditText editText) {
        this.f17944h = D(editText);
        P();
        this.f17986a.setErrorIconDrawable((Drawable) null);
        if (!r.a(editText) && this.f17952p.isTouchExplorationEnabled()) {
            g1.A0(this.f17989d, 2);
        }
        this.f17986a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.t
    public void o(View view, androidx.core.view.accessibility.y yVar) {
        if (!r.a(this.f17944h)) {
            yVar.b0(Spinner.class.getName());
        }
        if (yVar.M()) {
            yVar.m0(null);
        }
    }

    @Override // com.google.android.material.textfield.t
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        boolean z10;
        if (this.f17952p.isEnabled() && !r.a(this.f17944h)) {
            if (accessibilityEvent.getEventType() == 32768 && this.f17950n && !this.f17944h.isPopupShowing()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (accessibilityEvent.getEventType() == 1 || z10) {
                Q();
                R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void s() {
        F();
        this.f17952p = (AccessibilityManager) this.f17988c.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean t() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void u() {
        AutoCompleteTextView autoCompleteTextView = this.f17944h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f17940s) {
                this.f17944h.setOnDismissListener(null);
            }
        }
    }
}
