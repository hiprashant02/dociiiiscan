package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class ACI implements ISU<com.bytedance.sdk.component.adexpress.KN.jOT> {
    private final com.bytedance.sdk.component.adexpress.KN.jOT Ry;

    public ACI(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        int i10;
        com.bytedance.sdk.component.adexpress.KN.jOT jot = new com.bytedance.sdk.component.adexpress.KN.jOT(context);
        this.Ry = jot;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        if (isu.HVo() > 0) {
            i10 = isu.HVo();
        } else if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            i10 = 0;
        } else {
            i10 = 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, i10);
        jot.setLayoutParams(layoutParams);
        jot.setClipChildren(false);
        jot.setText(isu.FBi());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: LbE */
    public com.bytedance.sdk.component.adexpress.KN.jOT zJ() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        com.bytedance.sdk.component.adexpress.KN.jOT jot = this.Ry;
        if (jot != null) {
            jot.Ry();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        com.bytedance.sdk.component.adexpress.KN.jOT jot = this.Ry;
        if (jot != null) {
            jot.tU();
        }
    }
}
