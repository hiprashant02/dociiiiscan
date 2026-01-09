package com.google.common.base;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* compiled from: Throwables.java */
/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f18200a;

    /* renamed from: b  reason: collision with root package name */
    private static final Method f18201b;

    /* renamed from: c  reason: collision with root package name */
    private static final Method f18202c;

    static {
        Method a10;
        Object b10 = b();
        f18200a = b10;
        Method method = null;
        if (b10 == null) {
            a10 = null;
        } else {
            a10 = a();
        }
        f18201b = a10;
        if (b10 != null) {
            method = d(b10);
        }
        f18202c = method;
    }

    private static Method a() {
        return c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    private static Object b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(String str, Class<?>... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Object obj) {
        try {
            Method c10 = c("getStackTraceDepth", Throwable.class);
            if (c10 == null) {
                return null;
            }
            c10.invoke(obj, new Throwable());
            return c10;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static String e(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void f(Throwable th2) {
        o.n(th2);
        if (!(th2 instanceof RuntimeException)) {
            if (!(th2 instanceof Error)) {
                return;
            }
            throw ((Error) th2);
        }
        throw ((RuntimeException) th2);
    }
}
