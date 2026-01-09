package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class Ry implements ISU {
    private com.bytedance.sdk.component.adexpress.KN.tU Ry;

    public Ry(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        double ka2 = isu.ka();
        ka2 = ka2 == 0.0d ? 1.0d : ka2;
        double OgT = isu.OgT();
        double d10 = OgT != 0.0d ? OgT : 1.0d;
        int dynamicWidth = (int) (qlQ.getDynamicWidth() * 0.32d * ka2);
        int dynamicWidth2 = (int) (qlQ.getDynamicWidth() * 0.32d * d10);
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.tU(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, isu.Un() - 7);
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, isu.ZRY() - 3);
        this.Ry.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.tU();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public ViewGroup zJ() {
        return this.Ry;
    }
}
