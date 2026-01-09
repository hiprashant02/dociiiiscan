package com.github.barteksc.pdfviewer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AnimationManager.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private PDFView f16224a;

    /* renamed from: b  reason: collision with root package name */
    private ValueAnimator f16225b;

    /* renamed from: c  reason: collision with root package name */
    private OverScroller f16226c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f16227d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f16228e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimationManager.java */
    /* renamed from: com.github.barteksc.pdfviewer.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0316a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        C0316a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.f16224a.Z();
            a.this.f16228e = false;
            a.this.e();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f16224a.Z();
            a.this.f16228e = false;
            a.this.e();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f16224a.b0(((Float) valueAnimator.getAnimatedValue()).floatValue(), a.this.f16224a.getCurrentYOffset());
            a.this.f16224a.Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimationManager.java */
    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.f16224a.Z();
            a.this.f16228e = false;
            a.this.e();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f16224a.Z();
            a.this.f16228e = false;
            a.this.e();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f16224a.b0(a.this.f16224a.getCurrentXOffset(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
            a.this.f16224a.Y();
        }
    }

    public a(PDFView pDFView) {
        this.f16224a = pDFView;
        this.f16226c = new OverScroller(pDFView.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f16224a.getScrollHandle() != null) {
            this.f16224a.getScrollHandle().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (this.f16226c.computeScrollOffset()) {
            this.f16224a.b0(this.f16226c.getCurrX(), this.f16226c.getCurrY());
            this.f16224a.Y();
        } else if (this.f16227d) {
            this.f16227d = false;
            this.f16224a.Z();
            e();
            this.f16224a.h0();
        }
    }

    public boolean f() {
        if (!this.f16227d && !this.f16228e) {
            return false;
        }
        return true;
    }

    public void g(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        l();
        this.f16227d = true;
        this.f16226c.fling(i10, i11, i12, i13, i14, i15, i16, i17);
    }

    public void h(float f10) {
        if (this.f16224a.P()) {
            j(this.f16224a.getCurrentYOffset(), f10);
        } else {
            i(this.f16224a.getCurrentXOffset(), f10);
        }
        this.f16228e = true;
    }

    public void i(float f10, float f11) {
        l();
        this.f16225b = ValueAnimator.ofFloat(f10, f11);
        C0316a c0316a = new C0316a();
        this.f16225b.setInterpolator(new DecelerateInterpolator());
        this.f16225b.addUpdateListener(c0316a);
        this.f16225b.addListener(c0316a);
        this.f16225b.setDuration(400L);
        this.f16225b.start();
    }

    public void j(float f10, float f11) {
        l();
        this.f16225b = ValueAnimator.ofFloat(f10, f11);
        b bVar = new b();
        this.f16225b.setInterpolator(new DecelerateInterpolator());
        this.f16225b.addUpdateListener(bVar);
        this.f16225b.addListener(bVar);
        this.f16225b.setDuration(400L);
        this.f16225b.start();
    }

    public void k(float f10, float f11, float f12, float f13) {
        l();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f12, f13);
        this.f16225b = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
        c cVar = new c(f10, f11);
        this.f16225b.addUpdateListener(cVar);
        this.f16225b.addListener(cVar);
        this.f16225b.setDuration(400L);
        this.f16225b.start();
    }

    public void l() {
        ValueAnimator valueAnimator = this.f16225b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f16225b = null;
        }
        m();
    }

    public void m() {
        this.f16227d = false;
        this.f16226c.forceFinished(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimationManager.java */
    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        private final float f16231a;

        /* renamed from: b  reason: collision with root package name */
        private final float f16232b;

        public c(float f10, float f11) {
            this.f16231a = f10;
            this.f16232b = f11;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.f16224a.Z();
            a.this.e();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f16224a.Z();
            a.this.f16224a.h0();
            a.this.e();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f16224a.E0(((Float) valueAnimator.getAnimatedValue()).floatValue(), new PointF(this.f16231a, this.f16232b));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
