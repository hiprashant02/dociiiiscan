package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.i;
import com.google.gson.internal.c;
import com.google.gson.internal.e;
import com.google.gson.internal.h;
import com.google.gson.internal.l;
import com.google.gson.m;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes2.dex */
public final class MapTypeAdapterFactory implements q {

    /* renamed from: a  reason: collision with root package name */
    private final c f19956a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f19957b;

    /* loaded from: classes2.dex */
    private final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final TypeAdapter<K> f19958a;

        /* renamed from: b  reason: collision with root package name */
        private final TypeAdapter<V> f19959b;

        /* renamed from: c  reason: collision with root package name */
        private final h<? extends Map<K, V>> f19960c;

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, h<? extends Map<K, V>> hVar) {
            this.f19958a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f19959b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f19960c = hVar;
        }

        private String a(i iVar) {
            if (iVar.n()) {
                m h10 = iVar.h();
                if (h10.s()) {
                    return String.valueOf(h10.p());
                }
                if (h10.q()) {
                    return Boolean.toString(h10.b());
                }
                if (h10.t()) {
                    return h10.j();
                }
                throw new AssertionError();
            } else if (iVar.l()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public Map<K, V> read(com.google.gson.stream.a aVar) {
            JsonToken peek = aVar.peek();
            if (peek == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            Map<K, V> construct = this.f19960c.construct();
            if (peek == JsonToken.BEGIN_ARRAY) {
                aVar.beginArray();
                while (aVar.hasNext()) {
                    aVar.beginArray();
                    K read = this.f19958a.read(aVar);
                    if (construct.put(read, this.f19959b.read(aVar)) == null) {
                        aVar.endArray();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + read);
                    }
                }
                aVar.endArray();
            } else {
                aVar.beginObject();
                while (aVar.hasNext()) {
                    e.f20094a.a(aVar);
                    K read2 = this.f19958a.read(aVar);
                    if (construct.put(read2, this.f19959b.read(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + read2);
                    }
                }
                aVar.endObject();
            }
            return construct;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: c */
        public void write(com.google.gson.stream.b bVar, Map<K, V> map) {
            boolean z10;
            if (map == null) {
                bVar.x();
            } else if (!MapTypeAdapterFactory.this.f19957b) {
                bVar.f();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    bVar.v(String.valueOf(entry.getKey()));
                    this.f19959b.write(bVar, entry.getValue());
                }
                bVar.q();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i10 = 0;
                boolean z11 = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    i jsonTree = this.f19958a.toJsonTree(entry2.getKey());
                    arrayList.add(jsonTree);
                    arrayList2.add(entry2.getValue());
                    if (!jsonTree.k() && !jsonTree.m()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    z11 |= z10;
                }
                if (z11) {
                    bVar.d();
                    int size = arrayList.size();
                    while (i10 < size) {
                        bVar.d();
                        l.b((i) arrayList.get(i10), bVar);
                        this.f19959b.write(bVar, arrayList2.get(i10));
                        bVar.n();
                        i10++;
                    }
                    bVar.n();
                    return;
                }
                bVar.f();
                int size2 = arrayList.size();
                while (i10 < size2) {
                    bVar.v(a((i) arrayList.get(i10)));
                    this.f19959b.write(bVar, arrayList2.get(i10));
                    i10++;
                }
                bVar.q();
            }
        }
    }

    public MapTypeAdapterFactory(c cVar, boolean z10) {
        this.f19956a = cVar;
        this.f19957b = z10;
    }

    private TypeAdapter<?> a(Gson gson, Type type) {
        if (type != Boolean.TYPE && type != Boolean.class) {
            return gson.q(com.google.gson.reflect.a.get(type));
        }
        return TypeAdapters.f20018f;
    }

    @Override // com.google.gson.q
    public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] j10 = com.google.gson.internal.b.j(type, rawType);
        return new Adapter(gson, j10[0], a(gson, j10[0]), j10[1], gson.q(com.google.gson.reflect.a.get(j10[1])), this.f19956a.b(aVar));
    }
}
