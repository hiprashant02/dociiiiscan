package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ISU extends LbE {
    public ISU(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        this.zJ.setTag(2097610709, Integer.valueOf(this.tU.zJ()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        return arrayList;
    }
}
