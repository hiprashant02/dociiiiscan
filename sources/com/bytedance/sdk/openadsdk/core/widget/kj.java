package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
/* loaded from: classes.dex */
public class kj extends com.bytedance.sdk.openadsdk.core.QlQ.jC {
    private Paint Ry;
    private RectF tU;
    private int zJ;

    public kj(Context context) {
        this(context, null);
    }

    private void Ry() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.Ry = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.Ry.setColor(Color.parseColor("#99333333"));
        this.Ry.setAntiAlias(true);
        this.Ry.setStrokeWidth(0.0f);
        this.tU = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.tU;
        float f10 = rectF.bottom;
        canvas.drawRoundRect(rectF, f10 / 2.0f, f10 / 2.0f, this.Ry);
        canvas.translate((this.tU.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.QlQ.jC, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            int measureText = (int) getPaint().measureText("00");
            this.zJ = measureText;
            if (measuredWidth < measureText) {
                measuredWidth = measureText;
            }
            int i12 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i12, measuredHeight);
            this.tU.set(0.0f, 0.0f, i12, measuredHeight);
            return;
        }
        this.tU.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public kj(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public kj(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zJ = 0;
        Ry();
    }
}
