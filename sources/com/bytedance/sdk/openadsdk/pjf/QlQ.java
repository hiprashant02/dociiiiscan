package com.bytedance.sdk.openadsdk.pjf;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.fzd;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class QlQ implements LbE {
    private int LbE;
    private int QlQ;
    long Ry = System.currentTimeMillis();
    private LbE tU;
    private int zJ;

    public QlQ(LbE lbE, int i10, int i11, int i12) {
        this.tU = lbE;
        this.zJ = i10;
        this.LbE = i11;
        this.QlQ = i12;
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
        com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel = this.tU.generatorModel();
        generatorModel.Ry(BuildConfig.VERSION_NAME);
        generatorModel.Ry(this.zJ);
        generatorModel.tU(this.LbE);
        generatorModel.zJ(this.QlQ);
        generatorModel.tU(this.Ry);
        generatorModel.KN(QM.tU().QlQ());
        generatorModel.LbE(fzd.LbE());
        return generatorModel;
    }
}
