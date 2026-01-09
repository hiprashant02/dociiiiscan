package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.Ry.FtF;
import com.bytedance.sdk.openadsdk.component.reward.Ry.vv;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class KN {
    private vv LbE;
    private boolean QlQ;
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry Ry;
    private RFEndCardBackUpLayout tU;
    private boolean zJ;

    public KN(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.Ry = ry;
    }

    public boolean KN() {
        return this.QlQ;
    }

    public void LbE() {
        vv vvVar = this.LbE;
        if (vvVar != null) {
            vvVar.tU();
        }
    }

    public boolean QlQ() {
        vv vvVar = this.LbE;
        if (vvVar != null) {
            return vvVar.zJ();
        }
        return false;
    }

    public void Ry() {
        if (this.zJ) {
            return;
        }
        this.zJ = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.Ry.MC.findViewById(fzd.CD);
        this.tU = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.Ry);
        }
        if (this.Ry.tU.OT()) {
            this.LbE = new vv(this.Ry);
        }
    }

    public void tU() {
        this.QlQ = true;
        uV.Ry((View) this.tU, 0);
    }

    public void zJ() {
        vv vvVar = this.LbE;
        if (vvVar != null) {
            vvVar.Ry();
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.tU;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        uV.Ry(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.KN.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        vv vvVar = this.LbE;
        if (vvVar != null) {
            vvVar.Ry(qlQ);
        }
    }

    public boolean Ry(FtF ftF) {
        this.QlQ = true;
        vv vvVar = this.LbE;
        if (vvVar != null && vvVar.Ry(ftF)) {
            uV.Ry((View) this.tU, 0);
            return true;
        }
        return false;
    }

    public void Ry(int i10) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.tU;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i10);
    }
}
