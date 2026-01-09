package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: ClassReference.kt */
/* loaded from: classes5.dex */
public final class h implements pk.c<Object>, g {

    /* renamed from: b  reason: collision with root package name */
    public static final a f48051b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<? extends xj.g<?>>, Integer> f48052c;

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, String> f48053d;

    /* renamed from: e  reason: collision with root package name */
    private static final HashMap<String, String> f48054e;

    /* renamed from: f  reason: collision with root package name */
    private static final HashMap<String, String> f48055f;

    /* renamed from: g  reason: collision with root package name */
    private static final Map<String, String> f48056g;

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f48057a;

    /* compiled from: ClassReference.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
            if (r2 == null) goto L12;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String a(java.lang.Class<?> r7) {
            /*
                r6 = this;
                java.lang.String r0 = "jClass"
                kotlin.jvm.internal.r.g(r7, r0)
                boolean r0 = r7.isAnonymousClass()
                r1 = 0
                if (r0 == 0) goto Le
                goto Lb4
            Le:
                boolean r0 = r7.isLocalClass()
                if (r0 == 0) goto L6a
                java.lang.String r0 = r7.getSimpleName()
                java.lang.reflect.Method r2 = r7.getEnclosingMethod()
                r3 = 2
                r4 = 36
                if (r2 == 0) goto L41
                kotlin.jvm.internal.r.d(r0)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r2 = r2.getName()
                r5.append(r2)
                r5.append(r4)
                java.lang.String r2 = r5.toString()
                java.lang.String r2 = kotlin.text.j.L0(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L3e
                goto L41
            L3e:
                r1 = r2
                goto Lb4
            L41:
                java.lang.reflect.Constructor r7 = r7.getEnclosingConstructor()
                if (r7 == 0) goto L62
                kotlin.jvm.internal.r.d(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r7 = r7.getName()
                r2.append(r7)
                r2.append(r4)
                java.lang.String r7 = r2.toString()
                java.lang.String r1 = kotlin.text.j.L0(r0, r7, r1, r3, r1)
                goto Lb4
            L62:
                kotlin.jvm.internal.r.d(r0)
                java.lang.String r1 = kotlin.text.j.K0(r0, r4, r1, r3, r1)
                goto Lb4
            L6a:
                boolean r0 = r7.isArray()
                if (r0 == 0) goto L9f
                java.lang.Class r7 = r7.getComponentType()
                boolean r0 = r7.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto L9c
                java.util.Map r0 = kotlin.jvm.internal.h.f()
                java.lang.String r7 = r7.getName()
                java.lang.Object r7 = r0.get(r7)
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto L9c
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r7)
                r0.append(r2)
                java.lang.String r7 = r0.toString()
                r1 = r7
            L9c:
                if (r1 != 0) goto Lb4
                goto L3e
            L9f:
                java.util.Map r0 = kotlin.jvm.internal.h.f()
                java.lang.String r1 = r7.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto Lb4
                java.lang.String r1 = r7.getSimpleName()
            Lb4:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.h.a.a(java.lang.Class):java.lang.String");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List m10;
        int t10;
        Map<Class<? extends xj.g<?>>, Integer> r10;
        int d10;
        String O0;
        String O02;
        int i10 = 0;
        m10 = yj.r.m(jk.a.class, jk.l.class, jk.p.class, jk.q.class, jk.r.class, jk.s.class, jk.t.class, jk.u.class, jk.v.class, jk.w.class, jk.b.class, jk.c.class, jk.d.class, jk.e.class, jk.f.class, jk.g.class, jk.h.class, jk.i.class, jk.j.class, jk.k.class, jk.m.class, jk.n.class, jk.o.class);
        List list = m10;
        t10 = yj.s.t(list, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                yj.r.s();
            }
            arrayList.add(xj.u.a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        r10 = yj.m0.r(arrayList);
        f48052c = r10;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f48053d = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f48054e = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        r.f(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("kotlin.jvm.internal.");
            r.d(str);
            O02 = kotlin.text.x.O0(str, '.', null, 2, null);
            sb2.append(O02);
            sb2.append("CompanionObject");
            xj.o a10 = xj.u.a(sb2.toString(), str + ".Companion");
            hashMap3.put(a10.c(), a10.d());
        }
        for (Map.Entry<Class<? extends xj.g<?>>, Integer> entry : f48052c.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f48055f = hashMap3;
        d10 = yj.l0.d(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(d10);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            r.d(str2);
            O0 = kotlin.text.x.O0(str2, '.', null, 2, null);
            linkedHashMap.put(key, O0);
        }
        f48056g = linkedHashMap;
    }

    public h(Class<?> jClass) {
        r.g(jClass, "jClass");
        this.f48057a = jClass;
    }

    @Override // kotlin.jvm.internal.g
    public Class<?> a() {
        return this.f48057a;
    }

    @Override // pk.c
    public String e() {
        return f48051b.a(a());
    }

    public boolean equals(Object obj) {
        if ((obj instanceof h) && r.b(ik.a.b(this), ik.a.b((pk.c) obj))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ik.a.b(this).hashCode();
    }

    public String toString() {
        return a() + " (Kotlin reflection is not available)";
    }
}
