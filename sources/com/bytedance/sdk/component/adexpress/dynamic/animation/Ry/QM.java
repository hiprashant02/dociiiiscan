package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class QM extends LbE {
    public QM(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "rotation", 0.0f, 360.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        return arrayList;
    }
}
