package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class pjf extends Ry {
    private FrameLayout Ry;
    private FrameLayout fzd;
    private vv yN;

    public pjf(Context context) {
        super(context);
        this.tU = context;
    }

    private void tU() {
        this.ISU = uV.zJ(this.tU, this.yN.getExpectExpressWidth());
        this.jC = uV.zJ(this.tU, this.yN.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.ISU, this.jC);
        }
        layoutParams.width = this.ISU;
        layoutParams.height = this.jC;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.zJ.kV();
        zJ();
    }

    private void zJ() {
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(this.tU);
        this.Ry = zJVar;
        addView(zJVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(this.tU);
        this.fzd = zJVar2;
        this.Ry.addView(zJVar2, new FrameLayout.LayoutParams(-1, -1));
        this.fzd.removeAllViews();
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, vv vvVar2, ViewGroup viewGroup) {
        if (vvVar == null) {
            return;
        }
        setBackgroundColor(-1);
        this.zJ = vvVar;
        this.yN = vvVar2;
        if (vvVar.mKs() == 7) {
            this.KN = "rewarded_video";
        } else {
            this.KN = "fullscreen_interstitial_ad";
        }
        tU();
        if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(vvVar)) {
            this.yN.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            this.yN.addView(this, new ViewGroup.LayoutParams(-2, -2));
        }
        int i10 = com.bytedance.sdk.openadsdk.utils.fzd.UDz;
        View findViewById = viewGroup.findViewById(i10);
        if (findViewById != null) {
            Object tag = findViewById.getTag(i10);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(str, findViewById);
            }
        }
    }

    public View getBackupContainerBackgroundView() {
        return this.Ry;
    }

    public FrameLayout getVideoContainer() {
        return this.fzd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
    protected void Ry(View view, int i10, com.bytedance.sdk.openadsdk.core.model.fzd fzdVar) {
        vv vvVar = this.yN;
        if (vvVar != null) {
            vvVar.Ry(view, i10, fzdVar);
        }
    }
}
