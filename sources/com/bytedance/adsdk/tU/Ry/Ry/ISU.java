package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class ISU implements QlQ, jOT, Ry.InterfaceC0171Ry {
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> AC;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> BOt;
    private final List<yN> ISU;
    private final boolean KN;
    private final com.bytedance.adsdk.tU.zJ.zJ.Ry LbE;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> QM;
    private final String QlQ;
    float Ry;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> jC;
    private final com.bytedance.adsdk.tU.QM jOT;
    private final Path tU;
    private com.bytedance.adsdk.tU.Ry.tU.zJ yN;
    private final Paint zJ;

    public ISU(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.kj kjVar) {
        Path path = new Path();
        this.tU = path;
        this.zJ = new com.bytedance.adsdk.tU.Ry.Ry(1);
        this.ISU = new ArrayList();
        this.LbE = ry;
        this.QlQ = kjVar.Ry();
        this.KN = kjVar.QlQ();
        this.jOT = qm2;
        if (ry.BOt() != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry = ry.BOt().Ry().Ry();
            this.AC = Ry;
            Ry.Ry(this);
            ry.Ry(this.AC);
        }
        if (ry.jOT() != null) {
            this.yN = new com.bytedance.adsdk.tU.Ry.tU.zJ(this, ry, ry.jOT());
        }
        if (kjVar.tU() != null && kjVar.zJ() != null) {
            path.setFillType(kjVar.LbE());
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> Ry2 = kjVar.tU().Ry();
            this.jC = Ry2;
            Ry2.Ry(this);
            ry.Ry(Ry2);
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> Ry3 = kjVar.zJ().Ry();
            this.QM = Ry3;
            Ry3.Ry(this);
            ry.Ry(Ry3);
            return;
        }
        this.jC = null;
        this.QM = null;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.jOT.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            zJ zJVar = list2.get(i10);
            if (zJVar instanceof yN) {
                this.ISU.add((yN) zJVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        if (this.KN) {
            return;
        }
        com.bytedance.adsdk.tU.QlQ.Ry("FillContent#draw");
        this.zJ.setColor((com.bytedance.adsdk.tU.KN.QlQ.Ry((int) ((((i10 / 255.0f) * this.QM.ISU().intValue()) / 100.0f) * 255.0f), 0, (int) LoaderCallbackInterface.INIT_FAILED) << 24) | (((com.bytedance.adsdk.tU.Ry.tU.tU) this.jC).QM() & 16777215));
        com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> ry = this.BOt;
        if (ry != null) {
            this.zJ.setColorFilter(ry.ISU());
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ry2 = this.AC;
        if (ry2 != null) {
            float floatValue = ry2.ISU().floatValue();
            if (floatValue == 0.0f) {
                this.zJ.setMaskFilter(null);
            } else if (floatValue != this.Ry) {
                this.zJ.setMaskFilter(this.LbE.tU(floatValue));
            }
            this.Ry = floatValue;
        }
        com.bytedance.adsdk.tU.Ry.tU.zJ zJVar = this.yN;
        if (zJVar != null) {
            zJVar.Ry(this.zJ);
        }
        this.tU.reset();
        for (int i11 = 0; i11 < this.ISU.size(); i11++) {
            this.tU.addPath(this.ISU.get(i11).LbE(), matrix);
        }
        canvas.drawPath(this.tU, this.zJ);
        com.bytedance.adsdk.tU.QlQ.tU("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        this.tU.reset();
        for (int i10 = 0; i10 < this.ISU.size(); i10++) {
            this.tU.addPath(this.ISU.get(i10).LbE(), matrix);
        }
        this.tU.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
