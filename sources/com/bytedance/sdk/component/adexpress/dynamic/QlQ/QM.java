package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QM {
    public static void Ry(String str, JSONObject jSONObject) {
        JSONObject akK = com.bytedance.sdk.component.adexpress.tU.akK(str);
        if (akK == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject optJSONObject = akK.optJSONObject("values");
        if (optJSONObject == null) {
            return;
        }
        Ry(optJSONObject, jSONObject);
    }

    public static String tU(String str, String str2) {
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            if (str.indexOf(46) < 0) {
                str = str + ".png";
            }
            return str2 + "static/images/" + str;
        }
        return Ry.Ry(str);
    }

    public static JSONObject Ry(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject akK = com.bytedance.sdk.component.adexpress.tU.akK(str);
        if (akK == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return Ry(jSONObject2, akK.optJSONObject("themeValues"), jSONObject);
    }

    private static void Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static JSONObject Ry(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String Ry(String str) {
        JSONObject optJSONObject;
        JSONObject akK = com.bytedance.sdk.component.adexpress.tU.akK(str);
        if (akK == null || (optJSONObject = akK.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString("data");
    }

    public static String Ry(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject akK = com.bytedance.sdk.component.adexpress.tU.akK(str);
        if (akK == null || (optJSONObject = akK.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString(str2);
    }

    public static JSONObject Ry(JSONArray jSONArray) {
        JSONObject optJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (optJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("values");
    }
}
