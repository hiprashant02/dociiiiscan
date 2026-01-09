package com.bytedance.sdk.openadsdk.core.zJ;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class KN extends LbE {
    public KN(Context context, vv vvVar, AdSlot adSlot) {
        super(context, vvVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.zJ.LbE
    public void Ry(Context context, vv vvVar, AdSlot adSlot) {
        tU tUVar = new tU(context, vvVar, adSlot);
        this.Ry = tUVar;
        tUVar.addOnAttachStateChangeListener(this.KN);
    }

    public com.bytedance.sdk.openadsdk.multipro.tU.Ry zJ() {
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            return ((tU) zJVar).getVideoModel();
        }
        return null;
    }
}
