package com.bytedance.sdk.component.adexpress.KN;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
/* loaded from: classes.dex */
public class pIU extends View {
    private static int zJ = 50;
    private ObjectAnimator LbE;
    private Paint Ry;
    private int tU;

    public pIU(Context context) {
        this(context, null);
    }

    private void zJ() {
        Paint paint = new Paint();
        this.Ry = paint;
        paint.setAntiAlias(true);
        this.Ry.setColor(Color.parseColor("#FFFFFFFF"));
        this.Ry.setStyle(Paint.Style.STROKE);
        this.Ry.setStrokeWidth(18.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.LbE = ofFloat;
        ofFloat.setDuration(200L);
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.Ry.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.tU, this.Ry);
    }

    public void tU() {
        clearAnimation();
    }

    public pIU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public pIU(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.tU = 10;
        zJ();
    }

    public void Ry() {
        int min = ((int) Math.min(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f)) - 18;
        zJ = min;
        ValueAnimator ofInt = ValueAnimator.ofInt(10, min);
        ofInt.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        ofInt.setDuration(800L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.KN.pIU.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                pIU.this.tU = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                pIU.this.invalidate();
            }
        });
        ofInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.KN.pIU.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                pIU.this.LbE.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                pIU.this.setVisibility(0);
                pIU.this.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        ofInt.start();
    }
}
