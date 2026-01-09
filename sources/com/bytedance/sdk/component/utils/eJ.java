package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class eJ {
    private static volatile String Ry;

    public static String Ry() {
        if (!TextUtils.isEmpty(Ry)) {
            return Ry;
        }
        String str = Build.MODEL;
        Ry = str;
        return str;
    }
}
