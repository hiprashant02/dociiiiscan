package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.sdk.openadsdk.core.QlQ.LbE {
    public zJ(Context context) {
        super(context);
        Ry();
    }

    private void Ry() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.fzd.HPA);
    }

    public void Ry(int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar.OT() || (vvVar.JjF() && vvVar.QM())) {
            uV.Ry((View) this, 0);
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry((int) uV.Ry(getContext(), i10, true), this, vvVar);
        }
    }
}
