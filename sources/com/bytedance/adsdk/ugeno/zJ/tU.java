package com.bytedance.adsdk.ugeno.zJ;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.LbE;
import com.bytedance.adsdk.ugeno.zJ.Ry;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    public static String Ry(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (str.startsWith("${") && str.endsWith("}")) {
                    Ry zJ = LbE.Ry().zJ();
                    if (zJ == null) {
                        return str;
                    }
                    Ry.InterfaceC0186Ry Ry = zJ.Ry(str.substring(2, str.length() - 1));
                    if (Ry == null) {
                        return str;
                    }
                    return (String) Ry.Ry(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
