package com.microsoft.graph.serializer;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.util.Objects;
/* loaded from: classes4.dex */
class ODataTypeParametrizedIJsonBackedTypedAdapter extends TypeAdapter<f0> {

    /* renamed from: a  reason: collision with root package name */
    private final FallbackTypeAdapterFactory f40074a;

    /* renamed from: b  reason: collision with root package name */
    private final Gson f40075b;

    /* renamed from: c  reason: collision with root package name */
    private final TypeAdapter<f0> f40076c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.gson.reflect.a<f0> f40077d;

    /* renamed from: e  reason: collision with root package name */
    private final f f40078e;

    public ODataTypeParametrizedIJsonBackedTypedAdapter(FallbackTypeAdapterFactory fallbackTypeAdapterFactory, Gson gson, TypeAdapter<f0> typeAdapter, com.google.gson.reflect.a<f0> aVar, ng.b bVar) {
        this.f40074a = fallbackTypeAdapterFactory;
        Objects.requireNonNull(gson, "parameter gson cannot be null");
        this.f40075b = gson;
        Objects.requireNonNull(typeAdapter, "object delegated adapted cannot be null");
        this.f40076c = typeAdapter;
        Objects.requireNonNull(aVar, "object type cannot be null");
        this.f40077d = aVar;
        this.f40078e = new f(bVar);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public f0 read(com.google.gson.stream.a aVar) {
        Class<?> a10;
        com.google.gson.i a11 = com.google.gson.internal.l.a(aVar);
        if (a11.m() && (a10 = this.f40078e.a(a11.g(), this.f40077d.getRawType())) != null) {
            return (f0) this.f40075b.s(this.f40074a, com.google.gson.reflect.a.get((Class) a10)).fromJsonTree(a11);
        }
        return this.f40076c.fromJsonTree(a11);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public void write(com.google.gson.stream.b bVar, f0 f0Var) {
        this.f40076c.write(bVar, f0Var);
    }
}
