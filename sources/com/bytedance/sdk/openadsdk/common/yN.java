package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
/* loaded from: classes.dex */
public class yN {
    private ACI ISU;
    private final String KN;
    private com.bytedance.sdk.component.QM.LbE LbE;
    private ImageView QlQ;
    private final vv Ry;
    private pjf jC;
    private RelativeLayout tU;
    private final Context zJ;

    public yN(Context context, vv vvVar, String str) {
        this.zJ = context;
        this.Ry = vvVar;
        this.KN = str;
        KN();
    }

    private void KN() {
        RelativeLayout Ry = Ry(this.zJ);
        this.tU = Ry;
        this.LbE = (com.bytedance.sdk.component.QM.LbE) Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Fyd);
        ACI aci = new ACI(this.zJ, (RelativeLayout) this.tU.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.OgT), this.Ry);
        this.ISU = aci;
        this.QlQ = aci.zJ();
        this.jC = new pjf(this.zJ, (LinearLayout) this.tU.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.akK), this.LbE, this.Ry, this.KN);
    }

    private static RelativeLayout Ry(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new QM(context));
        com.bytedance.sdk.component.QM.LbE lbE = new com.bytedance.sdk.component.QM.LbE(context);
        lbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.Fyd);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.fzd.OgT);
        relativeLayout.addView(lbE, layoutParams);
        jC jCVar = new jC(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(jCVar.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(jCVar, layoutParams2);
        return relativeLayout;
    }

    public com.bytedance.sdk.component.QM.LbE LbE() {
        return this.LbE;
    }

    public View QlQ() {
        return this.tU;
    }

    public void tU() {
        ACI aci = this.ISU;
        if (aci != null) {
            aci.tU();
        }
        pjf pjfVar = this.jC;
        if (pjfVar != null) {
            pjfVar.tU();
        }
    }

    public ImageView zJ() {
        return this.QlQ;
    }

    public void Ry() {
        ACI aci = this.ISU;
        if (aci != null) {
            aci.Ry();
        }
        pjf pjfVar = this.jC;
        if (pjfVar != null) {
            pjfVar.Ry();
        }
    }

    public void Ry(WebView webView, int i10, KN.Ry ry) {
        ACI aci = this.ISU;
        if (aci != null) {
            aci.Ry(i10);
        }
        pjf pjfVar = this.jC;
        if (pjfVar != null) {
            pjfVar.Ry(webView, ry);
        }
    }
}
