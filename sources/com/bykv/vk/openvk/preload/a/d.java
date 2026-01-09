package com.bykv.vk.openvk.preload.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
/* compiled from: Gson.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final com.bykv.vk.openvk.preload.a.c.a<?> f10252a = com.bykv.vk.openvk.preload.a.c.a.a(Object.class);

    /* renamed from: b  reason: collision with root package name */
    private final ThreadLocal<Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>>> f10253b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<com.bykv.vk.openvk.preload.a.c.a<?>, q<?>> f10254c;

    /* renamed from: d  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f10255d;

    /* renamed from: e  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.a.d f10256e;

    /* renamed from: f  reason: collision with root package name */
    private List<r> f10257f;

    /* renamed from: g  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.c f10258g;

    /* renamed from: h  reason: collision with root package name */
    private c f10259h;

    /* renamed from: i  reason: collision with root package name */
    private Map<Type, com.bykv.vk.openvk.preload.geckox.a.a.c<?>> f10260i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f10261j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f10262k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f10263l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f10264m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f10265n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10266o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f10267p;

    /* renamed from: q  reason: collision with root package name */
    private String f10268q;

    /* renamed from: r  reason: collision with root package name */
    private int f10269r;

    /* renamed from: s  reason: collision with root package name */
    private int f10270s;

    /* renamed from: t  reason: collision with root package name */
    private p f10271t;

    /* renamed from: u  reason: collision with root package name */
    private List<r> f10272u;

    /* renamed from: v  reason: collision with root package name */
    private List<r> f10273v;

    public d() {
        this(com.bykv.vk.openvk.preload.a.b.c.f10204a, b.f10061a, Collections.emptyMap(), true, p.f10334a, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    static void a(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f10257f + ",instanceCreators:" + this.f10255d + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* loaded from: classes.dex */
    public static class a<T> extends q<T> {

        /* renamed from: a  reason: collision with root package name */
        private q<T> f10278a;

        a() {
        }

        public final void a(q<T> qVar) {
            if (this.f10278a == null) {
                this.f10278a = qVar;
                return;
            }
            throw new AssertionError();
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) {
            q<T> qVar = this.f10278a;
            if (qVar != null) {
                return qVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) {
            q<T> qVar = this.f10278a;
            if (qVar != null) {
                qVar.a(cVar, t10);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> q<T> a(com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        boolean z10;
        q<T> qVar = (q<T>) this.f10254c.get(aVar == null ? f10252a : aVar);
        if (qVar != null) {
            return qVar;
        }
        Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>> map = this.f10253b.get();
        if (map == null) {
            map = new HashMap<>();
            this.f10253b.set(map);
            z10 = true;
        } else {
            z10 = false;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            for (r rVar : this.f10257f) {
                q qVar2 = (q<T>) rVar.a(this, aVar);
                if (qVar2 != null) {
                    aVar3.a(qVar2);
                    this.f10254c.put(aVar, qVar2);
                    return qVar2;
                }
            }
            throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle ".concat(String.valueOf(aVar)));
        } finally {
            map.remove(aVar);
            if (z10) {
                this.f10253b.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.bykv.vk.openvk.preload.a.b.c cVar, c cVar2, Map<Type, com.bykv.vk.openvk.preload.geckox.a.a.c<?>> map, boolean z10, p pVar, int i10, int i11, List<r> list, List<r> list2, List<r> list3) {
        final q<Number> qVar;
        this.f10253b = new ThreadLocal<>();
        this.f10254c = new ConcurrentHashMap();
        this.f10258g = cVar;
        this.f10259h = cVar2;
        this.f10260i = map;
        com.bykv.vk.openvk.preload.a.b.b bVar = new com.bykv.vk.openvk.preload.a.b.b(map);
        this.f10255d = bVar;
        this.f10261j = false;
        this.f10262k = false;
        this.f10263l = false;
        this.f10264m = z10;
        this.f10265n = false;
        this.f10266o = false;
        this.f10267p = false;
        this.f10271t = pVar;
        this.f10268q = null;
        this.f10269r = i10;
        this.f10270s = i11;
        this.f10272u = list;
        this.f10273v = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.B);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.g.f10095a);
        arrayList.add(cVar);
        arrayList.addAll(list3);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10145p);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10136g);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10133d);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10134e);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10135f);
        if (pVar == p.f10334a) {
            qVar = com.bykv.vk.openvk.preload.a.b.a.m.f10140k;
        } else {
            qVar = new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.d.3
                @Override // com.bykv.vk.openvk.preload.a.q
                public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, Number number) {
                    Number number2 = number;
                    if (number2 == null) {
                        cVar3.h();
                    } else {
                        cVar3.b(number2.toString());
                    }
                }

                @Override // com.bykv.vk.openvk.preload.a.q
                public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                    if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                        aVar.j();
                        return null;
                    }
                    return Long.valueOf(aVar.l());
                }
            };
        }
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Long.TYPE, Long.class, qVar));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Double.TYPE, Double.class, new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.d.1
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, Number number) {
                Number number2 = number;
                if (number2 == null) {
                    cVar3.h();
                    return;
                }
                d.a(number2.doubleValue());
                cVar3.a(number2);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }
        }));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Float.TYPE, Float.class, new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.d.2
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, Number number) {
                Number number2 = number;
                if (number2 == null) {
                    cVar3.h();
                    return;
                }
                d.a(number2.floatValue());
                cVar3.a(number2);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }
        }));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10141l);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10137h);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10138i);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(AtomicLong.class, new q<AtomicLong>() { // from class: com.bykv.vk.openvk.preload.a.d.4
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, AtomicLong atomicLong) {
                q.this.a(cVar3, Long.valueOf(atomicLong.get()));
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ AtomicLong a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return new AtomicLong(((Number) q.this.a(aVar)).longValue());
            }
        }.a()));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(AtomicLongArray.class, new q<AtomicLongArray>() { // from class: com.bykv.vk.openvk.preload.a.d.5
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, AtomicLongArray atomicLongArray) {
                AtomicLongArray atomicLongArray2 = atomicLongArray;
                cVar3.d();
                int length = atomicLongArray2.length();
                for (int i12 = 0; i12 < length; i12++) {
                    q.this.a(cVar3, Long.valueOf(atomicLongArray2.get(i12)));
                }
                cVar3.e();
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ AtomicLongArray a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                ArrayList arrayList2 = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    arrayList2.add(Long.valueOf(((Number) q.this.a(aVar)).longValue()));
                }
                aVar.b();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i12 = 0; i12 < size; i12++) {
                    atomicLongArray.set(i12, ((Long) arrayList2.get(i12)).longValue());
                }
                return atomicLongArray;
            }
        }.a()));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10139j);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10142m);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10146q);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10147r);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(BigDecimal.class, com.bykv.vk.openvk.preload.a.b.a.m.f10143n));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(BigInteger.class, com.bykv.vk.openvk.preload.a.b.a.m.f10144o));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10148s);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10149t);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10151v);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10152w);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10155z);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10150u);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10131b);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.c.f10079a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10154y);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.j.f10117a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.i.f10115a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10153x);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.a.f10068a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f10130a);
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.b(bVar));
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.f(bVar));
        com.bykv.vk.openvk.preload.a.b.a.d dVar = new com.bykv.vk.openvk.preload.a.b.a.d(bVar);
        this.f10256e = dVar;
        arrayList.add(dVar);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.C);
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.h(bVar, cVar2, cVar, dVar));
        this.f10257f = Collections.unmodifiableList(arrayList);
    }

    public final <T> q<T> a(r rVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        if (!this.f10257f.contains(rVar)) {
            rVar = this.f10256e;
        }
        boolean z10 = false;
        for (r rVar2 : this.f10257f) {
            if (z10) {
                q<T> a10 = rVar2.a(this, aVar);
                if (a10 != null) {
                    return a10;
                }
            } else if (rVar2 == rVar) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(aVar)));
    }

    public final <T> q<T> a(Class<T> cls) {
        return a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a((Class) cls));
    }

    public final String a(Object obj) {
        if (obj == null) {
            j jVar = j.f10331a;
            StringWriter stringWriter = new StringWriter();
            try {
                com.bykv.vk.openvk.preload.a.d.c a10 = a((Writer) stringWriter);
                boolean a11 = a10.a();
                a10.a(true);
                boolean b10 = a10.b();
                a10.b(this.f10264m);
                boolean c10 = a10.c();
                a10.c(false);
                try {
                    com.bykv.vk.openvk.preload.falconx.a.a.a(jVar, a10);
                    a10.a(a11);
                    a10.b(b10);
                    a10.c(c10);
                    return stringWriter.toString();
                } catch (IOException e10) {
                    throw new i(e10);
                } catch (AssertionError e11) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e11.getMessage());
                    assertionError.initCause(e11);
                    throw assertionError;
                }
            } catch (IOException e12) {
                throw new i(e12);
            }
        }
        Class<?> cls = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            com.bykv.vk.openvk.preload.a.d.c a12 = a((Writer) stringWriter2);
            q a13 = a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a((Type) cls));
            boolean a14 = a12.a();
            a12.a(true);
            boolean b11 = a12.b();
            a12.b(this.f10264m);
            boolean c11 = a12.c();
            a12.c(false);
            try {
                a13.a(a12, obj);
                a12.a(a14);
                a12.b(b11);
                a12.c(c11);
                return stringWriter2.toString();
            } catch (IOException e13) {
                throw new i(e13);
            } catch (AssertionError e14) {
                AssertionError assertionError2 = new AssertionError("AssertionError (GSON pangle-v3200): " + e14.getMessage());
                assertionError2.initCause(e14);
                throw assertionError2;
            }
        } catch (IOException e15) {
            throw new i(e15);
        }
    }

    private static com.bykv.vk.openvk.preload.a.d.c a(Writer writer) {
        com.bykv.vk.openvk.preload.a.d.c cVar = new com.bykv.vk.openvk.preload.a.d.c(writer);
        cVar.c(false);
        return cVar;
    }

    private <T> T a(com.bykv.vk.openvk.preload.a.d.a aVar, Type type) {
        boolean q10 = aVar.q();
        boolean z10 = true;
        aVar.a(true);
        try {
            try {
                try {
                    aVar.f();
                    z10 = false;
                    return a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type)).a(aVar);
                } catch (IOException e10) {
                    throw new o(e10);
                } catch (IllegalStateException e11) {
                    throw new o(e11);
                }
            } catch (EOFException e12) {
                if (z10) {
                    aVar.a(q10);
                    return null;
                }
                throw new o(e12);
            } catch (AssertionError e13) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e13.getMessage());
                assertionError.initCause(e13);
                throw assertionError;
            }
        } finally {
            aVar.a(q10);
        }
    }

    public final <T> T a(Reader reader, Type type) {
        com.bykv.vk.openvk.preload.a.d.a aVar = new com.bykv.vk.openvk.preload.a.d.a(reader);
        aVar.a(false);
        T t10 = (T) a(aVar, type);
        if (t10 != null) {
            try {
                if (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT) {
                    throw new i("JSON document was not fully consumed.");
                }
            } catch (com.bykv.vk.openvk.preload.a.d.d e10) {
                throw new o(e10);
            } catch (IOException e11) {
                throw new i(e11);
            }
        }
        return t10;
    }
}
