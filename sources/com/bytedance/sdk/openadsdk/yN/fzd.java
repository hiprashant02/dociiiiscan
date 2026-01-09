package com.bytedance.sdk.openadsdk.yN;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class fzd extends com.bytedance.sdk.openadsdk.core.QlQ.ISU {
    public fzd(Context context) {
        this(context, null);
    }

    private void Ry(Context context) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int zJ = uV.zJ(context, 60.0f);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar.setId(com.bytedance.sdk.openadsdk.utils.fzd.AH);
        zJVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        zJVar.setBackgroundColor(0);
        addView(zJVar);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        lbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.TD);
        lbE.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        lbE.setScaleType(ImageView.ScaleType.CENTER_CROP);
        zJVar.addView(lbE);
        com.bytedance.sdk.openadsdk.core.QlQ.KN kn2 = new com.bytedance.sdk.openadsdk.core.QlQ.KN(context);
        kn2.setId(com.bytedance.sdk.openadsdk.utils.fzd.XqX);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(zJ, zJ);
        layoutParams.gravity = 17;
        kn2.setLayoutParams(layoutParams);
        kn2.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_video_loading_progress_bar"));
        zJVar.addView(kn2);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        lbE2.setId(com.bytedance.sdk.openadsdk.utils.fzd.wz);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        lbE2.setLayoutParams(layoutParams2);
        lbE2.setScaleType(ImageView.ScaleType.CENTER);
        lbE2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_play_movebar_textpage"));
        lbE2.setVisibility(8);
        addView(lbE2);
        View ac2 = new AC(context);
        ac2.setId(com.bytedance.sdk.openadsdk.utils.fzd.JjF);
        ac2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(ac2);
    }

    public fzd(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public fzd(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Ry(context);
    }
}
