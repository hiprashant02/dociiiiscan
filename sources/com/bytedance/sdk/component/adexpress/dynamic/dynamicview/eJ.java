package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class eJ extends ISU implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    private int[] Ry;

    /* renamed from: ri  reason: collision with root package name */
    private int f10724ri;
    private int tU;

    public eJ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public void KN() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ISU, this.jC);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ISU, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        ((TextView) this.f10720kj).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ
    public void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        String Ry = com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_reward_screen_skip_tx");
        if (i10 == 0) {
            this.f10720kj.setVisibility(0);
            ((TextView) this.f10720kj).setText("| ".concat(String.valueOf(Ry)));
            this.f10720kj.measure(-2, -2);
            this.Ry = new int[]{this.f10720kj.getMeasuredWidth() + 1, this.f10720kj.getMeasuredHeight()};
            View view = this.f10720kj;
            int[] iArr = this.Ry;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.f10720kj).setGravity(17);
            ((TextView) this.f10720kj).setIncludeFontPadding(false);
            Ry();
            this.f10720kj.setPadding(this.AC.zJ(), this.tU, this.AC.LbE(), this.f10724ri);
        }
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (TextUtils.isEmpty(((TextView) this.f10720kj).getText())) {
            setMeasuredDimension(0, this.jC);
        } else {
            setMeasuredDimension(this.ISU, this.jC);
        }
    }

    private void Ry() {
        this.tU = ((this.jC - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.QlQ()))) / 2) - this.AC.Ry();
        this.f10724ri = 0;
    }
}
