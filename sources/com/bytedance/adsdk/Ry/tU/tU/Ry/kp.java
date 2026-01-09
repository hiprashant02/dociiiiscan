package com.bytedance.adsdk.Ry.tU.tU.Ry;

import android.text.TextUtils;
import com.ironsource.b9;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class kp implements com.bytedance.adsdk.Ry.tU.tU.Ry {
    private final String Ry;

    public kp(String str) {
        this.Ry = str;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        Object Ry;
        if (map == null || map.size() <= 0 || (Ry = Ry(this.Ry, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return Ry;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public String tU() {
        return this.Ry;
    }

    public String toString() {
        return "VariableNode [literals=" + this.Ry + b9.i.f23668e;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public com.bytedance.adsdk.Ry.tU.LbE.QlQ Ry() {
        return com.bytedance.adsdk.Ry.tU.LbE.KN.VARIABLE;
    }

    public Object Ry(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Ry(str.split("\\."), 0, jSONObject);
    }

    private Object Ry(String[] strArr, int i10, JSONObject jSONObject) {
        Object opt;
        if (strArr != null && strArr.length > 0 && i10 < strArr.length && jSONObject != null) {
            String str = strArr[i10];
            int indexOf = str.indexOf(b9.i.f23666d);
            int indexOf2 = str.indexOf(b9.i.f23668e);
            if (indexOf >= 0 && indexOf2 >= 0 && indexOf <= indexOf2) {
                String substring = str.substring(0, indexOf);
                try {
                    int parseInt = Integer.parseInt(str.substring(indexOf + 1, indexOf2));
                    Object opt2 = jSONObject.opt(substring);
                    opt = opt2 instanceof JSONArray ? ((JSONArray) opt2).opt(parseInt) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                opt = jSONObject.opt(str);
            }
            if (i10 == strArr.length - 1) {
                return opt;
            }
            if (opt instanceof String) {
                try {
                    return Ry(strArr, i10 + 1, new JSONObject((String) opt));
                } catch (JSONException unused2) {
                    return opt;
                }
            } else if (opt instanceof JSONObject) {
                return Ry(strArr, i10 + 1, (JSONObject) opt);
            }
        }
        return null;
    }
}
