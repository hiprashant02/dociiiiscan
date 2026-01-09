package com.bytedance.adsdk.Ry;

import android.text.TextUtils;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU implements QlQ {
    @Override // com.bytedance.adsdk.Ry.QlQ
    public Object Ry(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                String valueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(valueOf) && !TextUtils.equals(valueOf, "null")) {
                    return valueOf;
                }
            }
        }
        return null;
    }
}
