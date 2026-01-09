package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class pjf extends KN implements com.bytedance.sdk.component.adexpress.dynamic.tU {
    public pjf(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        ImageView imageView = new ImageView(context);
        this.f10720kj = imageView;
        imageView.setTag(5);
        addView(this.f10720kj, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().Gn()) {
            this.f10720kj.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.fzd.mIsMute);
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            Drawable Ry = com.bytedance.sdk.component.adexpress.LbE.zJ.Ry(getContext(), this.AC);
            if (Ry != null) {
                ((ImageView) this.f10720kj).setBackground(Ry);
            }
        } else {
            ((ImageView) this.f10720kj).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.LbE.QM.Ry(0, Integer.valueOf(this.AC.bi()), new int[]{this.jC / 2}, null, null, null));
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public boolean QlQ() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.tU
    public void setSoundMute(boolean z10) {
        int LbE;
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            if (z10) {
                LbE = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_reward_full_mute");
            } else {
                LbE = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_reward_full_unmute");
            }
        } else if (z10) {
            LbE = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_mute");
        } else {
            LbE = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_unmute");
        }
        ((ImageView) this.f10720kj).setImageResource(LbE);
        if (((ImageView) this.f10720kj).getDrawable() != null) {
            ((ImageView) this.f10720kj).getDrawable().setAutoMirrored(true);
        }
    }
}
