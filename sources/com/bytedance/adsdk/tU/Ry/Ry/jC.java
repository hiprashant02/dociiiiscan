package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class jC implements QlQ, jOT, Ry.InterfaceC0171Ry {
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE, com.bytedance.adsdk.tU.zJ.tU.LbE> AC;
    private final com.bytedance.adsdk.tU.QM ACI;
    private final List<yN> BOt;
    private com.bytedance.adsdk.tU.Ry.tU.FtF FtF;
    private final Path ISU;
    private final com.bytedance.adsdk.tU.zJ.zJ.Ry LbE;
    private final RectF QM;
    float Ry;
    private com.bytedance.adsdk.tU.Ry.tU.zJ eJ;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> fzd;
    private final Paint jC;
    private final com.bytedance.adsdk.tU.zJ.tU.ISU jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> f10591kj;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> pjf;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> f10592ri;
    private final String tU;
    private final int vv;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> yN;
    private final boolean zJ;
    private final LongSparseArray<LinearGradient> QlQ = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> KN = new LongSparseArray<>();

    public jC(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.QlQ qlQ) {
        Path path = new Path();
        this.ISU = path;
        this.jC = new com.bytedance.adsdk.tU.Ry.Ry(1);
        this.QM = new RectF();
        this.BOt = new ArrayList();
        this.Ry = 0.0f;
        this.LbE = ry;
        this.tU = qlQ.Ry();
        this.zJ = qlQ.jC();
        this.ACI = qm2;
        this.jOT = qlQ.tU();
        path.setFillType(qlQ.zJ());
        this.vv = (int) (isu.QlQ() / 32.0f);
        com.bytedance.adsdk.tU.Ry.tU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE, com.bytedance.adsdk.tU.zJ.tU.LbE> Ry = qlQ.LbE().Ry();
        this.AC = Ry;
        Ry.Ry(this);
        ry.Ry(Ry);
        com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> Ry2 = qlQ.QlQ().Ry();
        this.yN = Ry2;
        Ry2.Ry(this);
        ry.Ry(Ry2);
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry3 = qlQ.KN().Ry();
        this.fzd = Ry3;
        Ry3.Ry(this);
        ry.Ry(Ry3);
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry4 = qlQ.ISU().Ry();
        this.f10591kj = Ry4;
        Ry4.Ry(this);
        ry.Ry(Ry4);
        if (ry.BOt() != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry5 = ry.BOt().Ry().Ry();
            this.f10592ri = Ry5;
            Ry5.Ry(this);
            ry.Ry(this.f10592ri);
        }
        if (ry.jOT() != null) {
            this.eJ = new com.bytedance.adsdk.tU.Ry.tU.zJ(this, ry, ry.jOT());
        }
    }

    private int LbE() {
        int i10;
        int round = Math.round(this.fzd.jC() * this.vv);
        int round2 = Math.round(this.f10591kj.jC() * this.vv);
        int round3 = Math.round(this.AC.jC() * this.vv);
        if (round != 0) {
            i10 = round * IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        } else {
            i10 = 17;
        }
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        if (round3 != 0) {
            return i10 * 31 * round3;
        }
        return i10;
    }

    private LinearGradient tU() {
        long LbE = LbE();
        LinearGradient linearGradient = this.QlQ.get(LbE);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF ISU = this.fzd.ISU();
        PointF ISU2 = this.f10591kj.ISU();
        com.bytedance.adsdk.tU.zJ.tU.LbE ISU3 = this.AC.ISU();
        LinearGradient linearGradient2 = new LinearGradient(ISU.x, ISU.y, ISU2.x, ISU2.y, Ry(ISU3.tU()), ISU3.Ry(), Shader.TileMode.CLAMP);
        this.QlQ.put(LbE, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient zJ() {
        long LbE = LbE();
        RadialGradient radialGradient = this.KN.get(LbE);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF ISU = this.fzd.ISU();
        PointF ISU2 = this.f10591kj.ISU();
        com.bytedance.adsdk.tU.zJ.tU.LbE ISU3 = this.AC.ISU();
        int[] Ry = Ry(ISU3.tU());
        float[] Ry2 = ISU3.Ry();
        float f10 = ISU.x;
        float f11 = ISU.y;
        float hypot = (float) Math.hypot(ISU2.x - f10, ISU2.y - f11);
        if (hypot <= 0.0f) {
            hypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, hypot, Ry, Ry2, Shader.TileMode.CLAMP);
        this.KN.put(LbE, radialGradient2);
        return radialGradient2;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.ACI.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            zJ zJVar = list2.get(i10);
            if (zJVar instanceof yN) {
                this.BOt.add((yN) zJVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        Shader zJ;
        if (this.zJ) {
            return;
        }
        com.bytedance.adsdk.tU.QlQ.Ry("GradientFillContent#draw");
        this.ISU.reset();
        for (int i11 = 0; i11 < this.BOt.size(); i11++) {
            this.ISU.addPath(this.BOt.get(i11).LbE(), matrix);
        }
        this.ISU.computeBounds(this.QM, false);
        if (this.jOT == com.bytedance.adsdk.tU.zJ.tU.ISU.LINEAR) {
            zJ = tU();
        } else {
            zJ = zJ();
        }
        zJ.setLocalMatrix(matrix);
        this.jC.setShader(zJ);
        com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> ry = this.pjf;
        if (ry != null) {
            this.jC.setColorFilter(ry.ISU());
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ry2 = this.f10592ri;
        if (ry2 != null) {
            float floatValue = ry2.ISU().floatValue();
            if (floatValue == 0.0f) {
                this.jC.setMaskFilter(null);
            } else if (floatValue != this.Ry) {
                this.jC.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.Ry = floatValue;
        }
        com.bytedance.adsdk.tU.Ry.tU.zJ zJVar = this.eJ;
        if (zJVar != null) {
            zJVar.Ry(this.jC);
        }
        this.jC.setAlpha(com.bytedance.adsdk.tU.KN.QlQ.Ry((int) ((((i10 / 255.0f) * this.yN.ISU().intValue()) / 100.0f) * 255.0f), 0, (int) LoaderCallbackInterface.INIT_FAILED));
        canvas.drawPath(this.ISU, this.jC);
        com.bytedance.adsdk.tU.QlQ.tU("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        this.ISU.reset();
        for (int i10 = 0; i10 < this.BOt.size(); i10++) {
            this.ISU.addPath(this.BOt.get(i10).LbE(), matrix);
        }
        this.ISU.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] Ry(int[] iArr) {
        if (this.FtF == null) {
            return iArr;
        }
        throw null;
    }
}
