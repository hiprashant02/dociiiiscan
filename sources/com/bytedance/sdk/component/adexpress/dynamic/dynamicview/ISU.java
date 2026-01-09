package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class ISU extends KN {
    public ISU(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.Ry ry = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.Ry(context);
        this.f10720kj = ry;
        ry.setTag(Integer.valueOf(getClickArea()));
        addView(this.f10720kj, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        if (TextUtils.equals("download-progress-button", this.yN.BOt().tU()) && TextUtils.isEmpty(this.AC.BOt())) {
            this.f10720kj.setVisibility(4);
            return true;
        }
        this.f10720kj.setTextAlignment(this.AC.jC());
        ((TextView) this.f10720kj).setText(this.AC.BOt());
        ((TextView) this.f10720kj).setTextColor(this.AC.ISU());
        ((TextView) this.f10720kj).setTextSize(this.AC.QlQ());
        ((TextView) this.f10720kj).setGravity(17);
        ((TextView) this.f10720kj).setIncludeFontPadding(false);
        if ("fillButton".equals(this.yN.BOt().tU())) {
            this.f10720kj.setPadding(0, 0, 0, 0);
        } else {
            this.f10720kj.setPadding(this.AC.zJ(), this.AC.tU(), this.AC.LbE(), this.AC.Ry());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (com.bytedance.sdk.component.adexpress.LbE.tU() && "fillButton".equals(this.yN.BOt().tU())) {
            ((TextView) this.f10720kj).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.f10720kj).setMaxLines(1);
            FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
            widgetLayoutParams.width -= this.AC.ACI() * 2;
            widgetLayoutParams.height -= this.AC.ACI() * 2;
            widgetLayoutParams.topMargin += this.AC.ACI();
            int ACI = widgetLayoutParams.leftMargin + this.AC.ACI();
            widgetLayoutParams.leftMargin = ACI;
            widgetLayoutParams.setMarginStart(ACI);
            widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
            return widgetLayoutParams;
        }
        return super.getWidgetLayoutParams();
    }
}
