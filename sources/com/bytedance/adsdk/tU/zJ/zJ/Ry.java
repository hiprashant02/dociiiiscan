package com.bytedance.adsdk.tU.zJ.zJ;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.bytedance.adsdk.tU.Ry.tU.pjf;
import com.bytedance.adsdk.tU.zJ.tU.fzd;
import com.bytedance.adsdk.tU.zJ.tU.jC;
import com.bytedance.adsdk.tU.zJ.zJ.QlQ;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public abstract class Ry implements com.bytedance.adsdk.tU.Ry.Ry.QlQ, Ry.InterfaceC0171Ry {
    private final RectF ACI;
    private final RectF FtF;
    private List<Ry> Gn;
    BlurMaskFilter KN;
    final pjf LbE;
    float QlQ;
    final Matrix Ry;
    private boolean VgX;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10599bi;
    private com.bytedance.adsdk.tU.Ry.tU.jC eJ;
    private final Paint fzd;
    private final Matrix gM;
    private Paint iy;
    private float kV;

    /* renamed from: kj  reason: collision with root package name */
    private final RectF f10600kj;

    /* renamed from: kp  reason: collision with root package name */
    private com.bytedance.adsdk.tU.Ry.tU.LbE f10601kp;
    private Ry pIU;
    private final RectF pjf;
    private Ry qv;

    /* renamed from: ri  reason: collision with root package name */
    private final String f10602ri;
    final com.bytedance.adsdk.tU.QM tU;
    private final List<com.bytedance.adsdk.tU.Ry.tU.Ry<?, ?>> utO;
    private final RectF vv;
    private final Paint yN;
    final QlQ zJ;
    private final Path ISU = new Path();
    private final Matrix jC = new Matrix();
    private final Matrix QM = new Matrix();
    private final Paint BOt = new com.bytedance.adsdk.tU.Ry.Ry(1);
    private final Paint jOT = new com.bytedance.adsdk.tU.Ry.Ry(1, PorterDuff.Mode.DST_IN);
    private final Paint AC = new com.bytedance.adsdk.tU.Ry.Ry(1, PorterDuff.Mode.DST_OUT);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.tU.zJ.zJ.Ry$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] Ry;
        static final /* synthetic */ int[] tU;

        static {
            int[] iArr = new int[jC.Ry.values().length];
            tU = iArr;
            try {
                iArr[jC.Ry.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                tU[jC.Ry.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                tU[jC.Ry.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                tU[jC.Ry.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[QlQ.Ry.values().length];
            Ry = iArr2;
            try {
                iArr2[QlQ.Ry.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                Ry[QlQ.Ry.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                Ry[QlQ.Ry.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                Ry[QlQ.Ry.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                Ry[QlQ.Ry.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                Ry[QlQ.Ry.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                Ry[QlQ.Ry.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Ry(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ) {
        com.bytedance.adsdk.tU.Ry.Ry ry = new com.bytedance.adsdk.tU.Ry.Ry(1);
        this.yN = ry;
        this.fzd = new com.bytedance.adsdk.tU.Ry.Ry(PorterDuff.Mode.CLEAR);
        this.f10600kj = new RectF();
        this.pjf = new RectF();
        this.FtF = new RectF();
        this.ACI = new RectF();
        this.vv = new RectF();
        this.Ry = new Matrix();
        this.utO = new ArrayList();
        this.VgX = true;
        this.QlQ = 0.0f;
        this.gM = new Matrix();
        this.kV = 1.0f;
        this.tU = qm2;
        this.zJ = qlQ;
        this.f10602ri = qlQ.KN() + "#draw";
        if (qlQ.AC() == QlQ.tU.INVERT) {
            ry.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            ry.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        pjf BOt = qlQ.kj().BOt();
        this.LbE = BOt;
        BOt.Ry((Ry.InterfaceC0171Ry) this);
        if (qlQ.BOt() != null && !qlQ.BOt().isEmpty()) {
            com.bytedance.adsdk.tU.Ry.tU.jC jCVar = new com.bytedance.adsdk.tU.Ry.tU.jC(qlQ.BOt());
            this.eJ = jCVar;
            for (com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry2 : jCVar.tU()) {
                ry2.Ry(this);
            }
            for (com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry3 : this.eJ.zJ()) {
                Ry(ry3);
                ry3.Ry(this);
            }
        }
        AC();
    }

    private void AC() {
        boolean z10 = true;
        if (!this.zJ.LbE().isEmpty()) {
            com.bytedance.adsdk.tU.Ry.tU.LbE lbE = new com.bytedance.adsdk.tU.Ry.tU.LbE(this.zJ.LbE());
            this.f10601kp = lbE;
            lbE.Ry();
            this.f10601kp.Ry(new Ry.InterfaceC0171Ry() { // from class: com.bytedance.adsdk.tU.zJ.zJ.Ry.1
                @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
                public void Ry() {
                    boolean z11;
                    Ry ry = Ry.this;
                    if (ry.f10601kp.QM() == 1.0f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    ry.tU(z11);
                }
            });
            if (this.f10601kp.ISU().floatValue() != 1.0f) {
                z10 = false;
            }
            tU(z10);
            Ry(this.f10601kp);
            return;
        }
        tU(true);
    }

    private boolean fzd() {
        if (this.eJ.tU().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.eJ.Ry().size(); i10++) {
            if (this.eJ.Ry().get(i10).Ry() != jC.Ry.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void kj() {
        if (this.Gn != null) {
            return;
        }
        if (this.qv == null) {
            this.Gn = Collections.emptyList();
            return;
        }
        this.Gn = new ArrayList();
        for (Ry ry = this.qv; ry != null; ry = ry.qv) {
            this.Gn.add(ry);
        }
    }

    private void yN() {
        this.tU.invalidateSelf();
    }

    public com.bytedance.adsdk.tU.zJ.tU.Ry BOt() {
        return this.zJ.pIU();
    }

    boolean ISU() {
        com.bytedance.adsdk.tU.Ry.tU.jC jCVar = this.eJ;
        if (jCVar != null && !jCVar.tU().isEmpty()) {
            return true;
        }
        return false;
    }

    public float KN() {
        return this.kV;
    }

    public Matrix LbE() {
        return this.gM;
    }

    public String QM() {
        return this.zJ.KN();
    }

    public String QlQ() {
        QlQ qlQ = this.zJ;
        if (qlQ != null) {
            return qlQ.ISU();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<com.bytedance.adsdk.tU.Ry.Ry.zJ> list, List<com.bytedance.adsdk.tU.Ry.Ry.zJ> list2) {
    }

    public boolean jC() {
        return this.VgX;
    }

    public com.bytedance.adsdk.tU.QlQ.BOt jOT() {
        return this.zJ.qv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public QlQ tU() {
        return this.zJ;
    }

    private void LbE(Canvas canvas, Matrix matrix, com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry, com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2) {
        com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.jOT);
        this.ISU.set(ry.ISU());
        this.ISU.transform(matrix);
        this.BOt.setAlpha((int) (ry2.ISU().intValue() * 2.55f));
        canvas.drawPath(this.ISU, this.BOt);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tU(Ry ry) {
        this.qv = ry;
    }

    boolean zJ() {
        return this.pIU != null;
    }

    private void QlQ(Canvas canvas, Matrix matrix, com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry, com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2) {
        com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.jOT);
        canvas.drawRect(this.f10600kj, this.BOt);
        this.AC.setAlpha((int) (ry2.ISU().intValue() * 2.55f));
        this.ISU.set(ry.ISU());
        this.ISU.transform(matrix);
        canvas.drawPath(this.ISU, this.AC);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Ry Ry(tU tUVar, QlQ qlQ, com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, Context context) {
        switch (AnonymousClass2.Ry[qlQ.jOT().ordinal()]) {
            case 1:
                return new ISU(qm2, qlQ, tUVar, isu);
            case 2:
                return new tU(qm2, qlQ, isu.tU(qlQ.ISU()), isu, context);
            case 3:
                return new jC(qm2, qlQ);
            case 4:
                if (Ry(qm2, qlQ, "text:")) {
                    return new zJ(qm2, qlQ, context);
                }
                if (Ry(qm2, qlQ, "videoview:")) {
                    return new BOt(qm2, qlQ, context);
                }
                return new LbE(qm2, qlQ);
            case 5:
                return new KN(qm2, qlQ);
            case 6:
                return new QM(qm2, qlQ);
            default:
                Objects.toString(qlQ.jOT());
                return null;
        }
    }

    private void tU(RectF rectF, Matrix matrix) {
        if (zJ() && this.zJ.AC() != QlQ.tU.INVERT) {
            this.ACI.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.pIU.Ry(this.ACI, matrix, true);
            if (rectF.intersect(this.ACI)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void zJ(float f10) {
        this.tU.utO().zJ().Ry(this.zJ.KN(), f10);
    }

    private void zJ(Canvas canvas, Matrix matrix, com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry, com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2) {
        com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.AC);
        canvas.drawRect(this.f10600kj, this.BOt);
        this.AC.setAlpha((int) (ry2.ISU().intValue() * 2.55f));
        this.ISU.set(ry.ISU());
        this.ISU.transform(matrix);
        canvas.drawPath(this.ISU, this.AC);
        canvas.restore();
    }

    public void tU(Canvas canvas, Matrix matrix, int i10) {
        Ry(i10);
    }

    private void tU(Canvas canvas, Matrix matrix, com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry, com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2) {
        com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.BOt);
        canvas.drawRect(this.f10600kj, this.BOt);
        this.ISU.set(ry.ISU());
        this.ISU.transform(matrix);
        this.BOt.setAlpha((int) (ry2.ISU().intValue() * 2.55f));
        canvas.drawPath(this.ISU, this.AC);
        canvas.restore();
    }

    private static boolean Ry(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ, String str) {
        com.bytedance.adsdk.tU.BOt KN;
        if (qm2 == null || qlQ == null || str == null || (KN = qm2.KN(qlQ.ISU())) == null) {
            return false;
        }
        return str.equals(KN.BOt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(boolean z10) {
        if (z10 != this.VgX) {
            this.VgX = z10;
            yN();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(boolean z10) {
        if (z10 && this.iy == null) {
            this.iy = new com.bytedance.adsdk.tU.Ry.Ry();
        }
        this.f10599bi = z10;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        yN();
    }

    public BlurMaskFilter tU(float f10) {
        if (this.QlQ == f10) {
            return this.KN;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.KN = blurMaskFilter;
        this.QlQ = f10;
        return blurMaskFilter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(Ry ry) {
        this.pIU = ry;
    }

    public void Ry(com.bytedance.adsdk.tU.Ry.tU.Ry<?, ?> ry) {
        if (ry == null) {
            return;
        }
        this.utO.add(ry);
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        this.f10600kj.set(0.0f, 0.0f, 0.0f, 0.0f);
        kj();
        this.Ry.set(matrix);
        if (z10) {
            List<Ry> list = this.Gn;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.Ry.preConcat(this.Gn.get(size).LbE.LbE());
                }
            } else {
                Ry ry = this.qv;
                if (ry != null) {
                    this.Ry.preConcat(ry.LbE.LbE());
                }
            }
        }
        this.Ry.preConcat(this.LbE.LbE());
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        Integer ISU;
        com.bytedance.adsdk.tU.QlQ.Ry(this.f10602ri);
        if (this.VgX && !this.zJ.kp()) {
            kj();
            com.bytedance.adsdk.tU.QlQ.Ry("Layer#parentMatrix");
            this.gM.set(matrix);
            this.jC.reset();
            this.jC.set(matrix);
            for (int size = this.Gn.size() - 1; size >= 0; size--) {
                this.jC.preConcat(this.Gn.get(size).LbE.LbE());
            }
            com.bytedance.adsdk.tU.QlQ.tU("Layer#parentMatrix");
            com.bytedance.adsdk.tU.Ry.tU.Ry<?, Integer> Ry = this.LbE.Ry();
            int intValue = (int) ((((i10 / 255.0f) * ((Ry == null || (ISU = Ry.ISU()) == null) ? 100 : ISU.intValue())) / 100.0f) * 255.0f);
            if (!zJ() && !ISU()) {
                this.jC.preConcat(this.LbE.LbE());
                com.bytedance.adsdk.tU.QlQ.Ry("Layer#drawLayer");
                tU(canvas, this.jC, intValue);
                com.bytedance.adsdk.tU.QlQ.tU("Layer#drawLayer");
                zJ(com.bytedance.adsdk.tU.QlQ.tU(this.f10602ri));
                return;
            }
            com.bytedance.adsdk.tU.QlQ.Ry("Layer#computeBounds");
            Ry(this.f10600kj, this.jC, false);
            tU(this.f10600kj, matrix);
            this.jC.preConcat(this.LbE.LbE());
            Ry(this.f10600kj, this.jC);
            this.pjf.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.QM);
            if (!this.QM.isIdentity()) {
                Matrix matrix2 = this.QM;
                matrix2.invert(matrix2);
                this.QM.mapRect(this.pjf);
            }
            if (!this.f10600kj.intersect(this.pjf)) {
                this.f10600kj.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.bytedance.adsdk.tU.QlQ.tU("Layer#computeBounds");
            if (this.f10600kj.width() >= 1.0f && this.f10600kj.height() >= 1.0f) {
                com.bytedance.adsdk.tU.QlQ.Ry("Layer#saveLayer");
                this.BOt.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.BOt);
                com.bytedance.adsdk.tU.QlQ.tU("Layer#saveLayer");
                Ry(canvas);
                com.bytedance.adsdk.tU.QlQ.Ry("Layer#drawLayer");
                tU(canvas, this.jC, intValue);
                com.bytedance.adsdk.tU.QlQ.tU("Layer#drawLayer");
                if (ISU()) {
                    Ry(canvas, this.jC);
                }
                if (zJ()) {
                    com.bytedance.adsdk.tU.QlQ.Ry("Layer#drawMatte");
                    com.bytedance.adsdk.tU.QlQ.Ry("Layer#saveLayer");
                    com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.yN, 19);
                    com.bytedance.adsdk.tU.QlQ.tU("Layer#saveLayer");
                    Ry(canvas);
                    this.pIU.Ry(canvas, matrix, intValue);
                    com.bytedance.adsdk.tU.QlQ.Ry("Layer#restoreLayer");
                    canvas.restore();
                    com.bytedance.adsdk.tU.QlQ.tU("Layer#restoreLayer");
                    com.bytedance.adsdk.tU.QlQ.tU("Layer#drawMatte");
                }
                com.bytedance.adsdk.tU.QlQ.Ry("Layer#restoreLayer");
                canvas.restore();
                com.bytedance.adsdk.tU.QlQ.tU("Layer#restoreLayer");
            }
            if (this.f10599bi && (paint = this.iy) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.iy.setColor(-251901);
                this.iy.setStrokeWidth(4.0f);
                canvas.drawRect(this.f10600kj, this.iy);
                this.iy.setStyle(Paint.Style.FILL);
                this.iy.setColor(1357638635);
                canvas.drawRect(this.f10600kj, this.iy);
            }
            zJ(com.bytedance.adsdk.tU.QlQ.tU(this.f10602ri));
            return;
        }
        com.bytedance.adsdk.tU.QlQ.tU(this.f10602ri);
    }

    private void Ry(Canvas canvas) {
        com.bytedance.adsdk.tU.QlQ.Ry("Layer#clearLayer");
        RectF rectF = this.f10600kj;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.fzd);
        com.bytedance.adsdk.tU.QlQ.tU("Layer#clearLayer");
    }

    private void Ry(RectF rectF, Matrix matrix) {
        this.FtF.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (ISU()) {
            int size = this.eJ.Ry().size();
            for (int i10 = 0; i10 < size; i10++) {
                com.bytedance.adsdk.tU.zJ.tU.jC jCVar = this.eJ.Ry().get(i10);
                Path ISU = this.eJ.tU().get(i10).ISU();
                if (ISU != null) {
                    this.ISU.set(ISU);
                    this.ISU.transform(matrix);
                    int i11 = AnonymousClass2.tU[jCVar.Ry().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && jCVar.LbE()) {
                        return;
                    }
                    this.ISU.computeBounds(this.vv, false);
                    if (i10 == 0) {
                        this.FtF.set(this.vv);
                    } else {
                        RectF rectF2 = this.FtF;
                        rectF2.set(Math.min(rectF2.left, this.vv.left), Math.min(this.FtF.top, this.vv.top), Math.max(this.FtF.right, this.vv.right), Math.max(this.FtF.bottom, this.vv.bottom));
                    }
                }
            }
            if (rectF.intersect(this.FtF)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(int i10) {
        this.kV = ((this.LbE.Ry() != null ? this.LbE.Ry().ISU().intValue() : 100) / 100.0f) * (i10 / 255.0f);
    }

    private void Ry(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.tU.QlQ.Ry("Layer#saveLayer");
        com.bytedance.adsdk.tU.KN.KN.Ry(canvas, this.f10600kj, this.jOT, 19);
        if (Build.VERSION.SDK_INT < 28) {
            Ry(canvas);
        }
        com.bytedance.adsdk.tU.QlQ.tU("Layer#saveLayer");
        for (int i10 = 0; i10 < this.eJ.Ry().size(); i10++) {
            com.bytedance.adsdk.tU.zJ.tU.jC jCVar = this.eJ.Ry().get(i10);
            com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry = this.eJ.tU().get(i10);
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2 = this.eJ.zJ().get(i10);
            int i11 = AnonymousClass2.tU[jCVar.Ry().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.BOt.setColor(-16777216);
                        this.BOt.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                        canvas.drawRect(this.f10600kj, this.BOt);
                    }
                    if (jCVar.LbE()) {
                        zJ(canvas, matrix, ry, ry2);
                    } else {
                        Ry(canvas, matrix, ry);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (jCVar.LbE()) {
                            tU(canvas, matrix, ry, ry2);
                        } else {
                            Ry(canvas, matrix, ry, ry2);
                        }
                    }
                } else if (jCVar.LbE()) {
                    QlQ(canvas, matrix, ry, ry2);
                } else {
                    LbE(canvas, matrix, ry, ry2);
                }
            } else if (fzd()) {
                this.BOt.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                canvas.drawRect(this.f10600kj, this.BOt);
            }
        }
        com.bytedance.adsdk.tU.QlQ.Ry("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.tU.QlQ.tU("Layer#restoreLayer");
    }

    private void Ry(Canvas canvas, Matrix matrix, com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry, com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2) {
        this.ISU.set(ry.ISU());
        this.ISU.transform(matrix);
        this.BOt.setAlpha((int) (ry2.ISU().intValue() * 2.55f));
        canvas.drawPath(this.ISU, this.BOt);
    }

    private void Ry(Canvas canvas, Matrix matrix, com.bytedance.adsdk.tU.Ry.tU.Ry<fzd, Path> ry) {
        this.ISU.set(ry.ISU());
        this.ISU.transform(matrix);
        canvas.drawPath(this.ISU, this.AC);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.LbE.Ry(f10);
        if (this.eJ != null) {
            for (int i10 = 0; i10 < this.eJ.tU().size(); i10++) {
                this.eJ.tU().get(i10).Ry(f10);
            }
        }
        com.bytedance.adsdk.tU.Ry.tU.LbE lbE = this.f10601kp;
        if (lbE != null) {
            lbE.Ry(f10);
        }
        Ry ry = this.pIU;
        if (ry != null) {
            ry.Ry(f10);
        }
        for (int i11 = 0; i11 < this.utO.size(); i11++) {
            this.utO.get(i11).Ry(f10);
        }
    }
}
