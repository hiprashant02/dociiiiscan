package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Protobuf.java */
/* loaded from: classes2.dex */
public final class f1 {
    private static final f1 INSTANCE = new f1();
    private final ConcurrentMap<Class<?>, l1<?>> schemaCache = new ConcurrentHashMap();
    private final m1 schemaFactory = new l0();

    private f1() {
    }

    public static f1 getInstance() {
        return INSTANCE;
    }

    int getTotalSchemaSize() {
        int i10 = 0;
        for (l1<?> l1Var : this.schemaCache.values()) {
            if (l1Var instanceof w0) {
                i10 += ((w0) l1Var).getSchemaSize();
            }
        }
        return i10;
    }

    <T> boolean isInitialized(T t10) {
        return schemaFor((f1) t10).isInitialized(t10);
    }

    public <T> void makeImmutable(T t10) {
        schemaFor((f1) t10).makeImmutable(t10);
    }

    public <T> void mergeFrom(T t10, j1 j1Var) {
        mergeFrom(t10, j1Var, r.getEmptyRegistry());
    }

    public l1<?> registerSchema(Class<?> cls, l1<?> l1Var) {
        c0.checkNotNull(cls, "messageType");
        c0.checkNotNull(l1Var, "schema");
        return this.schemaCache.putIfAbsent(cls, l1Var);
    }

    public l1<?> registerSchemaOverride(Class<?> cls, l1<?> l1Var) {
        c0.checkNotNull(cls, "messageType");
        c0.checkNotNull(l1Var, "schema");
        return this.schemaCache.put(cls, l1Var);
    }

    public <T> l1<T> schemaFor(Class<T> cls) {
        c0.checkNotNull(cls, "messageType");
        l1<T> l1Var = (l1<T>) this.schemaCache.get(cls);
        if (l1Var == null) {
            l1<T> createSchema = this.schemaFactory.createSchema(cls);
            l1<T> l1Var2 = (l1<T>) registerSchema(cls, createSchema);
            return l1Var2 != null ? l1Var2 : createSchema;
        }
        return l1Var;
    }

    public <T> void writeTo(T t10, Writer writer) {
        schemaFor((f1) t10).writeTo(t10, writer);
    }

    public <T> void mergeFrom(T t10, j1 j1Var, r rVar) {
        schemaFor((f1) t10).mergeFrom(t10, j1Var, rVar);
    }

    public <T> l1<T> schemaFor(T t10) {
        return schemaFor((Class) t10.getClass());
    }
}
