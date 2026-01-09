package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class jOT {
    private com.bytedance.sdk.openadsdk.core.widget.FtF LbE;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC QlQ;
    protected View Ry = QlQ();
    protected Context tU;
    private com.bytedance.sdk.openadsdk.core.widget.QM zJ;

    public jOT(Context context) {
        this.tU = context;
    }

    private View QlQ() {
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(this.tU);
        qlQ.setGravity(1);
        qlQ.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.widget.FtF ftF = new com.bytedance.sdk.openadsdk.core.widget.FtF(this.tU);
        this.LbE = ftF;
        ftF.setId(520093745);
        int zJ = uV.zJ(this.tU, 64.0f);
        qlQ.addView(this.LbE, new LinearLayout.LayoutParams(zJ, zJ));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(this.tU);
        this.QlQ = jCVar;
        jCVar.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(uV.zJ(this.tU, 219.0f), -2);
        layoutParams.topMargin = uV.zJ(this.tU, 16.0f);
        this.QlQ.setLayoutParams(layoutParams);
        this.QlQ.setEllipsize(TextUtils.TruncateAt.END);
        this.QlQ.setGravity(17);
        this.QlQ.setMaxWidth(uV.zJ(this.tU, 150.0f));
        this.QlQ.setMaxLines(2);
        this.QlQ.setTextColor(-1);
        this.QlQ.setTextSize(1, 16.0f);
        qlQ.addView(this.QlQ);
        this.zJ = new com.bytedance.sdk.openadsdk.core.widget.QM(this.tU);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(uV.zJ(this.tU, 219.0f), uV.zJ(this.tU, 6.0f));
        layoutParams2.topMargin = uV.zJ(this.tU, 32.0f);
        qlQ.addView(this.zJ, layoutParams2);
        return qlQ;
    }

    public void LbE() {
        this.Ry = null;
        this.tU = null;
    }

    public View Ry() {
        return this.Ry;
    }

    public com.bytedance.sdk.openadsdk.core.widget.FtF tU() {
        return this.LbE;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.jC zJ() {
        return this.QlQ;
    }

    public void Ry(int i10) {
        this.zJ.setProgress(i10);
    }
}
