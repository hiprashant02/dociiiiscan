package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.QlQ.LbE;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class NiceImageView extends LbE {
    private int AC;
    private final float[] ACI;
    private int BOt;
    private float FtF;
    private int ISU;
    private int KN;
    private int LbE;
    private int QM;
    private int QlQ;
    private final Context Ry;
    private final RectF eJ;
    private final Xfermode fzd;
    private int jC;
    private int jOT;

    /* renamed from: kj  reason: collision with root package name */
    private int f10801kj;

    /* renamed from: kp  reason: collision with root package name */
    private final Paint f10802kp;
    private final Path pIU;
    private int pjf;
    private Path qv;

    /* renamed from: ri  reason: collision with root package name */
    private RectF f10803ri;
    private boolean tU;
    private final float[] vv;
    private int yN;
    private boolean zJ;

    public NiceImageView(Context context) {
        this(context, null);
    }

    private void LbE() {
        if (!this.tU) {
            this.KN = 0;
        }
    }

    private void Ry(Canvas canvas) {
        if (this.tU) {
            int i10 = this.LbE;
            if (i10 > 0) {
                Ry(canvas, i10, this.QlQ, this.FtF - (i10 / 2.0f));
            }
            int i11 = this.KN;
            if (i11 > 0) {
                Ry(canvas, i11, this.ISU, (this.FtF - this.LbE) - (i11 / 2.0f));
                return;
            }
            return;
        }
        int i12 = this.LbE;
        if (i12 > 0) {
            Ry(canvas, i12, this.QlQ, this.eJ, this.ACI);
        }
    }

    private void tU() {
        if (this.tU) {
            float min = Math.min(this.f10801kj, this.pjf) / 2.0f;
            this.FtF = min;
            RectF rectF = this.f10803ri;
            int i10 = this.f10801kj;
            int i11 = this.pjf;
            rectF.set((i10 / 2.0f) - min, (i11 / 2.0f) - min, (i10 / 2.0f) + min, (i11 / 2.0f) + min);
            return;
        }
        this.f10803ri.set(0.0f, 0.0f, this.f10801kj, this.pjf);
        if (this.zJ) {
            this.f10803ri = this.eJ;
        }
    }

    private void zJ() {
        if (this.tU) {
            return;
        }
        int i10 = 0;
        if (this.jC <= 0) {
            float[] fArr = this.ACI;
            int i11 = this.QM;
            float f10 = i11;
            fArr[1] = f10;
            fArr[0] = f10;
            int i12 = this.BOt;
            float f11 = i12;
            fArr[3] = f11;
            fArr[2] = f11;
            int i13 = this.AC;
            float f12 = i13;
            fArr[5] = f12;
            fArr[4] = f12;
            int i14 = this.jOT;
            float f13 = i14;
            fArr[7] = f13;
            fArr[6] = f13;
            float[] fArr2 = this.vv;
            int i15 = this.LbE;
            float f14 = i11 - (i15 / 2.0f);
            fArr2[1] = f14;
            fArr2[0] = f14;
            float f15 = i12 - (i15 / 2.0f);
            fArr2[3] = f15;
            fArr2[2] = f15;
            float f16 = i13 - (i15 / 2.0f);
            fArr2[5] = f16;
            fArr2[4] = f16;
            float f17 = i14 - (i15 / 2.0f);
            fArr2[7] = f17;
            fArr2[6] = f17;
            return;
        }
        while (true) {
            float[] fArr3 = this.ACI;
            if (i10 < fArr3.length) {
                int i16 = this.jC;
                fArr3[i10] = i16;
                this.vv[i10] = i16 - (this.LbE / 2.0f);
                i10++;
            } else {
                return;
            }
        }
    }

    public void isCircle(boolean z10) {
        this.tU = z10;
        LbE();
        tU();
        invalidate();
    }

    public void isCoverSrc(boolean z10) {
        this.zJ = z10;
        tU();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.saveLayer(this.f10803ri, null, 31);
        if (!this.zJ) {
            int i10 = this.f10801kj;
            int i11 = this.LbE;
            int i12 = this.KN;
            int i13 = this.pjf;
            canvas.scale((((i10 - (i11 * 2)) - (i12 * 2)) * 1.0f) / i10, (((i13 - (i11 * 2)) - (i12 * 2)) * 1.0f) / i13, i10 / 2.0f, i13 / 2.0f);
        }
        super.onDraw(canvas);
        this.f10802kp.reset();
        this.pIU.reset();
        if (this.tU) {
            this.pIU.addCircle(this.f10801kj / 2.0f, this.pjf / 2.0f, this.FtF, Path.Direction.CCW);
        } else {
            this.pIU.addRoundRect(this.f10803ri, this.vv, Path.Direction.CCW);
        }
        this.f10802kp.setAntiAlias(true);
        this.f10802kp.setStyle(Paint.Style.FILL);
        this.f10802kp.setXfermode(this.fzd);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.pIU, this.f10802kp);
        } else {
            this.qv.addRect(this.f10803ri, Path.Direction.CCW);
            this.qv.op(this.pIU, Path.Op.DIFFERENCE);
            canvas.drawPath(this.qv, this.f10802kp);
        }
        this.f10802kp.setXfermode(null);
        int i14 = this.yN;
        if (i14 != 0) {
            this.f10802kp.setColor(i14);
            canvas.drawPath(this.pIU, this.f10802kp);
        }
        canvas.restore();
        Ry(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f10801kj = i10;
        this.pjf = i11;
        Ry();
        tU();
    }

    public void setBorderColor(int i10) {
        this.QlQ = i10;
        invalidate();
    }

    public void setBorderWidth(int i10) {
        this.LbE = uV.zJ(this.Ry, i10);
        Ry(false);
    }

    public void setCornerBottomLeftRadius(int i10) {
        this.jOT = uV.zJ(this.Ry, i10);
        Ry(true);
    }

    public void setCornerBottomRightRadius(int i10) {
        this.AC = uV.zJ(this.Ry, i10);
        Ry(true);
    }

    public void setCornerRadius(int i10) {
        this.jC = uV.zJ(this.Ry, i10);
        Ry(false);
    }

    public void setCornerTopLeftRadius(int i10) {
        this.QM = uV.zJ(this.Ry, i10);
        Ry(true);
    }

    public void setCornerTopRightRadius(int i10) {
        this.BOt = uV.zJ(this.Ry, i10);
        Ry(true);
    }

    public void setInnerBorderColor(int i10) {
        this.ISU = i10;
        invalidate();
    }

    public void setInnerBorderWidth(int i10) {
        this.KN = uV.zJ(this.Ry, i10);
        LbE();
        invalidate();
    }

    public void setMaskColor(int i10) {
        this.yN = i10;
        invalidate();
    }

    public NiceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.QlQ = -1;
        this.ISU = -1;
        this.Ry = context;
        this.jC = uV.zJ(context, 10.0f);
        this.ACI = new float[8];
        this.vv = new float[8];
        this.eJ = new RectF();
        this.f10803ri = new RectF();
        this.f10802kp = new Paint();
        this.pIU = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.fzd = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.fzd = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.qv = new Path();
        }
        zJ();
        LbE();
    }

    private void Ry(Canvas canvas, int i10, int i11, float f10) {
        Ry(i10, i11);
        this.pIU.addCircle(this.f10801kj / 2.0f, this.pjf / 2.0f, f10, Path.Direction.CCW);
        canvas.drawPath(this.pIU, this.f10802kp);
    }

    private void Ry(Canvas canvas, int i10, int i11, RectF rectF, float[] fArr) {
        Ry(i10, i11);
        this.pIU.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.pIU, this.f10802kp);
    }

    private void Ry(int i10, int i11) {
        this.pIU.reset();
        this.f10802kp.setStrokeWidth(i10);
        this.f10802kp.setColor(i11);
        this.f10802kp.setStyle(Paint.Style.STROKE);
    }

    private void Ry() {
        if (this.tU) {
            return;
        }
        RectF rectF = this.eJ;
        int i10 = this.LbE;
        rectF.set(i10 / 2.0f, i10 / 2.0f, this.f10801kj - (i10 / 2.0f), this.pjf - (i10 / 2.0f));
    }

    private void Ry(boolean z10) {
        if (z10) {
            this.jC = 0;
        }
        zJ();
        Ry();
        invalidate();
    }
}
