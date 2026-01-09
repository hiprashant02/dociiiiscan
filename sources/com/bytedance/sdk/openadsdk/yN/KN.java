package com.bytedance.sdk.openadsdk.yN;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class KN extends BOt {
    public KN(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC LbE(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = super.LbE(context);
        LbE.setBackground(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_download_corner_bg"));
        LbE.setTextSize(2, 8.0f);
        return LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    protected void Ry(Context context) {
        int zJ = uV.zJ(context, 10.0f);
        int zJ2 = uV.zJ(context, 5.0f);
        int zJ3 = uV.zJ(context, 6.0f);
        int zJ4 = uV.zJ(context, 16.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, uV.zJ(context, 48.0f));
        layoutParams2.setMargins(zJ2, zJ2, zJ2, zJ2);
        layoutParams2.addRule(12);
        isu2.setBackgroundColor(Color.parseColor("#26000000"));
        isu2.setGravity(16);
        isu2.setLayoutParams(layoutParams2);
        isu.addView(isu2);
        FtF ISU = ISU(context);
        this.zJ = ISU;
        int i11 = com.bytedance.sdk.openadsdk.utils.fzd.muP;
        ISU.setId(i11);
        int zJ5 = uV.zJ(context, 25.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(zJ5, zJ5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.zJ.setLayoutParams(layoutParams3);
        isu2.addView(this.zJ);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i11);
        layoutParams4.addRule(1, i11);
        qlQ.setLayoutParams(layoutParams4);
        qlQ.setGravity(16);
        qlQ.setOrientation(1);
        isu2.addView(qlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = tU(context);
        this.LbE = tU;
        tU.setId(com.bytedance.sdk.openadsdk.utils.fzd.np);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = zJ3;
        layoutParams5.setMarginStart(zJ3);
        this.LbE.setLayoutParams(layoutParams5);
        qlQ.addView(this.LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ6 = zJ(context);
        this.QlQ = zJ6;
        zJ6.setId(com.bytedance.sdk.openadsdk.utils.fzd.f10973ib);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = zJ3;
        layoutParams6.setMarginStart(zJ3);
        this.QlQ.setLayoutParams(layoutParams6);
        qlQ.addView(this.QlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = LbE(context);
        this.KN = LbE;
        LbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.GzA);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        this.KN.setLayoutParams(layoutParams7);
        int zJ7 = uV.zJ(context, 4.0f);
        this.KN.setPadding(zJ7, zJ7, zJ7, zJ7);
        isu2.addView(this.KN);
        View jC = jC(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i10);
        layoutParams8.leftMargin = zJ4;
        layoutParams8.bottomMargin = zJ;
        jC.setLayoutParams(layoutParams8);
        isu.addView(jC);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = super.tU(context);
        tU.setGravity(16);
        tU.setMaxWidth(uV.zJ(context, 53.0f));
        tU.setTextColor(-1);
        tU.setTextSize(2, 10.0f);
        return tU;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC zJ(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ = super.zJ(context);
        zJ.setGravity(16);
        zJ.setMaxWidth(uV.zJ(context, 53.0f));
        zJ.setTextColor(-1);
        zJ.setTextSize(2, 8.0f);
        return zJ;
    }

    public KN(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KN(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
