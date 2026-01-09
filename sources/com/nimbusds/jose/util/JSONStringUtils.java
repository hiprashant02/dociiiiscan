package com.nimbusds.jose.util;

import com.nimbusds.jose.shaded.json.JSONObject;
/* loaded from: classes2.dex */
public class JSONStringUtils {
    private JSONStringUtils() {
    }

    public static String toJSONString(String str) {
        return "\"" + JSONObject.escape(str) + "\"";
    }
}
