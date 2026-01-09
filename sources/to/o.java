package to;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SubscriberMethodFinder.java */
/* loaded from: classes5.dex */
public class o {

    /* renamed from: d  reason: collision with root package name */
    private static final Map<Class<?>, List<n>> f53237d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final a[] f53238e = new a[4];

    /* renamed from: a  reason: collision with root package name */
    private List<uo.b> f53239a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f53240b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f53241c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SubscriberMethodFinder.java */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final List<n> f53242a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        final Map<Class, Object> f53243b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        final Map<String, Class> f53244c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        final StringBuilder f53245d = new StringBuilder(128);

        /* renamed from: e  reason: collision with root package name */
        Class<?> f53246e;

        /* renamed from: f  reason: collision with root package name */
        Class<?> f53247f;

        /* renamed from: g  reason: collision with root package name */
        boolean f53248g;

        a() {
        }

        private boolean b(Method method, Class<?> cls) {
            this.f53245d.setLength(0);
            this.f53245d.append(method.getName());
            StringBuilder sb2 = this.f53245d;
            sb2.append('>');
            sb2.append(cls.getName());
            String sb3 = this.f53245d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f53244c.put(sb3, declaringClass);
            if (put != null && !put.isAssignableFrom(declaringClass)) {
                this.f53244c.put(sb3, put);
                return false;
            }
            return true;
        }

        boolean a(Method method, Class<?> cls) {
            Object put = this.f53243b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (b((Method) put, cls)) {
                    this.f53243b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return b(method, cls);
        }

        void c(Class<?> cls) {
            this.f53247f = cls;
            this.f53246e = cls;
            this.f53248g = false;
        }

        void d() {
            if (this.f53248g) {
                this.f53247f = null;
                return;
            }
            Class<? super Object> superclass = this.f53247f.getSuperclass();
            this.f53247f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f53247f = null;
            }
        }

        void e() {
            this.f53242a.clear();
            this.f53243b.clear();
            this.f53244c.clear();
            this.f53245d.setLength(0);
            this.f53246e = null;
            this.f53247f = null;
            this.f53248g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(List<uo.b> list, boolean z10, boolean z11) {
        this.f53239a = list;
        this.f53240b = z10;
        this.f53241c = z11;
    }

    private List<n> b(Class<?> cls) {
        a g10 = g();
        g10.c(cls);
        while (g10.f53247f != null) {
            f(g10);
            d(g10);
            g10.d();
        }
        return e(g10);
    }

    private List<n> c(Class<?> cls) {
        a g10 = g();
        g10.c(cls);
        while (g10.f53247f != null) {
            d(g10);
            g10.d();
        }
        return e(g10);
    }

    private void d(a aVar) {
        Method[] methods;
        try {
            methods = aVar.f53247f.getDeclaredMethods();
        } catch (Throwable unused) {
            methods = aVar.f53247f.getMethods();
            aVar.f53248g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    l lVar = (l) method.getAnnotation(l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.f53242a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.f53240b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f53240b && method.isAnnotationPresent(l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    private List<n> e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f53242a);
        aVar.e();
        synchronized (f53238e) {
            int i10 = 0;
            while (true) {
                if (i10 >= 4) {
                    break;
                }
                a[] aVarArr = f53238e;
                if (aVarArr[i10] == null) {
                    aVarArr[i10] = aVar;
                    break;
                }
                i10++;
            }
        }
        return arrayList;
    }

    private uo.a f(a aVar) {
        aVar.getClass();
        List<uo.b> list = this.f53239a;
        if (list != null) {
            for (uo.b bVar : list) {
                bVar.a(aVar.f53247f);
            }
            return null;
        }
        return null;
    }

    private a g() {
        synchronized (f53238e) {
            for (int i10 = 0; i10 < 4; i10++) {
                a[] aVarArr = f53238e;
                a aVar = aVarArr[i10];
                if (aVar != null) {
                    aVarArr[i10] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<n> a(Class<?> cls) {
        List<n> b10;
        Map<Class<?>, List<n>> map = f53237d;
        List<n> list = map.get(cls);
        if (list != null) {
            return list;
        }
        if (this.f53241c) {
            b10 = c(cls);
        } else {
            b10 = b(cls);
        }
        if (!b10.isEmpty()) {
            map.put(cls, b10);
            return b10;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
