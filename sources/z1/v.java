package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;
import androidx.transition.R$id;
import z1.m;
/* compiled from: TranslationAnimationCreator.java */
/* loaded from: classes.dex */
class v {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Animator a(View view, t tVar, int i10, int i11, float f10, float f11, float f12, float f13, TimeInterpolator timeInterpolator, m mVar) {
        float f14;
        float f15;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) tVar.f55629b.getTag(R$id.transition_position);
        if (iArr != null) {
            f14 = (iArr[0] - i10) + translationX;
            f15 = (iArr[1] - i11) + translationY;
        } else {
            f14 = f10;
            f15 = f11;
        }
        int round = i10 + Math.round(f14 - translationX);
        int round2 = i11 + Math.round(f15 - translationY);
        view.setTranslationX(f14);
        view.setTranslationY(f15);
        if (f14 == f12 && f15 == f13) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat(View.TRANSLATION_X, f14, f12), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, f15, f13));
        a aVar = new a(view, tVar.f55629b, round, round2, translationX, translationY);
        mVar.a(aVar);
        ofPropertyValuesHolder.addListener(aVar);
        z1.a.a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* compiled from: TranslationAnimationCreator.java */
    /* loaded from: classes.dex */
    private static class a extends AnimatorListenerAdapter implements m.f {

        /* renamed from: a  reason: collision with root package name */
        private final View f55635a;

        /* renamed from: b  reason: collision with root package name */
        private final View f55636b;

        /* renamed from: c  reason: collision with root package name */
        private final int f55637c;

        /* renamed from: d  reason: collision with root package name */
        private final int f55638d;

        /* renamed from: e  reason: collision with root package name */
        private int[] f55639e;

        /* renamed from: f  reason: collision with root package name */
        private float f55640f;

        /* renamed from: g  reason: collision with root package name */
        private float f55641g;

        /* renamed from: h  reason: collision with root package name */
        private final float f55642h;

        /* renamed from: i  reason: collision with root package name */
        private final float f55643i;

        a(View view, View view2, int i10, int i11, float f10, float f11) {
            this.f55636b = view;
            this.f55635a = view2;
            this.f55637c = i10 - Math.round(view.getTranslationX());
            this.f55638d = i11 - Math.round(view.getTranslationY());
            this.f55642h = f10;
            this.f55643i = f11;
            int i12 = R$id.transition_position;
            int[] iArr = (int[]) view2.getTag(i12);
            this.f55639e = iArr;
            if (iArr != null) {
                view2.setTag(i12, null);
            }
        }

        @Override // z1.m.f
        public void b(m mVar) {
            this.f55636b.setTranslationX(this.f55642h);
            this.f55636b.setTranslationY(this.f55643i);
            mVar.S(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f55639e == null) {
                this.f55639e = new int[2];
            }
            this.f55639e[0] = Math.round(this.f55637c + this.f55636b.getTranslationX());
            this.f55639e[1] = Math.round(this.f55638d + this.f55636b.getTranslationY());
            this.f55635a.setTag(R$id.transition_position, this.f55639e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f55640f = this.f55636b.getTranslationX();
            this.f55641g = this.f55636b.getTranslationY();
            this.f55636b.setTranslationX(this.f55642h);
            this.f55636b.setTranslationY(this.f55643i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f55636b.setTranslationX(this.f55640f);
            this.f55636b.setTranslationY(this.f55641g);
        }

        @Override // z1.m.f
        public void a(m mVar) {
        }

        @Override // z1.m.f
        public void c(m mVar) {
        }

        @Override // z1.m.f
        public void d(m mVar) {
        }

        @Override // z1.m.f
        public void e(m mVar) {
        }
    }
}
