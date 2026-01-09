package com.bytedance.sdk.component.Ry;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class kj {
    private final Map<String, Object> Ry = new ConcurrentHashMap();

    private kj() {
    }

    public static kj Ry() {
        return new kj();
    }

    public String tU() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.Ry.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public kj Ry(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.Ry.put(str, obj);
        }
        return this;
    }
}
