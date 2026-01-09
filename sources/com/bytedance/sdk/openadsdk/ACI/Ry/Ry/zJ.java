package com.bytedance.sdk.openadsdk.ACI.Ry.Ry;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.kV;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    public static boolean Ry() {
        return com.bytedance.sdk.openadsdk.ri.Ry.Ry("deeplink_utils_new", 0) == 1;
    }

    public static boolean Ry(Context context, String str, vv vvVar, int i10, Map<String, Object> map, boolean z10) {
        String Ry = xD.Ry(vvVar);
        int i11 = 1;
        com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, Ry, 1, null);
        Intent Ry2 = Ry(context, str);
        if (!TextUtils.isEmpty(str) && Ry2 != null) {
            boolean jC = xD.jC(context);
            if (map == null) {
                map = new HashMap<>();
            }
            if (vvVar != null && vvVar.zX() == 0) {
                map.put("auto_click", Boolean.valueOf(!vvVar.QlQ()));
            }
            map.put("can_query_install", Integer.valueOf(jC ? 1 : 0));
            map.put("url", str);
            if (jC) {
                xD.tU tU = xD.tU(context, Ry2);
                if (tU.tU > 0) {
                    try {
                        Ry(context, vvVar, map);
                        map.put("matched_count", Integer.valueOf(tU.tU));
                        ComponentName componentName = tU.Ry;
                        if (componentName != null) {
                            Ry2.setComponent(componentName);
                        }
                    } catch (Throwable th2) {
                        AC.Ry("DeepLinkUtils", th2.getMessage());
                    }
                } else {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("intent", Ry2.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, Ry, -3, jSONObject);
                    return false;
                }
            }
            if (FtF.LbE().jC()) {
                xD.Ry(vvVar, Ry);
            }
            try {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, Ry, "open_url_app", map);
                context.startActivity(Ry2);
                com.bytedance.sdk.openadsdk.LbE.AC.Ry().Ry(map).Ry(vvVar, Ry);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry("dp_start_act_success", vvVar, Ry, map);
                return true;
            } catch (Throwable th3) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("exception", th3.getMessage());
                    jSONObject2.put("intent", Ry2.toString());
                    if (!jC) {
                        i11 = 0;
                    }
                    jSONObject2.put("can_query_install", i11);
                } catch (Exception unused2) {
                }
                com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, Ry, -4, jSONObject2);
                if (jC && !FtF.LbE().jC()) {
                    kV.Ry(context, vvVar.rn(), vvVar, i10, Ry, z10);
                }
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, Ry, -2, vvVar.akK().LbE());
        return false;
    }

    private static Intent Ry(Context context, String str) {
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th2) {
            AC.Ry("DeepLinkUtils", th2.getMessage());
            return null;
        }
    }

    private static void Ry(Context context, vv vvVar, Map<String, Object> map) {
        if (vvVar != null && vvVar.zX() == 0) {
            map.put("auto_click", Boolean.valueOf(!vvVar.QlQ()));
        }
        map.put("can_query_install", Integer.valueOf(xD.jC(context) ? 1 : 0));
    }
}
