package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class yN implements ISU {
    private com.bytedance.sdk.component.adexpress.KN.kj Ry;

    public yN(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.kj(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(qlQ.getDynamicHeight(), qlQ.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.Ry.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: LbE */
    public com.bytedance.sdk.component.adexpress.KN.kj zJ() {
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
