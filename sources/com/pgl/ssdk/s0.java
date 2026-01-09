package com.pgl.ssdk;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public final class s0 {

    /* renamed from: a  reason: collision with root package name */
    private static Method f40561a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f40562b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f40563c;

    static {
        try {
            f40561a = Class.class.getDeclaredMethod("forName", String.class);
            f40562b = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            f40563c = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException | NullPointerException unused) {
        }
    }

    public static Object a(Object obj, Class cls, String str, Object obj2) {
        try {
            Field a10 = a(cls, str);
            if (a10 == null) {
                return obj2;
            }
            a10.setAccessible(true);
            return a10.get(obj);
        } catch (Throwable unused) {
            return obj2;
        }
    }

    public static Field a(Class cls, String str) {
        if (a()) {
            try {
                Field field = (Field) f40563c.invoke(cls, str);
                try {
                    field.setAccessible(true);
                } catch (Throwable unused) {
                }
                return field;
            } catch (Throwable unused2) {
                return null;
            }
        }
        return null;
    }

    public static Method a(Class cls, String str, Class[] clsArr) {
        if (a()) {
            try {
                Method method = (Method) f40562b.invoke(cls, str, clsArr);
                try {
                    method.setAccessible(true);
                } catch (Throwable unused) {
                }
                return method;
            } catch (Throwable unused2) {
                return null;
            }
        }
        return null;
    }

    public static Object a(Object obj, Class cls, String str, Class[] clsArr, Object... objArr) {
        try {
            Method a10 = a(cls, str, clsArr);
            if (a10 != null) {
                return a10.invoke(obj, objArr);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static boolean a() {
        return (f40561a == null || f40562b == null || f40563c == null) ? false : true;
    }
}
