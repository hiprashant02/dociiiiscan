package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: ClassesInfoCache.java */
@Deprecated
/* loaded from: classes.dex */
final class b {

    /* renamed from: c  reason: collision with root package name */
    static b f5702c = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, a> f5703a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Boolean> f5704b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<Lifecycle.Event, List<C0076b>> f5705a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Map<C0076b, Lifecycle.Event> f5706b;

        a(Map<C0076b, Lifecycle.Event> map) {
            this.f5706b = map;
            for (Map.Entry<C0076b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<C0076b> list = this.f5705a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f5705a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        private static void b(List<C0076b> list, l lVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(lVar, event, obj);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(l lVar, Lifecycle.Event event, Object obj) {
            b(this.f5705a.get(event), lVar, event, obj);
            b(this.f5705a.get(Lifecycle.Event.ON_ANY), lVar, event, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassesInfoCache.java */
    @Deprecated
    /* renamed from: androidx.lifecycle.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0076b {

        /* renamed from: a  reason: collision with root package name */
        final int f5707a;

        /* renamed from: b  reason: collision with root package name */
        final Method f5708b;

        C0076b(int i10, Method method) {
            this.f5707a = i10;
            this.f5708b = method;
            method.setAccessible(true);
        }

        void a(l lVar, Lifecycle.Event event, Object obj) {
            try {
                int i10 = this.f5707a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            this.f5708b.invoke(obj, lVar, event);
                            return;
                        }
                        return;
                    }
                    this.f5708b.invoke(obj, lVar);
                    return;
                }
                this.f5708b.invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0076b)) {
                return false;
            }
            C0076b c0076b = (C0076b) obj;
            if (this.f5707a == c0076b.f5707a && this.f5708b.getName().equals(c0076b.f5708b.getName())) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f5707a * 31) + this.f5708b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i10;
        a c10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (c10 = c(superclass)) != null) {
            hashMap.putAll(c10.f5706b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0076b, Lifecycle.Event> entry : c(cls2).f5706b.entrySet()) {
                e(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            v vVar = (v) method.getAnnotation(v.class);
            if (vVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (l.class.isAssignableFrom(parameterTypes[0])) {
                        i10 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i10 = 0;
                }
                Lifecycle.Event value = vVar.value();
                if (parameterTypes.length > 1) {
                    if (Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == Lifecycle.Event.ON_ANY) {
                            i10 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    e(hashMap, new C0076b(i10, method), value, cls);
                    z10 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f5703a.put(cls, aVar);
        this.f5704b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map<C0076b, Lifecycle.Event> map, C0076b c0076b, Lifecycle.Event event, Class<?> cls) {
        Lifecycle.Event event2 = map.get(c0076b);
        if (event2 != null && event != event2) {
            Method method = c0076b.f5708b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(c0076b, event);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c(Class<?> cls) {
        a aVar = this.f5703a.get(cls);
        if (aVar != null) {
            return aVar;
        }
        return a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Class<?> cls) {
        Boolean bool = this.f5704b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b10 = b(cls);
        for (Method method : b10) {
            if (((v) method.getAnnotation(v.class)) != null) {
                a(cls, b10);
                return true;
            }
        }
        this.f5704b.put(cls, Boolean.FALSE);
        return false;
    }
}
