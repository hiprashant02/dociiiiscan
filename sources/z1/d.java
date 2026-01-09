package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.g1;
/* compiled from: Fade.java */
/* loaded from: classes.dex */
public class d extends p0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Fade.java */
    /* loaded from: classes.dex */
    public class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f55525a;

        a(View view) {
            this.f55525a = view;
        }

        @Override // z1.m.f
        public void b(m mVar) {
            c0.g(this.f55525a, 1.0f);
            c0.a(this.f55525a);
            mVar.S(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Fade.java */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final View f55527a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f55528b = false;

        b(View view) {
            this.f55527a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.g(this.f55527a, 1.0f);
            if (this.f55528b) {
                this.f55527a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (g1.P(this.f55527a) && this.f55527a.getLayerType() == 0) {
                this.f55528b = true;
                this.f55527a.setLayerType(2, null);
            }
        }
    }

    public d(int i10) {
        m0(i10);
    }

    private Animator n0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        c0.g(view, f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, c0.f55523b, f11);
        ofFloat.addListener(new b(view));
        a(new a(view));
        return ofFloat;
    }

    private static float o0(t tVar, float f10) {
        Float f11;
        if (tVar != null && (f11 = (Float) tVar.f55628a.get("android:fade:transitionAlpha")) != null) {
            return f11.floatValue();
        }
        return f10;
    }

    @Override // z1.p0
    public Animator i0(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        float f10 = 0.0f;
        float o02 = o0(tVar, 0.0f);
        if (o02 != 1.0f) {
            f10 = o02;
        }
        return n0(view, f10, 1.0f);
    }

    @Override // z1.p0, z1.m
    public void j(t tVar) {
        super.j(tVar);
        tVar.f55628a.put("android:fade:transitionAlpha", Float.valueOf(c0.c(tVar.f55629b)));
    }

    @Override // z1.p0
    public Animator k0(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        c0.e(view);
        return n0(view, o0(tVar, 1.0f), 0.0f);
    }

    public d() {
    }
}
