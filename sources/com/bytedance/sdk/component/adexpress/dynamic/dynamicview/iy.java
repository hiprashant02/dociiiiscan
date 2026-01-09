package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class iy extends KN implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    private boolean Ry;

    public iy(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.ISU = this.jC;
        ImageView imageView = new ImageView(context);
        this.f10720kj = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f10720kj, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().Gn()) {
                this.f10720kj.setVisibility(8);
                setVisibility(8);
            }
            this.Ry = dynamicRootView.getRenderRequest().yN();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        Drawable zJ;
        super.QM();
        View view = this.f10720kj;
        if (view != null) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable Ry = com.bytedance.sdk.component.adexpress.LbE.zJ.Ry(getContext(), this.AC);
            if (Ry != null) {
                ((ImageView) this.f10720kj).setBackground(Ry);
            }
            if (this.Ry) {
                zJ = com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_close_btn");
            } else {
                zJ = com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_skip_btn");
            }
            if (zJ != null) {
                zJ.setAutoMirrored(true);
                ((ImageView) this.f10720kj).setImageDrawable(zJ);
            }
            int Ry2 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.tU());
            this.f10720kj.setPadding(Ry2, Ry2, Ry2, Ry2);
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
