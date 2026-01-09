package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class LbE implements QlQ, yN, Ry.InterfaceC0171Ry {
    private List<yN> BOt;
    private final boolean ISU;
    private final String KN;
    private final Path LbE;
    private final com.bytedance.adsdk.tU.QM QM;
    private final RectF QlQ;
    private final Paint Ry;
    private final List<zJ> jC;
    private com.bytedance.adsdk.tU.Ry.tU.pjf jOT;
    private final RectF tU;
    private final Matrix zJ;

    public LbE(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.pjf pjfVar, com.bytedance.adsdk.tU.ISU isu) {
        this(qm2, ry, pjfVar.Ry(), pjfVar.zJ(), Ry(qm2, isu, ry, pjfVar.tU()), Ry(pjfVar.tU()));
    }

    private boolean QlQ() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.jC.size(); i11++) {
            if ((this.jC.get(i11) instanceof QlQ) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    private static List<zJ> Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, List<com.bytedance.adsdk.tU.zJ.tU.zJ> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            zJ Ry = list.get(i10).Ry(qm2, isu, ry);
            if (Ry != null) {
                arrayList.add(Ry);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        this.zJ.reset();
        com.bytedance.adsdk.tU.Ry.tU.pjf pjfVar = this.jOT;
        if (pjfVar != null) {
            this.zJ.set(pjfVar.LbE());
        }
        this.LbE.reset();
        if (this.ISU) {
            return this.LbE;
        }
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            zJ zJVar = this.jC.get(size);
            if (zJVar instanceof yN) {
                this.LbE.addPath(((yN) zJVar).LbE(), this.zJ);
            }
        }
        return this.LbE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<yN> tU() {
        if (this.BOt == null) {
            this.BOt = new ArrayList();
            for (int i10 = 0; i10 < this.jC.size(); i10++) {
                zJ zJVar = this.jC.get(i10);
                if (zJVar instanceof yN) {
                    this.BOt.add((yN) zJVar);
                }
            }
        }
        return this.BOt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix zJ() {
        com.bytedance.adsdk.tU.Ry.tU.pjf pjfVar = this.jOT;
        if (pjfVar != null) {
            return pjfVar.LbE();
        }
        this.zJ.reset();
        return this.zJ;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LbE(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, String str, boolean z10, List<zJ> list, com.bytedance.adsdk.tU.zJ.Ry.AC ac2) {
        this.Ry = new com.bytedance.adsdk.tU.Ry.Ry();
        this.tU = new RectF();
        this.zJ = new Matrix();
        this.LbE = new Path();
        this.QlQ = new RectF();
        this.KN = str;
        this.QM = qm2;
        this.ISU = z10;
        this.jC = list;
        if (ac2 != null) {
            com.bytedance.adsdk.tU.Ry.tU.pjf BOt = ac2.BOt();
            this.jOT = BOt;
            BOt.Ry(ry);
            this.jOT.Ry(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            zJ zJVar = list.get(size);
            if (zJVar instanceof BOt) {
                arrayList.add((BOt) zJVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((BOt) arrayList.get(size2)).Ry(list.listIterator(list.size()));
        }
    }

    static com.bytedance.adsdk.tU.zJ.Ry.AC Ry(List<com.bytedance.adsdk.tU.zJ.tU.zJ> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.bytedance.adsdk.tU.zJ.tU.zJ zJVar = list.get(i10);
            if (zJVar instanceof com.bytedance.adsdk.tU.zJ.Ry.AC) {
                return (com.bytedance.adsdk.tU.zJ.Ry.AC) zJVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.QM.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.jC.size());
        arrayList.addAll(list);
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            zJ zJVar = this.jC.get(size);
            zJVar.Ry(arrayList, this.jC.subList(0, size));
            arrayList.add(zJVar);
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        if (this.ISU) {
            return;
        }
        this.zJ.set(matrix);
        com.bytedance.adsdk.tU.Ry.tU.pjf pjfVar = this.jOT;
        if (pjfVar != null) {
            this.zJ.preConcat(pjfVar.LbE());
            i10 = (int) (((((this.jOT.Ry() == null ? 100 : this.jOT.Ry().ISU().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.QM.QM() && QlQ() && i10 != 255;
        if (z10) {
            this.tU.set(0.0f, 0.0f, 0.0f, 0.0f);
            Ry(this.tU, this.zJ, true);
            this.Ry.setAlpha(i10);
            com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.tU, this.Ry);
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            zJ zJVar = this.jC.get(size);
            if (zJVar instanceof QlQ) {
                ((QlQ) zJVar).Ry(canvas, this.zJ, i10);
            }
        }
        if (z10) {
            canvas.restore();
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        this.zJ.set(matrix);
        com.bytedance.adsdk.tU.Ry.tU.pjf pjfVar = this.jOT;
        if (pjfVar != null) {
            this.zJ.preConcat(pjfVar.LbE());
        }
        this.QlQ.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            zJ zJVar = this.jC.get(size);
            if (zJVar instanceof QlQ) {
                ((QlQ) zJVar).Ry(this.QlQ, this.zJ, z10);
                rectF.union(this.QlQ);
            }
        }
    }
}
