package com.microsoft.graph.serializer;

import com.google.gson.Gson;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.lang.reflect.Type;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Objects;
/* compiled from: EnumSetSerializer.java */
/* loaded from: classes4.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f40090a;

    public h(ng.b bVar) {
        Objects.requireNonNull(bVar, "parameter logger cannot be null");
        this.f40090a = new com.google.gson.d().f(new FallbackTypeAdapterFactory(bVar)).b();
    }

    public EnumSet<?> a(Type type, String str) {
        Objects.requireNonNull(type, "parameter type cannot be null");
        Objects.requireNonNull(str, "parameter jsonStrToDeserialize cannot be null");
        return (EnumSet) this.f40090a.p(b9.i.f23666d + str + b9.i.f23668e, type);
    }

    public com.google.gson.m b(EnumSet<?> enumSet) {
        Objects.requireNonNull(enumSet, "parameter src cannot be null");
        StringBuilder sb2 = new StringBuilder();
        Iterator<E> it2 = enumSet.iterator();
        while (it2.hasNext()) {
            String x10 = this.f40090a.x(it2.next());
            sb2.append(x10.substring(1, x10.length() - 1));
            if (it2.hasNext()) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
        return new com.google.gson.m(sb2.toString());
    }
}
