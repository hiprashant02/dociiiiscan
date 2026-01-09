package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
/* compiled from: ViewPropertyAnimatorCompat.java */
/* loaded from: classes.dex */
public final class z2 {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View> f4998a;

    /* renamed from: b  reason: collision with root package name */
    Runnable f4999b = null;

    /* renamed from: c  reason: collision with root package name */
    Runnable f5000c = null;

    /* renamed from: d  reason: collision with root package name */
    int f5001d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a3 f5002a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5003b;

        a(a3 a3Var, View view) {
            this.f5002a = a3Var;
            this.f5003b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5002a.a(this.f5003b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5002a.b(this.f5003b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f5002a.c(this.f5003b);
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    static class b {
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withEndAction(runnable);
        }

        static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator) {
            return viewPropertyAnimator.withLayer();
        }

        static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withStartAction(runnable);
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    static class c {
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z2(View view) {
        this.f4998a = new WeakReference<>(view);
    }

    private void j(View view, a3 a3Var) {
        if (a3Var != null) {
            view.animate().setListener(new a(a3Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public z2 b(float f10) {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f4998a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public z2 f(float f10) {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().rotation(f10);
        }
        return this;
    }

    public z2 g(long j10) {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public z2 h(Interpolator interpolator) {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public z2 i(a3 a3Var) {
        View view = this.f4998a.get();
        if (view != null) {
            j(view, a3Var);
        }
        return this;
    }

    public z2 k(long j10) {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public z2 l(final c3 c3Var) {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
        final View view = this.f4998a.get();
        if (view != null) {
            if (c3Var != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.y2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        c3.this.a(view);
                    }
                };
            } else {
                animatorUpdateListener = null;
            }
            c.a(view.animate(), animatorUpdateListener);
        }
        return this;
    }

    public void m() {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public z2 n(float f10) {
        View view = this.f4998a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }

    public z2 o(Runnable runnable) {
        View view = this.f4998a.get();
        if (view != null) {
            b.a(view.animate(), runnable);
        }
        return this;
    }
}
