package com.bytedance.sdk.component.KN.Ry.Ry.Ry;

import android.text.TextUtils;
import android.util.Base64;
/* loaded from: classes.dex */
public class KN {
    public static String Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Base64.encodeToString(str.getBytes(), 10);
    }

    public static String tU(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new String(Base64.decode(str, 10));
    }
}
