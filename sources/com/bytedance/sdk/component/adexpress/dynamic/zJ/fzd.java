package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class fzd implements ISU<com.bytedance.sdk.component.adexpress.KN.pjf> {
    private com.bytedance.sdk.component.adexpress.KN.pjf Ry;

    public fzd(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.pjf(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 20.0f);
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setGuideText(isu.FBi());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: LbE */
    public com.bytedance.sdk.component.adexpress.KN.pjf zJ() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.tU();
    }
}
