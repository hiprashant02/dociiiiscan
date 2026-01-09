package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
/* loaded from: classes2.dex */
public final class Gson {
    static final c A = FieldNamingPolicy.IDENTITY;
    static final p B = ToNumberPolicy.DOUBLE;
    static final p C = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* renamed from: z  reason: collision with root package name */
    static final String f19869z = null;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<Map<com.google.gson.reflect.a<?>, TypeAdapter<?>>> f19870a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap<com.google.gson.reflect.a<?>, TypeAdapter<?>> f19871b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.gson.internal.c f19872c;

    /* renamed from: d  reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f19873d;

    /* renamed from: e  reason: collision with root package name */
    final List<q> f19874e;

    /* renamed from: f  reason: collision with root package name */
    final Excluder f19875f;

    /* renamed from: g  reason: collision with root package name */
    final c f19876g;

    /* renamed from: h  reason: collision with root package name */
    final Map<Type, e<?>> f19877h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f19878i;

    /* renamed from: j  reason: collision with root package name */
    final boolean f19879j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f19880k;

    /* renamed from: l  reason: collision with root package name */
    final boolean f19881l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f19882m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f19883n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f19884o;

    /* renamed from: p  reason: collision with root package name */
    final boolean f19885p;

    /* renamed from: q  reason: collision with root package name */
    final String f19886q;

    /* renamed from: r  reason: collision with root package name */
    final int f19887r;

    /* renamed from: s  reason: collision with root package name */
    final int f19888s;

    /* renamed from: t  reason: collision with root package name */
    final LongSerializationPolicy f19889t;

    /* renamed from: u  reason: collision with root package name */
    final List<q> f19890u;

    /* renamed from: v  reason: collision with root package name */
    final List<q> f19891v;

    /* renamed from: w  reason: collision with root package name */
    final p f19892w;

    /* renamed from: x  reason: collision with root package name */
    final p f19893x;

