package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class QM extends KN {
    public QM(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            this.f10720kj = new ImageView(context);
        } else {
            this.f10720kj = new com.bytedance.sdk.component.adexpress.KN.QM(context);
        }
        this.f10720kj.setTag(3);
        addView(this.f10720kj, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f10720kj);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            Drawable Ry = com.bytedance.sdk.component.adexpress.LbE.zJ.Ry(getContext(), this.AC);
            if (Ry != null) {
                this.f10720kj.setBackground(Ry);
            }
            int LbE = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_close_btn");
            if (LbE > 0) {
                ((ImageView) this.f10720kj).setImageResource(LbE);
            }
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int Ry2 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.FtF());
        View view = this.f10720kj;
        if (view instanceof com.bytedance.sdk.component.adexpress.KN.QM) {
            ((com.bytedance.sdk.component.adexpress.KN.QM) view).setRadius((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.kj()));
            ((com.bytedance.sdk.component.adexpress.KN.QM) this.f10720kj).setStrokeWidth(Ry2);
            ((com.bytedance.sdk.component.adexpress.KN.QM) this.f10720kj).setStrokeColor(this.AC.pjf());
            ((com.bytedance.sdk.component.adexpress.KN.QM) this.f10720kj).setBgColor(this.AC.bi());
            ((com.bytedance.sdk.component.adexpress.KN.QM) this.f10720kj).setDislikeColor(this.AC.ISU());
            ((com.bytedance.sdk.component.adexpress.KN.QM) this.f10720kj).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, 1.0f));
        }
        return true;
    }
}
