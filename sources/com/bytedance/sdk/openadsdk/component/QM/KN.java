package com.bytedance.sdk.openadsdk.component.QM;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class KN extends zJ {
    private final pjf fzd;
    private final com.bytedance.sdk.openadsdk.core.QlQ.QlQ yN;

    public KN(Context context) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        this.yN = qlQ;
        qlQ.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = uV.zJ(context, 24.0f);
        layoutParams.topMargin = uV.zJ(context, 56.0f);
        qlQ.setLayoutParams(layoutParams);
        qlQ.setClickable(false);
        qlQ.setGravity(16);
        qlQ.setOrientation(0);
        FtF ftF = new FtF(context);
        this.KN = ftF;
        ftF.setId(520093759);
        this.KN.setLayoutParams(new LinearLayout.LayoutParams(uV.zJ(context, 24.0f), uV.zJ(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.ISU = jCVar;
        jCVar.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = uV.zJ(context, 8.0f);
        this.ISU.setLayoutParams(layoutParams2);
        this.ISU.setEllipsize(TextUtils.TruncateAt.END);
        this.ISU.setMaxLines(2);
        this.ISU.setTextColor(Color.parseColor("#161823"));
        this.ISU.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(uV.zJ(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = uV.zJ(context, 24.0f);
        layoutParams3.rightMargin = uV.zJ(context, 24.0f);
        isu.setLayoutParams(layoutParams3);
        FtF ftF2 = new FtF(context);
        this.QM = ftF2;
        int i10 = fzd.My;
        ftF2.setId(i10);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(uV.zJ(context, 80.0f), uV.zJ(context, 80.0f));
        layoutParams4.addRule(14);
        this.QM.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.BOt = jCVar2;
        int i11 = fzd.mUB;
        jCVar2.setId(i11);
        this.BOt.setTextSize(24.0f);
        this.BOt.setTextColor(Color.parseColor("#161823"));
        this.BOt.setGravity(17);
        this.BOt.setMaxLines(1);
        this.BOt.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i10);
        layoutParams5.topMargin = uV.zJ(context, 12.0f);
        layoutParams5.addRule(14);
        this.BOt.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.jOT = jCVar3;
        int i12 = fzd.AK;
        jCVar3.setId(i12);
        this.jOT.setTextSize(16.0f);
        this.jOT.setTextColor(Color.parseColor("#80161823"));
        this.jOT.setGravity(17);
        this.jOT.setMaxLines(2);
        this.jOT.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i11);
        layoutParams6.topMargin = uV.zJ(context, 4.0f);
        layoutParams6.addRule(14);
        this.jOT.setLayoutParams(layoutParams6);
        pjf pjfVar = new pjf(context);
        this.fzd = pjfVar;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = uV.zJ(context, 12.0f);
        pjfVar.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar4 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.QlQ = jCVar4;
        jCVar4.setId(520093717);
        this.QlQ.setBackground(QM.Ry(context, "tt_reward_full_video_backup_btn_bg"));
        this.QlQ.setEllipsize(TextUtils.TruncateAt.END);
        this.QlQ.setLines(1);
        this.QlQ.setGravity(17);
        this.QlQ.setTextColor(-1);
        this.QlQ.setTextSize(16.0f);
        this.QlQ.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, uV.zJ(context, 44.0f));
        layoutParams8.addRule(3, i12);
        layoutParams8.topMargin = uV.zJ(context, 54.0f);
        layoutParams8.addRule(14);
        this.QlQ.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.LbE = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, uV.zJ(context, 14.0f));
        layoutParams9.leftMargin = uV.zJ(context, 16.0f);
        layoutParams9.bottomMargin = uV.zJ(context, 24.0f);
        layoutParams9.addRule(12);
        this.LbE.setLayoutParams(layoutParams9);
        addView(this.jC);
        qlQ.addView(this.KN);
        qlQ.addView(this.ISU);
        addView(qlQ);
        isu.addView(this.QM);
        isu.addView(this.BOt);
        isu.addView(this.jOT);
        isu.addView(pjfVar);
        isu.addView(this.QlQ);
        addView(isu);
        addView(this.LbE);
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.LbE getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.jC getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public pjf getScoreBar() {
        return this.fzd;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public View getUserInfo() {
        return this.yN;
    }
}
