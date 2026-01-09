package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IndicatorViewController.java */
/* loaded from: classes3.dex */
public final class v {
    private ColorStateList A;
    private Typeface B;

    /* renamed from: a  reason: collision with root package name */
    private final int f17990a;

    /* renamed from: b  reason: collision with root package name */
    private final int f17991b;

    /* renamed from: c  reason: collision with root package name */
    private final int f17992c;

    /* renamed from: d  reason: collision with root package name */
    private final TimeInterpolator f17993d;

    /* renamed from: e  reason: collision with root package name */
    private final TimeInterpolator f17994e;

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f17995f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f17996g;

    /* renamed from: h  reason: collision with root package name */
    private final TextInputLayout f17997h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayout f17998i;

    /* renamed from: j  reason: collision with root package name */
    private int f17999j;

    /* renamed from: k  reason: collision with root package name */
    private FrameLayout f18000k;

    /* renamed from: l  reason: collision with root package name */
    private Animator f18001l;

    /* renamed from: m  reason: collision with root package name */
    private final float f18002m;

    /* renamed from: n  reason: collision with root package name */
    private int f18003n;

    /* renamed from: o  reason: collision with root package name */
    private int f18004o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f18005p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f18006q;

    /* renamed from: r  reason: collision with root package name */
    private TextView f18007r;

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f18008s;

    /* renamed from: t  reason: collision with root package name */
    private int f18009t;

    /* renamed from: u  reason: collision with root package name */
    private int f18010u;

    /* renamed from: v  reason: collision with root package name */
    private ColorStateList f18011v;

    /* renamed from: w  reason: collision with root package name */
    private CharSequence f18012w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f18013x;

    /* renamed from: y  reason: collision with root package name */
    private TextView f18014y;

