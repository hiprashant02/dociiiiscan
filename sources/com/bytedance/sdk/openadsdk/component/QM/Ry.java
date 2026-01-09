package com.bytedance.sdk.openadsdk.component.QM;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.model.fzd;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.jC.Ry {
    private vv Ry;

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

    public void Ry(vv vvVar) {
        this.Ry = vvVar;
        vvVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
