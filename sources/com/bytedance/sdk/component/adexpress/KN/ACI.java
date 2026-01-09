package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;
/* loaded from: classes.dex */
public class ACI extends View {
    private int BOt;
    private float ISU;
    private long KN;
    private ValueAnimator LbE;
    private Animator.AnimatorListener QM;
    private Paint QlQ;
    private float Ry;
    private float jC;
    private float tU;
    private ValueAnimator zJ;

    public ACI(Context context, int i10) {
        super(context);
        this.KN = 300L;
        this.ISU = 0.0f;
        this.BOt = i10;
        Ry();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.Ry, this.tU, this.ISU, this.QlQ);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.Ry = i10 / 2.0f;
        this.tU = i11 / 2.0f;
        this.jC = (float) (Math.hypot(i10, i11) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.QM = animatorListener;
    }

    public void tU() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.jC);
        this.zJ = ofFloat;
        ofFloat.setDuration(this.KN);
        this.zJ.setInterpolator(new LinearInterpolator());
        this.zJ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.KN.ACI.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ACI.this.ISU = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ACI.this.invalidate();
            }
        });
        this.zJ.start();
    }

    public void zJ() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.jC, 0.0f);
        this.LbE = ofFloat;
        ofFloat.setDuration(this.KN);
        this.LbE.setInterpolator(new LinearInterpolator());
        this.LbE.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.KN.ACI.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ACI.this.ISU = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ACI.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.QM;
        if (animatorListener != null) {
            this.LbE.addListener(animatorListener);
        }
        this.LbE.start();
    }

    public void Ry() {
        Paint paint = new Paint(1);
        this.QlQ = paint;
        paint.setStyle(Paint.Style.FILL);
        this.QlQ.setColor(this.BOt);
    }
}
