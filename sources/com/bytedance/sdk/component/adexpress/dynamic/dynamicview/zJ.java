package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class zJ extends KN {
    ObjectAnimator Ry;
    private boolean eJ;

    /* renamed from: kp  reason: collision with root package name */
    private Runnable f10730kp;

    /* renamed from: ri  reason: collision with root package name */
    private int f10731ri;
    ObjectAnimator tU;

    public zJ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.f10731ri = 0;
        this.eJ = false;
        this.f10730kp = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zJ.1
            @Override // java.lang.Runnable
            public void run() {
                zJ.this.Ry();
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
        postDelayed(this.f10730kp, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD
    public void tU() {
        removeCallbacks(this.f10730kp);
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
        final View childAt;
        final View childAt2 = getChildAt(this.f10731ri);
        if (childAt2 == null) {
            return;
        }
        int i10 = this.f10731ri;
        if (i10 == 0) {
            this.eJ = false;
        }
        if (i10 + 1 < getChildCount() && ((ViewGroup) getChildAt(this.f10731ri + 1)).getChildCount() > 0) {
            childAt = getChildAt(this.f10731ri + 1);
            this.Ry = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.ISU + getChildAt(this.f10731ri).getWidth())) / 2);
        } else {
            this.eJ = true;
            childAt = getChildAt(this.f10731ri - 1);
            this.Ry = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.ISU + getChildAt(this.f10731ri).getWidth()) / 2);
        }
        if (childAt == null) {
            return;
        }
        this.Ry.setInterpolator(new LinearInterpolator());
        this.Ry.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zJ.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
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
        if (this.eJ) {
            this.tU = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.ISU + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.tU = ObjectAnimator.ofFloat(childAt, "translationX", (this.ISU + childAt.getWidth()) / 2, 0.0f);
        }
        this.tU.setInterpolator(new LinearInterpolator());
        this.tU.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zJ.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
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
        if (this.eJ) {
            this.f10731ri--;
        } else {
            this.f10731ri++;
        }
        postDelayed(this.f10730kp, 2000L);
    }
}
