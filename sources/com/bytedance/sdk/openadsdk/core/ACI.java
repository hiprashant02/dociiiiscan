package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.LbE.tU;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ACI {
    public static void Ry(Context context, boolean z10, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, int i10, WebView webView, com.bytedance.sdk.openadsdk.core.widget.KN kn2) {
        int optInt = jSONObject.optInt("landingStyle");
        String optString = jSONObject.optString("url");
        String optString2 = jSONObject.optString("fallback_url");
        try {
            jSONObject.put("is_activity", z10);
        } catch (JSONException unused) {
        }
        boolean z11 = true;
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, 1, jSONObject);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        if (optInt == 0) {
            if (webView != null) {
                webView.loadUrl(optString);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, 2, (JSONObject) null);
            } else {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, -1, (JSONObject) null);
            }
        } else if (optInt != 1 && optInt != 8) {
            if (optInt == 2) {
                if (!com.bytedance.sdk.openadsdk.utils.ri.tU(context, optString, vvVar, str)) {
                    com.bytedance.sdk.openadsdk.fzd.Ry.tU tUVar = new com.bytedance.sdk.openadsdk.fzd.Ry.tU();
                    tUVar.Ry(tU.Ry.tU);
                    tUVar.Ry(vvVar);
                    tUVar.tU(str);
                    tUVar.Ry(-1);
                    tUVar.Ry(false);
                    tUVar.tU(vvVar.HVo());
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tUVar);
                    HashMap hashMap = new HashMap();
                    hashMap.put("deeplink_url", optString);
                    hashMap.put("fallback_url", optString2);
                    hashMap.put("jsb_deeplink", 1);
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "open_fallback_url", hashMap);
                    com.bytedance.sdk.openadsdk.utils.ri.Ry(context, optString2, vvVar, tU.Ry.tU);
                }
            } else if (optInt == 3) {
                if (kV.tU(context, optString, vvVar, i10, str, false)) {
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, 3, (JSONObject) null);
                } else {
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, -2, (JSONObject) null);
                }
            } else {
                z11 = false;
            }
        } else {
            com.bytedance.sdk.openadsdk.fzd.Ry.tU tUVar2 = new com.bytedance.sdk.openadsdk.fzd.Ry.tU();
            tUVar2.Ry(tU.Ry.tU);
            tUVar2.Ry(vvVar);
            tUVar2.tU(str);
            tUVar2.Ry(-1);
            tUVar2.Ry(false);
            tUVar2.tU(vvVar.HVo());
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tUVar2);
            com.bytedance.sdk.openadsdk.utils.ri.Ry(context, optString, vvVar, tU.Ry.tU);
        }
        if (kn2 != null && z11) {
            kn2.Ry();
        }
    }
}
