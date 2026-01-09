package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public class ISU {
    private static volatile Handler Ry;

    public static Handler Ry() {
        return com.bytedance.sdk.component.jC.Ry.Ry.Ry().tU();
    }

    public static Handler tU() {
        if (Ry == null) {
            synchronized (ISU.class) {
                if (Ry == null) {
                    Ry = new Handler(Looper.getMainLooper());
                }
            }
        }
        return Ry;
    }
}
