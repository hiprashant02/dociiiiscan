package com.dropbox.core;

import com.dropbox.core.a;
import java.lang.reflect.Field;
import o8.a;
/* loaded from: classes2.dex */
public final class DbxWrappedException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final Object f15465a;

    /* renamed from: b  reason: collision with root package name */
    private final String f15466b;

    /* renamed from: c  reason: collision with root package name */
    private final d f15467c;

    public DbxWrappedException(Object obj, String str, d dVar) {
        this.f15465a = obj;
        this.f15466b = str;
        this.f15467c = dVar;
    }

    public static <T> void a(v8.a aVar, String str, T t10) {
        if (aVar != null) {
            aVar.a(str, t10);
        }
    }

    public static void b(v8.a aVar, String str, Object obj) {
        Field[] declaredFields;
        try {
            Object invoke = obj.getClass().getMethod("tag", new Class[0]).invoke(obj, new Object[0]);
            String str2 = invoke.toString().toLowerCase() + "value";
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getName().equalsIgnoreCase(str2)) {
                    field.setAccessible(true);
                    a(aVar, str, field.get(obj));
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static <T> DbxWrappedException c(q8.c<T> cVar, a.b bVar, String str) {
        String q10 = c.q(bVar);
        a<T> b10 = new a.C0305a(cVar).b(bVar.b());
        T a10 = b10.a();
        a(null, str, a10);
        b(null, str, a10);
        return new DbxWrappedException(a10, q10, b10.b());
    }

    public Object d() {
        return this.f15465a;
    }

    public String e() {
        return this.f15466b;
    }

    public d f() {
        return this.f15467c;
    }
}
