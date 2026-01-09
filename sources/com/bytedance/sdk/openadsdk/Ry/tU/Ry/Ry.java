package com.bytedance.sdk.openadsdk.Ry.tU.Ry;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.model.fzd;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.jC.Ry {
    private vv Ry;
    private com.bytedance.sdk.openadsdk.Ry.tU.Ry yN;

    public Ry(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
    protected void Ry(View view, int i10, fzd fzdVar) {
        vv vvVar = this.Ry;
        if (vvVar != null) {
            vvVar.Ry(view, i10, fzdVar);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.Ry.tU.Ry ry) {
        this.yN = ry;
    }

    public void Ry(vv vvVar) {
        this.Ry = vvVar;
        vvVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
