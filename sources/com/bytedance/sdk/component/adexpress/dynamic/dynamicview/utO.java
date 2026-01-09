package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class utO extends ISU implements com.bytedance.sdk.component.adexpress.dynamic.zJ {
    private boolean Ry;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10729ri;
    private boolean tU;

    public utO(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(jCVar.BOt().tU())) {
            dynamicRootView.setTimedown(this.jC);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public void KN() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.yN.BOt().tU()) && !TextUtils.equals("skip-with-time-countdown", this.yN.BOt().tU())) {
            super.KN();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ISU, this.jC);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            layoutParams.leftMargin = this.QM;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ISU, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        if (com.bytedance.sdk.component.adexpress.LbE.ISU.tU(this.fzd.getRenderRequest().LbE())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.yN.BOt().tU())) {
            ((TextView) this.f10720kj).setText(String.valueOf((int) Double.parseDouble(this.AC.BOt())));
            return true;
        }
        ((TextView) this.f10720kj).setText(((int) Double.parseDouble(this.AC.BOt())) + "s");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ
    public void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        String str = "";
        if (!z11 && !this.f10729ri) {
            try {
                if (Integer.parseInt((String) charSequence) <= 0) {
                    setVisibility(8);
                    return;
                }
            } catch (Exception unused) {
            }
            setVisibility(0);
            if (!z10 && this.fzd.getRenderRequest().Ry() && com.bytedance.sdk.component.adexpress.LbE.ISU.tU(this.fzd.getRenderRequest().LbE())) {
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    ((TextView) this.f10720kj).setText(i10 + "s");
                } else {
                    ((TextView) this.f10720kj).setText(String.format(com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_reward_full_skip"), Integer.valueOf(i10)));
                }
                this.Ry = true;
                return;
            } else if (com.bytedance.sdk.component.adexpress.LbE.tU() && !"open_ad".equals(this.fzd.getRenderRequest().LbE()) && this.fzd.getRenderRequest().Ry()) {
                this.f10729ri = true;
                setVisibility(8);
                return;
            } else if ("timedown".equals(this.yN.BOt().tU())) {
                ((TextView) this.f10720kj).setText(charSequence);
                return;
            } else {
                ((TextView) this.f10720kj).setText(((Object) charSequence) + "s");
                this.tU = true;
                if (this.Ry) {
                    CharSequence text = ((TextView) this.f10720kj).getText();
                    if (text != null) {
                        str = text.toString();
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.tU(str, this.AC.QlQ(), true)[0] + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.AC.zJ() + this.AC.LbE())), this.jC);
                    layoutParams.gravity = 8388629;
                    this.f10720kj.setLayoutParams(layoutParams);
                    this.Ry = false;
                    requestLayout();
                    return;
                }
                return;
            }
        }
        ((TextView) this.f10720kj).setText("");
        setVisibility(8);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (TextUtils.isEmpty(((TextView) this.f10720kj).getText())) {
            setMeasuredDimension(0, this.jC);
        }
    }
}
