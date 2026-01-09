package com.bytedance.sdk.component.adexpress.LbE;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class ISU {
    public static boolean Ry(String str) {
        if (!TextUtils.equals(str, "fullscreen_interstitial_ad") && !TextUtils.equals(str, "rewarded_video")) {
            return false;
        }
        return true;
    }

    public static boolean tU(String str) {
        if (com.bytedance.sdk.component.adexpress.LbE.tU() && Ry(str)) {
            return true;
        }
        return false;
    }
}
