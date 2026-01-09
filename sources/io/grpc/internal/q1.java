package io.grpc.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: ReflectionLongAdderCounter.java */
/* loaded from: classes5.dex */
public final class q1 implements z0 {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f45917b = Logger.getLogger(q1.class.getName());

    /* renamed from: c  reason: collision with root package name */
    private static final Constructor<?> f45918c;

    /* renamed from: d  reason: collision with root package name */
    private static final Method f45919d;

    /* renamed from: e  reason: collision with root package name */
    private static final Method f45920e;

    /* renamed from: f  reason: collision with root package name */
    private static final RuntimeException f45921f;

    /* renamed from: g  reason: collision with root package name */
    private static final Object[] f45922g;

    /* renamed from: a  reason: collision with root package name */
    private final Object f45923a;

    static {
        Method method;
        Method method2;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                method2 = cls.getMethod("sum", new Class[0]);
                try {
                    Constructor<?>[] constructors = cls.getConstructors();
                    int length = constructors.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            constructor = constructors[i10];
                            if (constructor.getParameterTypes().length == 0) {
                                break;
                            }
                            i10++;
                        } else {
                            constructor = null;
                            break;
                        }
                    }
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                    f45917b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                    constructor = null;
                    if (th != null) {
                    }
                    f45918c = null;
                    f45919d = null;
                    f45920e = null;
                    f45921f = new RuntimeException(th);
                    f45922g = new Object[]{1L};
                }
            } catch (Throwable th3) {
                th = th3;
                method2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            method = null;
            method2 = null;
        }
        if (th != null && constructor != null) {
            f45918c = constructor;
            f45919d = method;
            f45920e = method2;
            f45921f = null;
        } else {
            f45918c = null;
            f45919d = null;
            f45920e = null;
            f45921f = new RuntimeException(th);
        }
        f45922g = new Object[]{1L};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q1() {
        RuntimeException runtimeException = f45921f;
        if (runtimeException == null) {
            try {
                this.f45923a = f45918c.newInstance(new Object[0]);
                return;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException(e12);
            }
        }
        throw runtimeException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        if (f45921f == null) {
            return true;
        }
        return false;
    }

    @Override // io.grpc.internal.z0
    public void add(long j10) {
        Object[] objArr;
        try {
            Method method = f45919d;
            Object obj = this.f45923a;
            if (j10 == 1) {
                objArr = f45922g;
            } else {
                objArr = new Object[]{Long.valueOf(j10)};
            }
            method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
