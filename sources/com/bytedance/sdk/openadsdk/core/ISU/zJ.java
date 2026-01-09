package com.bytedance.sdk.openadsdk.core.ISU;

import com.bytedance.sdk.component.ISU.tU.LbE;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.da;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    public static void Ry(String str, long j10) {
        JSONObject tU = tU(str, j10);
        LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
        tU2.tU(xD.LbE("/api/ad/union/sdk/stats/"));
        tU2.LbE(tU.toString());
        tU2.Ry(6);
        tU2.Ry("uploadFrequentEvent");
        tU2.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.ISU.zJ.1
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                iOException.getMessage();
            }
        });
    }

    private static JSONObject tU(String str, long j10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(da.a.f23979d, j10);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
