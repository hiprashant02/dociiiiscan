package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.kp;
/* loaded from: classes.dex */
public class QlQ extends FtF<com.bytedance.sdk.component.adexpress.KN.ISU> {
    public QlQ(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        super(context, qlQ, isu);
        Ry(isu);
    }

    private void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.jC(this.tU);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.Ry.setLayoutParams(layoutParams);
        kp kpVar = this.Ry;
        if (kpVar instanceof com.bytedance.sdk.component.adexpress.KN.jC) {
            ((com.bytedance.sdk.component.adexpress.KN.jC) kpVar).setButtonText(this.LbE.FBi());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.FtF, com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.tU();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.FtF, com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.FtF
    protected void LbE() {
    }
}
