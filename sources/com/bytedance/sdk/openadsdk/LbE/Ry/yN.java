package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.text.TextUtils;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class yN implements com.bytedance.sdk.openadsdk.fzd.tU {
    private final com.bytedance.sdk.component.KN.Ry.KN.LbE Ry;
    private final boolean tU;

    public yN(boolean z10, com.bytedance.sdk.component.KN.Ry.KN.LbE lbE) {
        this.Ry = lbE;
        this.tU = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.fzd.tU
    public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
        int i10;
        if (this.Ry == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.tU);
        jSONObject.put("url", this.Ry.tU());
        int LbE = this.Ry.LbE();
        if (LbE <= 0) {
            LbE = 0;
        }
        jSONObject.put("retry_times", LbE);
        jSONObject.put("ad_id", this.Ry.KN());
        jSONObject.put("track_type", this.Ry.QlQ());
        if (this.tU) {
            if (this.Ry.BOt()) {
                i10 = 3;
            } else if (this.Ry.LbE() <= 0) {
                i10 = 1;
            } else {
                i10 = 2;
            }
        } else {
            i10 = 4;
        }
        jSONObject.put("upload_scene", i10);
        String ISU = this.Ry.ISU();
        if (!TextUtils.isEmpty(ISU)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : ISU.split(SchemaConstants.SEPARATOR_COMMA)) {
                jSONArray.put(str);
            }
            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, jSONArray);
        }
        String QM = this.Ry.QM();
        if (!TextUtils.isEmpty(QM)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : QM.split(SchemaConstants.SEPARATOR_COMMA)) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("track_link_result").tU(jSONObject.toString());
    }
}
