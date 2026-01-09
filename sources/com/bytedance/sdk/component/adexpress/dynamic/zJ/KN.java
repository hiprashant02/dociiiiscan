package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.kp;
import com.bytedance.sdk.component.adexpress.KN.ri;
import com.bytedance.sdk.component.adexpress.KN.vv;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN extends FtF<com.bytedance.sdk.component.adexpress.KN.KN> {
    public KN(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, int i10, int i11, int i12, JSONObject jSONObject) {
        super(context, qlQ, isu);
        this.tU = context;
        this.LbE = isu;
        this.zJ = qlQ;
        Ry(i10, i11, i12, jSONObject, isu);
    }

    private void Ry(int i10, int i11, int i12, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        int i13;
        this.Ry = new com.bytedance.sdk.component.adexpress.KN.KN(this.tU, i10, i11, i12, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, 300.0f));
        layoutParams.gravity = 81;
        Context context = this.tU;
        if (isu.HVo() > 0) {
            i13 = isu.HVo();
        } else if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            i13 = 0;
        } else {
            i13 = 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, i13);
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setClipChildren(false);
        this.Ry.setSlideText(this.LbE.FBi());
        kp kpVar = this.Ry;
        if (kpVar instanceof com.bytedance.sdk.component.adexpress.KN.KN) {
            ((com.bytedance.sdk.component.adexpress.KN.KN) kpVar).setShakeText(this.LbE.rn());
            final ri shakeView = ((com.bytedance.sdk.component.adexpress.KN.KN) this.Ry).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new vv.Ry() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.KN.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.zJ.getDynamicClickListener());
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.FtF
    protected void LbE() {
    }
}
