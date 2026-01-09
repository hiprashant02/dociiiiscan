package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class kj extends KN {
    String Ry;
    com.bytedance.sdk.component.adexpress.dynamic.LbE.jC tU;

    public kj(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, String str) {
        super(context, dynamicRootView, jCVar);
        this.Ry = str;
        this.tU = jCVar;
        com.bytedance.sdk.component.adexpress.KN.BOt lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.KN.BOt getLottieView() {
        String str;
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.yN;
        if (jCVar == null || jCVar.BOt() == null || this.jOT == null || TextUtils.isEmpty(this.Ry)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ = this.yN.BOt().QlQ();
        if (QlQ != null) {
            str = QlQ.sI();
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.KN.BOt bOt = new com.bytedance.sdk.component.adexpress.KN.BOt(this.jOT);
        bOt.setImageLottieTosPath(this.Ry + "static/lotties/" + str + ".json");
        bOt.jC();
        return bOt;
    }
}
