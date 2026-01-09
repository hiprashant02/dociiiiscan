package com.microsoft.graph.serializer;

import com.google.common.base.CaseFormat;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.stream.JsonToken;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class FallbackTypeAdapterFactory implements com.google.gson.q {

    /* renamed from: b  reason: collision with root package name */
    private static final TypeAdapter<Void> f40070b = new AnonymousClass1();

    /* renamed from: a  reason: collision with root package name */
    private final ng.b f40071a;

    /* renamed from: com.microsoft.graph.serializer.FallbackTypeAdapterFactory$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends TypeAdapter<Void> {
        AnonymousClass1() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Void read(com.google.gson.stream.a aVar) {
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Void r22) {
            bVar.x();
        }
    }

    /* loaded from: classes4.dex */
    private static final class EnumTypeAdapter<T> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f40072a;

        /* renamed from: b  reason: collision with root package name */
        private final ng.b f40073b;

        EnumTypeAdapter(Class<T> cls, ng.b bVar) {
            T[] enumConstants;
            this.f40073b = bVar;
            HashMap hashMap = new HashMap();
            for (T t10 : cls.getEnumConstants()) {
                hashMap.put(t10.toString(), t10);
            }
            this.f40072a = hashMap;
        }

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            T t10 = this.f40072a.get(CaseFormat.LOWER_CAMEL.to(CaseFormat.UPPER_UNDERSCORE, nextString));
            if (t10 == null) {
                ng.b bVar = this.f40073b;
                bVar.logDebug("The following value " + nextString + " could not be recognized as a member of the enum");
                return this.f40072a.get("unexpectedValue");
            }
            return t10;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.b bVar, T t10) {
            if (t10 == null) {
                bVar.x();
            } else {
                bVar.I0(CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, t10.toString()));
            }
        }
    }

    public FallbackTypeAdapterFactory(ng.b bVar) {
        Objects.requireNonNull(bVar, "parameter logger cannot be null");
        this.f40071a = bVar;
    }

    @Override // com.google.gson.q
    public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Objects.requireNonNull(aVar, "parameter type cannot be null");
        Class<? super T> rawType = aVar.getRawType();
        if (rawType.isEnum()) {
            return new EnumTypeAdapter(rawType, this.f40071a);
        }
        if (rawType == Void.class) {
            return (TypeAdapter<T>) f40070b;
        }
        if (!f0.class.isAssignableFrom(aVar.getRawType())) {
            return null;
        }
        TypeAdapter<T> s10 = gson.s(this, aVar);
        if (!(s10 instanceof ReflectiveTypeAdapterFactory.Adapter)) {
            return null;
        }
        return new ODataTypeParametrizedIJsonBackedTypedAdapter(this, gson, s10, aVar, this.f40071a);
    }
}
