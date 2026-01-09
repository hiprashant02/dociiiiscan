package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class tU extends FrameLayout {
    private Context BOt;
    private ImageView ISU;
    private View KN;
    private View LbE;
    private int QM;
    private View QlQ;
    private AnimatorSet Ry;
    private int jC;
    private ObjectAnimator tU;
    private boolean zJ;

    public tU(Context context, int i10, int i11) {
        super(context);
        this.zJ = false;
        this.Ry = new AnimatorSet();
        this.jC = i10;
        this.QM = i11;
        this.BOt = context;
        zJ();
        LbE();
    }

    private void LbE() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.LbE, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.LbE, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.QlQ, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.QlQ, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.KN, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.KN, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.ISU, "rotation", 0.0f, -20.0f, 0.0f);
        this.tU = ofFloat7;
        ofFloat7.setDuration(1000L);
        this.Ry.setDuration(1500L);
        this.Ry.setInterpolator(new AccelerateDecelerateInterpolator());
        this.Ry.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4).with(ofFloat5).with(ofFloat6);
        this.Ry.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.KN.tU.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                tU.this.zJ = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (tU.this.zJ) {
                    return;
                }
                tU.this.tU.start();
                tU.this.Ry.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void zJ() {
        View view = new View(this.BOt);
        this.LbE = view;
        view.setBackground(Ry("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (this.jC * 0.45d), (int) (this.QM * 0.45d));
        layoutParams.gravity = 17;
        this.LbE.setLayoutParams(layoutParams);
        addView(this.LbE);
        View view2 = new View(this.BOt);
        this.QlQ = view2;
        view2.setBackground(Ry("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (this.jC * 0.25d), (int) (this.QM * 0.25d));
        layoutParams2.gravity = 17;
        this.QlQ.setLayoutParams(layoutParams2);
        addView(this.QlQ);
        View view3 = new View(this.BOt);
        this.KN = view3;
        view3.setBackground(Ry("#807BBEFF", "#FF7BBEFF"));
        int i10 = this.jC;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (i10 * 0.25d), (int) (i10 * 0.25d));
        layoutParams3.gravity = 17;
        this.KN.setLayoutParams(layoutParams3);
        addView(this.KN);
        ImageView imageView = new ImageView(this.BOt);
        this.ISU = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_blue_hand"));
        this.ISU.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (this.jC * 0.62d), (int) (this.QM * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.ISU.setLayoutParams(layoutParams4);
        addView(this.ISU);
    }

    public void tU() {
        this.zJ = true;
        ObjectAnimator objectAnimator = this.tU;
        if (objectAnimator == null || this.Ry == null) {
            return;
        }
        objectAnimator.cancel();
        this.Ry.cancel();
    }

    private GradientDrawable Ry(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    public void Ry() {
        this.zJ = false;
        ObjectAnimator objectAnimator = this.tU;
        if (objectAnimator == null || this.Ry == null) {
            return;
        }
        objectAnimator.start();
        this.Ry.start();
    }
}
