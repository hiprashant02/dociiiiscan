package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class QM extends RelativeLayout {
    public QM(Context context) {
        super(context);
        Ry();
    }

    private void Ry() {
        setId(com.bytedance.sdk.openadsdk.utils.fzd.OgT);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, uV.zJ(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        int i10 = com.bytedance.sdk.openadsdk.utils.fzd.sI;
        lbE.setId(i10);
        lbE.setClickable(true);
        lbE.setFocusable(true);
        lbE.setPadding(uV.zJ(context, 12.0f), uV.zJ(context, 14.0f), uV.zJ(context, 12.0f), uV.zJ(context, 14.0f));
        lbE.setImageResource(vv.LbE(context, "tt_ad_xmark"));
        addView(lbE, new RelativeLayout.LayoutParams(uV.zJ(context, 40.0f), uV.zJ(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        int i11 = com.bytedance.sdk.openadsdk.utils.fzd.jM;
        lbE2.setId(i11);
        lbE2.setPadding(uV.zJ(context, 8.0f), uV.zJ(context, 10.0f), uV.zJ(context, 8.0f), uV.zJ(context, 10.0f));
        lbE2.setImageResource(vv.LbE(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(uV.zJ(context, 40.0f), uV.zJ(context, 44.0f));
        layoutParams.addRule(11);
        addView(lbE2, layoutParams);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        jCVar.setId(com.bytedance.sdk.openadsdk.utils.fzd.FKK);
        jCVar.setSingleLine(true);
        jCVar.setEllipsize(TextUtils.TruncateAt.END);
        jCVar.setGravity(17);
        jCVar.setTextColor(Color.parseColor("#222222"));
        jCVar.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(uV.zJ(context, 191.0f), uV.zJ(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i11);
        layoutParams2.addRule(1, i10);
        int zJ = uV.zJ(context, 10.0f);
        layoutParams2.leftMargin = zJ;
        layoutParams2.rightMargin = zJ;
        addView(jCVar, layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.KN kn2 = new com.bytedance.sdk.openadsdk.core.QlQ.KN(context, null, 16973855);
        kn2.setId(com.bytedance.sdk.openadsdk.utils.fzd.XXD);
        kn2.setProgress(1);
        kn2.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, uV.zJ(context, 2.0f));
        layoutParams3.addRule(12);
        addView(kn2, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, uV.zJ(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }
}
