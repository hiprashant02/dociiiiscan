package zendesk.classic.messaging.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: ValueAnimators.java */
/* loaded from: classes5.dex */
class f0 {

    /* compiled from: ValueAnimators.java */
    /* loaded from: classes5.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final int f56479a;

        /* renamed from: b  reason: collision with root package name */
        final int f56480b;

        /* renamed from: c  reason: collision with root package name */
        final int f56481c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f56482d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ValueAnimator f56483e;

        a(View view, ValueAnimator valueAnimator) {
            this.f56482d = view;
            this.f56483e = valueAnimator;
            this.f56479a = view.getPaddingLeft();
            this.f56480b = view.getPaddingRight();
            this.f56481c = view.getPaddingBottom();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f56482d.setPadding(this.f56479a, ((Integer) this.f56483e.getAnimatedValue()).intValue(), this.f56480b, this.f56481c);
        }
    }

    /* compiled from: ValueAnimators.java */
    /* loaded from: classes5.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup.MarginLayoutParams f56484a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f56485b;

        b(ViewGroup.MarginLayoutParams marginLayoutParams, View view) {
            this.f56484a = marginLayoutParams;
            this.f56485b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f56484a.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.f56485b.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ValueAnimator a(View view, int i10, int i11, long j10) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new b((ViewGroup.MarginLayoutParams) view.getLayoutParams(), view));
        ofInt.setDuration(j10);
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ValueAnimator b(View view, int i10, int i11, long j10) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new a(view, ofInt));
        ofInt.setDuration(j10);
        return ofInt;
    }
}