    /* renamed from: z  reason: collision with root package name */
    private int f18015z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndicatorViewController.java */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f18016a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f18017b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f18018c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextView f18019d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f18016a = i10;
            this.f18017b = textView;
            this.f18018c = i11;
            this.f18019d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            v.this.f18003n = this.f18016a;
            v.this.f18001l = null;
            TextView textView = this.f18017b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f18018c == 1 && v.this.f18007r != null) {
                    v.this.f18007r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f18019d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f18019d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f18019d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f18019d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndicatorViewController.java */
    /* loaded from: classes3.dex */
    public class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = v.this.f17997h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public v(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f17996g = context;
        this.f17997h = textInputLayout;
        this.f18002m = context.getResources().getDimensionPixelSize(R$dimen.design_textinput_caption_translate_y);
        int i10 = R$attr.motionDurationShort4;
        this.f17990a = gb.a.f(context, i10, Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE);
        this.f17991b = gb.a.f(context, R$attr.motionDurationMedium4, 167);
        this.f17992c = gb.a.f(context, i10, 167);
        int i11 = R$attr.motionEasingEmphasizedDecelerateInterpolator;
        this.f17993d = gb.a.g(context, i11, ta.a.f52954d);
        TimeInterpolator timeInterpolator = ta.a.f52951a;
        this.f17994e = gb.a.g(context, i11, timeInterpolator);
        this.f17995f = gb.a.g(context, R$attr.motionEasingLinearInterpolator, timeInterpolator);
    }

    private void D(int i10, int i11) {
        TextView m10;
        TextView m11;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (m11 = m(i11)) != null) {
            m11.setVisibility(0);
            m11.setAlpha(1.0f);
        }
        if (i10 != 0 && (m10 = m(i10)) != null) {
            m10.setVisibility(4);
            if (i10 == 1) {
                m10.setText((CharSequence) null);
            }
        }
        this.f18003n = i11;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        if (g1.T(this.f17997h) && this.f17997h.isEnabled() && (this.f18004o != this.f18003n || textView == null || !TextUtils.equals(textView.getText(), charSequence))) {
            return true;
        }
        return false;
    }

    private void S(int i10, int i11, boolean z10) {
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f18001l = animatorSet;
            ArrayList arrayList = new ArrayList();
            i(arrayList, this.f18013x, this.f18014y, 2, i10, i11);
            i(arrayList, this.f18006q, this.f18007r, 1, i10, i11);
            ta.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            D(i10, i11);
        }
        this.f17997h.m0();
        this.f17997h.q0(z10);
        this.f17997h.w0();
    }

    private boolean g() {
        if (this.f17998i != null && this.f17997h.getEditText() != null) {
            return true;
        }
        return false;
    }

    private void i(List<Animator> list, boolean z10, TextView textView, int i10, int i11, int i12) {
        boolean z11;
        boolean z12;
        if (textView != null && z10) {
            boolean z13 = false;
            if (i10 != i12 && i10 != i11) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                if (i12 == i10) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                ObjectAnimator j10 = j(textView, z12);
                if (i10 == i12 && i11 != 0) {
                    z13 = true;
                }
                if (z13) {
                    j10.setStartDelay(this.f17992c);
                }
                list.add(j10);
                if (i12 == i10 && i11 != 0) {
                    ObjectAnimator k10 = k(textView);
                    k10.setStartDelay(this.f17992c);
                    list.add(k10);
                }
            }
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        float f10;
        int i10;
        TimeInterpolator timeInterpolator;
        if (z10) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, f10);
        if (z10) {
            i10 = this.f17991b;
        } else {
            i10 = this.f17992c;
        }
        ofFloat.setDuration(i10);
        if (z10) {
            timeInterpolator = this.f17994e;
        } else {
            timeInterpolator = this.f17995f;
        }
        ofFloat.setInterpolator(timeInterpolator);
        return ofFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f18002m, 0.0f);
        ofFloat.setDuration(this.f17990a);
        ofFloat.setInterpolator(this.f17993d);
        return ofFloat;
    }

    private TextView m(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return this.f18014y;
        }
        return this.f18007r;
    }

    private int v(boolean z10, int i10, int i11) {
        if (z10) {
            return this.f17996g.getResources().getDimensionPixelSize(i10);
        }
        return i11;
    }

    private boolean y(int i10) {
        if (i10 == 1 && this.f18007r != null && !TextUtils.isEmpty(this.f18005p)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f18006q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B() {
        return this.f18013x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f17998i == null) {
            return;
        }
        if (z(i10) && (frameLayout = this.f18000k) != null) {
            frameLayout.removeView(textView);
        } else {
            this.f17998i.removeView(textView);
        }
        int i11 = this.f17999j - 1;
        this.f17999j = i11;
        O(this.f17998i, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(int i10) {
        this.f18009t = i10;
        TextView textView = this.f18007r;
        if (textView != null) {
            g1.r0(textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(CharSequence charSequence) {
        this.f18008s = charSequence;
        TextView textView = this.f18007r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(boolean z10) {
        if (this.f18006q == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f17996g);
            this.f18007r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            this.f18007r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f18007r.setTypeface(typeface);
            }
            H(this.f18010u);
            I(this.f18011v);
            F(this.f18008s);
            E(this.f18009t);
            this.f18007r.setVisibility(4);
            e(this.f18007r, 0);
        } else {
            w();
            C(this.f18007r, 0);
            this.f18007r = null;
            this.f17997h.m0();
            this.f17997h.w0();
        }
        this.f18006q = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H(int i10) {
        this.f18010u = i10;
        TextView textView = this.f18007r;
        if (textView != null) {
            this.f17997h.Z(textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(ColorStateList colorStateList) {
        this.f18011v = colorStateList;
        TextView textView = this.f18007r;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(int i10) {
        this.f18015z = i10;
        TextView textView = this.f18014y;
        if (textView != null) {
            androidx.core.widget.n.o(textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z10) {
        if (this.f18013x == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f17996g);
            this.f18014y = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            this.f18014y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f18014y.setTypeface(typeface);
            }
            this.f18014y.setVisibility(4);
            g1.r0(this.f18014y, 1);
            J(this.f18015z);
            L(this.A);
            e(this.f18014y, 1);
            this.f18014y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f18014y, 1);
            this.f18014y = null;
            this.f17997h.m0();
            this.f17997h.w0();
        }
        this.f18013x = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f18014y;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            M(this.f18007r, typeface);
            M(this.f18014y, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(CharSequence charSequence) {
        h();
        this.f18005p = charSequence;
        this.f18007r.setText(charSequence);
        int i10 = this.f18003n;
        if (i10 != 1) {
            this.f18004o = 1;
        }
        S(i10, this.f18004o, P(this.f18007r, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(CharSequence charSequence) {
        h();
        this.f18012w = charSequence;
        this.f18014y.setText(charSequence);
        int i10 = this.f18003n;
        if (i10 != 2) {
            this.f18004o = 2;
        }
        S(i10, this.f18004o, P(this.f18014y, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(TextView textView, int i10) {
        if (this.f17998i == null && this.f18000k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f17996g);
            this.f17998i = linearLayout;
            linearLayout.setOrientation(0);
            this.f17997h.addView(this.f17998i, -1, -2);
            this.f18000k = new FrameLayout(this.f17996g);
            this.f17998i.addView(this.f18000k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f17997h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f18000k.setVisibility(0);
            this.f18000k.addView(textView);
        } else {
            this.f17998i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f17998i.setVisibility(0);
        this.f17999j++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        if (g()) {
            EditText editText = this.f17997h.getEditText();
            boolean i10 = hb.c.i(this.f17996g);
            LinearLayout linearLayout = this.f17998i;
            int i11 = R$dimen.material_helper_text_font_1_3_padding_horizontal;
            g1.E0(linearLayout, v(i10, i11, g1.G(editText)), v(i10, R$dimen.material_helper_text_font_1_3_padding_top, this.f17996g.getResources().getDimensionPixelSize(R$dimen.material_helper_text_default_padding_top)), v(i10, i11, g1.F(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f18001l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return y(this.f18004o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f18009t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence o() {
        return this.f18008s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence p() {
        return this.f18005p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        TextView textView = this.f18007r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList r() {
        TextView textView = this.f18007r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence s() {
        return this.f18012w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View t() {
        return this.f18014y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int u() {
        TextView textView = this.f18014y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f18005p = null;
        h();
        if (this.f18003n == 1) {
            if (this.f18013x && !TextUtils.isEmpty(this.f18012w)) {
                this.f18004o = 2;
            } else {
                this.f18004o = 0;
            }
        }
        S(this.f18003n, this.f18004o, P(this.f18007r, ""));
    }

    void x() {
        h();
        int i10 = this.f18003n;
        if (i10 == 2) {
            this.f18004o = 0;
        }
        S(i10, this.f18004o, P(this.f18014y, ""));
    }

    boolean z(int i10) {
        if (i10 == 0 || i10 == 1) {
            return true;
        }
        return false;
    }
}
