package com.bytedance.sdk.component.adexpress.KN;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
/* loaded from: classes.dex */
public class ISU extends kp {
    private TextView Ry;
    private View tU;
    private AnimatorSet zJ;

    public ISU(Context context) {
        super(context);
        this.zJ = new AnimatorSet();
        tU(context);
    }

    private void LbE() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.tU, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), -3.0f));
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.tU, "alpha", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat2.setRepeatCount(-1);
        this.zJ.playTogether(ofFloat, ofFloat2);
        this.zJ.setDuration(1000L);
        this.zJ.start();
    }

    private void tU(Context context) {
        View Ry = com.bytedance.sdk.component.adexpress.zJ.Ry.Ry(context);
        this.tU = Ry;
        addView(Ry);
        setClipChildren(false);
        this.Ry = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.KN.kp
    protected void Ry(Context context) {
    }

    public void setButtonText(String str) {
        if (this.Ry != null && !TextUtils.isEmpty(str)) {
            this.Ry.setText(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.KN.kp
    public void Ry() {
        LbE();
    }

    @Override // com.bytedance.sdk.component.adexpress.KN.kp
    public void tU() {
        this.zJ.cancel();
    }
}
