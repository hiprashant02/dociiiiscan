package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.component.reward.Ry.ACI;
import com.bytedance.sdk.openadsdk.component.reward.Ry.FtF;
import com.bytedance.sdk.openadsdk.component.reward.Ry.fzd;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
/* loaded from: classes.dex */
public class Ry {
    protected qv BOt;
    protected final ACI ISU;
    protected final com.bytedance.sdk.openadsdk.component.reward.view.BOt KN;
    protected int LbE;
    protected com.bytedance.sdk.openadsdk.core.yN.LbE.tU QM;
    protected final FtF QlQ;
    protected com.bytedance.sdk.openadsdk.component.reward.Ry.Ry Ry;
    protected final fzd jC;
    protected vv tU;
    protected int zJ;

    public Ry(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.Ry = ry;
        this.tU = ry.tU;
        this.zJ = ry.f10829rn;
        this.LbE = ry.fEc;
        this.QlQ = ry.pIU;
        this.KN = ry.NpP;
        this.ISU = ry.f10827qi;
        this.jC = ry.xD;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar, qv qvVar) {
        this.QM = tUVar;
        this.BOt = qvVar;
    }

    public boolean tU() {
        if (com.bytedance.sdk.openadsdk.core.model.FtF.tU(this.Ry.tU) && this.Ry.vv.get()) {
            FrameLayout KN = this.Ry.NpP.KN();
            KN.setVisibility(4);
            KN.setVisibility(0);
            return false;
        } else if (this.Ry.BOt.get() || this.Ry.jOT.get() || pIU.ACI(this.Ry.tU)) {
            return false;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zJ() {
        if (pIU.tU(this.Ry.tU) && DeviceUtils.ISU() == 0) {
            this.Ry.HVo = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        ry.xD.tU(ry.HVo);
    }

    public boolean Ry() {
        return this.Ry.tU.OT() || this.Ry.tU.wJ() == 15 || this.Ry.tU.wJ() == 5 || this.Ry.tU.wJ() == 50;
    }

    public void Ry(boolean z10) {
        if (this.Ry.BOt.get()) {
            return;
        }
        vv vvVar = this.tU;
        if (vvVar != null && vvVar.eB()) {
            this.jC.zJ(false);
            this.jC.Ry(true);
            this.Ry.NpP.tU(8);
            this.Ry.NpP.zJ(8);
            return;
        }
        if (!z10) {
            this.jC.zJ(false);
            this.jC.Ry(false);
            this.jC.LbE(false);
            this.Ry.NpP.QlQ(8);
        } else {
            this.jC.Ry(this.Ry.tU.GzA());
            if (pIU.ACI(this.Ry.tU) || Ry()) {
                this.jC.zJ(true);
            }
            if (!Ry() && (!(this instanceof jC) || !this.Ry.tU.tU())) {
                this.jC.KN();
                this.Ry.NpP.QlQ(0);
            } else {
                this.jC.LbE(true);
            }
        }
        if (z10) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.pNK != com.bytedance.sdk.openadsdk.component.reward.view.tU.Ry) {
                ry.NpP.tU(8);
                this.Ry.NpP.zJ(8);
                return;
            }
            ry.NpP.tU(0);
            this.Ry.NpP.zJ(0);
            return;
        }
        this.Ry.NpP.tU(4);
        this.Ry.NpP.zJ(8);
    }
}
