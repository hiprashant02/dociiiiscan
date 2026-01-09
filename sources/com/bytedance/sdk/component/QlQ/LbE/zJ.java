package com.bytedance.sdk.component.QlQ.LbE;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class zJ extends Ry {
    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "generate_key";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        if (TextUtils.isEmpty(zJVar.QlQ())) {
            com.bytedance.sdk.component.QlQ.AC QlQ = zJVar.vv().QlQ();
            zJVar.tU(QlQ.Ry(zJVar));
            zJVar.Ry(QlQ.tU(zJVar));
        }
        zJVar.Ry(new ISU());
    }
}
