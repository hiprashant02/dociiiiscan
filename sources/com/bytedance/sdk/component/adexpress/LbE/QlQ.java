package com.bytedance.sdk.component.adexpress.LbE;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class QlQ {
    public static boolean Ry(String str) {
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            if (TextUtils.equals(str, "embeded_ad") || TextUtils.equals(str, "banner_ad")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
