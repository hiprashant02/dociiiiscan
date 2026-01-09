package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.c;
import com.google.gson.internal.h;
import com.google.gson.internal.j;
import com.google.gson.internal.k;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class ReflectiveTypeAdapterFactory implements q {

    /* renamed from: a  reason: collision with root package name */
    private final c f19971a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.gson.c f19972b;

    /* renamed from: c  reason: collision with root package name */
    private final Excluder f19973c;

    /* renamed from: d  reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f19974d;

    /* renamed from: e  reason: collision with root package name */
    private final List<ReflectionAccessFilter> f19975e;

    /* loaded from: classes2.dex */
    public static abstract class Adapter<T, A> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        final Map<String, b> f19976a;

        Adapter(Map<String, b> map) {
            this.f19976a = map;
        }

        abstract A a();

        abstract T b(A a10);

        abstract void c(A a10, com.google.gson.stream.a aVar, b bVar);

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            A a10 = a();
            try {
                aVar.beginObject();
                while (aVar.hasNext()) {
                    b bVar = this.f19976a.get(aVar.nextName());
                    if (bVar != null && bVar.f19995e) {
                        c(a10, aVar, bVar);
                    }
                    aVar.skipValue();
                }
                aVar.endObject();
                return b(a10);
            } catch (IllegalAccessException e10) {
                throw od.a.e(e10);
            } catch (IllegalStateException e11) {
                throw new JsonSyntaxException(e11);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.b bVar, T t10) {
            if (t10 == null) {
                bVar.x();
                return;
            }
            bVar.f();
            try {
                for (b bVar2 : this.f19976a.values()) {
                    bVar2.c(bVar, t10);
                }
                bVar.q();
            } catch (IllegalAccessException e10) {
                throw od.a.e(e10);
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* renamed from: e  reason: collision with root package name */
        static final Map<Class<?>, Object> f19978e = f();

        /* renamed from: b  reason: collision with root package name */
        private final Constructor<T> f19979b;

        /* renamed from: c  reason: collision with root package name */
        private final Object[] f19980c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<String, Integer> f19981d;

        RecordAdapter(Class<T> cls, Map<String, b> map, boolean z10) {
            super(map);
            this.f19981d = new HashMap();
            Constructor<T> i10 = od.a.i(cls);
            this.f19979b = i10;
            if (z10) {
                ReflectiveTypeAdapterFactory.b(null, i10);
            } else {
                od.a.l(i10);
            }
            String[] j10 = od.a.j(cls);
            for (int i11 = 0; i11 < j10.length; i11++) {
                this.f19981d.put(j10[i11], Integer.valueOf(i11));
            }
            Class<?>[] parameterTypes = this.f19979b.getParameterTypes();
            this.f19980c = new Object[parameterTypes.length];
            for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                this.f19980c[i12] = f19978e.get(parameterTypes[i12]);
            }
        }

        private static Map<Class<?>, Object> f() {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(0.0f));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, (char) 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            return hashMap;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: d */
        public Object[] a() {
            return (Object[]) this.f19980c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: e */
        public T b(Object[] objArr) {
            try {
                return this.f19979b.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                throw od.a.e(e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + od.a.c(this.f19979b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + od.a.c(this.f19979b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + od.a.c(this.f19979b) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: g */
        public void c(Object[] objArr, com.google.gson.stream.a aVar, b bVar) {
            Integer num = this.f19981d.get(bVar.f19993c);
            if (num != null) {
                bVar.a(aVar, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + od.a.c(this.f19979b) + "' for field with name '" + bVar.f19993c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends b {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f19982f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Method f19983g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ boolean f19984h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f19985i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Gson f19986j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f19987k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f19988l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f19989m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Field field, boolean z10, boolean z11, boolean z12, Method method, boolean z13, TypeAdapter typeAdapter, Gson gson, com.google.gson.reflect.a aVar, boolean z14, boolean z15) {
            super(str, field, z10, z11);
            this.f19982f = z12;
            this.f19983g = method;
            this.f19984h = z13;
            this.f19985i = typeAdapter;
            this.f19986j = gson;
            this.f19987k = aVar;
            this.f19988l = z14;
            this.f19989m = z15;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        void a(com.google.gson.stream.a aVar, int i10, Object[] objArr) {
            Object read = this.f19985i.read(aVar);
            if (read == null && this.f19988l) {
                throw new JsonParseException("null is not allowed as value for record component '" + this.f19993c + "' of primitive type; at path " + aVar.getPath());
            }
            objArr[i10] = read;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        void b(com.google.gson.stream.a aVar, Object obj) {
            Object read = this.f19985i.read(aVar);
            if (read != null || !this.f19988l) {
                if (this.f19982f) {
                    ReflectiveTypeAdapterFactory.b(obj, this.f19992b);
                } else if (this.f19989m) {
                    String g10 = od.a.g(this.f19992b, false);
                    throw new JsonIOException("Cannot set value of 'static final' " + g10);
                }
                this.f19992b.set(obj, read);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        void c(com.google.gson.stream.b bVar, Object obj) {
            Object obj2;
            TypeAdapter typeAdapterRuntimeTypeWrapper;
            if (!this.f19994d) {
                return;
            }
            if (this.f19982f) {
                Method method = this.f19983g;
                if (method == null) {
                    ReflectiveTypeAdapterFactory.b(obj, this.f19992b);
                } else {
                    ReflectiveTypeAdapterFactory.b(obj, method);
                }
            }
            Method method2 = this.f19983g;
            if (method2 != null) {
                try {
                    obj2 = method2.invoke(obj, new Object[0]);
                } catch (InvocationTargetException e10) {
                    String g10 = od.a.g(this.f19983g, false);
                    throw new JsonIOException("Accessor " + g10 + " threw exception", e10.getCause());
                }
            } else {
                obj2 = this.f19992b.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            bVar.v(this.f19991a);
            if (this.f19984h) {
                typeAdapterRuntimeTypeWrapper = this.f19985i;
            } else {
                typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(this.f19986j, this.f19985i, this.f19987k.getType());
            }
            typeAdapterRuntimeTypeWrapper.write(bVar, obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final String f19991a;

        /* renamed from: b  reason: collision with root package name */
        final Field f19992b;

        /* renamed from: c  reason: collision with root package name */
        final String f19993c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f19994d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f19995e;

        protected b(String str, Field field, boolean z10, boolean z11) {
            this.f19991a = str;
            this.f19992b = field;
            this.f19993c = field.getName();
            this.f19994d = z10;
            this.f19995e = z11;
        }

        abstract void a(com.google.gson.stream.a aVar, int i10, Object[] objArr);

        abstract void b(com.google.gson.stream.a aVar, Object obj);

        abstract void c(com.google.gson.stream.b bVar, Object obj);
    }

    public ReflectiveTypeAdapterFactory(c cVar, com.google.gson.c cVar2, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List<ReflectionAccessFilter> list) {
        this.f19971a = cVar;
        this.f19972b = cVar2;
        this.f19973c = excluder;
        this.f19974d = jsonAdapterAnnotationTypeAdapterFactory;
        this.f19975e = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <M extends AccessibleObject & Member> void b(Object obj, M m10) {
        if (Modifier.isStatic(m10.getModifiers())) {
            obj = null;
        }
        if (k.a(m10, obj)) {
            return;
        }
        String g10 = od.a.g(m10, true);
        throw new JsonIOException(g10 + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private b c(Gson gson, Field field, Method method, String str, com.google.gson.reflect.a<?> aVar, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        TypeAdapter<?> typeAdapter;
        boolean z14;
        boolean a10 = j.a(aVar.getRawType());
        int modifiers = field.getModifiers();
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z13 = true;
        } else {
            z13 = false;
        }
        md.b bVar = (md.b) field.getAnnotation(md.b.class);
        if (bVar != null) {
            typeAdapter = this.f19974d.a(this.f19971a, gson, aVar, bVar);
        } else {
            typeAdapter = null;
        }
        if (typeAdapter != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (typeAdapter == null) {
            typeAdapter = gson.q(aVar);
        }
        return new a(str, field, z10, z11, z12, method, z14, typeAdapter, gson, aVar, a10, z13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    private Map<String, b> d(Gson gson, com.google.gson.reflect.a<?> aVar, Class<?> cls, boolean z10, boolean z11) {
        boolean z12;
        Method method;
        b bVar;
        int i10;
        int i11;
        boolean z13;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        com.google.gson.reflect.a<?> aVar2 = aVar;
        boolean z14 = z10;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            boolean z15 = true;
            boolean z16 = false;
            if (cls2 != cls && declaredFields.length > 0) {
                ReflectionAccessFilter.FilterResult b10 = k.b(reflectiveTypeAdapterFactory.f19975e, cls2);
                if (b10 != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                    z14 = b10 == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
                } else {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls2 + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
            }
            boolean z17 = z14;
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                Field field = declaredFields[i12];
                boolean f10 = reflectiveTypeAdapterFactory.f(field, z15);
                boolean f11 = reflectiveTypeAdapterFactory.f(field, z16);
                if (f10 || f11) {
                    b bVar2 = null;
                    if (!z11) {
                        z12 = f11;
                        method = null;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        method = null;
                        z12 = z16;
                    } else {
                        Method h10 = od.a.h(cls2, field);
                        if (!z17) {
                            od.a.l(h10);
                        }
                        if (h10.getAnnotation(md.c.class) != null && field.getAnnotation(md.c.class) == null) {
                            throw new JsonIOException("@SerializedName on " + od.a.g(h10, z16) + " is not supported");
                        }
                        z12 = f11;
                        method = h10;
                    }
                    if (!z17 && method == null) {
                        od.a.l(field);
                    }
                    Type o10 = com.google.gson.internal.b.o(aVar2.getType(), cls2, field.getGenericType());
                    List<String> e10 = reflectiveTypeAdapterFactory.e(field);
                    int size = e10.size();
                    int i13 = z16;
                    while (i13 < size) {
                        String str = e10.get(i13);
                        boolean z18 = i13 != 0 ? z16 : f10;
                        int i14 = i13;
                        b bVar3 = bVar2;
                        int i15 = size;
                        List<String> list = e10;
                        Field field2 = field;
                        int i16 = i12;
                        int i17 = length;
                        boolean z19 = z16;
                        bVar2 = bVar3 == null ? (b) linkedHashMap.put(str, c(gson, field, method, str, com.google.gson.reflect.a.get(o10), z18, z12, z17)) : bVar3;
                        f10 = z18;
                        i12 = i16;
                        size = i15;
                        e10 = list;
                        field = field2;
                        length = i17;
                        z16 = z19;
                        i13 = i14 + 1;
                    }
                    Field field3 = field;
                    i10 = i12;
                    i11 = length;
                    z13 = z16;
                    if (bVar2 != null) {
                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + bVar.f19991a + "'; conflict is caused by fields " + od.a.f(bVar.f19992b) + " and " + od.a.f(field3));
                    }
                } else {
                    i10 = i12;
                    i11 = length;
                    z13 = z16;
                }
                i12 = i10 + 1;
                z15 = true;
                reflectiveTypeAdapterFactory = this;
                length = i11;
                z16 = z13;
            }
            aVar2 = com.google.gson.reflect.a.get(com.google.gson.internal.b.o(aVar2.getType(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.getRawType();
            reflectiveTypeAdapterFactory = this;
            z14 = z17;
        }
        return linkedHashMap;
    }

    private List<String> e(Field field) {
        md.c cVar = (md.c) field.getAnnotation(md.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f19972b.translateName(field));
        }
        String value = cVar.value();
        String[] alternate = cVar.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        Collections.addAll(arrayList, alternate);
        return arrayList;
    }

    private boolean f(Field field, boolean z10) {
        if (!this.f19973c.b(field.getType(), z10) && !this.f19973c.e(field, z10)) {
            return true;
        }
        return false;
    }

    @Override // com.google.gson.q
    public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
        boolean z10;
        Class<? super T> rawType = aVar.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        ReflectionAccessFilter.FilterResult b10 = k.b(this.f19975e, rawType);
        if (b10 != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            if (b10 == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = z10;
            if (od.a.k(rawType)) {
                return new RecordAdapter(rawType, d(gson, aVar, rawType, z11, true), z11);
            }
            return new FieldReflectionAdapter(this.f19971a.b(aVar), d(gson, aVar, rawType, z11, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* loaded from: classes2.dex */
    private static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* renamed from: b  reason: collision with root package name */
        private final h<T> f19977b;

        FieldReflectionAdapter(h<T> hVar, Map<String, b> map) {
            super(map);
            this.f19977b = hVar;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        T a() {
            return this.f19977b.construct();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        void c(T t10, com.google.gson.stream.a aVar, b bVar) {
            bVar.b(aVar, t10);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        T b(T t10) {
            return t10;
        }
    }
}
