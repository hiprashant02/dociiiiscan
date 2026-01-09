package o9;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.hbb20.R$animator;
/* compiled from: VisibilityAnimationManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    protected final View f49461a;

    /* renamed from: b  reason: collision with root package name */
    protected AnimatorSet f49462b;

    /* renamed from: c  reason: collision with root package name */
    protected AnimatorSet f49463c;

    /* renamed from: d  reason: collision with root package name */
    private float f49464d;

    /* renamed from: e  reason: collision with root package name */
    private float f49465e;

    /* compiled from: VisibilityAnimationManager.java */
    /* loaded from: classes2.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        boolean f49466a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f49467b;

        a(View view) {
            this.f49467b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            this.f49466a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (!this.f49466a) {
                this.f49467b.setVisibility(4);
            }
            this.f49466a = false;
        }
    }

    /* compiled from: VisibilityAnimationManager.java */
    /* loaded from: classes2.dex */
    public static abstract class b<T extends e> {

        /* renamed from: a  reason: collision with root package name */
        protected final View f49469a;

        /* renamed from: b  reason: collision with root package name */
        protected int f49470b = R$animator.fastscroll__default_show;

        /* renamed from: c  reason: collision with root package name */
        protected int f49471c = R$animator.fastscroll__default_hide;

        /* renamed from: d  reason: collision with root package name */
        protected int f49472d = 1000;

        /* renamed from: e  reason: collision with root package name */
        protected float f49473e = 0.5f;

        /* renamed from: f  reason: collision with root package name */
        protected float f49474f = 0.5f;

        public b(View view) {
            this.f49469a = view;
        }

        public abstract T a();

        public b<T> b(float f10) {
            this.f49473e = f10;
            return this;
        }

        public b<T> c(float f10) {
            this.f49474f = f10;
            return this;
        }
    }

    /* compiled from: VisibilityAnimationManager.java */
    /* loaded from: classes2.dex */
    public static class c extends b<e> {
        public c(View view) {
            super(view);
        }

        @Override // o9.e.b
        public e a() {
            return new e(this.f49469a, this.f49470b, this.f49471c, this.f49473e, this.f49474f, this.f49472d);
        }
    }

    protected e(View view, int i10, int i11, float f10, float f11, int i12) {
        this.f49461a = view;
        this.f49464d = f10;
        this.f49465e = f11;
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(view.getContext(), i11);
        this.f49462b = animatorSet;
        animatorSet.setStartDelay(i12);
        this.f49462b.setTarget(view);
        AnimatorSet animatorSet2 = (AnimatorSet) AnimatorInflater.loadAnimator(view.getContext(), i10);
        this.f49463c = animatorSet2;
        animatorSet2.setTarget(view);
        this.f49462b.addListener(new a(view));
        c();
    }

    public void a() {
        c();
        this.f49462b.start();
    }

    public void b() {
        this.f49462b.cancel();
        if (this.f49461a.getVisibility() == 4) {
            this.f49461a.setVisibility(0);
            c();
            this.f49463c.start();
        }
    }

    protected void c() {
        View view = this.f49461a;
        view.setPivotX(this.f49464d * view.getMeasuredWidth());
        View view2 = this.f49461a;
        view2.setPivotY(this.f49465e * view2.getMeasuredHeight());
    }
}
