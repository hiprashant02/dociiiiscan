package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final q f19943c = new AnonymousClass1();

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f19944a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<E> f19945b;

    /* renamed from: com.google.gson.internal.bind.ArrayTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements q {
        AnonymousClass1() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            Type type = aVar.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type g10 = com.google.gson.internal.b.g(type);
            return new ArrayTypeAdapter(gson, gson.q(com.google.gson.reflect.a.get(g10)), com.google.gson.internal.b.k(g10));
        }
    }

    public ArrayTypeAdapter(Gson gson, TypeAdapter<E> typeAdapter, Class<E> cls) {
        this.f19945b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.f19944a = cls;
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(com.google.gson.stream.a aVar) {
        if (aVar.peek() == JsonToken.NULL) {
            aVar.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.beginArray();
        while (aVar.hasNext()) {
            arrayList.add(this.f19945b.read(aVar));
        }
        aVar.endArray();
        int size = arrayList.size();
        if (this.f19944a.isPrimitive()) {
            Object newInstance = Array.newInstance((Class<?>) this.f19944a, size);
            for (int i10 = 0; i10 < size; i10++) {
                Array.set(newInstance, i10, arrayList.get(i10));
            }
            return newInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f19944a, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.b bVar, Object obj) {
        if (obj == null) {
            bVar.x();
            return;
        }
        bVar.d();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f19945b.write(bVar, Array.get(obj, i10));
        }
        bVar.n();
    }
}
