package com.cv.docscanner.cameraX;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Looper;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
/* compiled from: ViewAnimUtilsSafe.java */
/* loaded from: classes2.dex */
public final class n2 {

    /* renamed from: a  reason: collision with root package name */
    private static final AccelerateDecelerateInterpolator f11693a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewAnimUtilsSafe.java */
    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f11694a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f11695b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f11696c;

        a(View view, boolean z10, int i10) {
            this.f11694a = view;
            this.f11695b = z10;
            this.f11696c = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                n2.p(this.f11694a, 1.0f);
                if (this.f11695b) {
                    n2.q(this.f11694a, 1.0f, 1.0f);
                }
                n2.r(this.f11694a, this.f11696c);
            } catch (Throwable unused) {
            }
        }
    }

    public static void f(View view) {
        g(view, 220L, false);
    }

    public static void g(final View view, final long j10, final boolean z10) {
        if (view == null) {
            return;
        }
        m(view, new Runnable() { // from class: com.cv.docscanner.cameraX.m2
            @Override // java.lang.Runnable
            public final void run() {
                n2.k(view, z10, j10);
            }
        });
    }

    public static void h(View view) {
        i(view, 220L, 8, false);
    }

    public static void i(final View view, final long j10, int i10, final boolean z10) {
        final int i11;
        if (view == null) {
            return;
        }
        if (i10 != 4 && i10 != 8) {
            i11 = 8;
        } else {
            i11 = i10;
        }
        m(view, new Runnable() { // from class: com.cv.docscanner.cameraX.l2
            @Override // java.lang.Runnable
            public final void run() {
                n2.l(view, i11, j10, z10);
            }
        });
    }

    private static boolean j(View view) {
        try {
            if (view.getWindowVisibility() == 8) {
                return false;
            }
            return view.isAttachedToWindow();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(View view, boolean z10, long j10) {
        try {
            if (!j(view)) {
                t(view, 0);
                return;
            }
            o(view);
            if (view.getVisibility() != 0) {
                p(view, 0.0f);
                if (z10) {
                    q(view, 0.97f, 0.97f);
                }
                r(view, 0);
            }
            ViewPropertyAnimator n10 = n(view);
            if (n10 == null) {
                t(view, 0);
                return;
            }
            n10.alpha(1.0f).setDuration(Math.max(0L, j10)).setInterpolator(f11693a).withLayer().setListener(null);
            if (z10) {
                n10.scaleX(1.0f).scaleY(1.0f);
            }
            s(n10);
        } catch (Throwable unused) {
            t(view, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(View view, int i10, long j10, boolean z10) {
        try {
            if (j(view) && view.getVisibility() == 0) {
                o(view);
                ViewPropertyAnimator n10 = n(view);
                if (n10 == null) {
                    t(view, i10);
                    return;
                }
                n10.alpha(0.0f).setDuration(Math.max(0L, j10)).setInterpolator(f11693a).withLayer().setListener(new a(view, z10, i10));
                if (z10) {
                    n10.scaleX(0.97f).scaleY(0.97f);
                }
                s(n10);
                return;
            }
            t(view, i10);
        } catch (Throwable unused) {
            t(view, i10);
        }
    }

    private static void m(View view, Runnable runnable) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                view.post(runnable);
            }
        } catch (Throwable unused) {
        }
    }

    private static ViewPropertyAnimator n(View view) {
        try {
            return view.animate();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void o(View view) {
        try {
            view.animate().cancel();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(View view, float f10) {
        try {
            view.setAlpha(f10);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(View view, float f10, float f11) {
        try {
            view.setScaleX(f10);
            view.setScaleY(f11);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(View view, int i10) {
        try {
            view.setVisibility(i10);
        } catch (Throwable unused) {
        }
    }

    private static void s(ViewPropertyAnimator viewPropertyAnimator) {
        try {
            viewPropertyAnimator.start();
        } catch (Throwable unused) {
        }
    }

    private static void t(View view, int i10) {
        try {
            o(view);
        } catch (Throwable unused) {
        }
        if (i10 == 0) {
            try {
                p(view, 1.0f);
                q(view, 1.0f, 1.0f);
            } catch (Throwable unused2) {
                return;
            }
        }
        r(view, i10);
    }
}
