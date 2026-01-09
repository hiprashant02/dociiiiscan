package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class jC extends LbE {
    public jC(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ((ViewGroup) this.zJ.getParent()).setClipChildren(false);
        ((ViewGroup) this.zJ.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.zJ.getParent().getParent().getParent()).setClipChildren(false);
        this.zJ.setTag(2097610712, this.tU.jC());
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        return arrayList;
    }
}
