package com.bytedance.sdk.openadsdk.core.QlQ;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class KN extends FrameLayout {
    private ValueAnimator ISU;
    private boolean KN;
    private Drawable LbE;
    private Drawable QlQ;
    private int Ry;
    private boolean jC;
    private int tU;
    private Drawable zJ;

    public KN(Context context) {
        super(context);
        this.Ry = 100;
    }

    private void Ry() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 10000);
        this.ISU = ofInt;
        ofInt.setDuration(2000L);
        this.ISU.setRepeatCount(-1);
        this.ISU.setInterpolator(new LinearInterpolator());
        this.ISU.setRepeatMode(1);
        this.ISU.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.QlQ.KN.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                KN.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.ISU.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.KN = true;
        if (this.QlQ != null) {
            Ry();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.KN = false;
        ValueAnimator valueAnimator = this.ISU;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.ISU.removeAllUpdateListeners();
            this.ISU = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            if (this.jC) {
                this.jC = false;
                ValueAnimator valueAnimator = this.ISU;
                if (valueAnimator != null) {
                    valueAnimator.resume();
                    return;
                } else {
                    Ry();
                    return;
                }
            }
            return;
        }
        ValueAnimator valueAnimator2 = this.ISU;
        if (valueAnimator2 != null && !this.jC) {
            this.jC = true;
            valueAnimator2.pause();
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.QlQ = drawable;
        setProgressDrawable(drawable);
        if (this.KN && this.ISU == null) {
            Ry();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(QM.Ry(this, layoutParams));
    }

    public void setMax(int i10) {
        this.Ry = i10;
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
    }

    public void setProgress(int i10) {
        this.tU = i10;
        Drawable drawable = this.zJ;
        if (drawable != null) {
            drawable.setLevel((int) ((i10 * 10000.0f) / this.Ry));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.LbE = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.LbE;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable3 = ((LayerDrawable) this.LbE).getDrawable(i10);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.zJ = drawable3;
                }
            }
        }
        Drawable drawable4 = this.LbE;
        if (drawable4 instanceof RotateDrawable) {
            this.zJ = drawable4;
        }
    }

    public KN(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.Ry = 100;
    }
}
