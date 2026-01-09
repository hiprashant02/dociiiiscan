package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.PointF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class FtF implements vv, Ry.InterfaceC0171Ry {
    private com.bytedance.adsdk.tU.zJ.tU.fzd LbE;
    private final com.bytedance.adsdk.tU.QM Ry;
    private final String tU;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> zJ;

    public FtF(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.yN yNVar) {
        this.Ry = qm2;
        this.tU = yNVar.Ry();
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry = yNVar.tU().Ry();
        this.zJ = Ry;
        ry.Ry(Ry);
        Ry.Ry(this);
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
    }

    public com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> tU() {
        return this.zJ;
    }

    private com.bytedance.adsdk.tU.zJ.tU.fzd tU(com.bytedance.adsdk.tU.zJ.tU.fzd fzdVar) {
        List<com.bytedance.adsdk.tU.zJ.Ry> zJ = fzdVar.zJ();
        boolean tU = fzdVar.tU();
        int size = zJ.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            com.bytedance.adsdk.tU.zJ.Ry ry = zJ.get(size);
            com.bytedance.adsdk.tU.zJ.Ry ry2 = zJ.get(Ry(size - 1, zJ.size()));
            PointF zJ2 = (size != 0 || tU) ? ry2.zJ() : fzdVar.Ry();
            i10 = (((size != 0 || tU) ? ry2.tU() : zJ2).equals(zJ2) && ry.Ry().equals(zJ2) && !(!fzdVar.tU() && size == 0 && size == zJ.size() - 1)) ? i10 + 2 : i10 + 1;
            size--;
        }
        com.bytedance.adsdk.tU.zJ.tU.fzd fzdVar2 = this.LbE;
        if (fzdVar2 == null || fzdVar2.zJ().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new com.bytedance.adsdk.tU.zJ.Ry());
            }
            this.LbE = new com.bytedance.adsdk.tU.zJ.tU.fzd(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.LbE.Ry(tU);
        return this.LbE;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.Ry.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.vv
    public com.bytedance.adsdk.tU.zJ.tU.fzd Ry(com.bytedance.adsdk.tU.zJ.tU.fzd fzdVar) {
        List<com.bytedance.adsdk.tU.zJ.Ry> list;
        List<com.bytedance.adsdk.tU.zJ.Ry> zJ = fzdVar.zJ();
        if (zJ.size() <= 2) {
            return fzdVar;
        }
        float floatValue = this.zJ.ISU().floatValue();
        if (floatValue == 0.0f) {
            return fzdVar;
        }
        com.bytedance.adsdk.tU.zJ.tU.fzd tU = tU(fzdVar);
        tU.Ry(fzdVar.Ry().x, fzdVar.Ry().y);
        List<com.bytedance.adsdk.tU.zJ.Ry> zJ2 = tU.zJ();
        boolean tU2 = fzdVar.tU();
        int i10 = 0;
        int i11 = 0;
        while (i10 < zJ.size()) {
            com.bytedance.adsdk.tU.zJ.Ry ry = zJ.get(i10);
            com.bytedance.adsdk.tU.zJ.Ry ry2 = zJ.get(Ry(i10 - 1, zJ.size()));
            com.bytedance.adsdk.tU.zJ.Ry ry3 = zJ.get(Ry(i10 - 2, zJ.size()));
            PointF zJ3 = (i10 != 0 || tU2) ? ry2.zJ() : fzdVar.Ry();
            PointF tU3 = (i10 != 0 || tU2) ? ry2.tU() : zJ3;
            PointF Ry = ry.Ry();
            PointF zJ4 = ry3.zJ();
            PointF zJ5 = ry.zJ();
            boolean z10 = !fzdVar.tU() && i10 == 0 && i10 == zJ.size() + (-1);
            if (tU3.equals(zJ3) && Ry.equals(zJ3) && !z10) {
                float f10 = zJ3.x;
                float f11 = f10 - zJ4.x;
                float f12 = zJ3.y;
                float f13 = zJ5.x - f10;
                list = zJ;
                float min = Math.min(floatValue / ((float) Math.hypot(f11, f12 - zJ4.y)), 0.5f);
                float min2 = Math.min(floatValue / ((float) Math.hypot(f13, zJ5.y - f12)), 0.5f);
                float f14 = zJ3.x;
                float f15 = ((zJ4.x - f14) * min) + f14;
                float f16 = zJ3.y;
                float f17 = ((zJ4.y - f16) * min) + f16;
                float f18 = ((zJ5.x - f14) * min2) + f14;
                float f19 = ((zJ5.y - f16) * min2) + f16;
                float f20 = f15 - ((f15 - f14) * 0.5519f);
                float f21 = f17 - ((f17 - f16) * 0.5519f);
                float f22 = f18 - ((f18 - f14) * 0.5519f);
                float f23 = f19 - ((f19 - f16) * 0.5519f);
                com.bytedance.adsdk.tU.zJ.Ry ry4 = zJ2.get(Ry(i11 - 1, zJ2.size()));
                com.bytedance.adsdk.tU.zJ.Ry ry5 = zJ2.get(i11);
                ry4.tU(f15, f17);
                ry4.zJ(f15, f17);
                if (i10 == 0) {
                    tU.Ry(f15, f17);
                }
                ry5.Ry(f20, f21);
                i11++;
                ry5.tU(f22, f23);
                ry5.zJ(f18, f19);
                zJ2.get(i11).Ry(f18, f19);
            } else {
                list = zJ;
                com.bytedance.adsdk.tU.zJ.Ry ry6 = zJ2.get(Ry(i11 - 1, zJ2.size()));
                ry6.tU(ry2.tU().x, ry2.tU().y);
                ry6.zJ(ry2.zJ().x, ry2.zJ().y);
                zJ2.get(i11).Ry(ry.Ry().x, ry.Ry().y);
            }
            i11++;
            i10++;
            zJ = list;
        }
        return tU;
    }

    private static int tU(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    private static int Ry(int i10, int i11) {
        return i10 - (tU(i10, i11) * i11);
    }
}
