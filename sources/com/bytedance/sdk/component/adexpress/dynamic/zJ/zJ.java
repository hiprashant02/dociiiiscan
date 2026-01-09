package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class zJ implements ISU {
    com.bytedance.sdk.component.adexpress.KN.QlQ Ry;

    public zJ(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.QlQ(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(qlQ.getDynamicHeight(), qlQ.getDynamicHeight());
        layoutParams.gravity = 17;
        this.Ry.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: LbE */
    public com.bytedance.sdk.component.adexpress.KN.QlQ zJ() {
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
