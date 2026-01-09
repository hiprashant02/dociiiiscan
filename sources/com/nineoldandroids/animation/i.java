package com.nineoldandroids.animation;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PropertyValuesHolder.java */
/* loaded from: classes2.dex */
public class i implements Cloneable {

    /* renamed from: k  reason: collision with root package name */
    private static final j f40351k = new d();

    /* renamed from: l  reason: collision with root package name */
    private static final j f40352l = new com.nineoldandroids.animation.b();

    /* renamed from: m  reason: collision with root package name */
    private static Class[] f40353m;

    /* renamed from: n  reason: collision with root package name */
    private static Class[] f40354n;

    /* renamed from: o  reason: collision with root package name */
    private static Class[] f40355o;

    /* renamed from: p  reason: collision with root package name */
    private static final HashMap<Class, HashMap<String, Method>> f40356p;

    /* renamed from: q  reason: collision with root package name */
    private static final HashMap<Class, HashMap<String, Method>> f40357q;

    /* renamed from: a  reason: collision with root package name */
    String f40358a;

    /* renamed from: b  reason: collision with root package name */
    protected uh.c f40359b;

    /* renamed from: c  reason: collision with root package name */
    Method f40360c;

    /* renamed from: d  reason: collision with root package name */
    private Method f40361d;

    /* renamed from: e  reason: collision with root package name */
    Class f40362e;

    /* renamed from: f  reason: collision with root package name */
    f f40363f;

    /* renamed from: g  reason: collision with root package name */
    final ReentrantReadWriteLock f40364g;

    /* renamed from: h  reason: collision with root package name */
    final Object[] f40365h;

    /* renamed from: i  reason: collision with root package name */
    private j f40366i;

