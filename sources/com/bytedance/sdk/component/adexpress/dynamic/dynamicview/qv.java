package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class qv extends KN {
    private int Ry;

    public qv(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.Ry = 0;
        com.bytedance.sdk.component.adexpress.KN.qv qvVar = new com.bytedance.sdk.component.adexpress.KN.qv(context, null);
        this.f10720kj = qvVar;
        qvVar.setTag(Integer.valueOf(getClickArea()));
        addView(this.f10720kj, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public void KN() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ISU, this.jC);
        layoutParams.topMargin = this.BOt;
        int i10 = this.QM + this.Ry;
        layoutParams.leftMargin = i10;
        layoutParams.setMarginStart(i10);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        double d10;
        DynamicRootView dynamicRootView;
        super.QM();
        double yN = this.AC.yN();
        if (com.bytedance.sdk.component.adexpress.LbE.tU() && (yN < 0.0d || yN > 5.0d || ((dynamicRootView = this.fzd) != null && dynamicRootView.getRenderRequest() != null && this.fzd.getRenderRequest().BOt() != 4))) {
            this.f10720kj.setVisibility(8);
            return true;
        }
        if (yN >= 0.0d && yN <= 5.0d) {
            d10 = yN;
        } else {
            d10 = 5.0d;
        }
        this.f10720kj.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.KN.qv) this.f10720kj).Ry(d10, this.AC.ISU(), (int) this.AC.QlQ(), ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.tU())) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.Ry())) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.QlQ())));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int Ry = (int) ((com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.QlQ()) * 5.0f) + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ() + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.LbE())));
        if (this.ISU > Ry && 4 == this.AC.jC()) {
            this.Ry = (this.ISU - Ry) / 2;
        }
        this.ISU = Ry;
        return new FrameLayout.LayoutParams(this.ISU, this.jC);
    }
}
