package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.yN;
/* loaded from: classes.dex */
public class LbE extends jOT {
    public Ry QM;
    public QlQ jC;

    public LbE(jOT.Ry ry) {
        super(ry);
        QlQ qlQ = new QlQ();
        this.jC = qlQ;
        this.QM = new Ry(qlQ.tU());
    }

    @Override // com.bytedance.sdk.component.tU.Ry.jOT
    public com.bytedance.sdk.component.tU.Ry.LbE Ry() {
        return this.jC;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.jOT
    public com.bytedance.sdk.component.tU.Ry.tU Ry(yN yNVar) {
        yNVar.Ry(this);
        if (yNVar.tU() == null || yNVar.tU().Ry() == null || TextUtils.isEmpty(yNVar.tU().Ry().toString())) {
            return null;
        }
        if (Ry.Ry != null && Ry.Ry.tU() && this.QM.QlQ() && !"setting".equals(yNVar.KN())) {
            tU tUVar = new tU(yNVar, this.QM);
            this.QM.zJ().add(tUVar);
            return tUVar;
        }
        tU tUVar2 = new tU(yNVar, this.jC);
        this.jC.zJ().add(tUVar2);
        return tUVar2;
    }
}
