package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.Gn;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
/* loaded from: classes.dex */
public class jOT implements ISU<ViewGroup> {
    private final com.bytedance.sdk.component.adexpress.KN.BOt Ry;
    private final FrameLayout tU;

    public jOT(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, String str, String str2) {
        int i10;
        com.bytedance.sdk.component.adexpress.KN.BOt bOt = new com.bytedance.sdk.component.adexpress.KN.BOt(context);
        this.Ry = bOt;
        bOt.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.tU = frameLayout;
        frameLayout.addView(bOt, new FrameLayout.LayoutParams(-2, -2));
        double ka2 = isu.ka();
        ka2 = ka2 == 0.0d ? 1.0d : ka2;
        double OgT = isu.OgT();
        double d10 = OgT != 0.0d ? OgT : 1.0d;
        if (PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS.equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
        } else if ("20".equals(str2)) {
            Ry(context, frameLayout, isu);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            if (isu.HVo() > 0) {
                i10 = isu.HVo();
            } else if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                i10 = 0;
            } else {
                i10 = 120;
            }
            layoutParams2.bottomMargin = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, i10);
            frameLayout.setLayoutParams(layoutParams2);
            frameLayout.setClipChildren(false);
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (qlQ.getDynamicWidth() * 0.32d * ka2), (int) (qlQ.getDynamicWidth() * 0.32d * d10));
            layoutParams3.gravity = 17;
            frameLayout.setLayoutParams(layoutParams3);
        }
    }

    private void Ry(Context context, FrameLayout frameLayout, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -Gn.Ry(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(com.bytedance.sdk.component.utils.vv.tU(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, Gn.Ry(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(com.bytedance.sdk.component.utils.vv.tU(context, "tt_splash_brush_mask_hint")));
        if (isu != null && !TextUtils.isEmpty(isu.FBi())) {
            textView2.setText(isu.FBi());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.KN();
        ViewParent parent = this.tU.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.tU);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public ViewGroup zJ() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.jC();
    }
}
