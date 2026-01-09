package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class pIU {
    public static Method Ry(String str, String str2, Class<?>... clsArr) {
        Class<?> Ry;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                Ry = Ry(str);
                if (Ry == null) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return Ry.getMethod(str2, clsArr);
    }

    public static Class<?> Ry(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, Ry());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, pIU.class.getClassLoader());
        }
    }

    private static ClassLoader Ry() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? pIU.class.getClassLoader() : contextClassLoader;
    }
}
