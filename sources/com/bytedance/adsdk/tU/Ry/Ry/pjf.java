package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
/* loaded from: classes.dex */
public class pjf implements BOt, QlQ, jOT, yN, Ry.InterfaceC0171Ry {
    private LbE BOt;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ISU;
    private final boolean KN;
    private final com.bytedance.adsdk.tU.zJ.zJ.Ry LbE;
    private final com.bytedance.adsdk.tU.Ry.tU.pjf QM;
    private final String QlQ;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> jC;
    private final com.bytedance.adsdk.tU.QM zJ;
    private final Matrix Ry = new Matrix();
    private final Path tU = new Path();

    public pjf(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.AC ac2) {
        this.zJ = qm2;
        this.LbE = ry;
        this.QlQ = ac2.Ry();
        this.KN = ac2.QlQ();
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry = ac2.tU().Ry();
        this.ISU = Ry;
        ry.Ry(Ry);
        Ry.Ry(this);
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry2 = ac2.zJ().Ry();
        this.jC = Ry2;
        ry.Ry(Ry2);
        Ry2.Ry(this);
        com.bytedance.adsdk.tU.Ry.tU.pjf BOt = ac2.LbE().BOt();
        this.QM = BOt;
        BOt.Ry(ry);
        BOt.Ry(this);
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        Path LbE = this.BOt.LbE();
        this.tU.reset();
        float floatValue = this.ISU.ISU().floatValue();
        float floatValue2 = this.jC.ISU().floatValue();
        for (int i10 = ((int) floatValue) - 1; i10 >= 0; i10--) {
            this.Ry.set(this.QM.tU(i10 + floatValue2));
            this.tU.addPath(LbE, this.Ry);
        }
        return this.tU;
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.BOt
    public void Ry(ListIterator<zJ> listIterator) {
        if (this.BOt != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.BOt = new LbE(this.zJ, this.LbE, "Repeater", this.KN, arrayList, null);
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        this.BOt.Ry(list, list2);
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        float floatValue = this.ISU.ISU().floatValue();
        float floatValue2 = this.jC.ISU().floatValue();
        float floatValue3 = this.QM.tU().ISU().floatValue() / 100.0f;
        float floatValue4 = this.QM.zJ().ISU().floatValue() / 100.0f;
        for (int i11 = ((int) floatValue) - 1; i11 >= 0; i11--) {
            this.Ry.set(matrix);
            float f10 = i11;
            this.Ry.preConcat(this.QM.tU(f10 + floatValue2));
            this.BOt.Ry(canvas, this.Ry, (int) (i10 * com.bytedance.adsdk.tU.KN.QlQ.Ry(floatValue3, floatValue4, f10 / floatValue)));
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        this.BOt.Ry(rectF, matrix, z10);
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.zJ.invalidateSelf();
    }
}
