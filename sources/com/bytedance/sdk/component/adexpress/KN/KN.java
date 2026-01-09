package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN extends kp {
    private ri Ry;

    public KN(Context context, int i10, int i11, int i12, JSONObject jSONObject) {
        super(context);
        Ry(context, i10, i11, i12, jSONObject);
    }

    private void Ry(Context context, int i10, int i11, int i12, JSONObject jSONObject) {
        ri riVar = new ri(context, com.bytedance.sdk.component.adexpress.zJ.Ry.zJ(context), i10, i11, i12, jSONObject);
        this.Ry = riVar;
        addView(riVar);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.Ry.setLayoutParams(layoutParams);
    }

    public ri getShakeView() {
        return this.Ry;
    }

    public void setShakeText(String str) {
        if (this.Ry == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.Ry.setShakeText("");
        } else {
            this.Ry.setShakeText(str);
        }
    }
}
