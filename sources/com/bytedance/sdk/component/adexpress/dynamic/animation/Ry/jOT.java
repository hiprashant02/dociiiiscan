package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class jOT extends LbE {
    public jOT(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null && (viewGroup2 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ)) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
                if (viewGroup3 != null && (viewGroup3 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ)) {
                    viewGroup3.setClipChildren(false);
                    viewGroup3.setClipToPadding(false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        float f10;
        float jOT = (float) this.tU.jOT();
        float AC = (float) this.tU.AC();
        String pjf = this.tU.pjf();
        float f11 = 1.0f;
        if (!"reverse".equals(pjf) && !"alternate-reverse".equals(pjf)) {
            f10 = AC;
            AC = 1.0f;
            f11 = jOT;
            jOT = 1.0f;
        } else {
            f10 = 1.0f;
        }
        this.zJ.setTag(2097610710, this.tU.tU());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "scaleX", jOT, f11).setDuration((int) (this.tU.BOt() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.zJ, "scaleY", AC, f10).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        arrayList.add(Ry(duration2));
        return arrayList;
    }
}
