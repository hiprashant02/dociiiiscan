package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class KN extends LbE {
    public KN(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        float f10 = this.zJ.getLayoutParams().width;
        this.zJ.setTranslationX(f10);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationX", f10, 0.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.zJ, "alpha", 0.0f, 1.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        arrayList.add(Ry(duration2));
        return arrayList;
    }
}
