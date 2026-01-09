package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.eJ;
/* loaded from: classes.dex */
public class pjf implements ISU {
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU LbE;
    private eJ Ry;
    private Context tU;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ zJ;

    public pjf(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this.tU = context;
        this.zJ = qlQ;
        this.LbE = isu;
        LbE();
    }

    private void LbE() {
        this.Ry = new eJ(this.tU);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, 120.0f));
        layoutParams.gravity = 17;
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setClipChildren(false);
        this.Ry.setGuideText(this.LbE.FBi());
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ = this.zJ;
        if (qlQ != null) {
            this.Ry.setOnClickListener((View.OnClickListener) qlQ.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        eJ eJVar = this.Ry;
        if (eJVar != null) {
            eJVar.Ry();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        eJ eJVar = this.Ry;
        if (eJVar != null) {
            eJVar.tU();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public ViewGroup zJ() {
        return this.Ry;
    }
}
