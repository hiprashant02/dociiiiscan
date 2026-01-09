package com.bytedance.adsdk.tU.zJ.zJ;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.tU.zJ.zJ.QlQ;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class tU extends Ry {
    private boolean AC;
    private final RectF BOt;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ISU;
    private final RectF QM;
    private final List<Ry> jC;
    private final Paint jOT;

    /* renamed from: com.bytedance.adsdk.tU.zJ.zJ.tU$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[QlQ.tU.values().length];
            Ry = iArr;
            try {
                iArr[QlQ.tU.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[QlQ.tU.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public tU(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ, List<QlQ> list, com.bytedance.adsdk.tU.ISU isu, Context context) {
        super(qm2, qlQ);
        int i10;
        Ry ry;
        QlQ.tU AC;
        int i11;
        this.jC = new ArrayList();
        this.QM = new RectF();
        this.BOt = new RectF();
        this.jOT = new Paint();
        this.AC = true;
        com.bytedance.adsdk.tU.zJ.Ry.tU eJ = qlQ.eJ();
        if (eJ != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry = eJ.Ry();
            this.ISU = Ry;
            Ry(Ry);
            this.ISU.Ry(this);
        } else {
            this.ISU = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(isu.yN().size());
        int size = list.size() - 1;
        Ry ry2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            QlQ qlQ2 = list.get(size);
            Ry Ry2 = Ry.Ry(this, qlQ2, qm2, isu, context);
            if (Ry2 != null) {
                longSparseArray.put(Ry2.tU().QlQ(), Ry2);
                if (ry2 != null) {
                    ry2.Ry(Ry2);
                    ry2 = null;
                } else {
                    this.jC.add(0, Ry2);
                    if (qlQ2 != null && (AC = qlQ2.AC()) != null && ((i11 = AnonymousClass1.Ry[AC.ordinal()]) == 1 || i11 == 2)) {
                        ry2 = Ry2;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < longSparseArray.size(); i10++) {
            Ry ry3 = (Ry) longSparseArray.get(longSparseArray.keyAt(i10));
            if (ry3 != null && (ry = (Ry) longSparseArray.get(ry3.tU().yN())) != null) {
                ry3.tU(ry);
            }
        }
    }

    public List<Ry> AC() {
        return this.jC;
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void Ry(boolean z10) {
        super.Ry(z10);
        for (Ry ry : this.jC) {
            ry.Ry(z10);
        }
    }

    public void tU(boolean z10) {
        this.AC = z10;
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        super.tU(canvas, matrix, i10);
        com.bytedance.adsdk.tU.QlQ.Ry("CompositionLayer#draw");
        this.BOt.set(0.0f, 0.0f, this.zJ.jC(), this.zJ.QM());
        matrix.mapRect(this.BOt);
        boolean z10 = this.tU.QM() && this.jC.size() > 1 && i10 != 255;
        if (z10) {
            this.jOT.setAlpha(i10);
            com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.BOt, this.jOT);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            if (((!this.AC && "__container".equals(this.zJ.KN())) || this.BOt.isEmpty()) ? true : canvas.clipRect(this.BOt)) {
                this.jC.get(size).Ry(canvas, matrix, i10);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.tU.QlQ.tU("CompositionLayer#draw");
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        super.Ry(rectF, matrix, z10);
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            this.QM.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.jC.get(size).Ry(this.QM, this.Ry, true);
            rectF.union(this.QM);
        }
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void Ry(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        super.Ry(f10);
        if (this.ISU != null) {
            f10 = ((this.ISU.ISU().floatValue() * this.zJ.Ry().AC()) - this.zJ.Ry().KN()) / (this.tU.utO().FtF() + 0.01f);
        }
        if (this.ISU == null) {
            f10 -= this.zJ.zJ();
        }
        if (this.zJ.tU() != 0.0f && !"__container".equals(this.zJ.KN())) {
            f10 /= this.zJ.tU();
        }
        for (int size = this.jC.size() - 1; size >= 0; size--) {
            this.jC.get(size).Ry(f10);
        }
    }
}
