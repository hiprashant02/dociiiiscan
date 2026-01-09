package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class BOt extends KN {
    public BOt(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            ImageView imageView = new ImageView(context);
            this.f10720kj = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.ISU = this.jC;
        } else {
            this.f10720kj = new TextView(context);
        }
        this.f10720kj.setTag(3);
        addView(this.f10720kj, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f10720kj);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().jC() || !dynamicRootView.getRenderRequest().Gn()) {
                this.f10720kj.setVisibility(8);
                setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            Drawable Ry = com.bytedance.sdk.component.adexpress.LbE.zJ.Ry(getContext(), this.AC);
            if (Ry != null) {
                ((ImageView) this.f10720kj).setBackground(Ry);
            }
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int LbE = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_reward_full_feedback");
            if (LbE > 0) {
                ((ImageView) this.f10720kj).setImageResource(LbE);
            }
            return true;
        }
        ((TextView) this.f10720kj).setText(getText());
        this.f10720kj.setTextAlignment(this.AC.jC());
        ((TextView) this.f10720kj).setTextColor(this.AC.ISU());
        ((TextView) this.f10720kj).setTextSize(this.AC.QlQ());
        this.f10720kj.setBackground(getBackgroundDrawable());
        if (!this.AC.kp()) {
            ((TextView) this.f10720kj).setMaxLines(1);
            ((TextView) this.f10720kj).setGravity(17);
            ((TextView) this.f10720kj).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int pIU = this.AC.pIU();
            if (pIU > 0) {
                ((TextView) this.f10720kj).setLines(pIU);
                ((TextView) this.f10720kj).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.f10720kj.setPadding((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.tU()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.LbE()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.Ry()));
        ((TextView) this.f10720kj).setGravity(17);
        return true;
    }

    public String getText() {
        return com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_reward_feedback");
    }
}
