package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class fzd {
    private final List<com.bytedance.adsdk.tU.zJ.Ry> Ry;
    private PointF tU;
    private boolean zJ;

    public fzd(PointF pointF, boolean z10, List<com.bytedance.adsdk.tU.zJ.Ry> list) {
        this.tU = pointF;
        this.zJ = z10;
        this.Ry = new ArrayList(list);
    }

    public void Ry(float f10, float f11) {
        if (this.tU == null) {
            this.tU = new PointF();
        }
        this.tU.set(f10, f11);
    }

    public boolean tU() {
        return this.zJ;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.Ry.size() + "closed=" + this.zJ + '}';
    }

    public List<com.bytedance.adsdk.tU.zJ.Ry> zJ() {
        return this.Ry;
    }

    public PointF Ry() {
        return this.tU;
    }

    public fzd() {
        this.Ry = new ArrayList();
    }

    public void Ry(boolean z10) {
        this.zJ = z10;
    }

    public void Ry(fzd fzdVar, fzd fzdVar2, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.tU == null) {
            this.tU = new PointF();
        }
        this.zJ = fzdVar.tU() || fzdVar2.tU();
        if (fzdVar.zJ().size() != fzdVar2.zJ().size()) {
            fzdVar.zJ().size();
            fzdVar2.zJ().size();
        }
        int min = Math.min(fzdVar.zJ().size(), fzdVar2.zJ().size());
        if (this.Ry.size() < min) {
            for (int size = this.Ry.size(); size < min; size++) {
                this.Ry.add(new com.bytedance.adsdk.tU.zJ.Ry());
            }
        } else if (this.Ry.size() > min) {
            for (int size2 = this.Ry.size() - 1; size2 >= min; size2--) {
                List<com.bytedance.adsdk.tU.zJ.Ry> list = this.Ry;
                list.remove(list.size() - 1);
            }
        }
        PointF Ry = fzdVar.Ry();
        PointF Ry2 = fzdVar2.Ry();
        Ry(com.bytedance.adsdk.tU.KN.QlQ.Ry(Ry.x, Ry2.x, f10), com.bytedance.adsdk.tU.KN.QlQ.Ry(Ry.y, Ry2.y, f10));
        for (int size3 = this.Ry.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.tU.zJ.Ry ry = fzdVar.zJ().get(size3);
            com.bytedance.adsdk.tU.zJ.Ry ry2 = fzdVar2.zJ().get(size3);
            PointF Ry3 = ry.Ry();
            PointF tU = ry.tU();
            PointF zJ = ry.zJ();
            PointF Ry4 = ry2.Ry();
            PointF tU2 = ry2.tU();
            PointF zJ2 = ry2.zJ();
            this.Ry.get(size3).Ry(com.bytedance.adsdk.tU.KN.QlQ.Ry(Ry3.x, Ry4.x, f10), com.bytedance.adsdk.tU.KN.QlQ.Ry(Ry3.y, Ry4.y, f10));
            this.Ry.get(size3).tU(com.bytedance.adsdk.tU.KN.QlQ.Ry(tU.x, tU2.x, f10), com.bytedance.adsdk.tU.KN.QlQ.Ry(tU.y, tU2.y, f10));
            this.Ry.get(size3).zJ(com.bytedance.adsdk.tU.KN.QlQ.Ry(zJ.x, zJ2.x, f10), com.bytedance.adsdk.tU.KN.QlQ.Ry(zJ.y, zJ2.y, f10));
        }
    }
}
