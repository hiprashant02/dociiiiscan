package com.microsoft.graph.serializer;

import com.microsoft.graph.http.BaseCollectionResponse;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: CollectionResponseDeserializer.java */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static e f40084a;

    public static <T1> BaseCollectionResponse<T1> a(com.google.gson.i iVar, Type type, ng.b bVar) {
        Class<?> cls;
        if (iVar != null && iVar.m() && type.getClass().equals(Class.class)) {
            f40084a = new e(bVar);
            com.google.gson.k g10 = iVar.g();
            com.google.gson.f f10 = g10.s("value").f();
            ArrayList arrayList = new ArrayList(f10.size());
            Class cls2 = (Class) type;
            String obj = cls2.getGenericSuperclass().toString();
            String substring = obj.substring(obj.indexOf(60) + 1, obj.length() - 1);
            try {
                cls = Class.forName(substring);
            } catch (ClassNotFoundException unused) {
                bVar.logDebug("could not find class" + substring);
                cls = null;
            }
            try {
                Iterator<com.google.gson.i> it2 = f10.iterator();
                while (it2.hasNext()) {
                    com.google.gson.i next = it2.next();
                    if (next.m()) {
                        com.google.gson.k g11 = next.g();
                        Object b10 = f40084a.b(g11, cls);
                        ((f0) b10).d(f40084a, g11);
                        arrayList.add(b10);
                    } else if (next.n()) {
                        com.google.gson.m h10 = next.h();
                        if (h10.t()) {
                            arrayList.add(h10.j());
                        } else if (h10.q()) {
                            arrayList.add(Boolean.valueOf(h10.b()));
                        } else if (h10.s()) {
                            arrayList.add(Long.valueOf(h10.i()));
                        }
                    }
                }
                BaseCollectionResponse<T1> baseCollectionResponse = (BaseCollectionResponse) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
                baseCollectionResponse.f30553a = arrayList;
                com.google.gson.i s10 = g10.s("@odata.nextLink");
                if (s10 != null) {
                    baseCollectionResponse.f30554b = s10.j();
                }
                baseCollectionResponse.d(f40084a, g10);
                return baseCollectionResponse;
            } catch (IllegalAccessException e10) {
                bVar.logError("Unable to set field value during deserialization", e10);
            } catch (InstantiationException e11) {
                e = e11;
                bVar.logError("Could not instanciate type during deserialization", e);
                return null;
            } catch (NoSuchMethodException e12) {
                e = e12;
                bVar.logError("Could not instanciate type during deserialization", e);
                return null;
            } catch (InvocationTargetException e13) {
                e = e13;
                bVar.logError("Could not instanciate type during deserialization", e);
                return null;
            }
        }
        return null;
    }
}
