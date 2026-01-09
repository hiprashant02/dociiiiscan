package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class yN extends LbE {
    public yN(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        View view = this.zJ;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jOT)) {
            View view2 = (View) this.zJ.getParent();
            this.zJ = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.zJ.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        return arrayList;
    }
}
