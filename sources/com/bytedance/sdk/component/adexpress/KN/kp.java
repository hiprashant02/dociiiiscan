package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class kp extends RelativeLayout {
    private String BOt;
    private AnimatorSet ISU;
    private AnimatorSet KN;
    private TextView LbE;
    private AnimatorSet QM;
    private TextView QlQ;
    private ImageView Ry;
    private AnimatorSet jC;
    private int jOT;
    private ImageView tU;
    private ImageView zJ;

    public kp(Context context) {
        super(context);
        this.KN = new AnimatorSet();
        this.ISU = new AnimatorSet();
        this.jC = new AnimatorSet();
        this.QM = new AnimatorSet();
        this.jOT = 100;
        Ry(context);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.KN;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tU();
    }

    public void setGuideText(String str) {
        TextView textView = this.LbE;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.QlQ != null) {
            if (TextUtils.isEmpty(str)) {
                this.QlQ.setText("");
            } else {
                this.QlQ.setText(str);
            }
        }
    }

    public void zJ() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Ry, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Ry, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.Ry, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), -this.jOT));
        ofFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), this.jOT));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.KN.kp.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (kp.this.zJ != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) kp.this.zJ.getLayoutParams();
                    layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    kp.this.zJ.setLayoutParams(layoutParams);
                }
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.zJ, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.zJ, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.tU, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.tU, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.tU, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.tU, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.tU, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), -this.jOT));
        ofFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.ISU.setDuration(50L);
        this.QM.setDuration(1500L);
        this.jC.setDuration(50L);
        this.ISU.playTogether(ofFloat2, ofFloat7, ofFloat5);
        this.jC.playTogether(ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4);
        this.QM.playTogether(ofFloat3, ofInt, ofFloat10);
        this.KN.playSequentially(this.jC, this.QM, this.ISU);
    }

    protected void Ry(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.LbE.Ry();
        }
        if ("5".equals(this.BOt)) {
            addView(com.bytedance.sdk.component.adexpress.zJ.Ry.KN(context));
            this.jOT = (int) (this.jOT * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.zJ.Ry.QlQ(context));
        }
        this.Ry = (ImageView) findViewById(2097610734);
        this.tU = (ImageView) findViewById(2097610735);
        this.LbE = (TextView) findViewById(2097610730);
        this.zJ = (ImageView) findViewById(2097610733);
        this.QlQ = (TextView) findViewById(2097610731);
    }

    public void tU() {
        try {
            AnimatorSet animatorSet = this.KN;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.jC;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.ISU;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.QM;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
        }
    }

    public kp(Context context, String str) {
        super(context);
        this.KN = new AnimatorSet();
        this.ISU = new AnimatorSet();
        this.jC = new AnimatorSet();
        this.QM = new AnimatorSet();
        this.jOT = 100;
        setClipChildren(false);
        this.BOt = str;
        Ry(context);
    }

    public void Ry() {
        zJ();
        this.KN.start();
        this.KN.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.KN.kp.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                kp.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.kp.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        kp.this.KN.start();
                    }
                }, 200L);
            }
        });
    }
}
