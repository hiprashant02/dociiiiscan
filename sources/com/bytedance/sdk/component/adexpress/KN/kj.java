package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class kj extends FrameLayout {
    private AnimatorSet LbE;
    private boolean QlQ;
    private Context Ry;
    private ImageView tU;
    private pIU zJ;

    public kj(Context context) {
        super(context);
        this.QlQ = true;
        this.Ry = context;
        this.LbE = new AnimatorSet();
        zJ();
        LbE();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.kj.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kj.this.tU.getLayoutParams();
                layoutParams.topMargin = (int) ((kj.this.zJ.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(kj.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((kj.this.zJ.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(kj.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-kj.this.zJ.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(kj.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-kj.this.zJ.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(kj.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                kj.this.tU.setLayoutParams(layoutParams);
            }
        });
    }

    private void LbE() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.tU, "scaleX", 1.0f, 0.9f);
        ofFloat.setDuration(800L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.KN.kj.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (kj.this.QlQ) {
                    kj.this.zJ.Ry();
                }
                kj kjVar = kj.this;
                kjVar.QlQ = !kjVar.QlQ;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kj.this.tU, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                ofFloat2.start();
                kj.this.tU.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.tU, "scaleY", 1.0f, 0.9f);
        ofFloat2.setDuration(800L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.LbE.playTogether(ofFloat, ofFloat2);
    }

    private void zJ() {
        this.zJ = new pIU(this.Ry);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 40.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.zJ, layoutParams);
        this.tU = new ImageView(this.Ry);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 62.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 62.0f));
        layoutParams2.gravity = 16;
        this.tU.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(this.Ry, "tt_splash_hand"));
        addView(this.tU, layoutParams2);
    }

    public void tU() {
        AnimatorSet animatorSet = this.LbE;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pIU piu = this.zJ;
        if (piu != null) {
            piu.tU();
        }
        ImageView imageView = this.tU;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void Ry() {
        this.LbE.start();
    }
}
