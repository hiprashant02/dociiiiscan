package com.bytedance.sdk.openadsdk.Ry.tU.Ry;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.jC.ACI;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class tU extends zJ {
    public tU(Context context, vv vvVar, AdSlot adSlot) {
        super(context, vvVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ
    protected void Ry() {
        ACI aci = new ACI(((zJ) this).jC, this.tU, ((zJ) this).QM, this.jOT);
        this.BOt = aci;
        this.Ry.Ry(aci.getVideoController());
        zJ();
    }

    public com.bytedance.sdk.openadsdk.multipro.tU.Ry tU() {
        com.bytedance.sdk.openadsdk.core.jC.vv vvVar = this.BOt;
        if (vvVar != null) {
            return ((ACI) vvVar).getVideoModel();
        }
        return null;
    }
}
