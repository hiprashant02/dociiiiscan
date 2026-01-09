package com.bytedance.sdk.openadsdk.component.reward.tU;

import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class ISU {
    public static tU Ry(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        vv vvVar = ry.tU;
        if ((vvVar instanceof ri) && ((ri) vvVar).rN()) {
            return new KN(ry);
        }
        if (pIU.ACI(vvVar)) {
            return new BOt(ry);
        }
        if (jC.Ry(vvVar) && !zJ.Ry(vvVar)) {
            return new jC(ry);
        }
        if (QM.Ry(vvVar)) {
            return new QM(ry);
        }
        if (BOt.Ry(vvVar)) {
            return new BOt(ry);
        }
        if (LbE.Ry(vvVar)) {
            return new LbE(ry);
        }
        if (zJ.Ry(vvVar)) {
            return new zJ(ry);
        }
        return new QlQ(ry);
    }
}
