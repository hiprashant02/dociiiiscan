package com.bytedance.adsdk.ugeno.LbE;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.LbE.tU;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    public static tU.Ry Ry(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tU.Ry ry = new tU.Ry();
        Uri parse = Uri.parse(com.bytedance.adsdk.ugeno.zJ.tU.Ry(str, jSONObject));
        if (parse == null) {
            return null;
        }
        if (!TextUtils.isEmpty(parse.getScheme())) {
            ry.Ry(parse.getScheme());
        }
        String authority = parse.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = parse.getPath();
        }
        ry.tU(authority);
        HashMap hashMap = new HashMap();
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                hashMap.put(str2, com.bytedance.adsdk.ugeno.zJ.tU.Ry(parse.getQueryParameter(str2), jSONObject));
            }
        }
        ry.Ry(hashMap);
        return ry;
    }
}
