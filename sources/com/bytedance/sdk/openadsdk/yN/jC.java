package com.bytedance.sdk.openadsdk.yN;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class jC extends BOt {
    public jC(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC LbE(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = super.LbE(context);
        LbE.setBackground(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_download_corner_bg"));
        LbE.setTextSize(2, 15.0f);
        return LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    protected void Ry(Context context) {
        int zJ = uV.zJ(context, 10.0f);
        int zJ2 = uV.zJ(context, 16.0f);
        int zJ3 = uV.zJ(context, 15.0f);
        int zJ4 = uV.zJ(context, 20.0f);
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        isu.setLayoutParams(layoutParams);
        addView(isu);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ QlQ = QlQ(context);
        this.Ry = QlQ;
        QlQ.setId(com.bytedance.sdk.openadsdk.utils.fzd.RBl);
        this.Ry.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        isu.addView(this.Ry);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE KN = KN(context);
        this.tU = KN;
        KN.setId(com.bytedance.sdk.openadsdk.utils.fzd.PH);
        this.tU.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        isu.addView(this.tU);
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu2 = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        int i10 = com.bytedance.sdk.openadsdk.utils.fzd.Kk;
        isu2.setId(i10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, uV.zJ(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = zJ3;
        layoutParams2.leftMargin = zJ3;
        layoutParams2.bottomMargin = zJ3;
        layoutParams2.setMarginEnd(zJ3);
        layoutParams2.setMarginStart(zJ3);
        isu2.setBackgroundColor(Color.parseColor("#26000000"));
        isu2.setLayoutParams(layoutParams2);
        isu.addView(isu2);
        FtF ISU = ISU(context);
        this.zJ = ISU;
        int i11 = com.bytedance.sdk.openadsdk.utils.fzd.muP;
        ISU.setId(i11);
        int zJ5 = uV.zJ(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(zJ5, zJ5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.zJ.setLayoutParams(layoutParams3);
        isu2.addView(this.zJ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = tU(context);
        this.LbE = tU;
        tU.setId(com.bytedance.sdk.openadsdk.utils.fzd.np);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = zJ4;
        layoutParams4.setMarginStart(zJ4);
        layoutParams4.addRule(1, i11);
        layoutParams4.addRule(17, i11);
        this.LbE.setLayoutParams(layoutParams4);
        isu2.addView(this.LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = LbE(context);
        this.KN = LbE;
        LbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.GzA);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(uV.zJ(context, 100.0f), uV.zJ(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = zJ;
        layoutParams5.setMarginEnd(zJ);
        this.KN.setLayoutParams(layoutParams5);
        isu2.addView(this.KN);
        View jC = jC(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i10);
        layoutParams6.leftMargin = zJ2;
        layoutParams6.bottomMargin = zJ;
        jC.setLayoutParams(layoutParams6);
        isu.addView(jC);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = super.tU(context);
        tU.setGravity(16);
        tU.setMaxWidth(uV.zJ(context, 250.0f));
        tU.setTextColor(-1);
        tU.setTextSize(2, 17.0f);
        tU.setText("APP NAME");
        return tU;
    }

    public jC(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public jC(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
