package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class ri extends ISU implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    public ri(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public void KN() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ISU, this.jC);
        int i10 = this.QM;
        layoutParams.leftMargin = i10;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i10);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ
    public void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        if (i10 == 0) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
        } else {
            String Ry = com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_reward_full_skip_count_down");
            ((TextView) this.f10720kj).setText(" | " + String.format(Ry, Integer.valueOf(i10)));
        }
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ISU, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (TextUtils.isEmpty(((TextView) this.f10720kj).getText())) {
            setMeasuredDimension(0, this.jC);
        }
    }
}
