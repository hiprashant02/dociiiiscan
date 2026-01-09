package com.microsoft.graph.serializer;

import com.microsoft.graph.http.BaseCollectionPage;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
/* compiled from: CollectionPageSerializer.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static e f40082a;

    public static <T1, T2 extends kg.f<T1>> BaseCollectionPage<T1, T2> a(com.google.gson.i iVar, Type type, ng.b bVar) {
        String str;
        if (iVar != null && iVar.k() && type.getClass().equals(Class.class)) {
            f40082a = new e(bVar);
            String name = ((Class) type).getName();
            try {
                Class<?> cls = Class.forName(name.substring(0, name.length() - 4) + "Response");
                com.google.gson.k kVar = new com.google.gson.k();
                kVar.o("value", iVar);
                return (BaseCollectionPage) Class.forName(name).getConstructor(cls, Class.forName(str.substring(0, str.length() - 8) + "RequestBuilder")).newInstance(d.a(kVar, cls, bVar), null);
            } catch (ClassNotFoundException e10) {
                bVar.logError("Could not find class during deserialization", e10);
            } catch (IllegalAccessException e11) {
                bVar.logError("Unable to set field value during deserialization", e11);
            } catch (InstantiationException e12) {
                e = e12;
                bVar.logError("Could not instanciate type during deserialization", e);
                return null;
            } catch (NoSuchMethodException e13) {
                e = e13;
                bVar.logError("Could not instanciate type during deserialization", e);
                return null;
            } catch (InvocationTargetException e14) {
                e = e14;
                bVar.logError("Could not instanciate type during deserialization", e);
                return null;
            }
        }
        return null;
    }

    public static <T1, T2 extends kg.f<T1>> com.google.gson.i b(BaseCollectionPage<T1, T2> baseCollectionPage, ng.b bVar) {
        if (baseCollectionPage == null) {
            return null;
        }
        Objects.requireNonNull(bVar, "parameter logger cannot be null");
        com.google.gson.f fVar = new com.google.gson.f();
        List<T1> a10 = baseCollectionPage.a();
        f40082a = new e(bVar);
        for (T1 t12 : a10) {
            com.google.gson.i d10 = com.google.gson.l.d(f40082a.serializeObject(t12));
            if (d10 != null && d10.m()) {
                fVar.o(d10.g());
            }
        }
        return fVar;
    }
}
