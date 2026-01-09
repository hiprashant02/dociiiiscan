package com.bytedance.sdk.openadsdk.core.jOT.tU;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vv;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.adsdk.ugeno.QM.KN.tU {
    public Ry(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.QM.KN.tU
    public void ISU(String str) {
        super.ISU(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            return;
        }
        try {
            String format = String.format(vv.Ry(this.QlQ, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setText("(" + format + ")");
        } catch (Exception unused) {
        }
    }
}