    /* renamed from: j  reason: collision with root package name */
    private Object f40367j;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f40353m = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f40354n = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f40355o = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f40356p = new HashMap<>();
        f40357q = new HashMap<>();
    }

    static String d(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            char upperCase = Character.toUpperCase(str2.charAt(0));
            String substring = str2.substring(1);
            return str + upperCase + substring;
        }
        return str;
    }

    private Method e(Class cls, String str, Class cls2) {
        Class<?>[] clsArr;
        String d10 = d(str, this.f40358a);
        Method method = null;
        if (cls2 == null) {
            try {
                return cls.getMethod(d10, null);
            } catch (NoSuchMethodException e10) {
                try {
                    method = cls.getDeclaredMethod(d10, null);
                    method.setAccessible(true);
                } catch (NoSuchMethodException unused) {
                    Log.e("PropertyValuesHolder", "Couldn't find no-arg method for property " + this.f40358a + ": " + e10);
                }
            }
        } else {
            Class<?>[] clsArr2 = new Class[1];
            if (this.f40362e.equals(Float.class)) {
                clsArr = f40353m;
            } else if (this.f40362e.equals(Integer.class)) {
                clsArr = f40354n;
            } else {
                clsArr = this.f40362e.equals(Double.class) ? f40355o : new Class[]{this.f40362e};
            }
            for (Class<?> cls3 : clsArr) {
                clsArr2[0] = cls3;
                try {
                    try {
                        Method method2 = cls.getMethod(d10, clsArr2);
                        this.f40362e = cls3;
                        return method2;
                    } catch (NoSuchMethodException unused2) {
                        method = cls.getDeclaredMethod(d10, clsArr2);
                        method.setAccessible(true);
                        this.f40362e = cls3;
                        return method;
                    }
                } catch (NoSuchMethodException unused3) {
                }
            }
            Log.e("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.f40358a + " with value type " + this.f40362e);
        }
        return method;
    }

    public static i i(String str, float... fArr) {
        return new b(str, fArr);
    }

    public static i j(uh.c<?, Float> cVar, float... fArr) {
        return new b(cVar, fArr);
    }

    private void q(Class cls) {
        this.f40361d = t(cls, f40357q, "get", null);
    }

    private Method t(Class cls, HashMap<Class, HashMap<String, Method>> hashMap, String str, Class cls2) {
        Method method;
        try {
            this.f40364g.writeLock().lock();
            HashMap<String, Method> hashMap2 = hashMap.get(cls);
            if (hashMap2 != null) {
                method = hashMap2.get(this.f40358a);
            } else {
                method = null;
            }
            if (method == null) {
                method = e(cls, str, cls2);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(cls, hashMap2);
                }
                hashMap2.put(this.f40358a, method);
            }
            return method;
        } finally {
            this.f40364g.writeLock().unlock();
        }
    }

    private void v(Object obj, e eVar) {
        uh.c cVar = this.f40359b;
        if (cVar != null) {
            eVar.j(cVar.a(obj));
        }
        try {
            if (this.f40361d == null) {
                q(obj.getClass());
            }
            eVar.j(this.f40361d.invoke(obj, new Object[0]));
        } catch (IllegalAccessException e10) {
            Log.e("PropertyValuesHolder", e10.toString());
        } catch (InvocationTargetException e11) {
            Log.e("PropertyValuesHolder", e11.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f10) {
        this.f40367j = this.f40363f.b(f10);
    }

    @Override // 
    /* renamed from: b */
    public i clone() {
        try {
            i iVar = (i) super.clone();
            iVar.f40358a = this.f40358a;
            iVar.f40359b = this.f40359b;
            iVar.f40363f = this.f40363f.a();
            iVar.f40366i = this.f40366i;
            return iVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    Object c() {
        return this.f40367j;
    }

    public String g() {
        return this.f40358a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        j jVar;
        if (this.f40366i == null) {
            Class cls = this.f40362e;
            if (cls == Integer.class) {
                jVar = f40351k;
            } else if (cls == Float.class) {
                jVar = f40352l;
            } else {
                jVar = null;
            }
            this.f40366i = jVar;
        }
        j jVar2 = this.f40366i;
        if (jVar2 != null) {
            this.f40363f.d(jVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Object obj) {
        uh.c cVar = this.f40359b;
        if (cVar != null) {
            cVar.c(obj, c());
        }
        if (this.f40360c != null) {
            try {
                this.f40365h[0] = c();
                this.f40360c.invoke(obj, this.f40365h);
            } catch (IllegalAccessException e10) {
                Log.e("PropertyValuesHolder", e10.toString());
            } catch (InvocationTargetException e11) {
                Log.e("PropertyValuesHolder", e11.toString());
            }
        }
    }

    public void l(float... fArr) {
        this.f40362e = Float.TYPE;
        this.f40363f = f.c(fArr);
    }

    public void m(uh.c cVar) {
        this.f40359b = cVar;
    }

    public void o(String str) {
        this.f40358a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(Object obj) {
        ArrayList<e> arrayList = this.f40363f.f40335e;
        v(obj, arrayList.get(arrayList.size() - 1));
    }

    void r(Class cls) {
        this.f40360c = t(cls, f40356p, "set", this.f40362e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(Object obj) {
        uh.c cVar = this.f40359b;
        if (cVar != null) {
            try {
                cVar.a(obj);
                Iterator<e> it2 = this.f40363f.f40335e.iterator();
                while (it2.hasNext()) {
                    e next = it2.next();
                    if (!next.e()) {
                        next.j(this.f40359b.a(obj));
                    }
                }
                return;
            } catch (ClassCastException unused) {
                Log.e("PropertyValuesHolder", "No such property (" + this.f40359b.b() + ") on target object " + obj + ". Trying reflection instead");
                this.f40359b = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.f40360c == null) {
            r(cls);
        }
        Iterator<e> it3 = this.f40363f.f40335e.iterator();
        while (it3.hasNext()) {
            e next2 = it3.next();
            if (!next2.e()) {
                if (this.f40361d == null) {
                    q(cls);
                }
                try {
                    next2.j(this.f40361d.invoke(obj, new Object[0]));
                } catch (IllegalAccessException e10) {
                    Log.e("PropertyValuesHolder", e10.toString());
                } catch (InvocationTargetException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                }
            }
        }
    }

    public String toString() {
        return this.f40358a + ": " + this.f40363f.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(Object obj) {
        v(obj, this.f40363f.f40335e.get(0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PropertyValuesHolder.java */
    /* loaded from: classes2.dex */
    public static class b extends i {

        /* renamed from: r  reason: collision with root package name */
        private uh.a f40368r;

        /* renamed from: s  reason: collision with root package name */
        c f40369s;

        /* renamed from: t  reason: collision with root package name */
        float f40370t;

        public b(String str, float... fArr) {
            super(str);
            l(fArr);
        }

        @Override // com.nineoldandroids.animation.i
        void a(float f10) {
            this.f40370t = this.f40369s.f(f10);
        }

        @Override // com.nineoldandroids.animation.i
        Object c() {
            return Float.valueOf(this.f40370t);
        }

        @Override // com.nineoldandroids.animation.i
        void k(Object obj) {
            uh.a aVar = this.f40368r;
            if (aVar != null) {
                aVar.e(obj, this.f40370t);
                return;
            }
            uh.c cVar = this.f40359b;
            if (cVar != null) {
                cVar.c(obj, Float.valueOf(this.f40370t));
            } else if (this.f40360c != null) {
                try {
                    this.f40365h[0] = Float.valueOf(this.f40370t);
                    this.f40360c.invoke(obj, this.f40365h);
                } catch (IllegalAccessException e10) {
                    Log.e("PropertyValuesHolder", e10.toString());
                } catch (InvocationTargetException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                }
            }
        }

        @Override // com.nineoldandroids.animation.i
        public void l(float... fArr) {
            super.l(fArr);
            this.f40369s = (c) this.f40363f;
        }

        @Override // com.nineoldandroids.animation.i
        void r(Class cls) {
            if (this.f40359b != null) {
                return;
            }
            super.r(cls);
        }

        @Override // com.nineoldandroids.animation.i
        /* renamed from: w */
        public b clone() {
            b bVar = (b) super.clone();
            bVar.f40369s = (c) bVar.f40363f;
            return bVar;
        }

        public b(uh.c cVar, float... fArr) {
            super(cVar);
            l(fArr);
            if (cVar instanceof uh.a) {
                this.f40368r = (uh.a) this.f40359b;
            }
        }
    }

    private i(String str) {
        this.f40360c = null;
        this.f40361d = null;
        this.f40363f = null;
        this.f40364g = new ReentrantReadWriteLock();
        this.f40365h = new Object[1];
        this.f40358a = str;
    }

    private i(uh.c cVar) {
        this.f40360c = null;
        this.f40361d = null;
        this.f40363f = null;
        this.f40364g = new ReentrantReadWriteLock();
        this.f40365h = new Object[1];
        this.f40359b = cVar;
        if (cVar != null) {
            this.f40358a = cVar.b();
        }
    }
}
