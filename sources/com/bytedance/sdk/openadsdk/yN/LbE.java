package com.bytedance.sdk.openadsdk.yN;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class LbE extends BOt {
    public LbE(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    protected void Ry(Context context) {
        int zJ = uV.zJ(context, 10.0f);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        qlQ.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        qlQ.setOrientation(1);
        qlQ.setPadding(zJ, zJ, zJ, zJ);
        addView(qlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        zJVar.setLayoutParams(layoutParams2);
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
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = zJ;
        layoutParams3.topMargin = zJ;
        layoutParams3.bottomMargin = zJ;
        jC.setLayoutParams(layoutParams3);
        zJVar.addView(jC);
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        isu.setLayoutParams(layoutParams4);
        qlQ.addView(isu);
        FtF ISU = ISU(context);
        this.zJ = ISU;
        int i10 = com.bytedance.sdk.openadsdk.utils.fzd.muP;
        ISU.setId(i10);
        int zJ2 = uV.zJ(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(zJ2, zJ2);
        layoutParams5.addRule(15);
        this.zJ.setLayoutParams(layoutParams5);
        isu.addView(this.zJ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = tU(context);
        this.LbE = tU;
        tU.setId(com.bytedance.sdk.openadsdk.utils.fzd.np);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = zJ;
        layoutParams6.setMarginStart(zJ);
        layoutParams6.addRule(1, i10);
        layoutParams6.addRule(17, i10);
        this.LbE.setLayoutParams(layoutParams6);
        isu.addView(this.LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = LbE(context);
        this.KN = LbE;
        LbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.GzA);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(uV.zJ(context, 100.0f), uV.zJ(context, 32.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(21);
        layoutParams7.addRule(15);
        this.KN.setLayoutParams(layoutParams7);
        isu.addView(this.KN);
    }

    public LbE(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LbE(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
