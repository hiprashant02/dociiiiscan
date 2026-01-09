package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.bytedance.adsdk.tU.zJ.tU.vv;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public abstract class Ry implements QlQ, jOT, Ry.InterfaceC0171Ry {
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Integer> AC;
    private final float[] BOt;
    private com.bytedance.adsdk.tU.Ry.tU.zJ FtF;
    protected final com.bytedance.adsdk.tU.zJ.zJ.Ry Ry;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> fzd;
    private final com.bytedance.adsdk.tU.QM jC;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> jOT;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> f10589kj;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> pjf;
    final Paint tU;
    private final List<com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float>> yN;
    float zJ;
    private final PathMeasure LbE = new PathMeasure();
    private final Path QlQ = new Path();
    private final Path KN = new Path();
    private final RectF ISU = new RectF();
    private final List<C0170Ry> QM = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bytedance.adsdk.tU.Ry.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0170Ry {
        private final List<yN> Ry;
        private final eJ tU;

        private C0170Ry(eJ eJVar) {
            this.Ry = new ArrayList();
            this.tU = eJVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, Paint.Cap cap, Paint.Join join, float f10, com.bytedance.adsdk.tU.zJ.Ry.LbE lbE, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar, List<com.bytedance.adsdk.tU.zJ.Ry.tU> list, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2) {
        com.bytedance.adsdk.tU.Ry.Ry ry2 = new com.bytedance.adsdk.tU.Ry.Ry(1);
        this.tU = ry2;
        this.zJ = 0.0f;
        this.jC = qm2;
        this.Ry = ry;
        ry2.setStyle(Paint.Style.STROKE);
        ry2.setStrokeCap(cap);
        ry2.setStrokeJoin(join);
        ry2.setStrokeMiter(f10);
        this.AC = lbE.Ry();
        this.jOT = tUVar.Ry();
        if (tUVar2 == null) {
            this.fzd = null;
        } else {
            this.fzd = tUVar2.Ry();
        }
        this.yN = new ArrayList(list.size());
        this.BOt = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.yN.add(list.get(i10).Ry());
        }
        ry.Ry(this.AC);
        ry.Ry(this.jOT);
        for (int i11 = 0; i11 < this.yN.size(); i11++) {
            ry.Ry(this.yN.get(i11));
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry3 = this.fzd;
        if (ry3 != null) {
            ry.Ry(ry3);
        }
        this.AC.Ry(this);
        this.jOT.Ry(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.yN.get(i12).Ry(this);
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry4 = this.fzd;
        if (ry4 != null) {
            ry4.Ry(this);
        }
        if (ry.BOt() != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry = ry.BOt().Ry().Ry();
            this.pjf = Ry;
            Ry.Ry(this);
            ry.Ry(this.pjf);
        }
        if (ry.jOT() != null) {
            this.FtF = new com.bytedance.adsdk.tU.Ry.tU.zJ(this, ry, ry.jOT());
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.jC.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        eJ eJVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            zJ zJVar = list.get(size);
            if (zJVar instanceof eJ) {
                eJ eJVar2 = (eJ) zJVar;
                if (eJVar2.tU() == vv.Ry.INDIVIDUALLY) {
                    eJVar = eJVar2;
                }
            }
        }
        if (eJVar != null) {
            eJVar.Ry(this);
        }
        C0170Ry c0170Ry = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            zJ zJVar2 = list2.get(size2);
            if (zJVar2 instanceof eJ) {
                eJ eJVar3 = (eJ) zJVar2;
                if (eJVar3.tU() == vv.Ry.INDIVIDUALLY) {
                    if (c0170Ry != null) {
                        this.QM.add(c0170Ry);
                    }
                    c0170Ry = new C0170Ry(eJVar3);
                    eJVar3.Ry(this);
                }
            }
            if (zJVar2 instanceof yN) {
                if (c0170Ry == null) {
                    c0170Ry = new C0170Ry(eJVar);
                }
                c0170Ry.Ry.add((yN) zJVar2);
            }
        }
        if (c0170Ry != null) {
            this.QM.add(c0170Ry);
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        com.bytedance.adsdk.tU.QlQ.Ry("StrokeContent#draw");
        if (com.bytedance.adsdk.tU.KN.KN.tU(matrix)) {
            com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#draw");
            return;
        }
        this.tU.setAlpha(com.bytedance.adsdk.tU.KN.QlQ.Ry((int) ((((i10 / 255.0f) * ((com.bytedance.adsdk.tU.Ry.tU.KN) this.AC).QM()) / 100.0f) * 255.0f), 0, (int) LoaderCallbackInterface.INIT_FAILED));
        this.tU.setStrokeWidth(((com.bytedance.adsdk.tU.Ry.tU.LbE) this.jOT).QM() * com.bytedance.adsdk.tU.KN.KN.Ry(matrix));
        if (this.tU.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#draw");
            return;
        }
        Ry(matrix);
        com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> ry = this.f10589kj;
        if (ry != null) {
            this.tU.setColorFilter(ry.ISU());
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ry2 = this.pjf;
        if (ry2 != null) {
            float floatValue = ry2.ISU().floatValue();
            if (floatValue == 0.0f) {
                this.tU.setMaskFilter(null);
            } else if (floatValue != this.zJ) {
                this.tU.setMaskFilter(this.Ry.tU(floatValue));
            }
            this.zJ = floatValue;
        }
        com.bytedance.adsdk.tU.Ry.tU.zJ zJVar = this.FtF;
        if (zJVar != null) {
            zJVar.Ry(this.tU);
        }
        for (int i11 = 0; i11 < this.QM.size(); i11++) {
            C0170Ry c0170Ry = this.QM.get(i11);
            if (c0170Ry.tU != null) {
                Ry(canvas, c0170Ry, matrix);
            } else {
                com.bytedance.adsdk.tU.QlQ.Ry("StrokeContent#buildPath");
                this.QlQ.reset();
                for (int size = c0170Ry.Ry.size() - 1; size >= 0; size--) {
                    this.QlQ.addPath(((yN) c0170Ry.Ry.get(size)).LbE(), matrix);
                }
                com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#buildPath");
                com.bytedance.adsdk.tU.QlQ.Ry("StrokeContent#drawPath");
                canvas.drawPath(this.QlQ, this.tU);
                com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#draw");
    }

    private void Ry(Canvas canvas, C0170Ry c0170Ry, Matrix matrix) {
        float f10;
        float f11;
        com.bytedance.adsdk.tU.QlQ.Ry("StrokeContent#applyTrimPath");
        if (c0170Ry.tU == null) {
            com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#applyTrimPath");
            return;
        }
        this.QlQ.reset();
        for (int size = c0170Ry.Ry.size() - 1; size >= 0; size--) {
            this.QlQ.addPath(((yN) c0170Ry.Ry.get(size)).LbE(), matrix);
        }
        float floatValue = c0170Ry.tU.zJ().ISU().floatValue() / 100.0f;
        float floatValue2 = c0170Ry.tU.LbE().ISU().floatValue() / 100.0f;
        float floatValue3 = c0170Ry.tU.QlQ().ISU().floatValue() / 360.0f;
        if (floatValue < 0.01f && floatValue2 > 0.99f) {
            canvas.drawPath(this.QlQ, this.tU);
            com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#applyTrimPath");
            return;
        }
        this.LbE.setPath(this.QlQ, false);
        float length = this.LbE.getLength();
        while (this.LbE.nextContour()) {
            length += this.LbE.getLength();
        }
        float f12 = floatValue3 * length;
        float f13 = (floatValue * length) + f12;
        float min = Math.min((floatValue2 * length) + f12, (f13 + length) - 1.0f);
        float f14 = 0.0f;
        for (int size2 = c0170Ry.Ry.size() - 1; size2 >= 0; size2--) {
            this.KN.set(((yN) c0170Ry.Ry.get(size2)).LbE());
            this.KN.transform(matrix);
            this.LbE.setPath(this.KN, false);
            float length2 = this.LbE.getLength();
            if (min > length) {
                float f15 = min - length;
                if (f15 < f14 + length2 && f14 < f15) {
                    f10 = f13 > length ? (f13 - length) / length2 : 0.0f;
                    f11 = Math.min(f15 / length2, 1.0f);
                    com.bytedance.adsdk.tU.KN.KN.Ry(this.KN, f10, f11, 0.0f);
                    canvas.drawPath(this.KN, this.tU);
                    f14 += length2;
                }
            }
            float f16 = f14 + length2;
            if (f16 >= f13 && f14 <= min) {
                if (f16 <= min && f13 < f14) {
                    canvas.drawPath(this.KN, this.tU);
                } else {
                    f10 = f13 < f14 ? 0.0f : (f13 - f14) / length2;
                    f11 = min > f16 ? 1.0f : (min - f14) / length2;
                    com.bytedance.adsdk.tU.KN.KN.Ry(this.KN, f10, f11, 0.0f);
                    canvas.drawPath(this.KN, this.tU);
                }
            }
            f14 += length2;
        }
        com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#applyTrimPath");
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        com.bytedance.adsdk.tU.QlQ.Ry("StrokeContent#getBounds");
        this.QlQ.reset();
        for (int i10 = 0; i10 < this.QM.size(); i10++) {
            C0170Ry c0170Ry = this.QM.get(i10);
            for (int i11 = 0; i11 < c0170Ry.Ry.size(); i11++) {
                this.QlQ.addPath(((yN) c0170Ry.Ry.get(i11)).LbE(), matrix);
            }
        }
        this.QlQ.computeBounds(this.ISU, false);
        float QM = ((com.bytedance.adsdk.tU.Ry.tU.LbE) this.jOT).QM();
        RectF rectF2 = this.ISU;
        float f10 = QM / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.ISU);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#getBounds");
    }

    private void Ry(Matrix matrix) {
        com.bytedance.adsdk.tU.QlQ.Ry("StrokeContent#applyDashPattern");
        if (this.yN.isEmpty()) {
            com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#applyDashPattern");
            return;
        }
        float Ry = com.bytedance.adsdk.tU.KN.KN.Ry(matrix);
        for (int i10 = 0; i10 < this.yN.size(); i10++) {
            this.BOt[i10] = this.yN.get(i10).ISU().floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.BOt;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.BOt;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.BOt;
            fArr3[i10] = fArr3[i10] * Ry;
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry = this.fzd;
        this.tU.setPathEffect(new DashPathEffect(this.BOt, ry == null ? 0.0f : Ry * ry.ISU().floatValue()));
        com.bytedance.adsdk.tU.QlQ.tU("StrokeContent#applyDashPattern");
    }
}
