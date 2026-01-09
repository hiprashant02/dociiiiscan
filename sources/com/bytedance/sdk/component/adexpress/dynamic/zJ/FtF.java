package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.kp;
/* loaded from: classes.dex */
public class FtF<E extends kp> implements ISU<E> {
    protected com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU LbE;
    protected int QlQ;
    protected kp Ry;
    protected Context tU;
    protected com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ zJ;

    public FtF(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, int i10) {
        this.QlQ = i10;
        this.tU = context;
        this.zJ = qlQ;
        this.LbE = isu;
        LbE();
    }

    protected void LbE() {
        this.Ry = new kp(this.tU, this.LbE.cD());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, 100 - this.QlQ);
        this.Ry.setLayoutParams(layoutParams);
        try {
            this.Ry.setGuideText(this.LbE.FBi());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: QlQ */
    public E zJ() {
        return (E) this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.tU();
    }

    public FtF(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        this(context, qlQ, isu, 0);
    }
}
