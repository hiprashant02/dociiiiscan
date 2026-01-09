package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.ironsource.x8;
/* loaded from: classes.dex */
public class kp {
    public static String Ry(Context context) {
        int Ry = com.bytedance.sdk.component.utils.kp.Ry(context, 0L);
        if (Ry != 2) {
            if (Ry != 3) {
                if (Ry != 4) {
                    if (Ry != 5) {
                        if (Ry != 6) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return x8.f28357b;
            }
            return x8.f28356a;
        }
        return "2g";
    }
}
