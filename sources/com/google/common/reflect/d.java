package com.google.common.reflect;

import com.google.common.collect.z;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;
/* compiled from: TypeVisitor.java */
/* loaded from: classes3.dex */
abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Type> f18419a = z.c();

    public final void a(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.f18419a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        e((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        f((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        d((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        b((Class) type);
                    } else if (type instanceof GenericArrayType) {
                        c((GenericArrayType) type);
                    } else {
                        throw new AssertionError("Unknown type: " + type);
                    }
                } catch (Throwable th2) {
                    this.f18419a.remove(type);
                    throw th2;
                }
            }
        }
    }

    abstract void b(Class<?> cls);

    abstract void c(GenericArrayType genericArrayType);

    abstract void d(ParameterizedType parameterizedType);

    abstract void e(TypeVariable<?> typeVariable);

    abstract void f(WildcardType wildcardType);
}
