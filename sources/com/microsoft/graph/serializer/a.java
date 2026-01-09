package com.microsoft.graph.serializer;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: AdditionalDataManager.java */
/* loaded from: classes4.dex */
public class a extends HashMap<String, com.google.gson.i> {

    /* renamed from: a  reason: collision with root package name */
    private final transient f0 f40079a;

    public a(f0 f0Var) {
        this.f40079a = f0Var;
    }

    private Set<String> a() {
        Field[] fields;
        HashSet hashSet = new HashSet();
        f0 f0Var = this.f40079a;
        if (f0Var != null) {
            for (Field field : f0Var.getClass().getFields()) {
                md.c cVar = (md.c) field.getAnnotation(md.c.class);
                if (cVar != null && field.getAnnotation(md.a.class) != null) {
                    hashSet.add(cVar.value());
                }
            }
        }
        return hashSet;
    }

    private Set<String> b(com.google.gson.k kVar) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, com.google.gson.i> entry : kVar.r()) {
            hashSet.add(entry.getKey());
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(com.google.gson.k kVar) {
        Set<String> a10 = a();
        HashSet<String> hashSet = new HashSet(b(kVar));
        hashSet.removeAll(a10);
        for (String str : hashSet) {
            put(str, kVar.s(str));
        }
    }
}
