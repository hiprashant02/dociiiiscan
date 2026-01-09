package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Path;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.bytedance.adsdk.tU.zJ.tU.vv;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ACI implements yN, Ry.InterfaceC0171Ry {
    private boolean KN;
    private final com.bytedance.adsdk.tU.QM LbE;
    private final com.bytedance.adsdk.tU.Ry.tU.yN QlQ;
    private final String tU;
    private final boolean zJ;
    private final Path Ry = new Path();
    private final tU ISU = new tU();

    public ACI(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.FtF ftF) {
        this.tU = ftF.Ry();
        this.zJ = ftF.zJ();
        this.LbE = qm2;
        com.bytedance.adsdk.tU.Ry.tU.yN Ry = ftF.tU().Ry();
        this.QlQ = Ry;
        ry.Ry(Ry);
        Ry.Ry(this);
    }

    private void tU() {
        this.KN = false;
        this.LbE.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        if (this.KN) {
            return this.Ry;
        }
        this.Ry.reset();
        if (this.zJ) {
            this.KN = true;
            return this.Ry;
        }
        Path ISU = this.QlQ.ISU();
        if (ISU == null) {
            return this.Ry;
        }
        this.Ry.set(ISU);
        this.Ry.setFillType(Path.FillType.EVEN_ODD);
        this.ISU.Ry(this.Ry);
        this.KN = true;
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        tU();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            zJ zJVar = list.get(i10);
            if (zJVar instanceof eJ) {
                eJ eJVar = (eJ) zJVar;
                if (eJVar.tU() == vv.Ry.SIMULTANEOUSLY) {
                    this.ISU.Ry(eJVar);
                    eJVar.Ry(this);
                }
            }
            if (zJVar instanceof vv) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((vv) zJVar);
            }
        }
        this.QlQ.Ry((List<vv>) arrayList);
    }
}
