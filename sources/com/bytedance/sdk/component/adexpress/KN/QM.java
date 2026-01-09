package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
/* loaded from: classes.dex */
public class QM extends View {
    private Paint ISU;
    private int KN;
    private Paint LbE;
    private Paint QlQ;
    private int Ry;
    private int jC;
    private int tU;
    private final RectF zJ;

    public QM(Context context) {
        super(context);
        this.zJ = new RectF();
        Ry();
    }

    private void Ry() {
        Paint paint = new Paint();
        this.LbE = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.ISU = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.QlQ = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.zJ;
        int i10 = this.KN;
        canvas.drawRoundRect(rectF, i10, i10, this.QlQ);
        RectF rectF2 = this.zJ;
        int i11 = this.KN;
        canvas.drawRoundRect(rectF2, i11, i11, this.LbE);
        int i12 = this.Ry;
        int i13 = this.tU;
        canvas.drawLine(i12 * 0.3f, i13 * 0.3f, i12 * 0.7f, i13 * 0.7f, this.ISU);
        int i14 = this.Ry;
        int i15 = this.tU;
        canvas.drawLine(i14 * 0.7f, i15 * 0.3f, i14 * 0.3f, i15 * 0.7f, this.ISU);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.Ry = i10;
        this.tU = i11;
        RectF rectF = this.zJ;
        int i14 = this.jC;
        rectF.set(i14, i14, i10 - i14, i11 - i14);
    }

    public void setBgColor(int i10) {
        this.QlQ.setStyle(Paint.Style.FILL);
        this.QlQ.setColor(i10);
    }

    public void setDislikeColor(int i10) {
        this.ISU.setColor(i10);
    }

    public void setDislikeWidth(int i10) {
        this.ISU.setStrokeWidth(i10);
    }

    public void setRadius(int i10) {
        this.KN = i10;
    }

    public void setStrokeColor(int i10) {
        this.LbE.setStyle(Paint.Style.STROKE);
        this.LbE.setColor(i10);
    }

    public void setStrokeWidth(int i10) {
        this.LbE.setStrokeWidth(i10);
        this.jC = i10;
    }
}
