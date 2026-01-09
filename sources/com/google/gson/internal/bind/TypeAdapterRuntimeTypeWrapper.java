package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f20010a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f20011b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f20012c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.f20010a = gson;
        this.f20011b = typeAdapter;
        this.f20012c = type;
    }

    private static Type a(Type type, Object obj) {
        if (obj != null) {
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return obj.getClass();
            }
            return type;
        }
        return type;
    }

    private static boolean b(TypeAdapter<?> typeAdapter) {
        TypeAdapter<T> a10;
        while ((typeAdapter instanceof SerializationDelegatingTypeAdapter) && (a10 = ((SerializationDelegatingTypeAdapter) typeAdapter).a()) != typeAdapter) {
            typeAdapter = a10;
        }
        return typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter;
    }

    @Override // com.google.gson.TypeAdapter
    public T read(com.google.gson.stream.a aVar) {
        return this.f20011b.read(aVar);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.b bVar, T t10) {
        TypeAdapter<T> typeAdapter = this.f20011b;
        Type a10 = a(this.f20012c, t10);
        if (a10 != this.f20012c) {
            typeAdapter = this.f20010a.q(com.google.gson.reflect.a.get(a10));
            if ((typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter) && !b(this.f20011b)) {
                typeAdapter = this.f20011b;
            }
        }
        typeAdapter.write(bVar, t10);
    }
}
