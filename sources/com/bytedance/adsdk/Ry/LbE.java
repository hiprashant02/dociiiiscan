package com.bytedance.adsdk.Ry;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE implements QlQ {
    @Override // com.bytedance.adsdk.Ry.QlQ
    /* renamed from: tU */
    public Boolean Ry(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            try {
                Double.parseDouble(String.valueOf(objArr[0]));
                return Boolean.TRUE;
            } catch (NumberFormatException unused) {
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }
}
