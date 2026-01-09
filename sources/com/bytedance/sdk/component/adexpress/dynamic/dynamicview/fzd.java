package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class fzd extends KN {
    public fzd(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        ImageView imageView = new ImageView(context);
        this.f10720kj = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            this.jC = Math.max(dynamicRootView.getLogoUnionHeight(), this.jC);
        }
        addView(this.f10720kj, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        ((ImageView) this.f10720kj).setImageResource(com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_ad_logo"));
        ((ImageView) this.f10720kj).setColorFilter(this.AC.ISU(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
