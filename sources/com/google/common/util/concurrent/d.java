package com.google.common.util.concurrent;

import com.google.common.base.o;
import com.google.common.collect.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
/* compiled from: FuturesGetChecked.java */
/* loaded from: classes3.dex */
final class d {

    /* renamed from: a */
    private static final s<List<Class<?>>> f18426a;

    /* renamed from: b */
    private static final s<Constructor<?>> f18427b;

    static {
        s<List<Class<?>>> e10 = s.c().d(new a()).a(s.c().d(new b())).e();
        f18426a = e10;
        f18427b = e10.d(new c());
    }

    public static void d(Class<? extends Exception> cls) {
        o.j(f(cls), "Futures.getChecked exception type (%s) must not be a RuntimeException", cls);
        o.j(e(cls), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", cls);
    }

    private static boolean e(Class<? extends Exception> cls) {
        try {
            k(cls, new Exception());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean f(Class<? extends Exception> cls) {
        return !RuntimeException.class.isAssignableFrom(cls);
    }

    public static /* synthetic */ Comparable g(List list) {
        return Boolean.valueOf(list.contains(String.class));
    }

    public static /* synthetic */ Comparable h(List list) {
        return Boolean.valueOf(list.contains(Throwable.class));
    }

    public static /* synthetic */ List i(Constructor constructor) {
        return Arrays.asList(constructor.getParameterTypes());
    }

    private static <X> X j(Constructor<X> constructor, Throwable th2) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
            Class<?> cls = parameterTypes[i10];
            if (cls.equals(String.class)) {
                objArr[i10] = th2.toString();
            } else if (!cls.equals(Throwable.class)) {
                return null;
            } else {
                objArr[i10] = th2;
            }
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static <X extends Exception> X k(Class<X> cls, Throwable th2) {
        for (Constructor constructor : l(Arrays.asList(cls.getConstructors()))) {
            X x10 = (X) j(constructor, th2);
            if (x10 != null) {
                if (x10.getCause() == null) {
                    x10.initCause(th2);
                }
                return x10;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + cls + " in response to chained exception", th2);
    }

    private static <X extends Exception> List<Constructor<X>> l(List<Constructor<X>> list) {
        return (List<Constructor<X>>) f18427b.f(list);
    }
}
