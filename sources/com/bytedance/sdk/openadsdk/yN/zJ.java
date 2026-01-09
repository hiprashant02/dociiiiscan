package com.bytedance.sdk.openadsdk.yN;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class zJ extends BOt {
    public zJ(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    protected void Ry(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        qlQ.setOrientation(1);
        addView(qlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 337.0f;
        zJVar.setLayoutParams(layoutParams);
        qlQ.addView(zJVar);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ QlQ = QlQ(context);
        this.Ry = QlQ;
        QlQ.setId(com.bytedance.sdk.openadsdk.utils.fzd.RBl);
        this.Ry.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        zJVar.addView(this.Ry);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE KN = KN(context);
        this.tU = KN;
        KN.setId(com.bytedance.sdk.openadsdk.utils.fzd.PH);
        this.tU.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        zJVar.addView(this.tU);
        PAGLogoView jC = jC(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int zJ = uV.zJ(context, 10.0f);
        layoutParams2.leftMargin = zJ;
        layoutParams2.topMargin = zJ;
        layoutParams2.bottomMargin = zJ;
        jC.setLayoutParams(layoutParams2);
        zJVar.addView(jC);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ2 = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 263.0f;
        qlQ2.setLayoutParams(layoutParams3);
        qlQ2.setOrientation(1);
        qlQ2.setGravity(81);
        int zJ2 = uV.zJ(context, 16.0f);
        qlQ2.setPadding(zJ2, zJ2, zJ2, zJ2);
        qlQ.addView(qlQ2);
        FtF ISU = ISU(context);
        this.zJ = ISU;
        ISU.setId(com.bytedance.sdk.openadsdk.utils.fzd.muP);
        int zJ3 = uV.zJ(context, 45.0f);
        this.zJ.setLayoutParams(new LinearLayout.LayoutParams(zJ3, zJ3));
        qlQ2.addView(this.zJ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = tU(context);
        this.LbE = tU;
        tU.setId(com.bytedance.sdk.openadsdk.utils.fzd.np);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = uV.zJ(context, 4.0f);
        this.LbE.setLayoutParams(layoutParams4);
        qlQ2.addView(this.LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ4 = zJ(context);
        this.QlQ = zJ4;
        zJ4.setId(com.bytedance.sdk.openadsdk.utils.fzd.f10973ib);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = zJ;
        layoutParams5.bottomMargin = uV.zJ(context, 25.0f);
        this.QlQ.setLayoutParams(layoutParams5);
        qlQ2.addView(this.QlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = LbE(context);
        this.KN = LbE;
        LbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.GzA);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, uV.zJ(context, 32.0f));
        layoutParams6.topMargin = zJ2;
        this.KN.setLayoutParams(layoutParams6);
        qlQ2.addView(this.KN);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = super.tU(context);
        tU.setTextColor(-1);
        return tU;
    }

    public zJ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zJ(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
