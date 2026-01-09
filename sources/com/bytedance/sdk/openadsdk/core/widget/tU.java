package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class tU extends Dialog {
    private String AC;
    private String BOt;
    private View ISU;
    private com.bytedance.sdk.openadsdk.core.QlQ.Ry KN;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC LbE;
    private String QM;
    private com.bytedance.sdk.openadsdk.core.QlQ.Ry QlQ;
    public Ry Ry;
    private boolean fzd;
    private final Context jC;
    private String jOT;
    private com.bytedance.sdk.openadsdk.core.QlQ.LbE tU;
    private int yN;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();

        void tU();
    }

    public tU(Context context) {
        super(context, com.bytedance.sdk.component.utils.vv.KN(context, "tt_custom_dialog"));
        this.yN = -1;
        this.fzd = false;
        this.jC = context;
    }

    private void Ry() {
        this.KN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.tU.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Ry ry = tU.this.Ry;
                if (ry != null) {
                    ry.Ry();
                }
            }
        });
        this.QlQ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.tU.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Ry ry = tU.this.Ry;
                if (ry != null) {
                    ry.tU();
                }
            }
        });
    }

    private void tU() {
        if (!TextUtils.isEmpty(this.BOt)) {
            this.zJ.setText(this.BOt);
            this.zJ.setVisibility(0);
        } else {
            this.zJ.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.QM)) {
            this.LbE.setText(this.QM);
        }
        if (!TextUtils.isEmpty(this.jOT)) {
            this.KN.setText(this.jOT);
        } else {
            this.KN.setText(com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), "tt_postive_txt"));
        }
        if (!TextUtils.isEmpty(this.AC)) {
            this.QlQ.setText(this.AC);
        } else {
            this.QlQ.setText(com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), "tt_negtive_txt"));
        }
        int i10 = this.yN;
        if (i10 != -1) {
            this.tU.setImageResource(i10);
            this.tU.setVisibility(0);
        } else {
            this.tU.setVisibility(8);
        }
        if (this.fzd) {
            this.ISU.setVisibility(8);
            this.QlQ.setVisibility(8);
            return;
        }
        this.QlQ.setVisibility(0);
        this.ISU.setVisibility(0);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(Ry(this.jC));
        setCanceledOnTouchOutside(false);
        tU();
        Ry();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        tU();
    }

    public tU zJ(String str) {
        this.AC = str;
        return this;
    }

    private View Ry(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        isu.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        qlQ.setMinimumWidth(Ry(260.0f));
        qlQ.setPadding(0, Ry(32.0f), 0, 0);
        qlQ.setBackground(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_custom_dialog_bg"));
        qlQ.setOrientation(1);
        qlQ.setLayoutParams(layoutParams);
        this.zJ = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = Ry(16.0f);
        layoutParams2.rightMargin = Ry(16.0f);
        layoutParams2.bottomMargin = Ry(16.0f);
        this.zJ.setGravity(17);
        this.zJ.setVisibility(0);
        this.zJ.setTextColor(Color.parseColor("#333333"));
        this.zJ.setTextSize(18.0f);
        this.zJ.setLayoutParams(layoutParams2);
        this.tU = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = Ry(16.0f);
        layoutParams3.rightMargin = Ry(16.0f);
        layoutParams3.bottomMargin = Ry(10.0f);
        this.tU.setMaxHeight(Ry(150.0f));
        this.tU.setMaxWidth(Ry(150.0f));
        this.tU.setVisibility(0);
        this.tU.setLayoutParams(layoutParams3);
        this.LbE = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = Ry(20.0f);
        layoutParams4.rightMargin = Ry(20.0f);
        this.LbE.setGravity(17);
        this.LbE.setLineSpacing(Ry(3.0f), 1.2f);
        this.LbE.setTextSize(18.0f);
        this.LbE.setTextColor(Color.parseColor("#000000"));
        this.LbE.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = Ry(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ2 = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        qlQ2.setOrientation(0);
        qlQ2.setLayoutParams(layoutParams6);
        com.bytedance.sdk.openadsdk.core.QlQ.Ry ry = new com.bytedance.sdk.openadsdk.core.QlQ.Ry(context);
        this.QlQ = ry;
        ry.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = Ry(10.0f);
        layoutParams7.weight = 1.0f;
        this.QlQ.setPadding(0, Ry(16.0f), 0, Ry(16.0f));
        this.QlQ.setBackground(null);
        this.QlQ.setGravity(17);
        this.QlQ.setSingleLine(true);
        this.QlQ.setTextColor(Color.parseColor("#999999"));
        this.QlQ.setTextSize(16.0f);
        this.QlQ.setLayoutParams(layoutParams7);
        this.ISU = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.ISU.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.ISU.setLayoutParams(layoutParams8);
        this.KN = new com.bytedance.sdk.openadsdk.core.QlQ.Ry(context);
        this.QlQ.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = Ry(10.0f);
        layoutParams9.weight = 1.0f;
        this.KN.setPadding(0, Ry(16.0f), 0, Ry(16.0f));
        this.KN.setBackground(null);
        this.KN.setGravity(17);
        this.KN.setSingleLine(true);
        this.KN.setTextColor(Color.parseColor("#38ADFF"));
        this.KN.setTextSize(16.0f);
        this.KN.setLayoutParams(layoutParams9);
        isu.addView(qlQ);
        qlQ.addView(this.zJ);
        qlQ.addView(this.tU);
        qlQ.addView(this.LbE);
        qlQ.addView(view);
        qlQ.addView(qlQ2);
        qlQ2.addView(this.QlQ);
        qlQ2.addView(this.ISU);
        qlQ2.addView(this.KN);
        return isu;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public tU tU(String str) {
        this.jOT = str;
        return this;
    }

    private int Ry(float f10) {
        return uV.zJ(getContext(), f10);
    }

    public tU Ry(Ry ry) {
        this.Ry = ry;
        return this;
    }

    public tU Ry(String str) {
        this.QM = str;
        return this;
    }
}
