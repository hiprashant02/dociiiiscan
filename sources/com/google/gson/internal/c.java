package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
/* compiled from: ConstructorConstructor.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, com.google.gson.e<?>> f20071a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f20072b;

    /* renamed from: c  reason: collision with root package name */
    private final List<ReflectionAccessFilter> f20073c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class a<T> implements com.google.gson.internal.h<T> {
        a() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class b<T> implements com.google.gson.internal.h<T> {
        b() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: com.google.gson.internal.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0374c<T> implements com.google.gson.internal.h<T> {
        C0374c() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class d<T> implements com.google.gson.internal.h<T> {
        d() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class e<T> implements com.google.gson.internal.h<T> {
        e() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class f<T> implements com.google.gson.internal.h<T> {
        f() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class g<T> implements com.google.gson.internal.h<T> {
        g() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class h<T> implements com.google.gson.internal.h<T> {
        h() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class i<T> implements com.google.gson.internal.h<T> {
        i() {
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) new com.google.gson.internal.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class j<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f20074a;

        j(Class cls) {
            this.f20074a = cls;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            try {
                return (T) com.google.gson.internal.m.f20128a.d(this.f20074a);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to create instance of " + this.f20074a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    class k<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.e f20076a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f20077b;

        k(com.google.gson.e eVar, Type type) {
            this.f20076a = eVar;
            this.f20077b = type;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) this.f20076a.a(this.f20077b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class l<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20079a;

        l(String str) {
            this.f20079a = str;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            throw new JsonIOException(this.f20079a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    class m<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.e f20081a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f20082b;

        m(com.google.gson.e eVar, Type type) {
            this.f20081a = eVar;
            this.f20082b = type;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            return (T) this.f20081a.a(this.f20082b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    class n<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20084a;

        n(String str) {
            this.f20084a = str;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            throw new JsonIOException(this.f20084a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    class o<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20086a;

        o(String str) {
            this.f20086a = str;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            throw new JsonIOException(this.f20086a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class p<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f20088a;

        p(Type type) {
            this.f20088a = type;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            Type type = this.f20088a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return (T) EnumSet.noneOf((Class) type2);
                }
                throw new JsonIOException("Invalid EnumSet type: " + this.f20088a.toString());
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f20088a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class q<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f20089a;

        q(Type type) {
            this.f20089a = type;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            Type type = this.f20089a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return (T) new EnumMap((Class) type2);
                }
                throw new JsonIOException("Invalid EnumMap type: " + this.f20089a.toString());
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f20089a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class r<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20090a;

        r(String str) {
            this.f20090a = str;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            throw new JsonIOException(this.f20090a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class s<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20091a;

        s(String str) {
            this.f20091a = str;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            throw new JsonIOException(this.f20091a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class t<T> implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Constructor f20092a;

        t(Constructor constructor) {
            this.f20092a = constructor;
        }

        @Override // com.google.gson.internal.h
        public T construct() {
            try {
                return (T) this.f20092a.newInstance(new Object[0]);
            } catch (IllegalAccessException e10) {
                throw od.a.e(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + od.a.c(this.f20092a) + "' with no args", e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + od.a.c(this.f20092a) + "' with no args", e12.getCause());
            }
        }
    }

    public c(Map<Type, com.google.gson.e<?>> map, boolean z10, List<ReflectionAccessFilter> list) {
        this.f20071a = map;
        this.f20072b = z10;
        this.f20073c = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        } else if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
        } else {
            return null;
        }
    }

    private static <T> com.google.gson.internal.h<T> c(Class<? super T> cls, ReflectionAccessFilter.FilterResult filterResult) {
        String m10;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        boolean z10 = false;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            ReflectionAccessFilter.FilterResult filterResult2 = ReflectionAccessFilter.FilterResult.ALLOW;
            if (filterResult == filterResult2 || (com.google.gson.internal.k.a(declaredConstructor, null) && (filterResult != ReflectionAccessFilter.FilterResult.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                z10 = true;
            }
            if (!z10) {
                return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
            } else if (filterResult == filterResult2 && (m10 = od.a.m(declaredConstructor)) != null) {
                return new s(m10);
            } else {
                return new t(declaredConstructor);
            }
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> com.google.gson.internal.h<T> d(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new C0374c();
            }
            return new d();
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new e();
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new f();
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new g();
            }
            if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(com.google.gson.reflect.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                return new h();
            }
            return new i();
        } else {
            return null;
        }
    }

    private static <T> com.google.gson.internal.h<T> e(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    private <T> com.google.gson.internal.h<T> f(Class<? super T> cls) {
        if (this.f20072b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> com.google.gson.internal.h<T> b(com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        com.google.gson.e<?> eVar = this.f20071a.get(type);
        if (eVar != null) {
            return new k(eVar, type);
        }
        com.google.gson.e<?> eVar2 = this.f20071a.get(rawType);
        if (eVar2 != null) {
            return new m(eVar2, type);
        }
        com.google.gson.internal.h<T> e10 = e(type, rawType);
        if (e10 != null) {
            return e10;
        }
        ReflectionAccessFilter.FilterResult b10 = com.google.gson.internal.k.b(this.f20073c, rawType);
        com.google.gson.internal.h<T> c10 = c(rawType, b10);
        if (c10 != null) {
            return c10;
        }
        com.google.gson.internal.h<T> d10 = d(type, rawType);
        if (d10 != null) {
            return d10;
        }
        String a10 = a(rawType);
        if (a10 != null) {
            return new n(a10);
        }
        if (b10 == ReflectionAccessFilter.FilterResult.ALLOW) {
            return f(rawType);
        }
        return new o("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f20071a.toString();
    }
}
