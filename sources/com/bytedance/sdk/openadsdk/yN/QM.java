package com.bytedance.sdk.openadsdk.yN;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class QM extends BOt {
    public QM(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC LbE(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = super.LbE(context);
        LbE.setBackground(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_download_corner_bg"));
        LbE.setTextSize(2, 14.0f);
        return LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    protected void Ry(Context context) {
        int zJ = uV.zJ(context, 10.0f);
        int zJ2 = uV.zJ(context, 6.0f);
        int zJ3 = uV.zJ(context, 16.0f);
        int zJ4 = uV.zJ(context, 15.0f);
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
        layoutParams2.addRule(12);
        isu2.setLayoutParams(layoutParams2);
        isu2.setBackgroundColor(Color.parseColor("#26000000"));
        isu2.setGravity(16);
        isu2.setPadding(zJ4, 0, 0, 0);
        isu.addView(isu2);
        FtF ISU = ISU(context);
        this.zJ = ISU;
        int i11 = com.bytedance.sdk.openadsdk.utils.fzd.muP;
        ISU.setId(i11);
        int zJ5 = uV.zJ(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(zJ5, zJ5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = zJ;
        layoutParams3.setMarginStart(zJ);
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
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(uV.zJ(context, 130.0f), uV.zJ(context, 20.0f));
        layoutParams5.leftMargin = zJ2;
        layoutParams5.setMarginStart(zJ2);
        this.LbE.setLayoutParams(layoutParams5);
        qlQ.addView(this.LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ6 = zJ(context);
        this.QlQ = zJ6;
        zJ6.setId(com.bytedance.sdk.openadsdk.utils.fzd.f10973ib);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = zJ2;
        layoutParams6.setMarginStart(zJ2);
        this.QlQ.setLayoutParams(layoutParams6);
        qlQ.addView(this.QlQ);
        com.bytedance.sdk.openadsdk.core.QlQ.jC LbE = LbE(context);
        this.KN = LbE;
        LbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.GzA);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(uV.zJ(context, 80.0f), uV.zJ(context, 30.0f));
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = zJ;
        layoutParams7.setMarginEnd(zJ);
        this.KN.setLayoutParams(layoutParams7);
        isu2.addView(this.KN);
        View jC = jC(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i10);
        layoutParams8.leftMargin = zJ3;
        layoutParams8.bottomMargin = zJ;
        jC.setLayoutParams(layoutParams8);
        isu.addView(jC);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        jCVar.setEllipsize(TextUtils.TruncateAt.END);
        jCVar.setGravity(16);
        jCVar.setMaxWidth(uV.zJ(context, 153.0f));
        jCVar.setSingleLine();
        jCVar.setText("Pangle");
        jCVar.setTextColor(-1);
        jCVar.setTextSize(2, 14.0f);
        return jCVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.yN.BOt
    public com.bytedance.sdk.openadsdk.core.QlQ.jC zJ(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC zJ = super.zJ(context);
        zJ.setGravity(16);
        zJ.setMaxWidth(uV.zJ(context, 153.0f));
        zJ.setTextColor(-1);
        zJ.setTextSize(2, 13.0f);
        return zJ;
    }

    public QM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QM(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
