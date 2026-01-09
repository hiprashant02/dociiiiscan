package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class AC implements ISU {
    private com.bytedance.sdk.component.adexpress.KN.fzd Ry;

    public AC(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.fzd(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 180.0f));
        layoutParams.gravity = 17;
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setGuideText(isu.FBi());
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
