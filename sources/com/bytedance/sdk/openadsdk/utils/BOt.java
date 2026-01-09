package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class BOt {
    public static void Ry(String str) {
        Ry("any_door_id", str);
    }

    private static String tU(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String Ry() {
        return tU("any_door_id", null);
    }

    private static void Ry(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }
}
