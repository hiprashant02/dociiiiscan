package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import v3.c;
/* loaded from: classes.dex */
public class jOT {
    private static String Ry;

    public static String Ry() {
        if (TextUtils.isEmpty(Ry)) {
            Ry = c.d().getCacheDir() + File.separator + "proxy_cache";
        }
        return Ry;
    }

    public static void Ry(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }
}
