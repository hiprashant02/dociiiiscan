package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class gM {
    private static final Map<String, gM> Ry = new HashMap();
    private SharedPreferences tU;

    private gM(String str, Context context) {
        if (context != null) {
            this.tU = context.getSharedPreferences(str, 0);
        }
    }

    public static gM Ry(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, gM> map = Ry;
        gM gMVar = map.get(str);
        if (gMVar == null) {
            gM gMVar2 = new gM(str, context);
            map.put(str, gMVar2);
            return gMVar2;
        }
        return gMVar;
    }

    public String Ry(String str, String str2) {
        try {
            return this.tU.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void Ry(String str) {
        try {
            this.tU.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
