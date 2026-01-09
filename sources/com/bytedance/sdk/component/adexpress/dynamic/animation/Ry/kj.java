package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class kj extends LbE {
    public kj(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        float f10;
        float Ry = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.tU.KN());
        float Ry2 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.tU.ISU());
        float f11 = 0.0f;
        if ("reverse".equals(this.tU.pjf())) {
            f10 = Ry2;
            Ry2 = 0.0f;
            f11 = Ry;
            Ry = 0.0f;
        } else {
            f10 = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.LbE.tU.Ry(this.zJ.getContext())) {
            Ry = -Ry;
            f11 = -f11;
        }
        this.zJ.setTranslationX(Ry);
        this.zJ.setTranslationY(Ry2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationX", Ry, f11).setDuration((int) (this.tU.BOt() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.zJ, "translationY", Ry2, f10).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        arrayList.add(Ry(duration2));
        return arrayList;
    }
}
