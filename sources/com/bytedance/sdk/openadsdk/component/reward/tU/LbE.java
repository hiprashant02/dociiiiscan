package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.widget.jOT;
import com.bytedance.sdk.openadsdk.utils.AC;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class LbE extends tU {
    public LbE(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
    }

    private static ImageView LbE(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        lbE.setScaleType(ImageView.ScaleType.FIT_XY);
        lbE.setImageResource(vv.LbE(context, "tt_up_slide"));
        lbE.setId(fzd.pIU);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(uV.zJ(context, 18.0f), uV.zJ(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = uV.zJ(context, 45.0f);
        lbE.setLayoutParams(layoutParams);
        return lbE;
    }

    public static boolean Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        return FtF.tU(vvVar) || FtF.LbE(vvVar) || FtF.QlQ(vvVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void tU(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(1);
        frameLayout.addView(qlQ, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar.setId(fzd.MSB);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        qlQ.addView(zJVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar2.setId(fzd.BOt);
        zJVar.addView(zJVar2, new FrameLayout.LayoutParams(-1, -1));
        zJVar2.addView(tU.Ry(context));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar3.setId(fzd.ACI);
        zJVar3.setVisibility(8);
        zJVar3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        zJVar2.addView(zJVar3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        lbE.setId(fzd.vv);
        lbE.setScaleType(ImageView.ScaleType.FIT_CENTER);
        zJVar3.addView(lbE, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.LbE.tU(zJVar);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar4 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar4.setId(fzd.f10982ri);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        qlQ.addView(zJVar4, layoutParams3);
        zJVar4.addView(tU(context));
        LinearLayout zJ = zJ(context);
        zJ.setBackgroundColor(Color.parseColor("#70161823"));
        zJVar4.addView(zJ);
        zJ.addView(LbE(context));
        com.bytedance.sdk.openadsdk.component.reward.view.LbE.Ry(zJVar4);
    }

    private static LinearLayout zJ(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setId(fzd.f10978kp);
        qlQ.setOrientation(1);
        qlQ.setVisibility(8);
        qlQ.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return qlQ;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean KN() {
        if (FtF.tU(this.Ry.tU)) {
            return true;
        }
        if (!FtF.LbE(this.Ry.tU) && !FtF.QlQ(this.Ry.tU)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean QlQ() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public RFEndCardBackUpLayout jC() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void yN() {
        com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt;
        FtF ftF;
        if (FtF.tU(this.Ry.tU) && (bOt = this.Ry.NpP) != null && (ftF = bOt.f10836kj) != null) {
            if (ftF.LbE()) {
                this.Ry.NpP.tU(0);
                this.Ry.pjf.set(true);
            } else {
                this.Ry.FtF.set(true);
                Ry(true, false, true, 80);
            }
        }
        if (FtF.LbE(this.Ry.tU) || FtF.QlQ(this.Ry.tU)) {
            Ry(true, false, true, 70);
        }
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        if (FtF.tU(vvVar)) {
            tU(frameLayout);
        } else if (!FtF.LbE(vvVar) && !FtF.QlQ(vvVar)) {
            tU.Ry(frameLayout, ry);
        } else {
            zJ(frameLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zJ(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar.setId(fzd.f10982ri);
        frameLayout.addView(zJVar, new FrameLayout.LayoutParams(-1, -1));
        zJVar.addView(tU(context));
        LinearLayout zJ = zJ(context);
        zJ.setBackgroundColor(Color.parseColor("#99161823"));
        zJVar.addView(zJ);
        zJ.addView(LbE(context));
        com.bytedance.sdk.openadsdk.component.reward.view.LbE.Ry(zJVar);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar2.setId(fzd.MSB);
        frameLayout.addView(zJVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar3.setId(fzd.BOt);
        zJVar2.addView(zJVar3, new FrameLayout.LayoutParams(-1, -1));
        zJVar3.addView(tU.Ry(context));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar4 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar4.setId(fzd.ACI);
        zJVar4.setVisibility(8);
        zJVar4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        zJVar3.addView(zJVar4, layoutParams);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        lbE.setId(fzd.vv);
        lbE.setScaleType(ImageView.ScaleType.FIT_CENTER);
        zJVar4.addView(lbE, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.LbE.tU(zJVar2);
        View jot = new jOT(context);
        jot.setId(fzd.xD);
        jot.setClickable(true);
        jot.setFocusable(true);
        frameLayout.addView(jot, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(com.bytedance.sdk.openadsdk.component.reward.view.ISU isu) {
        Ry(this.tU, isu, this.Ry);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry;
        AC ac2;
        if (!FtF.LbE(this.Ry.tU) || (ac2 = (ry = this.Ry).jM) == null) {
            return;
        }
        ac2.Ry(ry.tU.BOt().tU() * 1000);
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
