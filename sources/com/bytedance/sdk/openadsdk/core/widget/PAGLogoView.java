package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class PAGLogoView extends LinearLayout {
    public PAGLogoView(Context context) {
        this(context, null);
    }

    private void initView(Context context) {
        uV.zJ(context, 1.0f);
        int zJ = uV.zJ(context, 2.0f);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(uV.zJ(context, 14.0f), uV.zJ(context, 6.0f));
        layoutParams.leftMargin = zJ;
        lbE.setLayoutParams(layoutParams);
        lbE.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_ad_logo"));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.leftMargin = zJ;
        layoutParams2.rightMargin = zJ;
        jCVar.setLayoutParams(layoutParams2);
        jCVar.setText(com.bytedance.sdk.component.utils.vv.Ry(context, "tt_logo_en"));
        jCVar.setTextSize(1, 8.0f);
        jCVar.setGravity(17);
        jCVar.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(lbE);
        addView(jCVar);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(zJ);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = uV.zJ(getContext(), 12.0f);
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.QlQ.QM.Ry(this, layoutParams));
    }

    public PAGLogoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        initView(context);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        initView(context);
    }
}
