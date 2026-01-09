package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class qi extends KN implements com.bytedance.sdk.component.adexpress.dynamic.QlQ {
    TextView Ry;

    /* renamed from: ri  reason: collision with root package name */
    boolean f10728ri;
    FrameLayout tU;

    public qi(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.f10728ri = false;
        View view = new View(context);
        this.f10720kj = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.Ry = new TextView(context);
        this.tU = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.Ry.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.Ry.setBackground(gradientDrawable);
        this.Ry.setTextSize(10.0f);
        this.Ry.setGravity(17);
        this.Ry.setTextColor(-1);
        this.Ry.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            addView(this.tU, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.Ry);
        addView(this.f10720kj, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
            addView(this.tU, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.tU;
        dynamicRootView.setVideoListener(this);
    }

    private void zJ(View view) {
        if (view == this.Ry || view == ((KN) this).vv) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.KN)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i10 = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i10 < viewGroup.getChildCount()) {
                zJ(viewGroup.getChildAt(i10));
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        super.QM();
        double d10 = 0.0d;
        double d11 = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.yN; jCVar != null; jCVar = jCVar.AC()) {
            d11 = (d11 + jCVar.KN()) - jCVar.LbE();
            d10 = (d10 + jCVar.ISU()) - jCVar.QlQ();
        }
        try {
            float f10 = (float) d11;
            int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), f10);
            int Ry2 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), f10 + this.QlQ);
            if (com.bytedance.sdk.component.adexpress.LbE.tU.Ry(getContext())) {
                int dynamicWidth = ((ACI) this.fzd.getChildAt(0)).getDynamicWidth();
                int i10 = dynamicWidth - Ry2;
                Ry2 = dynamicWidth - Ry;
                Ry = i10;
            }
            if (!"open_ad".equals(this.fzd.getRenderRequest().LbE())) {
                float f11 = (float) d10;
                ((ACI) this.fzd.getChildAt(0)).Ry.Ry(Ry, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), f11), Ry2, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), f11 + this.KN));
            } else {
                this.fzd.videoView = this.tU;
            }
        } catch (Exception unused) {
        }
        this.fzd.updateRenderInfoForVideo(d11, d10, this.QlQ, this.KN, this.AC.kj());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public boolean QlQ() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.QlQ
    public void Ry() {
        this.Ry.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.QlQ
    public void setTimeUpdate(int i10) {
        String str;
        String str2;
        if (this.yN.BOt().QlQ().XqX() && i10 > 0 && !this.f10728ri) {
            if (i10 >= 60) {
                str = "0" + (i10 / 60);
            } else {
                str = "00";
            }
            String str3 = str + ":";
            int i11 = i10 % 60;
            if (i11 > 9) {
                str2 = str3 + i11;
            } else {
                str2 = str3 + "0" + i11;
            }
            this.Ry.setText(str2);
            this.Ry.setVisibility(0);
            return;
        }
        this.f10728ri = true;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            zJ(getChildAt(i12));
        }
        this.Ry.setVisibility(8);
    }
}
