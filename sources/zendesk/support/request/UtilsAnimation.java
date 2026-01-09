package zendesk.support.request;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
/* loaded from: classes5.dex */
class UtilsAnimation {

    /* renamed from: zendesk.support.request.UtilsAnimation$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        final int paddingBottom;
        final int paddingLeft;
        final int paddingRight;
        final /* synthetic */ ValueAnimator val$valueAnimator;
        final /* synthetic */ View val$view;

        AnonymousClass1(View view, ValueAnimator valueAnimator) {
            this.val$view = view;
            this.val$valueAnimator = valueAnimator;
            this.paddingLeft = view.getPaddingLeft();
            this.paddingRight = view.getPaddingRight();
            this.paddingBottom = view.getPaddingBottom();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$view.setPadding(this.paddingLeft, ((Integer) this.val$valueAnimator.getAnimatedValue()).intValue(), this.paddingRight, this.paddingBottom);
        }
    }

    /* renamed from: zendesk.support.request.UtilsAnimation$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        final int paddingLeft;
        final int paddingRight;
        final int paddingTop;
        final /* synthetic */ ValueAnimator val$valueAnimator;
        final /* synthetic */ View val$view;

        AnonymousClass2(View view, ValueAnimator valueAnimator) {
            this.val$view = view;
            this.val$valueAnimator = valueAnimator;
            this.paddingLeft = view.getPaddingLeft();
            this.paddingRight = view.getPaddingRight();
            this.paddingTop = view.getPaddingTop();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$view.setPadding(this.paddingLeft, this.paddingTop, this.paddingRight, ((Integer) this.val$valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: zendesk.support.request.UtilsAnimation$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ FrameLayout.LayoutParams val$params;
        final /* synthetic */ View val$view;

        AnonymousClass3(FrameLayout.LayoutParams layoutParams, View view) {
            this.val$params = layoutParams;
            this.val$view = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$params.leftMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.val$params.rightMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.val$view.requestLayout();
        }
    }

    /* renamed from: zendesk.support.request.UtilsAnimation$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View val$view;

        AnonymousClass4(View view) {
            this.val$view = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$view.setMinimumHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    private UtilsAnimation() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ValueAnimator bottomPaddingAnimator(View view, int i10, int i11, int i12) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new AnonymousClass2(view, ofInt));
        ofInt.setDuration(i12);
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ValueAnimator minHeightAnimator(View view, int i10, int i11, int i12) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new AnonymousClass4(view));
        ofInt.setDuration(i12);
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ValueAnimator sideMarginsAnimator(View view, int i10, int i11, int i12) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new AnonymousClass3((FrameLayout.LayoutParams) view.getLayoutParams(), view));
        ofInt.setDuration(i12);
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ValueAnimator topPaddingAnimator(View view, int i10, int i11, int i12) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new AnonymousClass1(view, ofInt));
        ofInt.setDuration(i12);
        return ofInt;
    }
}
