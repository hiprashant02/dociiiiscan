package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class pjf extends LbE {
    public pjf(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), 20.0f), 0.0f, -com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), 20.0f), 0.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        return arrayList;
    }
}
