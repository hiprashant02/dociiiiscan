package com.bytedance.sdk.openadsdk.LbE;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN extends Ry {
    public static final SimpleDateFormat zJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public KN(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.Ry
    public JSONObject zJ() {
        return this.tU;
    }
}
