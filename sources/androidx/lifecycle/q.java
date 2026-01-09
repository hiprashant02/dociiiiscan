package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: Lifecycling.kt */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f5771a = new q();

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Class<?>, Integer> f5772b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<?>, List<Constructor<? extends e>>> f5773c = new HashMap();

    private q() {
    }

    private final e a(Constructor<? extends e> constructor, Object obj) {
        try {
            e newInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.r.f(newInstance, "{\n            constructo…tance(`object`)\n        }");
            return newInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor<? extends e> b(Class<?> cls) {
        String fullPackage;
        boolean z10;
        boolean z11;
        try {
            Package r02 = cls.getPackage();
            String name = cls.getCanonicalName();
            if (r02 != null) {
                fullPackage = r02.getName();
            } else {
                fullPackage = "";
            }
            kotlin.jvm.internal.r.f(fullPackage, "fullPackage");
            if (fullPackage.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                kotlin.jvm.internal.r.f(name, "name");
                name = name.substring(fullPackage.length() + 1);
                kotlin.jvm.internal.r.f(name, "this as java.lang.String).substring(startIndex)");
            }
            kotlin.jvm.internal.r.f(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c10 = c(name);
            if (fullPackage.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                c10 = fullPackage + '.' + c10;
            }
            Class<?> cls2 = Class.forName(c10);
            kotlin.jvm.internal.r.e(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
                return declaredConstructor;
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String className) {
        String G;
        kotlin.jvm.internal.r.g(className, "className");
        StringBuilder sb2 = new StringBuilder();
        G = kotlin.text.u.G(className, ".", "_", false, 4, null);
        sb2.append(G);
        sb2.append("_LifecycleAdapter");
        return sb2.toString();
    }

    private final int d(Class<?> cls) {
        Map<Class<?>, Integer> map = f5772b;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g10 = g(cls);
        map.put(cls, Integer.valueOf(g10));
        return g10;
    }

    private final boolean e(Class<?> cls) {
        if (cls != null && k.class.isAssignableFrom(cls)) {
            return true;
        }
        return false;
    }

    public static final i f(Object object) {
        kotlin.jvm.internal.r.g(object, "object");
        boolean z10 = object instanceof i;
        boolean z11 = object instanceof c;
        if (z10 && z11) {
            return new DefaultLifecycleObserverAdapter((c) object, (i) object);
        }
        if (z11) {
            return new DefaultLifecycleObserverAdapter((c) object, null);
        }
        if (z10) {
            return (i) object;
        }
        Class<?> cls = object.getClass();
        q qVar = f5771a;
        if (qVar.d(cls) == 2) {
            List<Constructor<? extends e>> list = f5773c.get(cls);
            kotlin.jvm.internal.r.d(list);
            List<Constructor<? extends e>> list2 = list;
            if (list2.size() == 1) {
                return new SingleGeneratedAdapterObserver(qVar.a(list2.get(0), object));
            }
            int size = list2.size();
            e[] eVarArr = new e[size];
            for (int i10 = 0; i10 < size; i10++) {
                eVarArr[i10] = f5771a.a(list2.get(i10), object);
            }
            return new CompositeGeneratedAdaptersObserver(eVarArr);
        }
        return new ReflectiveGenericLifecycleObserver(object);
    }

    private final int g(Class<?> cls) {
        ArrayList arrayList;
        List<Constructor<? extends e>> d10;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends e> b10 = b(cls);
        if (b10 != null) {
            Map<Class<?>, List<Constructor<? extends e>>> map = f5773c;
            d10 = yj.q.d(b10);
            map.put(cls, d10);
            return 2;
        } else if (b.f5702c.d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            if (e(superclass)) {
                kotlin.jvm.internal.r.f(superclass, "superclass");
                if (d(superclass) == 1) {
                    return 1;
                }
                List<Constructor<? extends e>> list = f5773c.get(superclass);
                kotlin.jvm.internal.r.d(list);
                arrayList = new ArrayList(list);
            } else {
                arrayList = null;
            }
            Class<?>[] interfaces = cls.getInterfaces();
            kotlin.jvm.internal.r.f(interfaces, "klass.interfaces");
            for (Class<?> intrface : interfaces) {
                if (e(intrface)) {
                    kotlin.jvm.internal.r.f(intrface, "intrface");
                    if (d(intrface) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    List<Constructor<? extends e>> list2 = f5773c.get(intrface);
                    kotlin.jvm.internal.r.d(list2);
                    arrayList.addAll(list2);
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f5773c.put(cls, arrayList);
            return 2;
        }
    }
}
