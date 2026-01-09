package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class bi extends KN implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    private boolean Ry;

    public bi(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        if (dynamicRootView.getRenderRequest() != null) {
            this.Ry = dynamicRootView.getRenderRequest().yN();
        }
        this.ISU = this.jC;
        ImageView imageView = new ImageView(context);
        this.f10720kj = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f10720kj, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().Gn()) {
            this.f10720kj.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        Drawable zJ;
        super.QM();
        ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable Ry = com.bytedance.sdk.component.adexpress.LbE.zJ.Ry(getContext(), this.AC);
        if (Ry != null) {
            ((ImageView) this.f10720kj).setBackground(Ry);
        }
        if (this.Ry) {
            zJ = com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_close_btn");
        } else {
            zJ = com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_skip_btn");
            if (zJ != null) {
                zJ.setAutoMirrored(true);
            }
        }
        if (zJ != null) {
            ((ImageView) this.f10720kj).setImageDrawable(zJ);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ
    public void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        int i11 = 0;
        if (!z10 && !z11) {
            i11 = 8;
        }
        setVisibility(i11);
    }
}
