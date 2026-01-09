package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ri extends vv {
    private TextView Ry;

    public ri(Context context, View view, int i10, int i11, int i12, JSONObject jSONObject) {
        super(context, view, i10, i11, i12, jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.KN.vv
    protected void Ry(Context context, View view) {
        addView(view);
        this.Ry = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.KN.vv
    public void setShakeText(String str) {
        if (this.Ry == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                this.Ry.setText(com.bytedance.sdk.component.utils.vv.tU(this.Ry.getContext(), "tt_splash_default_click_shake"));
                return;
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("shakeClickView", e10.getMessage());
                return;
            }
        }
        this.Ry.setText(str);
    }
}
