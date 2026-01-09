package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class zJ extends tU {
    public zJ(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
    }

    private void tU(com.bytedance.sdk.openadsdk.component.reward.view.ISU isu) {
        if (isu == null) {
            return;
        }
        Context context = isu.getContext();
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(1);
        isu.addView(qlQ, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar.setId(fzd.MSB);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 100.0f;
        qlQ.addView(zJVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar2.setId(fzd.BOt);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        zJVar.addView(zJVar2, layoutParams2);
        zJVar2.addView(tU.Ry(context));
        if (this.tU.wJ() != 3 && this.tU.wJ() != 5) {
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
            lbE.setId(fzd.KMP);
            lbE.setVisibility(8);
            lbE.setBackground(com.bytedance.sdk.openadsdk.core.widget.LbE.Ry());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(uV.zJ(context, 28.0f), uV.zJ(context, 28.0f));
            layoutParams3.gravity = 8388693;
            layoutParams3.rightMargin = uV.zJ(context, 20.0f);
            layoutParams3.bottomMargin = uV.zJ(context, 10.0f);
            zJVar.addView(lbE, layoutParams3);
        }
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar3.setId(fzd.f10982ri);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 0.0f;
        qlQ.addView(zJVar3, layoutParams4);
        zJVar3.addView(tU(context));
        com.bytedance.sdk.openadsdk.component.reward.view.LbE.Ry(zJVar3);
        com.bytedance.sdk.openadsdk.component.reward.view.LbE.tU(zJVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean KN() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean QlQ() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(FrameLayout frameLayout) {
    }

    public static boolean Ry(vv vvVar) {
        FtF.zJ(vvVar);
        return FtF.zJ(vvVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(com.bytedance.sdk.openadsdk.component.reward.view.ISU isu) {
        tU(isu);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void ISU() {
    }

    private static com.bytedance.sdk.component.QM.LbE tU(Context context) {
        com.bytedance.sdk.component.QM.LbE lbE = new com.bytedance.sdk.component.QM.LbE(context, true);
        lbE.setId(fzd.eJ);
        lbE.setLayerType(2, null);
        lbE.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return lbE;
    }
}
