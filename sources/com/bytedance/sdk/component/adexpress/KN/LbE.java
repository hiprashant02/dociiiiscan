package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class LbE extends View {
    private float AC;
    private Paint BOt;
    private boolean ISU;
    private int KN;
    private int LbE;
    private List<Integer> QM;
    private float QlQ;
    private int Ry;
    private int fzd;
    private List<Integer> jC;
    private Paint jOT;
    private int tU;
    private float yN;
    private float zJ;

    public LbE(Context context) {
        this(context, null);
    }

    private void zJ() {
        Paint paint = new Paint();
        this.BOt = paint;
        paint.setAntiAlias(true);
        this.BOt.setStrokeWidth(this.fzd);
        this.jC.add(Integer.valueOf((int) LoaderCallbackInterface.INIT_FAILED));
        this.QM.add(0);
        Paint paint2 = new Paint();
        this.jOT = paint2;
        paint2.setAntiAlias(true);
        this.jOT.setColor(Color.parseColor("#0FFFFFFF"));
        this.jOT.setStyle(Paint.Style.FILL);
    }

    public void Ry() {
        this.ISU = true;
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.BOt.setShader(new LinearGradient(this.AC, 0.0f, this.yN, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        int i10 = 0;
        while (true) {
            int i11 = 1;
            if (i10 >= this.jC.size()) {
                break;
            }
            Integer num = this.jC.get(i10);
            this.BOt.setAlpha(num.intValue());
            Integer num2 = this.QM.get(i10);
            if (this.zJ + num2.intValue() < this.QlQ) {
                canvas.drawCircle(this.AC, this.yN, this.zJ + num2.intValue(), this.BOt);
            }
            if (num.intValue() > 0 && num2.intValue() < this.QlQ) {
                List<Integer> list = this.jC;
                if (num.intValue() - this.KN > 0) {
                    i11 = num.intValue() - (this.KN * 3);
                }
                list.set(i10, Integer.valueOf(i11));
                this.QM.set(i10, Integer.valueOf(num2.intValue() + this.KN));
            }
            i10++;
        }
        List<Integer> list2 = this.QM;
        if (list2.get(list2.size() - 1).intValue() >= this.QlQ / this.LbE) {
            this.jC.add(Integer.valueOf((int) LoaderCallbackInterface.INIT_FAILED));
            this.QM.add(0);
        }
        if (this.QM.size() >= 3) {
            this.QM.remove(0);
            this.jC.remove(0);
        }
        this.BOt.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        this.BOt.setColor(this.tU);
        canvas.drawCircle(this.AC, this.yN, this.zJ, this.jOT);
        if (this.ISU) {
            invalidate();
        }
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
        float f10 = i10 / 2.0f;
        this.AC = f10;
        this.yN = i11 / 2.0f;
        float f11 = f10 - (this.fzd / 2.0f);
        this.QlQ = f11;
        this.zJ = f11 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10) {
            invalidate();
        }
    }

    public void setColor(int i10) {
        this.Ry = i10;
    }

    public void setCoreColor(int i10) {
        this.tU = i10;
    }

    public void setCoreRadius(int i10) {
        this.zJ = i10;
    }

    public void setDiffuseSpeed(int i10) {
        this.KN = i10;
    }

    public void setDiffuseWidth(int i10) {
        this.LbE = i10;
    }

    public void setMaxWidth(int i10) {
        this.QlQ = i10;
    }

    public void tU() {
        this.ISU = false;
        this.QM.clear();
        this.jC.clear();
        this.jC.add(Integer.valueOf((int) LoaderCallbackInterface.INIT_FAILED));
        this.QM.add(0);
        invalidate();
    }

    public LbE(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public LbE(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.Ry = -1;
        this.tU = -65536;
        this.zJ = 18.0f;
        this.LbE = 3;
        this.QlQ = 50.0f;
        this.KN = 2;
        this.ISU = false;
        this.jC = new ArrayList();
        this.QM = new ArrayList();
        this.fzd = 24;
        zJ();
    }
}
