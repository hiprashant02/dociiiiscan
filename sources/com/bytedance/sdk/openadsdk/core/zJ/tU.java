package com.bytedance.sdk.openadsdk.core.zJ;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jC.ACI;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class tU extends zJ {
    public tU(Context context, vv vvVar, AdSlot adSlot) {
        super(context, vvVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.zJ.zJ
    protected void Ry() {
        ACI aci = new ACI(this.Ry, this.zJ, this.LbE, this.KN);
        this.tU = aci;
        addView(aci, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.QlQ;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.tU.Ry getVideoModel() {
        com.bytedance.sdk.openadsdk.core.jC.vv vvVar = this.tU;
        if (vvVar != null) {
            return ((ACI) vvVar).getVideoModel();
        }
        return null;
    }
}
