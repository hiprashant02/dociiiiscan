package com.bytedance.adsdk.tU.zJ.zJ;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.tU.Ry.tU.kj;
import com.bytedance.adsdk.tU.zJ.Ry.jOT;
import com.bytedance.adsdk.tU.zJ.tU;
import com.bytedance.adsdk.tU.zJ.tU.pjf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class QM extends com.bytedance.adsdk.tU.zJ.zJ.Ry {
    private final Map<com.bytedance.adsdk.tU.zJ.LbE, List<com.bytedance.adsdk.tU.Ry.Ry.LbE>> AC;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ACI;
    private final Paint BOt;
    private final com.bytedance.adsdk.tU.ISU FtF;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Gn;
    private final StringBuilder ISU;
    private final Matrix QM;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Typeface, Typeface> VgX;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> eJ;
    private final List<Ry> fzd;
    private final RectF jC;
    private final Paint jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final kj f10593kj;

    /* renamed from: kp  reason: collision with root package name */
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> f10594kp;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> pIU;
    private final com.bytedance.adsdk.tU.QM pjf;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> qv;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> f10595ri;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> utO;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> vv;
    private final LongSparseArray<String> yN;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.tU.zJ.zJ.QM$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[tU.Ry.values().length];
            Ry = iArr;
            try {
                iArr[tU.Ry.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[tU.Ry.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[tU.Ry.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private String Ry;
        private float tU;

        private Ry() {
            this.Ry = "";
            this.tU = 0.0f;
        }

        void Ry(String str, float f10) {
            this.Ry = str;
            this.tU = f10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public QM(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ) {
        super(qm2, qlQ);
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2;
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry;
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry2;
        this.ISU = new StringBuilder(2);
        this.jC = new RectF();
        this.QM = new Matrix();
        this.BOt = new Paint(1) { // from class: com.bytedance.adsdk.tU.zJ.zJ.QM.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.jOT = new Paint(1) { // from class: com.bytedance.adsdk.tU.zJ.zJ.QM.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.AC = new HashMap();
        this.yN = new LongSparseArray<>();
        this.fzd = new ArrayList();
        this.pjf = qm2;
        this.FtF = qlQ.Ry();
        kj Ry2 = qlQ.vv().Ry();
        this.f10593kj = Ry2;
        Ry2.Ry(this);
        Ry(Ry2);
        jOT ri2 = qlQ.ri();
        if (ri2 != null && (ry2 = ri2.Ry) != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> Ry3 = ry2.Ry();
            this.ACI = Ry3;
            Ry3.Ry(this);
            Ry(this.ACI);
        }
        if (ri2 != null && (ry = ri2.tU) != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> Ry4 = ry.Ry();
            this.f10595ri = Ry4;
            Ry4.Ry(this);
            Ry(this.f10595ri);
        }
        if (ri2 != null && (tUVar2 = ri2.zJ) != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry5 = tUVar2.Ry();
            this.f10594kp = Ry5;
            Ry5.Ry(this);
            Ry(this.f10594kp);
        }
        if (ri2 != null && (tUVar = ri2.LbE) != null) {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry6 = tUVar.Ry();
            this.qv = Ry6;
            Ry6.Ry(this);
            Ry(this.qv);
        }
    }

    private boolean zJ(int i10) {
        if (Character.getType(i10) != 16 && Character.getType(i10) != 27 && Character.getType(i10) != 6 && Character.getType(i10) != 28 && Character.getType(i10) != 8 && Character.getType(i10) != 19) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        super.Ry(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.FtF.LbE().width(), this.FtF.LbE().height());
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        super.tU(canvas, matrix, i10);
        com.bytedance.adsdk.tU.zJ.tU ISU = this.f10593kj.ISU();
        com.bytedance.adsdk.tU.zJ.zJ zJVar = this.FtF.kj().get(ISU.tU);
        if (zJVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        Ry(ISU, matrix);
        if (this.pjf.Gn()) {
            Ry(ISU, matrix, zJVar, canvas);
        } else {
            Ry(ISU, zJVar, canvas);
        }
        canvas.restore();
    }

    private void Ry(com.bytedance.adsdk.tU.zJ.tU tUVar, Matrix matrix) {
        com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry = this.vv;
        if (ry != null) {
            this.BOt.setColor(ry.ISU().intValue());
        } else {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry2 = this.ACI;
            if (ry2 != null) {
                this.BOt.setColor(ry2.ISU().intValue());
            } else {
                this.BOt.setColor(tUVar.jC);
            }
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry3 = this.eJ;
        if (ry3 != null) {
            this.jOT.setColor(ry3.ISU().intValue());
        } else {
            com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ry4 = this.f10595ri;
            if (ry4 != null) {
                this.jOT.setColor(ry4.ISU().intValue());
            } else {
                this.jOT.setColor(tUVar.QM);
            }
        }
        int intValue = ((this.LbE.Ry() == null ? 100 : this.LbE.Ry().ISU().intValue()) * LoaderCallbackInterface.INIT_FAILED) / 100;
        this.BOt.setAlpha(intValue);
        this.jOT.setAlpha(intValue);
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ry5 = this.pIU;
        if (ry5 != null) {
            this.jOT.setStrokeWidth(ry5.ISU().floatValue());
            return;
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ry6 = this.f10594kp;
        if (ry6 != null) {
            this.jOT.setStrokeWidth(ry6.ISU().floatValue());
        } else {
            this.jOT.setStrokeWidth(tUVar.BOt * com.bytedance.adsdk.tU.KN.KN.Ry());
        }
    }

    private Ry tU(int i10) {
        for (int size = this.fzd.size(); size < i10; size++) {
            this.fzd.add(new Ry());
        }
        return this.fzd.get(i10 - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(com.bytedance.adsdk.tU.zJ.tU r21, android.graphics.Matrix r22, com.bytedance.adsdk.tU.zJ.zJ r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            com.bytedance.adsdk.tU.Ry.tU.Ry<java.lang.Float, java.lang.Float> r0 = r8.utO
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.ISU()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L15
        L13:
            float r0 = r9.zJ
        L15:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = com.bytedance.adsdk.tU.KN.KN.Ry(r22)
            java.lang.String r0 = r9.Ry
            java.util.List r12 = r8.Ry(r0)
            int r13 = r12.size()
            int r0 = r9.QlQ
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            com.bytedance.adsdk.tU.Ry.tU.Ry<java.lang.Float, java.lang.Float> r1 = r8.Gn
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r1.ISU()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L3b:
            float r0 = r0 + r1
            goto L4c
        L3d:
            com.bytedance.adsdk.tU.Ry.tU.Ry<java.lang.Float, java.lang.Float> r1 = r8.qv
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r1.ISU()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L3b
        L4c:
            r14 = r0
            r15 = 0
            r0 = -1
            r7 = r0
            r6 = r15
        L51:
            if (r6 >= r13) goto Lb1
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.yN
            if (r0 != 0) goto L60
            r0 = 0
            goto L62
        L60:
            float r0 = r0.x
        L62:
            r2 = r0
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.Ry(r1, r2, r3, r4, r5, r6)
            r5 = r15
        L74:
            int r0 = r6.size()
            if (r5 >= r0) goto Lae
            java.lang.Object r0 = r6.get(r5)
            com.bytedance.adsdk.tU.zJ.zJ.QM$Ry r0 = (com.bytedance.adsdk.tU.zJ.zJ.QM.Ry) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = com.bytedance.adsdk.tU.zJ.zJ.QM.Ry.Ry(r0)
            r4 = r24
            r8.Ry(r4, r9, r7, r1)
            java.lang.String r1 = com.bytedance.adsdk.tU.zJ.zJ.QM.Ry.tU(r0)
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.Ry(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L74
        Lae:
            int r6 = r17 + 1
            goto L51
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.tU.zJ.zJ.QM.Ry(com.bytedance.adsdk.tU.zJ.tU, android.graphics.Matrix, com.bytedance.adsdk.tU.zJ.zJ, android.graphics.Canvas):void");
    }

    private void Ry(String str, com.bytedance.adsdk.tU.zJ.tU tUVar, com.bytedance.adsdk.tU.zJ.zJ zJVar, Canvas canvas, float f10, float f11, float f12) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            com.bytedance.adsdk.tU.zJ.LbE lbE = this.FtF.fzd().get(com.bytedance.adsdk.tU.zJ.LbE.Ry(str.charAt(i10), zJVar.Ry(), zJVar.zJ()));
            if (lbE != null) {
                Ry(lbE, f11, tUVar, canvas);
                canvas.translate((((float) lbE.tU()) * f11 * com.bytedance.adsdk.tU.KN.KN.Ry()) + f12, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(com.bytedance.adsdk.tU.zJ.tU r19, com.bytedance.adsdk.tU.zJ.zJ r20, android.graphics.Canvas r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.graphics.Typeface r0 = r7.Ry(r9)
            if (r0 != 0) goto Lf
            return
        Lf:
            java.lang.String r1 = r8.Ry
            com.bytedance.adsdk.tU.QM r2 = r7.pjf
            com.bytedance.adsdk.tU.ri r2 = r2.qv()
            if (r2 == 0) goto L21
            java.lang.String r3 = r18.QM()
            java.lang.String r1 = r2.tU(r3, r1)
        L21:
            android.graphics.Paint r2 = r7.BOt
            r2.setTypeface(r0)
            com.bytedance.adsdk.tU.Ry.tU.Ry<java.lang.Float, java.lang.Float> r0 = r7.utO
            if (r0 == 0) goto L35
            java.lang.Object r0 = r0.ISU()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L37
        L35:
            float r0 = r8.zJ
        L37:
            android.graphics.Paint r2 = r7.BOt
            float r3 = com.bytedance.adsdk.tU.KN.KN.Ry()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r7.jOT
            android.graphics.Paint r3 = r7.BOt
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r7.jOT
            android.graphics.Paint r3 = r7.BOt
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r8.QlQ
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            com.bytedance.adsdk.tU.Ry.tU.Ry<java.lang.Float, java.lang.Float> r3 = r7.Gn
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r3.ISU()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L6b:
            float r2 = r2 + r3
            goto L7c
        L6d:
            com.bytedance.adsdk.tU.Ry.tU.Ry<java.lang.Float, java.lang.Float> r3 = r7.qv
            if (r3 == 0) goto L7c
            java.lang.Object r3 = r3.ISU()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L6b
        L7c:
            float r3 = com.bytedance.adsdk.tU.KN.KN.Ry()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r2 / r0
            java.util.List r12 = r7.Ry(r1)
            int r13 = r12.size()
            r14 = 0
            r0 = -1
            r15 = r0
            r6 = r14
        L92:
            if (r6 >= r13) goto Ldd
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r8.yN
            if (r0 != 0) goto La1
            r0 = 0
            goto La3
        La1:
            float r0 = r0.x
        La3:
            r2 = r0
            r4 = 0
            r16 = 0
            r0 = r18
            r3 = r20
            r5 = r11
            r17 = r6
            r6 = r16
            java.util.List r0 = r0.Ry(r1, r2, r3, r4, r5, r6)
            r1 = r14
        Lb5:
            int r2 = r0.size()
            if (r1 >= r2) goto Lda
            java.lang.Object r2 = r0.get(r1)
            com.bytedance.adsdk.tU.zJ.zJ.QM$Ry r2 = (com.bytedance.adsdk.tU.zJ.zJ.QM.Ry) r2
            int r15 = r15 + 1
            r21.save()
            float r3 = com.bytedance.adsdk.tU.zJ.zJ.QM.Ry.Ry(r2)
            r7.Ry(r10, r8, r15, r3)
            java.lang.String r2 = com.bytedance.adsdk.tU.zJ.zJ.QM.Ry.tU(r2)
            r7.Ry(r2, r8, r10, r11)
            r21.restore()
            int r1 = r1 + 1
            goto Lb5
        Lda:
            int r6 = r17 + 1
            goto L92
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.tU.zJ.zJ.QM.Ry(com.bytedance.adsdk.tU.zJ.tU, com.bytedance.adsdk.tU.zJ.zJ, android.graphics.Canvas):void");
    }

    private void Ry(Canvas canvas, com.bytedance.adsdk.tU.zJ.tU tUVar, int i10, float f10) {
        PointF pointF = tUVar.AC;
        PointF pointF2 = tUVar.yN;
        float Ry2 = com.bytedance.adsdk.tU.KN.KN.Ry();
        float f11 = (i10 * tUVar.KN * Ry2) + (pointF == null ? 0.0f : (tUVar.KN * 0.6f * Ry2) + pointF.y);
        float f12 = pointF == null ? 0.0f : pointF.x;
        float f13 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = AnonymousClass3.Ry[tUVar.LbE.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f11);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f11);
        } else if (i11 != 3) {
        } else {
            canvas.translate((f12 + (f13 / 2.0f)) - (f10 / 2.0f), f11);
        }
    }

    private Typeface Ry(com.bytedance.adsdk.tU.zJ.zJ zJVar) {
        Typeface ISU;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Typeface, Typeface> ry = this.VgX;
        if (ry == null || (ISU = ry.ISU()) == null) {
            Typeface Ry2 = this.pjf.Ry(zJVar);
            return Ry2 != null ? Ry2 : zJVar.LbE();
        }
        return ISU;
    }

    private List<String> Ry(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void Ry(String str, com.bytedance.adsdk.tU.zJ.tU tUVar, Canvas canvas, float f10) {
        int i10 = 0;
        while (i10 < str.length()) {
            String Ry2 = Ry(str, i10);
            i10 += Ry2.length();
            Ry(Ry2, tUVar, canvas);
            canvas.translate(this.BOt.measureText(Ry2) + f10, 0.0f);
        }
    }

    private List<Ry> Ry(String str, float f10, com.bytedance.adsdk.tU.zJ.zJ zJVar, float f11, float f12, boolean z10) {
        float measureText;
        String substring;
        String trim;
        String substring2;
        String trim2;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char charAt = str.charAt(i13);
            if (z10) {
                com.bytedance.adsdk.tU.zJ.LbE lbE = this.FtF.fzd().get(com.bytedance.adsdk.tU.zJ.LbE.Ry(charAt, zJVar.Ry(), zJVar.zJ()));
                if (lbE != null) {
                    measureText = ((float) lbE.tU()) * f11 * com.bytedance.adsdk.tU.KN.KN.Ry();
                }
            } else {
                measureText = this.BOt.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = measureText + f12;
            if (charAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = f16;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > 0.0f && f13 >= f10 && charAt != ' ') {
                i10++;
                Ry tU = tU(i10);
                if (i12 == i11) {
                    tU.Ry(str.substring(i11, i13).trim(), (f13 - f16) - ((trim2.length() - substring2.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    tU.Ry(str.substring(i11, i12 - 1).trim(), ((f13 - f14) - ((substring.length() - trim.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            tU(i10).Ry(str.substring(i11), f13);
        }
        return this.fzd.subList(0, i10);
    }

    private void Ry(com.bytedance.adsdk.tU.zJ.LbE lbE, float f10, com.bytedance.adsdk.tU.zJ.tU tUVar, Canvas canvas) {
        List<com.bytedance.adsdk.tU.Ry.Ry.LbE> Ry2 = Ry(lbE);
        for (int i10 = 0; i10 < Ry2.size(); i10++) {
            Path LbE = Ry2.get(i10).LbE();
            LbE.computeBounds(this.jC, false);
            this.QM.reset();
            this.QM.preTranslate(0.0f, (-tUVar.ISU) * com.bytedance.adsdk.tU.KN.KN.Ry());
            this.QM.preScale(f10, f10);
            LbE.transform(this.QM);
            if (tUVar.jOT) {
                Ry(LbE, this.BOt, canvas);
                Ry(LbE, this.jOT, canvas);
            } else {
                Ry(LbE, this.jOT, canvas);
                Ry(LbE, this.BOt, canvas);
            }
        }
    }

    private void Ry(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void Ry(String str, com.bytedance.adsdk.tU.zJ.tU tUVar, Canvas canvas) {
        if (tUVar.jOT) {
            Ry(str, this.BOt, canvas);
            Ry(str, this.jOT, canvas);
            return;
        }
        Ry(str, this.jOT, canvas);
        Ry(str, this.BOt, canvas);
    }

    private void Ry(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.tU.Ry.Ry.LbE> Ry(com.bytedance.adsdk.tU.zJ.LbE lbE) {
        if (this.AC.containsKey(lbE)) {
            return this.AC.get(lbE);
        }
        List<pjf> Ry2 = lbE.Ry();
        int size = Ry2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new com.bytedance.adsdk.tU.Ry.Ry.LbE(this.pjf, this, Ry2.get(i10), this.FtF));
        }
        this.AC.put(lbE, arrayList);
        return arrayList;
    }

    private String Ry(String str, int i10) {
        int codePointAt = str.codePointAt(i10);
        int charCount = Character.charCount(codePointAt) + i10;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!zJ(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j10 = codePointAt;
        if (this.yN.indexOfKey(j10) >= 0) {
            return this.yN.get(j10);
        }
        this.ISU.setLength(0);
        while (i10 < charCount) {
            int codePointAt3 = str.codePointAt(i10);
            this.ISU.appendCodePoint(codePointAt3);
            i10 += Character.charCount(codePointAt3);
        }
        String sb2 = this.ISU.toString();
        this.yN.put(j10, sb2);
        return sb2;
    }
}
