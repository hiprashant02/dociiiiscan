package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class ISU extends com.bytedance.sdk.openadsdk.core.QlQ.LbE {
    private float Ry;
    private int tU;

    public ISU(Context context) {
        super(context);
        this.Ry = 2.25f;
        this.tU = 12;
        Ry();
    }

    private void Ry() {
        setBackground(LbE.Ry());
        setImageResource(com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_close_btn"));
        int zJ = uV.zJ(getContext(), this.Ry);
        setPadding(zJ, zJ, zJ, zJ);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public static com.bytedance.sdk.openadsdk.core.QlQ.LbE tU(Context context) {
        return new ISU(context, 28, 5.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QlQ.LbE, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int zJ = uV.zJ(getContext(), this.tU);
            layoutParams.width = zJ;
            layoutParams.height = zJ;
        }
        super.setLayoutParams(layoutParams);
    }

    public ISU(Context context, int i10, float f10) {
        super(context);
        this.Ry = f10;
        this.tU = i10;
        Ry();
    }

    public static com.bytedance.sdk.openadsdk.core.QlQ.LbE Ry(Context context) {
        return new ISU(context);
    }
}
