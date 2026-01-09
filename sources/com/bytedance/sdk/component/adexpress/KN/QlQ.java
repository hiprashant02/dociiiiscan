package com.bytedance.sdk.component.adexpress.KN;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class QlQ extends FrameLayout {
    private ImageView Ry;
    private AnimatorSet tU;

    public QlQ(Context context) {
        super(context);
        zJ();
        LbE();
    }

    private void LbE() {
        this.tU = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Ry, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        ofFloat.setDuration(2000L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Ry, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        ofFloat2.setDuration(2000L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.tU.playTogether(ofFloat, ofFloat2);
    }

    private void zJ() {
        ImageView imageView = new ImageView(getContext());
        this.Ry = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_white_hand"));
        int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Ry, Ry);
        layoutParams.gravity = 17;
        addView(this.Ry, layoutParams);
    }

    public void Ry() {
        AnimatorSet animatorSet = this.tU;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void tU() {
        AnimatorSet animatorSet = this.tU;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
