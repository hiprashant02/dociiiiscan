package hl;

import el.j;
import java.lang.annotation.Annotation;
import kotlin.KotlinNothingValueException;
/* compiled from: Polymorphic.kt */
/* loaded from: classes5.dex */
public final class n0 {
    public static final void b(el.j kind) {
        kotlin.jvm.internal.r.g(kind, "kind");
        if (!(kind instanceof j.b)) {
            if (!(kind instanceof el.e)) {
                if (!(kind instanceof el.d)) {
                    return;
                }
                throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
            }
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
    }

    public static final String c(el.f fVar, kotlinx.serialization.json.a json) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        kotlin.jvm.internal.r.g(json, "json");
        for (Annotation annotation : fVar.getAnnotations()) {
            if (annotation instanceof kotlinx.serialization.json.e) {
                return ((kotlinx.serialization.json.e) annotation).discriminator();
            }
        }
        return json.e().c();
    }

    public static final <T> T d(kotlinx.serialization.json.g gVar, cl.b<T> deserializer) {
        String str;
        kotlinx.serialization.json.x l10;
        kotlin.jvm.internal.r.g(gVar, "<this>");
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        if ((deserializer instanceof gl.b) && !gVar.d().e().k()) {
            String c10 = c(deserializer.getDescriptor(), gVar.d());
            kotlinx.serialization.json.h f10 = gVar.f();
            el.f descriptor = deserializer.getDescriptor();
            if (f10 instanceof kotlinx.serialization.json.u) {
                kotlinx.serialization.json.u uVar = (kotlinx.serialization.json.u) f10;
                kotlinx.serialization.json.h hVar = (kotlinx.serialization.json.h) uVar.get(c10);
                if (hVar != null && (l10 = kotlinx.serialization.json.j.l(hVar)) != null) {
                    str = l10.a();
                } else {
                    str = null;
                }
                cl.b<? extends T> c11 = ((gl.b) deserializer).c(gVar, str);
                if (c11 != null) {
                    return (T) u0.b(gVar.d(), c10, uVar, c11);
                }
                e(str, uVar);
                throw new KotlinNothingValueException();
            }
            throw y.e(-1, "Expected " + kotlin.jvm.internal.g0.b(kotlinx.serialization.json.u.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.g0.b(f10.getClass()));
        }
        return deserializer.deserialize(gVar);
    }

    public static final Void e(String str, kotlinx.serialization.json.u jsonTree) {
        String str2;
        kotlin.jvm.internal.r.g(jsonTree, "jsonTree");
        if (str == null) {
            str2 = "missing class discriminator ('null')";
        } else {
            str2 = "class discriminator '" + str + '\'';
        }
        throw y.f(-1, "Polymorphic serializer was not found for " + str2, jsonTree.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(cl.i<?> iVar, cl.i<Object> iVar2, String str) {
    }
}
