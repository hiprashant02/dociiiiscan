package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.kp;
/* loaded from: classes.dex */
public class LbE extends FtF<com.bytedance.sdk.component.adexpress.KN.ISU> {
    public LbE(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        super(context, qlQ, isu);
        Ry(isu);
    }

    private void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.ISU(this.tU);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, isu.HVo());
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setSlideText(this.LbE.FBi());
        kp kpVar = this.Ry;
        if (kpVar instanceof com.bytedance.sdk.component.adexpress.KN.ISU) {
            ((com.bytedance.sdk.component.adexpress.KN.ISU) kpVar).setButtonText(this.LbE.BOt());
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
