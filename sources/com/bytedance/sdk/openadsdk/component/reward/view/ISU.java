package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class ISU extends com.bytedance.sdk.openadsdk.core.QlQ.zJ {
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry Ry;

    public ISU(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry.cD);
        this.Ry = ry;
        if (ry.Cn == null && Build.VERSION.SDK_INT >= 35) {
            setFitsSystemWindows(true);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        RFEndCardBackUpLayout jC;
        tUVar.Ry(this);
        if (this.Ry.Ry != 1 && (jC = tUVar.jC()) != null) {
            addView(jC, new FrameLayout.LayoutParams(-1, -1));
        }
        Ry(tUVar.QM(), this);
        Ry(tUVar.BOt(), this);
    }

    private void Ry(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
