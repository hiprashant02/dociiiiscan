package com.vungle.ads.internal.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;
/* compiled from: SafeObjectInputStream.kt */
/* loaded from: classes5.dex */
public final class s extends ObjectInputStream {
    private final List<Class<?>> allowed;

    /* JADX WARN: Multi-variable type inference failed */
    public s(InputStream inputStream, List<? extends Class<?>> list) {
        super(inputStream);
        this.allowed = list;
    }

    @Override // java.io.ObjectInputStream
    protected Class<?> resolveClass(ObjectStreamClass desc) {
        kotlin.jvm.internal.r.g(desc, "desc");
        Class<?> c10 = super.resolveClass(desc);
        if (this.allowed != null && !Number.class.isAssignableFrom(c10) && !kotlin.jvm.internal.r.b(String.class, c10) && !kotlin.jvm.internal.r.b(Boolean.class, c10) && !c10.isArray() && !this.allowed.contains(c10)) {
            throw new IOException("Deserialization is not allowed for " + desc.getName());
        }
        kotlin.jvm.internal.r.f(c10, "c");
        return c10;
    }
}