    /* renamed from: y  reason: collision with root package name */
    final List<ReflectionAccessFilter> f19894y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.Gson$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 extends TypeAdapter<Number> {
        AnonymousClass1() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Double read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return Double.valueOf(aVar.nextDouble());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
                return;
            }
            double doubleValue = number.doubleValue();
            Gson.d(doubleValue);
            bVar.u0(doubleValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.Gson$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 extends TypeAdapter<Number> {
        AnonymousClass2() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Float read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return Float.valueOf((float) aVar.nextDouble());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
                return;
            }
            float floatValue = number.floatValue();
            Gson.d(floatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(floatValue);
            }
            bVar.G0(number);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.Gson$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass3 extends TypeAdapter<Number> {
        AnonymousClass3() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return Long.valueOf(aVar.nextLong());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
            } else {
                bVar.I0(number.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.Gson$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass4 extends TypeAdapter<AtomicLong> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f19897a;

        AnonymousClass4(TypeAdapter typeAdapter) {
            this.f19897a = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public AtomicLong read(com.google.gson.stream.a aVar) {
            return new AtomicLong(((Number) this.f19897a.read(aVar)).longValue());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, AtomicLong atomicLong) {
            this.f19897a.write(bVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.Gson$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass5 extends TypeAdapter<AtomicLongArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f19898a;

        AnonymousClass5(TypeAdapter typeAdapter) {
            this.f19898a = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public AtomicLongArray read(com.google.gson.stream.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.beginArray();
            while (aVar.hasNext()) {
                arrayList.add(Long.valueOf(((Number) this.f19898a.read(aVar)).longValue()));
            }
            aVar.endArray();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, AtomicLongArray atomicLongArray) {
            bVar.d();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f19898a.write(bVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            bVar.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class FutureTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private TypeAdapter<T> f19899a = null;

        FutureTypeAdapter() {
        }

        private TypeAdapter<T> b() {
            TypeAdapter<T> typeAdapter = this.f19899a;
            if (typeAdapter != null) {
                return typeAdapter;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
        public TypeAdapter<T> a() {
            return b();
        }

        public void c(TypeAdapter<T> typeAdapter) {
            if (this.f19899a == null) {
                this.f19899a = typeAdapter;
                return;
            }
            throw new AssertionError("Delegate is already set");
        }

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.a aVar) {
            return b().read(aVar);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.b bVar, T t10) {
            b().write(bVar, t10);
        }
    }

    public Gson() {
        this(Excluder.f19923g, A, Collections.emptyMap(), false, false, false, true, false, false, false, true, LongSerializationPolicy.DEFAULT, f19869z, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), B, C, Collections.emptyList());
    }

    private static void a(Object obj, com.google.gson.stream.a aVar) {
        if (obj != null) {
            try {
                if (aVar.peek() != JsonToken.END_DOCUMENT) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e10) {
                throw new JsonSyntaxException(e10);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            }
        }
    }

    private static TypeAdapter<AtomicLong> b(TypeAdapter<Number> typeAdapter) {
        return new AnonymousClass4(typeAdapter).nullSafe();
    }

    private static TypeAdapter<AtomicLongArray> c(TypeAdapter<Number> typeAdapter) {
        return new AnonymousClass5(typeAdapter).nullSafe();
    }

    static void d(double d10) {
        if (!Double.isNaN(d10) && !Double.isInfinite(d10)) {
            return;
        }
        throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    private TypeAdapter<Number> e(boolean z10) {
        if (z10) {
            return TypeAdapters.f20034v;
        }
        return new AnonymousClass1();
    }

    private TypeAdapter<Number> f(boolean z10) {
        if (z10) {
            return TypeAdapters.f20033u;
        }
        return new AnonymousClass2();
    }

    private static TypeAdapter<Number> t(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return TypeAdapters.f20032t;
        }
        return new AnonymousClass3();
    }

    public void A(i iVar, Appendable appendable) {
        try {
            z(iVar, v(com.google.gson.internal.l.c(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public void B(Object obj, Appendable appendable) {
        if (obj != null) {
            D(obj, obj.getClass(), appendable);
        } else {
            A(j.f20146a, appendable);
        }
    }

    public void C(Object obj, Type type, com.google.gson.stream.b bVar) {
        TypeAdapter q10 = q(com.google.gson.reflect.a.get(type));
        boolean t10 = bVar.t();
        bVar.o0(true);
        boolean s10 = bVar.s();
        bVar.c0(this.f19881l);
        boolean r10 = bVar.r();
        bVar.q0(this.f19878i);
        try {
            try {
                q10.write(bVar, obj);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            bVar.o0(t10);
            bVar.c0(s10);
            bVar.q0(r10);
        }
    }

    public void D(Object obj, Type type, Appendable appendable) {
        try {
            C(obj, type, v(com.google.gson.internal.l.c(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public i E(Object obj) {
        if (obj == null) {
            return j.f20146a;
        }
        return F(obj, obj.getClass());
    }

    public i F(Object obj, Type type) {
        com.google.gson.internal.bind.b bVar = new com.google.gson.internal.bind.b();
        C(obj, type, bVar);
        return bVar.X0();
    }

    public <T> T g(i iVar, com.google.gson.reflect.a<T> aVar) {
        if (iVar == null) {
            return null;
        }
        return (T) j(new com.google.gson.internal.bind.a(iVar), aVar);
    }

    public <T> T h(i iVar, Class<T> cls) {
        return (T) com.google.gson.internal.j.b(cls).cast(g(iVar, com.google.gson.reflect.a.get((Class) cls)));
    }

    public <T> T i(i iVar, Type type) {
        return (T) g(iVar, com.google.gson.reflect.a.get(type));
    }

    public <T> T j(com.google.gson.stream.a aVar, com.google.gson.reflect.a<T> aVar2) {
        boolean isLenient = aVar.isLenient();
        boolean z10 = true;
        aVar.setLenient(true);
        try {
            try {
                try {
                    aVar.peek();
                    z10 = false;
                    return q(aVar2).read(aVar);
                } catch (EOFException e10) {
                    if (z10) {
                        aVar.setLenient(isLenient);
                        return null;
                    }
                    throw new JsonSyntaxException(e10);
                } catch (AssertionError e11) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
                }
            } catch (IOException e12) {
                throw new JsonSyntaxException(e12);
            } catch (IllegalStateException e13) {
                throw new JsonSyntaxException(e13);
            }
        } finally {
            aVar.setLenient(isLenient);
        }
    }

    public <T> T k(Reader reader, com.google.gson.reflect.a<T> aVar) {
        com.google.gson.stream.a u10 = u(reader);
        T t10 = (T) j(u10, aVar);
        a(t10, u10);
        return t10;
    }

    public <T> T l(Reader reader, Class<T> cls) {
        return (T) com.google.gson.internal.j.b(cls).cast(k(reader, com.google.gson.reflect.a.get((Class) cls)));
    }

    public <T> T m(Reader reader, Type type) {
        return (T) k(reader, com.google.gson.reflect.a.get(type));
    }

    public <T> T n(String str, com.google.gson.reflect.a<T> aVar) {
        if (str == null) {
            return null;
        }
        return (T) k(new StringReader(str), aVar);
    }

    public <T> T o(String str, Class<T> cls) {
        return (T) com.google.gson.internal.j.b(cls).cast(n(str, com.google.gson.reflect.a.get((Class) cls)));
    }

    public <T> T p(String str, Type type) {
        return (T) n(str, com.google.gson.reflect.a.get(type));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        r2.c(r4);
        r0.put(r7, r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> com.google.gson.TypeAdapter<T> q(com.google.gson.reflect.a<T> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap<com.google.gson.reflect.a<?>, com.google.gson.TypeAdapter<?>> r0 = r6.f19871b
            java.lang.Object r0 = r0.get(r7)
            com.google.gson.TypeAdapter r0 = (com.google.gson.TypeAdapter) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.a<?>, com.google.gson.TypeAdapter<?>>> r0 = r6.f19870a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.a<?>, com.google.gson.TypeAdapter<?>>> r1 = r6.f19870a
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            com.google.gson.TypeAdapter r1 = (com.google.gson.TypeAdapter) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            com.google.gson.Gson$FutureTypeAdapter r2 = new com.google.gson.Gson$FutureTypeAdapter     // Catch: java.lang.Throwable -> L7f
            r2.<init>()     // Catch: java.lang.Throwable -> L7f
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L7f
            java.util.List<com.google.gson.q> r3 = r6.f19874e     // Catch: java.lang.Throwable -> L7f
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L7f
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L7f
            if (r5 == 0) goto L57
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L7f
            com.google.gson.q r4 = (com.google.gson.q) r4     // Catch: java.lang.Throwable -> L7f
            com.google.gson.TypeAdapter r4 = r4.create(r6, r7)     // Catch: java.lang.Throwable -> L7f
            if (r4 == 0) goto L3f
            r2.c(r4)     // Catch: java.lang.Throwable -> L7f
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L7f
        L57:
            if (r1 == 0) goto L5e
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.a<?>, com.google.gson.TypeAdapter<?>>> r2 = r6.f19870a
            r2.remove()
        L5e:
            if (r4 == 0) goto L68
            if (r1 == 0) goto L67
            java.util.concurrent.ConcurrentMap<com.google.gson.reflect.a<?>, com.google.gson.TypeAdapter<?>> r7 = r6.f19871b
            r7.putAll(r0)
        L67:
            return r4
        L68:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GSON (2.10.1) cannot handle "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        L7f:
            r7 = move-exception
            if (r1 == 0) goto L87
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.a<?>, com.google.gson.TypeAdapter<?>>> r0 = r6.f19870a
            r0.remove()
        L87:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.Gson.q(com.google.gson.reflect.a):com.google.gson.TypeAdapter");
    }

    public <T> TypeAdapter<T> r(Class<T> cls) {
        return q(com.google.gson.reflect.a.get((Class) cls));
    }

    public <T> TypeAdapter<T> s(q qVar, com.google.gson.reflect.a<T> aVar) {
        if (!this.f19874e.contains(qVar)) {
            qVar = this.f19873d;
        }
        boolean z10 = false;
        for (q qVar2 : this.f19874e) {
            if (!z10) {
                if (qVar2 == qVar) {
                    z10 = true;
                }
            } else {
                TypeAdapter<T> create = qVar2.create(this, aVar);
                if (create != null) {
                    return create;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public String toString() {
        return "{serializeNulls:" + this.f19878i + ",factories:" + this.f19874e + ",instanceCreators:" + this.f19872c + "}";
    }

    public com.google.gson.stream.a u(Reader reader) {
        com.google.gson.stream.a aVar = new com.google.gson.stream.a(reader);
        aVar.setLenient(this.f19883n);
        return aVar;
    }

    public com.google.gson.stream.b v(Writer writer) {
        if (this.f19880k) {
            writer.write(")]}'\n");
        }
        com.google.gson.stream.b bVar = new com.google.gson.stream.b(writer);
        if (this.f19882m) {
            bVar.i0("  ");
        }
        bVar.c0(this.f19881l);
        bVar.o0(this.f19883n);
        bVar.q0(this.f19878i);
        return bVar;
    }

    public String w(i iVar) {
        StringWriter stringWriter = new StringWriter();
        A(iVar, stringWriter);
        return stringWriter.toString();
    }

    public String x(Object obj) {
        if (obj == null) {
            return w(j.f20146a);
        }
        return y(obj, obj.getClass());
    }

    public String y(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        D(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void z(i iVar, com.google.gson.stream.b bVar) {
        boolean t10 = bVar.t();
        bVar.o0(true);
        boolean s10 = bVar.s();
        bVar.c0(this.f19881l);
        boolean r10 = bVar.r();
        bVar.q0(this.f19878i);
        try {
            try {
                com.google.gson.internal.l.b(iVar, bVar);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            bVar.o0(t10);
            bVar.c0(s10);
            bVar.q0(r10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Gson(Excluder excluder, c cVar, Map<Type, e<?>> map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, LongSerializationPolicy longSerializationPolicy, String str, int i10, int i11, List<q> list, List<q> list2, List<q> list3, p pVar, p pVar2, List<ReflectionAccessFilter> list4) {
        this.f19870a = new ThreadLocal<>();
        this.f19871b = new ConcurrentHashMap();
        this.f19875f = excluder;
        this.f19876g = cVar;
        this.f19877h = map;
        com.google.gson.internal.c cVar2 = new com.google.gson.internal.c(map, z17, list4);
        this.f19872c = cVar2;
        this.f19878i = z10;
        this.f19879j = z11;
        this.f19880k = z12;
        this.f19881l = z13;
        this.f19882m = z14;
        this.f19883n = z15;
        this.f19884o = z16;
        this.f19885p = z17;
        this.f19889t = longSerializationPolicy;
        this.f19886q = str;
        this.f19887r = i10;
        this.f19888s = i11;
        this.f19890u = list;
        this.f19891v = list2;
        this.f19892w = pVar;
        this.f19893x = pVar2;
        this.f19894y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.W);
        arrayList.add(ObjectTypeAdapter.a(pVar));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.C);
        arrayList.add(TypeAdapters.f20025m);
        arrayList.add(TypeAdapters.f20019g);
        arrayList.add(TypeAdapters.f20021i);
        arrayList.add(TypeAdapters.f20023k);
        TypeAdapter<Number> t10 = t(longSerializationPolicy);
        arrayList.add(TypeAdapters.c(Long.TYPE, Long.class, t10));
        arrayList.add(TypeAdapters.c(Double.TYPE, Double.class, e(z16)));
        arrayList.add(TypeAdapters.c(Float.TYPE, Float.class, f(z16)));
        arrayList.add(NumberTypeAdapter.a(pVar2));
        arrayList.add(TypeAdapters.f20027o);
        arrayList.add(TypeAdapters.f20029q);
        arrayList.add(TypeAdapters.b(AtomicLong.class, b(t10)));
        arrayList.add(TypeAdapters.b(AtomicLongArray.class, c(t10)));
        arrayList.add(TypeAdapters.f20031s);
        arrayList.add(TypeAdapters.f20036x);
        arrayList.add(TypeAdapters.E);
        arrayList.add(TypeAdapters.G);
        arrayList.add(TypeAdapters.b(BigDecimal.class, TypeAdapters.f20038z));
        arrayList.add(TypeAdapters.b(BigInteger.class, TypeAdapters.A));
        arrayList.add(TypeAdapters.b(com.google.gson.internal.f.class, TypeAdapters.B));
        arrayList.add(TypeAdapters.I);
        arrayList.add(TypeAdapters.K);
        arrayList.add(TypeAdapters.O);
        arrayList.add(TypeAdapters.Q);
        arrayList.add(TypeAdapters.U);
        arrayList.add(TypeAdapters.M);
        arrayList.add(TypeAdapters.f20016d);
        arrayList.add(DateTypeAdapter.f19949b);
        arrayList.add(TypeAdapters.S);
        if (com.google.gson.internal.sql.a.f20140a) {
            arrayList.add(com.google.gson.internal.sql.a.f20144e);
            arrayList.add(com.google.gson.internal.sql.a.f20143d);
            arrayList.add(com.google.gson.internal.sql.a.f20145f);
        }
        arrayList.add(ArrayTypeAdapter.f19943c);
        arrayList.add(TypeAdapters.f20014b);
        arrayList.add(new CollectionTypeAdapterFactory(cVar2));
        arrayList.add(new MapTypeAdapterFactory(cVar2, z11));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(cVar2);
        this.f19873d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.X);
        arrayList.add(new ReflectiveTypeAdapterFactory(cVar2, cVar, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f19874e = Collections.unmodifiableList(arrayList);
    }
}
