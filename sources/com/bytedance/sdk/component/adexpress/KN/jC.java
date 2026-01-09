package com.bytedance.sdk.component.adexpress.KN;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class jC extends kp {
    private AnimatorSet KN;
    private ImageView LbE;
    private int QlQ;
    private TextView Ry;
    private ImageView tU;
    private ImageView zJ;

    public jC(Context context) {
        super(context);
        this.KN = new AnimatorSet();
        tU(context);
    }

    private void LbE() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(2000L);
        ofInt.setRepeatCount(-1);
        ofInt.start();
    }

    private void tU(Context context) {
        addView(com.bytedance.sdk.component.adexpress.zJ.Ry.tU(context));
        this.tU = (ImageView) findViewById(2097610751);
        this.zJ = (ImageView) findViewById(2097610750);
        this.LbE = (ImageView) findViewById(2097610749);
        this.Ry = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.KN.kp
    protected void Ry(Context context) {
    }

    public float getAlphaColor() {
        return this.QlQ;
    }

    public void setAlphaColor(int i10) {
        if (i10 >= 0 && i10 <= 60) {
            int i11 = i10 + 195;
            this.LbE.setColorFilter(Color.rgb(i11, i11, i11), PorterDuff.Mode.SRC_IN);
            int i12 = ((i10 + 20) % 60) + 195;
            this.zJ.setColorFilter(Color.rgb(i12, i12, i12), PorterDuff.Mode.SRC_IN);
            int i13 = ((i10 + 40) % 60) + 195;
            this.tU.setColorFilter(Color.rgb(i13, i13, i13), PorterDuff.Mode.SRC_IN);
        }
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
        this.KN.cancel();
    }
}
