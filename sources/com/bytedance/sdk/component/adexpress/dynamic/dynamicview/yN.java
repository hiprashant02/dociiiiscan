package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
/* loaded from: classes.dex */
public class yN extends KN {
    public yN(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        TextView textView = new TextView(context);
        this.f10720kj = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f10720kj, getWidgetLayoutParams());
    }

    private boolean Ry() {
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            return false;
        }
        if ((TextUtils.isEmpty(this.AC.tU) || !this.AC.tU.contains("adx:")) && !com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.tU()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        this.f10720kj.setTextAlignment(this.AC.jC());
        ((TextView) this.f10720kj).setTextColor(this.AC.ISU());
        ((TextView) this.f10720kj).setTextSize(this.AC.QlQ());
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            ((TextView) this.f10720kj).setIncludeFontPadding(false);
            ((TextView) this.f10720kj).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.jC) - this.AC.tU()) - this.AC.Ry()) - 0.5f, this.AC.QlQ()));
            ((TextView) this.f10720kj).setText(com.bytedance.sdk.component.utils.vv.Ry(getContext(), "tt_logo_en"));
            return true;
        } else if (Ry()) {
            if (com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.tU()) {
                ((TextView) this.f10720kj).setText(com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.Ry());
                return true;
            }
            ((TextView) this.f10720kj).setText(com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.Ry(this.AC.tU));
            return true;
        } else {
            ((TextView) this.f10720kj).setText(com.bytedance.sdk.component.utils.vv.tU(getContext(), "tt_logo_cn"));
            return true;
        }
    }
}
