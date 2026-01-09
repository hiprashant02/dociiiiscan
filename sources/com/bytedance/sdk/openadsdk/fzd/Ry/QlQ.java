package com.bytedance.sdk.openadsdk.fzd.Ry;

import com.microsoft.identity.common.java.AuthenticationConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ {
    public static void Ry(final String str, final String str2, final int i10, final String str3) {
        try {
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry(str, false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.fzd.Ry.QlQ.1
                @Override // com.bytedance.sdk.openadsdk.fzd.tU
                public zJ getLogStats() {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str2);
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject.put("error_msg", str3);
                    return LbE.tU().Ry(str).tU(jSONObject.toString());
                }
            });
        } catch (Throwable unused) {
        }
    }
}
