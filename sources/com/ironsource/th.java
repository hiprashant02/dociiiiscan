package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class th {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(JSONObject jSONObject, String str) {
        boolean z10;
        String optString = jSONObject.optString(str);
        if (optString.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        return optString;
    }
}
