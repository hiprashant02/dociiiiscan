package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
/* loaded from: classes.dex */
public class BOt extends tU {
    public BOt(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void FtF() {
        if (pIU.jC(this.tU) && this.Ry.f10827qi.MC() && !this.Ry.f10827qi.cD()) {
            ACI();
        }
        if (pIU.ISU(this.Ry.tU)) {
            if (DeviceUtils.ISU() == 0) {
                this.Ry.HVo = true;
            }
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.HVo) {
                ry.xD.tU(true);
                this.Ry.kV.Ry(true);
            }
        }
        this.Ry.jM.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean KN() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean QlQ() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void eJ() {
        super.eJ();
        if (pIU.ACI(this.Ry.tU)) {
            this.BOt.removeMessages(600);
            this.Ry.Gn.zJ("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void ri() {
        super.ri();
        if (pIU.ACI(this.Ry.tU)) {
            this.BOt.removeMessages(600);
            this.Ry.Gn.zJ("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void vv() {
        if (this.Ry.Gn.jC(com.bytedance.sdk.openadsdk.component.reward.Ry.jC.zJ) && pIU.ACI(this.Ry.tU)) {
            this.Ry.Gn.zJ("return_foreground");
            com.bytedance.sdk.openadsdk.core.widget.tU tUVar = this.yN;
            if ((tUVar == null || !tUVar.isShowing()) && this.Ry.Gn.tU() >= 0.0f) {
                this.Ry.Gn.QlQ(0);
            }
        }
    }

    public static boolean Ry(vv vvVar) {
        return pIU.ISU(vvVar) || pIU.ACI(vvVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void ISU() {
    }
}
