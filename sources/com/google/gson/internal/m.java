package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* compiled from: UnsafeAllocator.java */
/* loaded from: classes2.dex */
public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final m f20128a = c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes2.dex */
    public class a extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f20129b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f20130c;

        a(Method method, Object obj) {
            this.f20129b = method;
            this.f20130c = obj;
        }

        @Override // com.google.gson.internal.m
        public <T> T d(Class<T> cls) {
            m.b(cls);
            return (T) this.f20129b.invoke(this.f20130c, cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes2.dex */
    public class b extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f20131b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f20132c;

        b(Method method, int i10) {
            this.f20131b = method;
            this.f20132c = i10;
        }

        @Override // com.google.gson.internal.m
        public <T> T d(Class<T> cls) {
            m.b(cls);
            return (T) this.f20131b.invoke(null, cls, Integer.valueOf(this.f20132c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes2.dex */
    public class c extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f20133b;

        c(Method method) {
            this.f20133b = method;
        }

        @Override // com.google.gson.internal.m
        public <T> T d(Class<T> cls) {
            m.b(cls);
            return (T) this.f20133b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes2.dex */
    public class d extends m {
        d() {
        }

        @Override // com.google.gson.internal.m
        public <T> T d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Class<?> cls) {
        String a10 = com.google.gson.internal.c.a(cls);
        if (a10 == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + a10);
    }

    private static m c() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    return new c(declaredMethod3);
                }
            } catch (Exception unused3) {
                return new d();
            }
        }
    }

    public abstract <T> T d(Class<T> cls);
}
