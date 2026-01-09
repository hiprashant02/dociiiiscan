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
public class fzd extends FrameLayout {
    private TextView KN;
    private AnimatorSet LbE;
    private boolean QlQ;
    private Context Ry;
    private ImageView tU;
    private LbE zJ;

    public fzd(Context context) {
        super(context);
        this.QlQ = true;
        this.Ry = context;
        this.LbE = new AnimatorSet();
        zJ();
        LbE();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.fzd.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fzd.this.tU.getLayoutParams();
                layoutParams.topMargin = ((int) ((fzd.this.zJ.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(fzd.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(fzd.this.Ry, 20.0f));
                layoutParams.leftMargin = ((int) ((fzd.this.zJ.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(fzd.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(fzd.this.Ry, 20.0f));
                layoutParams.bottomMargin = (int) (((-fzd.this.zJ.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(fzd.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-fzd.this.zJ.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(fzd.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                fzd.this.tU.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.KN.setText(str);
    }

    public void setGuideTextColor(int i10) {
        this.KN.setTextColor(i10);
    }

    private void LbE() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.tU, "scaleX", 1.0f, 0.8f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.KN.fzd.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (fzd.this.QlQ) {
                    fzd.this.zJ.Ry();
                    fzd.this.zJ.setAlpha(1.0f);
                } else {
                    fzd.this.zJ.tU();
                    fzd.this.zJ.setAlpha(0.0f);
                }
                fzd fzdVar = fzd.this;
                fzdVar.QlQ = !fzdVar.QlQ;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fzd.this.tU, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                fzd.this.tU.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.tU, "scaleY", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.LbE.playTogether(ofFloat, ofFloat2);
    }

    private void zJ() {
        this.zJ = new LbE(this.Ry);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 80.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 80.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 20.0f);
        int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 20.0f);
        layoutParams.leftMargin = Ry;
        layoutParams.setMarginStart(Ry);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.zJ, layoutParams);
        this.zJ.Ry();
        this.tU = new ImageView(this.Ry);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 80.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 80.0f));
        this.tU.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(this.Ry, "tt_splash_hand"));
        addView(this.tU, layoutParams2);
        TextView textView = new TextView(this.Ry);
        this.KN = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 10.0f);
        addView(this.KN, layoutParams3);
    }

    public void tU() {
        AnimatorSet animatorSet = this.LbE;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        LbE lbE = this.zJ;
        if (lbE != null) {
            lbE.tU();
        }
    }

    public void Ry() {
        this.LbE.start();
    }
}
