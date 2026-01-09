package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class VgX extends KN implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    int Ry;
    private int eJ;

    /* renamed from: kp  reason: collision with root package name */
    private boolean f10722kp;

    /* renamed from: ri  reason: collision with root package name */
    private int f10723ri;
    boolean tU;

    public VgX(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.eJ = 0;
        setTag(Integer.valueOf(getClickArea()));
        Ry();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().Gn()) {
            View view = this.f10720kj;
            if (view != null) {
                view.setVisibility(8);
            }
            setVisibility(8);
        }
    }

    private void Ry() {
        List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT = this.yN.jOT();
        if (jOT == null || jOT.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> it2 = jOT.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.LbE.jC next = it2.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.BOt().tU())) {
                int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, next.jC() + (com.bytedance.sdk.component.adexpress.LbE.tU() ? next.yN() : 0));
                this.f10723ri = Ry;
                this.Ry = this.ISU - Ry;
            }
        }
        this.eJ = this.ISU - this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public void KN() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.tU) {
            layoutParams.leftMargin = this.QM;
        } else {
            layoutParams.leftMargin = this.QM + this.eJ;
        }
        if (this.f10722kp && this.AC != null) {
            layoutParams.leftMargin = ((this.QM + this.eJ) - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ()))) - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.LbE()));
        }
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            layoutParams.topMargin = this.BOt - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.tU()));
        } else {
            layoutParams.topMargin = this.BOt;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        if (com.bytedance.sdk.component.adexpress.LbE.ISU.tU(this.fzd.getRenderRequest().LbE())) {
            return true;
        }
        super.QM();
        setPadding((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.tU()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.LbE()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.Ry()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f10722kp && this.AC != null) {
            setMeasuredDimension(this.f10723ri + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ())) + ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.LbE())), this.jC);
        } else if (this.tU) {
            setMeasuredDimension(this.ISU, this.jC);
        } else {
            setMeasuredDimension(this.Ry, this.jC);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ
    public void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        if (z11 && this.f10722kp != z11) {
            this.f10722kp = z11;
            KN();
            return;
        }
        if (z10 && this.tU != z10) {
            this.tU = z10;
            KN();
        }
        this.tU = z10;
    }
}
