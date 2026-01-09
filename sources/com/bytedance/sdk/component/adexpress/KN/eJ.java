package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class eJ extends FrameLayout {
    private AnimatorSet ISU;
    private AnimatorSet KN;
    private ImageView LbE;
    private AnimatorSet QM;
    private TextView QlQ;
    private Context Ry;
    private AnimatorSet jC;
    private ImageView tU;
    private ImageView zJ;

    public eJ(Context context) {
        super(context);
        this.KN = new AnimatorSet();
        this.ISU = new AnimatorSet();
        this.jC = new AnimatorSet();
        this.QM = new AnimatorSet();
        this.Ry = context;
        zJ();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    public void setGuideText(String str) {
        this.QlQ.setText(str);
    }

    private void LbE() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.tU, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.zJ, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.zJ, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.LbE, "alpha", 0.0f, 1.0f);
        this.jC.setDuration(300L);
        this.jC.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.tU, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), 90.0f));
        ofFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), 90.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.KN.eJ.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eJ.this.LbE.getLayoutParams();
                layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                eJ.this.LbE.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.zJ, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), 90.0f));
        ofFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.QM.setDuration(1500L);
        this.QM.playTogether(ofFloat5, ofInt, ofFloat6);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.tU, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.LbE, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.zJ, "alpha", 1.0f, 0.0f);
        this.ISU.setDuration(50L);
        this.ISU.playTogether(ofFloat7, ofFloat8, ofFloat9);
        this.KN.playSequentially(this.jC, this.QM, this.ISU);
    }

    private void zJ() {
        ImageView imageView = new ImageView(this.Ry);
        this.LbE = imageView;
        imageView.setBackgroundResource(com.bytedance.sdk.component.utils.vv.LbE(this.Ry, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 30.0f);
        addView(this.LbE, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.Ry);
        this.zJ = imageView2;
        imageView2.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(this.Ry, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 50.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 30.0f);
        addView(this.zJ, layoutParams2);
        ImageView imageView3 = new ImageView(this.Ry);
        this.tU = imageView3;
        imageView3.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(this.Ry, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 80.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 30.0f);
        addView(this.tU, layoutParams3);
        TextView textView = new TextView(this.Ry);
        this.QlQ = textView;
        textView.setTextColor(-1);
        this.QlQ.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.QlQ, layoutParams4);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.eJ.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) eJ.this.tU.getLayoutParams();
                layoutParams5.topMargin = (int) ((eJ.this.zJ.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(eJ.this.getContext(), 7.0f));
                int Ry = (-eJ.this.zJ.getMeasuredWidth()) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(eJ.this.Ry, 30.0f));
                layoutParams5.leftMargin = Ry;
                layoutParams5.setMarginStart(Ry);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                eJ.this.tU.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) eJ.this.LbE.getLayoutParams();
                layoutParams6.topMargin = (int) ((eJ.this.zJ.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(eJ.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((eJ.this.zJ.getMeasuredWidth() / 2.0f) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(eJ.this.Ry, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                eJ.this.LbE.setLayoutParams(layoutParams6);
            }
        });
    }

    public void Ry() {
        LbE();
        this.KN.start();
        this.KN.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.KN.eJ.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                eJ.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.eJ.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        eJ.this.KN.start();
                    }
                }, 200L);
            }
        });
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
            AnimatorSet animatorSet3 = this.QM;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.ISU;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
