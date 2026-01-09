package com.inmobi.media;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class X6 {
    public static int a(String str, JSONObject jSONObject) {
        if (str != null && jSONObject.has(str)) {
            return jSONObject.getInt(str);
        }
        return jSONObject.getInt("default");
    }
}
