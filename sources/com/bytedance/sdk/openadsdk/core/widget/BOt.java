package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class BOt extends FrameLayout {
    private com.bytedance.sdk.openadsdk.core.tU.Ry BOt;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC ISU;
    private PAGLogoView KN;
    private pjf LbE;
    private String QM;
    private TextView QlQ;
    private boolean Ry;
    private com.bytedance.sdk.openadsdk.core.model.vv jC;
    private FtF tU;
    private TextView zJ;

    public BOt(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.fzd.CD);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        this.BOt = ry;
        TextView textView = this.QlQ;
        if (textView != null) {
            textView.setOnClickListener(ry);
            this.QlQ.setOnTouchListener(this.BOt);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            Ry();
        }
    }

    private void tU() {
        FrameLayout.LayoutParams layoutParams;
        Context context = getContext();
        boolean z10 = this.jC.il() == 1;
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setGravity(1);
        qlQ.setOrientation(1);
        if (z10) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(uV.zJ(context, 327.0f), -2);
        }
        layoutParams.gravity = 17;
        int zJ = uV.zJ(context, 24.0f);
        layoutParams.rightMargin = zJ;
        layoutParams.leftMargin = zJ;
        addView(qlQ, layoutParams);
        FtF ftF = new FtF(context);
        this.tU = ftF;
        ftF.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(uV.zJ(context, 80.0f), uV.zJ(context, 80.0f));
        layoutParams2.bottomMargin = uV.zJ(context, 12.0f);
        qlQ.addView(this.tU, layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.zJ = jCVar;
        jCVar.setEllipsize(TextUtils.TruncateAt.END);
        this.zJ.setGravity(17);
        this.zJ.setMaxLines(2);
        this.zJ.setMaxWidth(uV.zJ(context, 180.0f));
        this.zJ.setTextColor(-1);
        this.zJ.setTextSize(2, 24.0f);
        qlQ.addView(this.zJ, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.ISU = jCVar2;
        jCVar2.setEllipsize(TextUtils.TruncateAt.END);
        this.ISU.setGravity(17);
        this.ISU.setMaxLines(2);
        this.ISU.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.ISU.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = uV.zJ(context, 8.0f);
        qlQ.addView(this.ISU, layoutParams3);
        this.LbE = new pjf(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, uV.zJ(context, 16.0f));
        layoutParams4.topMargin = uV.zJ(context, 12.0f);
        this.LbE.setVisibility(8);
        qlQ.addView(this.LbE, layoutParams4);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.QlQ = jCVar3;
        jCVar3.setId(520093707);
        this.QlQ.setGravity(17);
        this.QlQ.setText(com.bytedance.sdk.component.utils.vv.Ry(context, "tt_video_download_apk"));
        this.QlQ.setTextColor(-1);
        this.QlQ.setTextSize(2, 16.0f);
        this.QlQ.setBackground(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, uV.zJ(context, 44.0f));
        layoutParams5.topMargin = uV.zJ(context, 54.0f);
        qlQ.addView(this.QlQ, layoutParams5);
        this.KN = new PAGLogoView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, uV.zJ(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = uV.zJ(context, 18.0f);
        if (z10) {
            layoutParams6.bottomMargin = uV.zJ(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = uV.zJ(context, 24.0f);
        }
        addView(this.KN, layoutParams6);
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        this.jC = vvVar;
        this.QM = str;
        this.BOt = ry;
    }

    private void Ry() {
        if (this.Ry) {
            return;
        }
        this.Ry = true;
        tU();
        this.QlQ.setOnClickListener(this.BOt);
        this.QlQ.setOnTouchListener(this.BOt);
        String sI = this.jC.sI();
        if (!TextUtils.isEmpty(sI)) {
            this.QlQ.setText(sI);
        }
        if (this.tU != null && this.jC.FBi() != null && !TextUtils.isEmpty(this.jC.FBi().Ry())) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.jC.FBi(), this.tU, this.jC);
        }
        pjf pjfVar = this.LbE;
        if (pjfVar != null) {
            uV.Ry((TextView) null, pjfVar, this.jC);
            if (this.jC.XXD() != null) {
                this.LbE.setVisibility(0);
            }
        }
        if (this.zJ != null) {
            if (this.jC.XXD() != null && !TextUtils.isEmpty(this.jC.XXD().tU())) {
                this.zJ.setText(this.jC.XXD().tU());
            } else if (!TextUtils.isEmpty(this.jC.Fyd())) {
                this.zJ.setText(this.jC.Fyd());
            } else {
                this.zJ.setVisibility(8);
            }
        }
        if (this.ISU != null) {
            String ka2 = this.jC.ka();
            if (!TextUtils.isEmpty(ka2)) {
                this.ISU.setText(ka2);
            } else {
                this.ISU.setVisibility(8);
            }
        }
        this.KN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.BOt.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.Ry(BOt.this.getContext(), BOt.this.jC, BOt.this.QM);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
