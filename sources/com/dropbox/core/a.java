package com.dropbox.core;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ApiErrorResponse.java */
/* loaded from: classes2.dex */
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f15471a;

    /* renamed from: b  reason: collision with root package name */
    private d f15472b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApiErrorResponse.java */
    /* renamed from: com.dropbox.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0305a<T> extends q8.c<a<T>> {

        /* renamed from: b  reason: collision with root package name */
        private q8.c<T> f15473b;

        public C0305a(q8.c<T> cVar) {
            this.f15473b = cVar;
        }

        @Override // q8.c
        /* renamed from: p */
        public a<T> a(JsonParser jsonParser) {
            q8.c.h(jsonParser);
            T t10 = null;
            d dVar = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                jsonParser.c0();
                if ("error".equals(r10)) {
                    t10 = this.f15473b.a(jsonParser);
                } else if ("user_message".equals(r10)) {
                    dVar = d.f15520c.a(jsonParser);
                } else {
                    q8.c.o(jsonParser);
                }
            }
            if (t10 != null) {
                a<T> aVar = new a<>(t10, dVar);
                q8.c.e(jsonParser);
                return aVar;
            }
            throw new JsonParseException(jsonParser, "Required field \"error\" missing.");
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(a<T> aVar, JsonGenerator jsonGenerator) {
            throw new UnsupportedOperationException("Error wrapper serialization not supported.");
        }
    }

    public a(T t10, d dVar) {
        if (t10 != null) {
            this.f15471a = t10;
            this.f15472b = dVar;
            return;
        }
        throw new NullPointerException("error");
    }

    public T a() {
        return this.f15471a;
    }

    public d b() {
        return this.f15472b;
    }
}
