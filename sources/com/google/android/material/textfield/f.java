package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
/* compiled from: ClearTextEndIconDelegate.java */
/* loaded from: classes3.dex */
public class f extends t {

    /* renamed from: e */
    private final int f17920e;

    /* renamed from: f */
    private final int f17921f;

    /* renamed from: g */
    private final TimeInterpolator f17922g;

    /* renamed from: h */
    private final TimeInterpolator f17923h;

    /* renamed from: i */
    private EditText f17924i;

    /* renamed from: j */
    private final View.OnClickListener f17925j;

    /* renamed from: k */
    private final View.OnFocusChangeListener f17926k;

    /* renamed from: l */
    private AnimatorSet f17927l;

    /* renamed from: m */
    private ValueAnimator f17928m;

    /* compiled from: ClearTextEndIconDelegate.java */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
            f.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.f17987b.Z(true);
        }
    }

    /* compiled from: ClearTextEndIconDelegate.java */
    /* loaded from: classes3.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
            f.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f17987b.Z(false);
        }
    }

    public f(s sVar) {
        super(sVar);
        this.f17925j = new d(this);
        this.f17926k = new e(this);
        Context context = sVar.getContext();
        int i10 = R$attr.motionDurationShort3;
        this.f17920e = gb.a.f(context, i10, 100);
        this.f17921f = gb.a.f(sVar.getContext(), i10, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
        this.f17922g = gb.a.g(sVar.getContext(), R$attr.motionEasingLinearInterpolator, ta.a.f52951a);
        this.f17923h = gb.a.g(sVar.getContext(), R$attr.motionEasingEmphasizedInterpolator, ta.a.f52954d);
    }

    private void A(boolean z10) {
        boolean z11;
        if (this.f17987b.E() == z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && !this.f17927l.isRunning()) {
            this.f17928m.cancel();
            this.f17927l.start();
            if (z11) {
                this.f17927l.end();
            }
        } else if (!z10) {
            this.f17927l.cancel();
            this.f17928m.start();
            if (z11) {
                this.f17928m.end();
            }
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f17922g);
        ofFloat.setDuration(this.f17920e);
        ofFloat.addUpdateListener(new c(this));
        return ofFloat;
    }

    private ValueAnimator C() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f17923h);
        ofFloat.setDuration(this.f17921f);
        ofFloat.addUpdateListener(new com.google.android.material.textfield.b(this));
        return ofFloat;
    }

    private void D() {
        ValueAnimator C = C();
        ValueAnimator B = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17927l = animatorSet;
        animatorSet.playTogether(C, B);
        this.f17927l.addListener(new a());
        ValueAnimator B2 = B(1.0f, 0.0f);
        this.f17928m = B2;
        B2.addListener(new b());
    }

    public /* synthetic */ void E(ValueAnimator valueAnimator) {
        this.f17989d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public /* synthetic */ void F(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f17989d.setScaleX(floatValue);
        this.f17989d.setScaleY(floatValue);
    }

    public /* synthetic */ void G(View view) {
        EditText editText = this.f17924i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        r();
    }

    public /* synthetic */ void H(View view, boolean z10) {
        A(J());
    }

    public /* synthetic */ void I() {
        A(true);
    }

    private boolean J() {
        EditText editText = this.f17924i;
        if (editText != null && ((editText.hasFocus() || this.f17989d.hasFocus()) && this.f17924i.getText().length() > 0)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void a(Editable editable) {
        if (this.f17987b.w() != null) {
            return;
        }
        A(J());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public int c() {
        return R$string.clear_text_end_icon_content_description;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public int d() {
        return R$drawable.mtrl_ic_cancel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnFocusChangeListener e() {
        return this.f17926k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnClickListener f() {
        return this.f17925j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnFocusChangeListener g() {
        return this.f17926k;
    }

    @Override // com.google.android.material.textfield.t
    public void n(EditText editText) {
        this.f17924i = editText;
        this.f17986a.setEndIconVisible(J());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void q(boolean z10) {
        if (this.f17987b.w() == null) {
            return;
        }
        A(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void s() {
        D();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void u() {
        EditText editText = this.f17924i;
        if (editText != null) {
            editText.post(new com.google.android.material.textfield.a(this));
        }
    }
}
