package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.bytedance.adsdk.tU.zJ.tU.vv;
import java.util.List;
/* loaded from: classes.dex */
public class KN implements jOT, yN, Ry.InterfaceC0171Ry {
    private final com.bytedance.adsdk.tU.zJ.tU.tU KN;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, PointF> LbE;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, PointF> QlQ;
    private boolean jC;
    private final String tU;
    private final com.bytedance.adsdk.tU.QM zJ;
    private final Path Ry = new Path();
    private final tU ISU = new tU();

    public KN(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.tU tUVar) {
        this.tU = tUVar.Ry();
        this.zJ = qm2;
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry = tUVar.zJ().Ry();
        this.LbE = Ry;
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry2 = tUVar.tU().Ry();
        this.QlQ = Ry2;
        this.KN = tUVar;
        ry.Ry(Ry);
        ry.Ry(Ry2);
        Ry.Ry(this);
        Ry2.Ry(this);
    }

    private void tU() {
        this.jC = false;
        this.zJ.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        if (this.jC) {
            return this.Ry;
        }
        this.Ry.reset();
        if (this.KN.QlQ()) {
            this.jC = true;
            return this.Ry;
        }
        PointF ISU = this.LbE.ISU();
        float f10 = ISU.x / 2.0f;
        float f11 = ISU.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.Ry.reset();
        if (this.KN.LbE()) {
            float f14 = -f11;
            this.Ry.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.Ry.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.Ry.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.Ry.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.Ry.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.Ry.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.Ry.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.Ry.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.Ry.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.Ry.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF ISU2 = this.QlQ.ISU();
        this.Ry.offset(ISU2.x, ISU2.y);
        this.Ry.close();
        this.ISU.Ry(this.Ry);
        this.jC = true;
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        tU();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            zJ zJVar = list.get(i10);
            if (zJVar instanceof eJ) {
                eJ eJVar = (eJ) zJVar;
                if (eJVar.tU() == vv.Ry.SIMULTANEOUSLY) {
                    this.ISU.Ry(eJVar);
                    eJVar.Ry(this);
                }
            }
        }
    }
}
