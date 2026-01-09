package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class jOT extends FrameLayout {
    private final RotateAnimation LbE;
    private final TextView Ry;
    private final ImageView tU;
    private final AC zJ;

    public jOT(Context context) {
        super(context);
        addView(com.bytedance.sdk.component.adexpress.zJ.Ry.LbE(context));
        this.Ry = (TextView) findViewById(2097610742);
        this.tU = (ImageView) findViewById(2097610745);
        this.zJ = (AC) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.LbE = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.jOT.1
            @Override // java.lang.Runnable
            public void run() {
                jOT.this.tU.startAnimation(jOT.this.LbE);
                jOT.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.jOT.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        jOT.this.zJ.Ry(4);
                    }
                }, 100L);
                jOT.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.jOT.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jOT.this.zJ.Ry(4);
                    }
                }, 300L);
                jOT jot = jOT.this;
                jot.postDelayed(jot.getHaloAnimation(), 1200L);
            }
        };
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.Ry;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void Ry() {
        postDelayed(getHaloAnimation(), 300L);
    }

    public void tU() {
        this.LbE.cancel();
    }
}
