package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.pIU;
/* loaded from: classes.dex */
public class pjf {
    private AnimatorSet ISU;
    private com.bytedance.sdk.openadsdk.core.widget.jC KN;
    private final int LbE;
    private final Ry QlQ;
    com.bytedance.sdk.openadsdk.core.widget.QM Ry;
    private final com.bytedance.sdk.openadsdk.core.model.vv tU;
    private final Context zJ;

    public pjf(Ry ry) {
        this.zJ = ry.cD;
        this.tU = ry.tU;
        this.LbE = ry.FBi;
        this.QlQ = ry;
    }

    public View LbE() {
        return this.KN;
    }

    public void Ry() {
        try {
            if (pIU.zJ(this.tU)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.jC jCVar = new com.bytedance.sdk.openadsdk.core.widget.jC(this.zJ);
            this.KN = jCVar;
            this.Ry = jCVar.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.QlQ.jC downloadButton = this.KN.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.QlQ.f10822bi.QlQ());
            }
            this.KN.Ry(this.tU, this.LbE);
        } catch (Throwable unused) {
        }
    }

    public void tU() {
        ValueAnimator ofInt = ValueAnimator.ofInt(1, 80);
        ofInt.setDuration(2000L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.pjf.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.QM qm2 = pjf.this.Ry;
                if (qm2 != null) {
                    qm2.setProgress(intValue);
                }
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(81, 99);
        ofInt2.setDuration(3000L);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.pjf.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.QM qm2 = pjf.this.Ry;
                if (qm2 != null) {
                    qm2.setProgress(intValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.ISU = animatorSet;
        animatorSet.play(ofInt).before(ofInt2);
        this.ISU.start();
    }

    public void zJ() {
        AnimatorSet animatorSet = this.ISU;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
