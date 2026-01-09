package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class FtF extends KN {
    private TextView Ry;
    private TextView eJ;

    /* renamed from: kp  reason: collision with root package name */
    private TextView f10714kp;
    private LinearLayout pIU;

    /* renamed from: ri  reason: collision with root package name */
    private TextView f10715ri;
    private TextView tU;

    public FtF(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.Ry = new TextView(this.jOT);
        this.tU = new TextView(this.jOT);
        this.f10715ri = new TextView(this.jOT);
        this.pIU = new LinearLayout(this.jOT);
        this.eJ = new TextView(this.jOT);
        this.f10714kp = new TextView(this.jOT);
        this.Ry.setTag(9);
        this.tU.setTag(10);
        this.f10715ri.setTag(12);
        this.pIU.addView(this.f10715ri);
        this.pIU.addView(this.f10714kp);
        this.pIU.addView(this.tU);
        this.pIU.addView(this.eJ);
        this.pIU.addView(this.Ry);
        addView(this.pIU, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    protected boolean LbE() {
        this.Ry.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.Ry.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.tU.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.tU.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.f10715ri.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f10715ri.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        this.f10715ri.setText("Function");
        this.tU.setText("Permission list");
        this.eJ.setText(" | ");
        this.f10714kp.setText(" | ");
        this.Ry.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu = this.AC;
        if (isu != null) {
            this.f10715ri.setTextColor(isu.ISU());
            this.f10715ri.setTextSize(this.AC.QlQ());
            this.tU.setTextColor(this.AC.ISU());
            this.tU.setTextSize(this.AC.QlQ());
            this.eJ.setTextColor(this.AC.ISU());
            this.f10714kp.setTextColor(this.AC.ISU());
            this.Ry.setTextColor(this.AC.ISU());
            this.Ry.setTextSize(this.AC.QlQ());
            return false;
        }
        this.f10715ri.setTextColor(-1);
        this.f10715ri.setTextSize(12.0f);
        this.tU.setTextColor(-1);
        this.tU.setTextSize(12.0f);
        this.eJ.setTextColor(-1);
        this.f10714kp.setTextColor(-1);
        this.Ry.setTextColor(-1);
        this.Ry.setTextSize(12.0f);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.ISU, this.jC);
    }
}
