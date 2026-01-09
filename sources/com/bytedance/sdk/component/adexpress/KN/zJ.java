package com.bytedance.sdk.component.adexpress.KN;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class zJ extends FrameLayout {
    private AnimatorSet KN;
    private TextView LbE;
    private FtF QlQ;
    private Context Ry;
    private ImageView tU;
    private ImageView zJ;

    public zJ(Context context) {
        super(context);
        this.KN = new AnimatorSet();
        this.Ry = context;
        QlQ();
        KN();
    }

    private void KN() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.zJ, "scaleX", 1.0f, 0.9f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setRepeatMode(2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.zJ, "scaleY", 1.0f, 0.9f);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.KN.setDuration(800L);
        this.KN.playTogether(ofFloat, ofFloat2);
    }

    private void QlQ() {
        FrameLayout frameLayout = new FrameLayout(this.Ry);
        this.QlQ = new FtF(this.Ry);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 95.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.QlQ, layoutParams);
        this.tU = new ImageView(this.Ry);
        int Ry = com.bytedance.sdk.component.utils.Gn.Ry(this.Ry, 60.0f);
        this.tU.setImageDrawable(com.bytedance.sdk.component.adexpress.LbE.QM.Ry(1, null, null, new int[]{Ry, Ry}, Integer.valueOf(com.bytedance.sdk.component.utils.Gn.Ry(this.Ry, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 75.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.tU, layoutParams2);
        this.zJ = new ImageView(this.Ry);
        int Ry2 = com.bytedance.sdk.component.utils.Gn.Ry(this.Ry, 50.0f);
        this.zJ.setImageDrawable(com.bytedance.sdk.component.adexpress.LbE.QM.Ry(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{Ry2, Ry2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 63.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.Ry, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.zJ, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.Ry);
        this.LbE = textView;
        textView.setTextColor(-1);
        this.LbE.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.LbE, layoutParams4);
    }

    public void LbE() {
        this.QlQ.tU();
        this.QlQ.zJ();
    }

    public void Ry() {
        this.KN.start();
    }

    public void setGuideText(String str) {
        this.LbE.setText(str);
    }

    public void tU() {
        this.KN.cancel();
    }

    public void zJ() {
        this.QlQ.Ry();
    }
}
