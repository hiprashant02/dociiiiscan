package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class pjf extends FrameLayout {
    private TextView KN;
    private AnimatorSet LbE;
    private boolean QlQ;
    private Context Ry;
    private ImageView tU;
    private pIU zJ;

    public pjf(Context context) {
        super(context);
        this.QlQ = true;
        this.Ry = context;
        this.LbE = new AnimatorSet();
        zJ();
        LbE();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.pjf.1
            @Override // java.lang.Runnable
            public void run() {
                int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.Ry, 50.0f);
                int Ry2 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.Ry, 50.0f);
                if (pjf.this.zJ.getMeasuredHeight() > 0) {
                    Ry = pjf.this.zJ.getMeasuredHeight();
                }
                if (pjf.this.zJ.getMeasuredWidth() > 0) {
                    Ry2 = pjf.this.zJ.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pjf.this.tU.getLayoutParams();
                layoutParams.topMargin = ((int) ((Ry / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.Ry, 40.0f));
                layoutParams.leftMargin = ((int) ((Ry2 / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.Ry, 20.0f));
                layoutParams.bottomMargin = (int) (((-Ry) / 2.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-Ry2) / 2.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(pjf.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                pjf.this.tU.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.KN.setVisibility(0);
        this.KN.setText(str);
    }

    public void setGuideTextColor(int i10) {
        this.KN.setTextColor(i10);
    }

    private void LbE() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.tU, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat.setDuration(600L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.KN.pjf.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (pjf.this.QlQ) {
                    pjf.this.zJ.Ry();
                }
                pjf pjfVar = pjf.this;
                pjfVar.QlQ = !pjfVar.QlQ;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pjf.this.tU, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                pjf.this.tU.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.tU, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat2.setDuration(600L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.LbE.playTogether(ofFloat, ofFloat2);
    }

    private void zJ() {
        this.zJ = new pIU(this.Ry);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 50.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 40.0f);
        int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 20.0f);
        layoutParams.leftMargin = Ry;
        layoutParams.setMarginStart(Ry);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.zJ, layoutParams);
        this.tU = new ImageView(this.Ry);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 78.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 78.0f));
        this.tU.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(this.Ry, "tt_splash_hand"));
        addView(this.tU, layoutParams2);
        TextView textView = new TextView(this.Ry);
        this.KN = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 10.0f);
        addView(this.KN, layoutParams3);
        this.KN.setVisibility(8);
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
