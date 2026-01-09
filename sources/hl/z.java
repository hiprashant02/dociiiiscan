package hl;

import hl.v;
import java.util.ArrayList;
import java.util.Map;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonException;
/* compiled from: JsonNamesMap.kt */
/* loaded from: classes5.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    private static final v.a<Map<String, Integer>> f44645a = new v.a<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonNamesMap.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a extends kotlin.jvm.internal.o implements jk.a<Map<String, ? extends Integer>> {
        a(Object obj) {
            super(0, obj, z.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @Override // jk.a
        /* renamed from: i */
        public final Map<String, Integer> invoke() {
            return z.a((el.f) this.receiver);
        }
    }

    public static final Map<String, Integer> a(el.f fVar) {
        Map<String, Integer> g10;
        Object a02;
        String[] names;
        kotlin.jvm.internal.r.g(fVar, "<this>");
        int e10 = fVar.e();
        Map<String, Integer> map = null;
        for (int i10 = 0; i10 < e10; i10++) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : fVar.g(i10)) {
                if (obj instanceof kotlinx.serialization.json.r) {
                    arrayList.add(obj);
                }
            }
            a02 = yj.z.a0(arrayList);
            kotlinx.serialization.json.r rVar = (kotlinx.serialization.json.r) a02;
            if (rVar != null && (names = rVar.names()) != null) {
                for (String str : names) {
                    if (map == null) {
                        map = u.a(fVar.e());
                    }
                    kotlin.jvm.internal.r.d(map);
                    b(map, fVar, str, i10);
                }
            }
        }
        if (map == null) {
            g10 = yj.m0.g();
            return g10;
        }
        return map;
    }

    private static final void b(Map<String, Integer> map, el.f fVar, String str, int i10) {
        Object h10;
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("The suggested name '");
        sb2.append(str);
        sb2.append("' for property ");
        sb2.append(fVar.f(i10));
        sb2.append(" is already one of the names for property ");
        h10 = yj.m0.h(map, str);
        sb2.append(fVar.f(((Number) h10).intValue()));
        sb2.append(" in ");
        sb2.append(fVar);
        throw new JsonException(sb2.toString());
    }

    public static final v.a<Map<String, Integer>> c() {
        return f44645a;
    }

    public static final int d(el.f fVar, kotlinx.serialization.json.a json, String name) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(name, "name");
        int c10 = fVar.c(name);
        if (c10 != -3) {
            return c10;
        }
        if (!json.e().j()) {
            return c10;
        }
        Integer num = (Integer) ((Map) kotlinx.serialization.json.z.a(json).b(fVar, f44645a, new a(fVar))).get(name);
        if (num == null) {
            return -3;
        }
        return num.intValue();
    }

    public static final int e(el.f fVar, kotlinx.serialization.json.a json, String name, String suffix) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(suffix, "suffix");
        int d10 = d(fVar, json, name);
        if (d10 != -3) {
            return d10;
        }
        throw new SerializationException(fVar.i() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static /* synthetic */ int f(el.f fVar, kotlinx.serialization.json.a aVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return e(fVar, aVar, str, str2);
    }
}
