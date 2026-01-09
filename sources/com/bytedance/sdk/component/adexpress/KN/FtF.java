package com.bytedance.sdk.component.adexpress.KN;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
/* loaded from: classes.dex */
public class FtF extends View {
    private boolean ISU;
    private int KN;
    private float LbE;
    private ValueAnimator QlQ;
    private Context Ry;
    private Paint tU;
    private RectF zJ;

    public FtF(Context context) {
        super(context);
        this.KN = 1500;
        this.Ry = context;
        Paint paint = new Paint();
        this.tU = paint;
        paint.setAntiAlias(true);
        this.tU.setStyle(Paint.Style.STROKE);
        this.tU.setStrokeWidth(10.0f);
        this.tU.setColor(Color.parseColor("#80FFFFFF"));
        this.zJ = new RectF();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.ISU) {
            return;
        }
        canvas.drawArc(this.zJ, 270.0f, this.LbE, false, this.tU);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.zJ.set(5.0f, 5.0f, i10 - 5, i11 - 5);
    }

    public void setDuration(int i10) {
        this.KN = i10;
    }

    public void tU() {
        ValueAnimator valueAnimator = this.QlQ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void zJ() {
        this.ISU = true;
        invalidate();
    }

    public void Ry() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.QlQ = ofFloat;
        ofFloat.setDuration(this.KN);
        this.QlQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.KN.FtF.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FtF.this.LbE = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FtF.this.requestLayout();
            }
        });
        this.QlQ.start();
    }
}
