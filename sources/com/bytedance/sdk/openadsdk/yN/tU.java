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
public class tU extends BOt {
    public tU(Context context) {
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
        layoutParams.weight = 2.0f;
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
        layoutParams3.weight = 1.0f;
        qlQ2.setLayoutParams(layoutParams3);
        qlQ2.setOrientation(1);
        qlQ2.setGravity(81);
        int zJ2 = uV.zJ(context, 16.0f);
        qlQ2.setPadding(zJ2, zJ2, zJ2, zJ2);
        qlQ.addView(qlQ2);
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        isu.setId(com.bytedance.sdk.openadsdk.utils.fzd.YUj);
        isu.setLayoutParams(new LinearLayout.LayoutParams(-2, uV.zJ(context, 40.0f)));
        isu.setGravity(17);
        qlQ2.addView(isu);
        FtF ISU = ISU(context);
        this.zJ = ISU;
        ISU.setId(com.bytedance.sdk.openadsdk.utils.fzd.muP);
        int zJ3 = uV.zJ(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(zJ3, zJ3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.zJ.setLayoutParams(layoutParams4);
        isu.addView(this.zJ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = tU(context);
        this.LbE = tU;
        tU.setId(com.bytedance.sdk.openadsdk.utils.fzd.np);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, zJ * 2);
        int zJ4 = uV.zJ(context, 6.0f);
        layoutParams5.leftMargin = zJ4;
        layoutParams5.setMarginStart(zJ4);
        layoutParams5.addRule(1, this.zJ.getId());
        layoutParams5.addRule(17, this.zJ.getId());
        this.LbE.setLayoutParams(layoutParams5);
        isu.addView(this.LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ5 = zJ(context);
        this.QlQ = zJ5;
        zJ5.setId(com.bytedance.sdk.openadsdk.utils.fzd.f10973ib);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, uV.zJ(context, 20.0f));
        layoutParams6.addRule(3, this.LbE.getId());
        layoutParams6.addRule(8, this.zJ.getId());
        layoutParams6.addRule(17, this.zJ.getId());
        layoutParams6.addRule(1, this.zJ.getId());
        layoutParams6.leftMargin = zJ4;
        layoutParams6.setMarginStart(zJ4);
        this.QlQ.setLayoutParams(layoutParams6);
        isu.addView(this.QlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = LbE(context);
        this.KN = LbE;
        LbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.GzA);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, uV.zJ(context, 22.0f));
        layoutParams7.topMargin = zJ2;
        this.KN.setLayoutParams(layoutParams7);
        qlQ2.addView(this.KN);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = super.tU(context);
        tU.setTextColor(-1);
        tU.setTextSize(2, 13.0f);
        tU.setText("Pangle");
        return tU;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC zJ(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ = super.zJ(context);
        zJ.setTextColor(-1);
        return zJ;
    }

    public tU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public tU(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
