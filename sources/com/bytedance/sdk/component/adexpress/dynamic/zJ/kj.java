package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.vv;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class kj implements ISU<com.bytedance.sdk.component.adexpress.KN.vv> {
    private int ISU;
    private int KN;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU LbE;
    private JSONObject QM;
    private String QlQ;
    private com.bytedance.sdk.component.adexpress.KN.vv Ry;
    private int jC;
    private Context tU;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ zJ;

    public kj(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, String str, int i10, int i11, int i12, JSONObject jSONObject) {
        this.tU = context;
        this.zJ = qlQ;
        this.LbE = isu;
        this.QlQ = str;
        this.KN = i10;
        this.ISU = i11;
        this.jC = i12;
        this.QM = jSONObject;
        QlQ();
    }

    private void QlQ() {
        final com.bytedance.sdk.component.adexpress.dynamic.KN.Ry dynamicClickListener = this.zJ.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.QlQ)) {
            Context context = this.tU;
            com.bytedance.sdk.component.adexpress.KN.vv vvVar = new com.bytedance.sdk.component.adexpress.KN.vv(context, com.bytedance.sdk.component.adexpress.zJ.Ry.jC(context), this.KN, this.ISU, this.jC, this.QM);
            this.Ry = vvVar;
            if (vvVar.getShakeLayout() != null) {
                this.Ry.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.tU;
            this.Ry = new com.bytedance.sdk.component.adexpress.KN.vv(context2, com.bytedance.sdk.component.adexpress.zJ.Ry.ISU(context2), this.KN, this.ISU, this.jC, this.QM);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.Ry.setGravity(17);
        layoutParams.gravity = 17;
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setTranslationY(com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, this.LbE.sI()));
        this.Ry.setShakeText(this.LbE.FBi());
        this.Ry.setClipChildren(false);
        this.Ry.setOnShakeViewListener(new vv.Ry() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.kj.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: LbE */
    public com.bytedance.sdk.component.adexpress.KN.vv zJ() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.clearAnimation();
    }
}
