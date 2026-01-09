package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class jC extends LinearLayout {
    public jC(Context context) {
        super(context);
        Ry();
    }

    private static ImageView Ry(Context context, float f10, float f11, float f12, float f13) {
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        lbE.setClickable(true);
        lbE.setFocusable(true);
        lbE.setPadding(uV.zJ(context, f12), uV.zJ(context, f13), uV.zJ(context, f12), uV.zJ(context, f13));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(uV.zJ(context, 40.0f), uV.zJ(context, 44.0f));
        if (f10 > 0.0f) {
            layoutParams.leftMargin = uV.zJ(context, f10);
        }
        if (f11 > 0.0f) {
            layoutParams.rightMargin = uV.zJ(context, f11);
        }
        lbE.setLayoutParams(layoutParams);
        return lbE;
    }

    private void Ry() {
        Context context = getContext();
        setId(com.bytedance.sdk.openadsdk.utils.fzd.akK);
        setLayoutParams(new ViewGroup.LayoutParams(-1, uV.zJ(context, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(view, new LinearLayout.LayoutParams(-1, uV.zJ(context, 0.5f)));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(0);
        addView(qlQ, new LinearLayout.LayoutParams(-1, uV.zJ(context, 44.0f)));
        ImageView Ry = Ry(context, 16.0f, 0.0f, 14.75f, 12.5f);
        Ry.setId(com.bytedance.sdk.openadsdk.utils.fzd.Cn);
        Ry.setImageResource(vv.LbE(context, "tt_ad_arrow_backward"));
        qlQ.addView(Ry);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        qlQ.addView(view2, layoutParams);
        ImageView Ry2 = Ry(context, 8.0f, 0.0f, 14.75f, 12.5f);
        Ry2.setId(com.bytedance.sdk.openadsdk.utils.fzd.wJ);
        Ry2.setImageResource(vv.LbE(context, "tt_ad_arrow_forward"));
        qlQ.addView(Ry2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        qlQ.addView(view3, layoutParams2);
        ImageView Ry3 = Ry(context, 8.0f, 0.0f, 10.0f, 12.0f);
        Ry3.setId(com.bytedance.sdk.openadsdk.utils.fzd.SaP);
        Ry3.setImageResource(vv.LbE(context, "tt_ad_refresh"));
        qlQ.addView(Ry3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        qlQ.addView(view4, layoutParams3);
        ImageView Ry4 = Ry(context, 0.0f, 16.0f, 9.0f, 11.0f);
        Ry4.setId(com.bytedance.sdk.openadsdk.utils.fzd.LM);
        Ry4.setImageResource(vv.LbE(context, "tt_ad_link"));
        qlQ.addView(Ry4);
    }
}
