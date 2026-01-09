package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class LbE extends KN {
    ObjectAnimator Ry;
    private Runnable eJ;

    /* renamed from: ri  reason: collision with root package name */
    private int f10718ri;
    ObjectAnimator tU;

    public LbE(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.f10718ri = 0;
        this.eJ = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                LbE.this.Ry();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.jC - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i10 != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.eJ, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD
    public void tU() {
        removeCallbacks(this.eJ);
        ObjectAnimator objectAnimator = this.Ry;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.Ry.cancel();
        }
        ObjectAnimator objectAnimator2 = this.tU;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.tU.cancel();
        }
        super.tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry() {
        final View childAt = getChildAt(this.f10718ri);
        final View childAt2 = getChildAt((this.f10718ri + 1) % getChildCount());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.jC + getChildAt(this.f10718ri).getHeight())) / 2);
        this.Ry = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.Ry.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.LbE.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.jC + childAt2.getHeight()) / 2, 0.0f);
        this.tU = ofFloat2;
        ofFloat2.setInterpolator(new LinearInterpolator());
        this.tU.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.LbE.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt2.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        this.Ry.setDuration(500L);
        this.tU.setDuration(500L);
        this.Ry.start();
        this.tU.start();
        int i10 = this.f10718ri + 1;
        this.f10718ri = i10;
        this.f10718ri = i10 % getChildCount();
        postDelayed(this.eJ, 2000L);
    }
}
