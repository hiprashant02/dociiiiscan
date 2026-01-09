package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.h;
import com.google.gson.internal.c;
import com.google.gson.o;
import com.google.gson.q;
/* loaded from: classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements q {

    /* renamed from: a  reason: collision with root package name */
    private final c f19955a;

    public JsonAdapterAnnotationTypeAdapterFactory(c cVar) {
        this.f19955a = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TypeAdapter<?> a(c cVar, Gson gson, com.google.gson.reflect.a<?> aVar, md.b bVar) {
        o oVar;
        h hVar;
        TypeAdapter<?> treeTypeAdapter;
        Object construct = cVar.b(com.google.gson.reflect.a.get((Class) bVar.value())).construct();
        boolean nullSafe = bVar.nullSafe();
        if (construct instanceof TypeAdapter) {
            treeTypeAdapter = (TypeAdapter) construct;
        } else if (construct instanceof q) {
            treeTypeAdapter = ((q) construct).create(gson, aVar);
        } else {
            boolean z10 = construct instanceof o;
            if (!z10 && !(construct instanceof h)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + construct.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            if (z10) {
                oVar = (o) construct;
            } else {
                oVar = null;
            }
            if (construct instanceof h) {
                hVar = (h) construct;
            } else {
                hVar = null;
            }
            treeTypeAdapter = new TreeTypeAdapter<>(oVar, hVar, gson, aVar, null, nullSafe);
            nullSafe = false;
        }
        if (treeTypeAdapter != null && nullSafe) {
            return treeTypeAdapter.nullSafe();
        }
        return treeTypeAdapter;
    }

    @Override // com.google.gson.q
    public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
        md.b bVar = (md.b) aVar.getRawType().getAnnotation(md.b.class);
        if (bVar == null) {
            return null;
        }
        return (TypeAdapter<T>) a(this.f19955a, gson, aVar, bVar);
    }
}
