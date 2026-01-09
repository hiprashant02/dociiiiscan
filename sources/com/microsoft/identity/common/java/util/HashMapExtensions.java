package com.microsoft.identity.common.java.util;

import com.microsoft.identity.common.java.net.HttpResponse;
import com.microsoft.identity.common.java.opentelemetry.AttributeName;
import com.microsoft.identity.common.java.opentelemetry.SpanExtension;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class HashMapExtensions {
    public static HashMap<String, String> getJsonResponse(HttpResponse httpResponse) {
        if (httpResponse != null && !StringUtil.isNullOrEmpty(httpResponse.getBody())) {
            return getJsonResponseFromResponseBody(httpResponse.getBody());
        }
        return new HashMap<>();
    }

    public static HashMap<String, String> getJsonResponseFromResponseBody(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        SpanExtension.current().setAttribute(AttributeName.response_body_length.name(), str.length());
        if (!StringUtil.isNullOrEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.get(next).toString());
            }
        }
        return hashMap;
    }
}
