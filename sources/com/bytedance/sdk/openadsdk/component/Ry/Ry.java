package com.bytedance.sdk.openadsdk.component.Ry;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.tU.Ry {
    private final com.bytedance.sdk.openadsdk.component.jC.Ry Ry;

    public Ry(Context context, vv vvVar, String str, int i10, com.bytedance.sdk.openadsdk.component.jC.Ry ry) {
        super(context, vvVar, str, i10);
        this.Ry = ry;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
        if (view.getTag() == "open_ad_click_button_tag") {
            Ry("click_bar");
        } else {
            Ry("click_material");
        }
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.Ry.tU()));
        Ry(hashMap);
        super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
        QlQ.Ry(((com.bytedance.sdk.openadsdk.core.tU.tU) this).KN, 9);
    }
}
