package dp;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import dp.c;
import dp.f;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: Platform.java */
/* loaded from: classes5.dex */
class u {

    /* renamed from: c  reason: collision with root package name */
    private static final u f41662c = f();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41663a;

    /* renamed from: b  reason: collision with root package name */
    private final Constructor<MethodHandles.Lookup> f41664b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Platform.java */
    /* loaded from: classes5.dex */
    public static final class a extends u {

        /* compiled from: Platform.java */
        /* renamed from: dp.u$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        static final class ExecutorC0509a implements Executor {

            /* renamed from: a  reason: collision with root package name */
            private final Handler f41665a = new Handler(Looper.getMainLooper());

            ExecutorC0509a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f41665a.post(runnable);
            }
        }

        a() {
            super(true);
        }

        @Override // dp.u
        public Executor c() {
            return new ExecutorC0509a();
        }

        @Override // dp.u
        Object h(Method method, Class<?> cls, Object obj, Object... objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.h(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    u(boolean z10) {
        this.f41663a = z10;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z10) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f41664b = constructor;
    }

    private static u f() {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            return new a();
        }
        return new u(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u g() {
        return f41662c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<? extends c.a> a(Executor executor) {
        g gVar = new g(executor);
        if (this.f41663a) {
            return Arrays.asList(e.f41557a, gVar);
        }
        return Collections.singletonList(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        if (this.f41663a) {
            return 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Executor c() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<? extends f.a> d() {
        if (this.f41663a) {
            return Collections.singletonList(n.f41615a);
        }
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f41663a ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object h(Method method, Class<?> cls, Object obj, Object... objArr) {
        MethodHandles.Lookup lookup;
        MethodHandle unreflectSpecial;
        MethodHandle bindTo;
        Object invokeWithArguments;
        Constructor<MethodHandles.Lookup> constructor = this.f41664b;
        if (constructor == null) {
            lookup = MethodHandles.lookup();
        } else {
            lookup = p.a(constructor.newInstance(cls, -1));
        }
        unreflectSpecial = lookup.unreflectSpecial(method, cls);
        bindTo = unreflectSpecial.bindTo(obj);
        invokeWithArguments = bindTo.invokeWithArguments(objArr);
        return invokeWithArguments;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(Method method) {
        if (this.f41663a && method.isDefault()) {
            return true;
        }
        return false;
    }
}
