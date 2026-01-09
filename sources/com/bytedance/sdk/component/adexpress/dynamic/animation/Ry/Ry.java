package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Ry extends LbE {
    public Ry(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        float ACI = this.tU.ACI() / 100.0f;
        float vv = this.tU.vv() / 100.0f;
        if ("reverse".equals(this.tU.pjf()) && this.tU.fzd() <= 0.0d) {
            vv = ACI;
            ACI = vv;
        }
        this.zJ.setAlpha(ACI);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "alpha", ACI, vv).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        return arrayList;
    }
}
