package cl;

import gl.k0;
import gl.m0;
import gl.n1;
import gl.o1;
import gl.v0;
import gl.x0;
import gl.x1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import xj.o;
import xj.p;
import xj.t;
import yj.s;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Serializers.kt */
/* loaded from: classes5.dex */
public final /* synthetic */ class l {
    private static final c<? extends Object> a(pk.c<Object> cVar, List<? extends pk.k> list, List<? extends c<Object>> list2) {
        boolean b10;
        boolean b11;
        boolean b12;
        boolean b13;
        boolean b14;
        boolean b15;
        boolean b16;
        if (r.b(cVar, g0.b(Collection.class))) {
            b10 = true;
        } else {
            b10 = r.b(cVar, g0.b(List.class));
        }
        if (b10) {
            b11 = true;
        } else {
            b11 = r.b(cVar, g0.b(List.class));
        }
        if (b11) {
            b12 = true;
        } else {
            b12 = r.b(cVar, g0.b(ArrayList.class));
        }
        if (b12) {
            return new gl.f(list2.get(0));
        }
        if (r.b(cVar, g0.b(HashSet.class))) {
            return new m0(list2.get(0));
        }
        if (r.b(cVar, g0.b(Set.class))) {
            b13 = true;
        } else {
            b13 = r.b(cVar, g0.b(Set.class));
        }
        if (b13) {
            b14 = true;
        } else {
            b14 = r.b(cVar, g0.b(LinkedHashSet.class));
        }
        if (b14) {
            return new x0(list2.get(0));
        }
        if (r.b(cVar, g0.b(HashMap.class))) {
            return new k0(list2.get(0), list2.get(1));
        }
        if (r.b(cVar, g0.b(Map.class))) {
            b15 = true;
        } else {
            b15 = r.b(cVar, g0.b(Map.class));
        }
        if (b15) {
            b16 = true;
        } else {
            b16 = r.b(cVar, g0.b(LinkedHashMap.class));
        }
        if (b16) {
            return new v0(list2.get(0), list2.get(1));
        }
        if (r.b(cVar, g0.b(Map.Entry.class))) {
            return dl.a.j(list2.get(0), list2.get(1));
        }
        if (r.b(cVar, g0.b(o.class))) {
            return dl.a.l(list2.get(0), list2.get(1));
        }
        if (r.b(cVar, g0.b(t.class))) {
            return dl.a.n(list2.get(0), list2.get(1), list2.get(2));
        }
        if (n1.l(cVar)) {
            pk.d d10 = list.get(0).d();
            r.e(d10, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            return dl.a.a((pk.c) d10, list2.get(0));
        }
        return null;
    }

    private static final c<? extends Object> b(pk.c<Object> cVar, List<? extends c<Object>> list) {
        Object[] array = list.toArray(new c[0]);
        r.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        c[] cVarArr = (c[]) array;
        return n1.d(cVar, (c[]) Arrays.copyOf(cVarArr, cVarArr.length));
    }

    private static final <T> c<T> c(c<T> cVar, boolean z10) {
        if (z10) {
            return dl.a.s(cVar);
        }
        r.e(cVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return cVar;
    }

    public static final c<? extends Object> d(pk.c<Object> cVar, List<? extends pk.k> types, List<? extends c<Object>> serializers) {
        r.g(cVar, "<this>");
        r.g(types, "types");
        r.g(serializers, "serializers");
        c<? extends Object> a10 = a(cVar, types, serializers);
        if (a10 == null) {
            return b(cVar, serializers);
        }
        return a10;
    }

    public static final c<Object> e(il.c cVar, pk.k type) {
        r.g(cVar, "<this>");
        r.g(type, "type");
        c<Object> f10 = f(cVar, type, true);
        if (f10 != null) {
            return f10;
        }
        n1.m(o1.c(type));
        throw new KotlinNothingValueException();
    }

    private static final c<Object> f(il.c cVar, pk.k kVar, boolean z10) {
        int t10;
        c<Object> cVar2;
        c<? extends Object> cVar3;
        pk.c<Object> c10 = o1.c(kVar);
        boolean b10 = kVar.b();
        List<pk.l> g10 = kVar.g();
        t10 = s.t(g10, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (pk.l lVar : g10) {
            pk.k a10 = lVar.a();
            if (a10 != null) {
                arrayList.add(a10);
            } else {
                throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + kVar).toString());
            }
        }
        if (arrayList.isEmpty()) {
            cVar2 = j.a(c10, b10);
        } else {
            Object b11 = j.b(c10, arrayList, b10);
            if (z10) {
                if (p.g(b11)) {
                    b11 = null;
                }
                cVar2 = (c) b11;
            } else if (p.e(b11) != null) {
                return null;
            } else {
                cVar2 = (c) b11;
            }
        }
        if (cVar2 != null) {
            return cVar2;
        }
        if (arrayList.isEmpty()) {
            cVar3 = il.c.c(cVar, c10, null, 2, null);
        } else {
            List<c<Object>> e10 = k.e(cVar, arrayList, z10);
            if (e10 == null) {
                return null;
            }
            c<? extends Object> a11 = k.a(c10, arrayList, e10);
            if (a11 == null) {
                cVar3 = cVar.b(c10, e10);
            } else {
                cVar3 = a11;
            }
        }
        if (cVar3 == null) {
            return null;
        }
        return c(cVar3, b10);
    }

    public static final c<Object> g(il.c cVar, pk.k type) {
        r.g(cVar, "<this>");
        r.g(type, "type");
        return f(cVar, type, false);
    }

    public static final <T> c<T> h(pk.c<T> cVar) {
        r.g(cVar, "<this>");
        c<T> b10 = n1.b(cVar);
        if (b10 == null) {
            return x1.b(cVar);
        }
        return b10;
    }

    public static final List<c<Object>> i(il.c cVar, List<? extends pk.k> typeArguments, boolean z10) {
        ArrayList arrayList;
        int t10;
        int t11;
        r.g(cVar, "<this>");
        r.g(typeArguments, "typeArguments");
        if (z10) {
            List<? extends pk.k> list = typeArguments;
            t11 = s.t(list, 10);
            arrayList = new ArrayList(t11);
            for (pk.k kVar : list) {
                arrayList.add(k.b(cVar, kVar));
            }
        } else {
            List<? extends pk.k> list2 = typeArguments;
            t10 = s.t(list2, 10);
            arrayList = new ArrayList(t10);
            for (pk.k kVar2 : list2) {
                c<Object> c10 = k.c(cVar, kVar2);
                if (c10 == null) {
                    return null;
                }
                arrayList.add(c10);
            }
        }
        return arrayList;
    }
}
