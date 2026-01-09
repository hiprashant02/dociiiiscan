package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
/* loaded from: classes.dex */
public class kp extends KN implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    private int Ry;

    /* renamed from: ri  reason: collision with root package name */
    private int f10727ri;
    private int tU;

    public kp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public void KN() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i10 = this.QM;
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = this.BOt;
        layoutParams.setMarginStart(i10);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.tU()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.LbE()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.Ry()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ
    public void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        this.f10727ri = i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f10727ri == 0) {
            setMeasuredDimension(this.tU, this.jC);
        } else {
            setMeasuredDimension(this.Ry, this.jC);
        }
    }

    private void Ry() {
        List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT = this.yN.jOT();
        if (jOT == null || jOT.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar : jOT) {
            if (jCVar.BOt().Ry() == 21) {
                this.Ry = (int) (this.ISU - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, jCVar.jC()));
            }
            if (jCVar.BOt().Ry() == 20) {
                this.tU = (int) (this.ISU - com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, jCVar.jC()));
            }
        }
    }
}
