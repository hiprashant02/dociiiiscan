package com.dropbox.core.json;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.InputStream;
/* loaded from: classes2.dex */
public abstract class JsonReader<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader<Long> f15538a = new c();

    /* renamed from: b  reason: collision with root package name */
    public static final JsonReader<Long> f15539b = new d();

    /* renamed from: c  reason: collision with root package name */
    public static final JsonReader<Integer> f15540c = new e();

    /* renamed from: d  reason: collision with root package name */
    public static final JsonReader<Long> f15541d = new f();

    /* renamed from: e  reason: collision with root package name */
    public static final JsonReader<Long> f15542e = new g();

    /* renamed from: f  reason: collision with root package name */
    public static final JsonReader<Double> f15543f = new h();

    /* renamed from: g  reason: collision with root package name */
    public static final JsonReader<Float> f15544g = new i();

    /* renamed from: h  reason: collision with root package name */
    public static final JsonReader<String> f15545h = new j();

    /* renamed from: i  reason: collision with root package name */
    public static final JsonReader<byte[]> f15546i = new k();

    /* renamed from: j  reason: collision with root package name */
    public static final JsonReader<Boolean> f15547j = new a();

    /* renamed from: k  reason: collision with root package name */
    public static final JsonReader<Object> f15548k = new b();

    /* renamed from: l  reason: collision with root package name */
    static final JsonFactory f15549l = new JsonFactory();

    /* loaded from: classes2.dex */
    public static abstract class FileLoadException extends Exception {

        /* loaded from: classes2.dex */
        public static final class IOError extends FileLoadException {
        }

        /* loaded from: classes2.dex */
        public static final class JsonError extends FileLoadException {
        }
    }

    /* loaded from: classes2.dex */
    static class a extends JsonReader<Boolean> {
        a() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Boolean d(JsonParser jsonParser) {
            return Boolean.valueOf(JsonReader.e(jsonParser));
        }
    }

    /* loaded from: classes2.dex */
    static class b extends JsonReader<Object> {
        b() {
        }

        @Override // com.dropbox.core.json.JsonReader
        public Object d(JsonParser jsonParser) {
            JsonReader.j(jsonParser);
            return null;
        }
    }

    /* loaded from: classes2.dex */
    static class c extends JsonReader<Long> {
        c() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Long d(JsonParser jsonParser) {
            return Long.valueOf(JsonReader.i(jsonParser));
        }
    }

    /* loaded from: classes2.dex */
    static class d extends JsonReader<Long> {
        d() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Long d(JsonParser jsonParser) {
            long x10 = jsonParser.x();
            jsonParser.c0();
            return Long.valueOf(x10);
        }
    }

    /* loaded from: classes2.dex */
    static class e extends JsonReader<Integer> {
        e() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Integer d(JsonParser jsonParser) {
            int w10 = jsonParser.w();
            jsonParser.c0();
            return Integer.valueOf(w10);
        }
    }

    /* loaded from: classes2.dex */
    static class f extends JsonReader<Long> {
        f() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Long d(JsonParser jsonParser) {
            return Long.valueOf(JsonReader.i(jsonParser));
        }
    }

    /* loaded from: classes2.dex */
    static class g extends JsonReader<Long> {
        g() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Long d(JsonParser jsonParser) {
            long i10 = JsonReader.i(jsonParser);
            if (i10 < 4294967296L) {
                return Long.valueOf(i10);
            }
            throw new JsonReadException("expecting a 32-bit unsigned integer, got: " + i10, jsonParser.V());
        }
    }

    /* loaded from: classes2.dex */
    static class h extends JsonReader<Double> {
        h() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Double d(JsonParser jsonParser) {
            double u10 = jsonParser.u();
            jsonParser.c0();
            return Double.valueOf(u10);
        }
    }

    /* loaded from: classes2.dex */
    static class i extends JsonReader<Float> {
        i() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public Float d(JsonParser jsonParser) {
            float v10 = jsonParser.v();
            jsonParser.c0();
            return Float.valueOf(v10);
        }
    }

    /* loaded from: classes2.dex */
    static class j extends JsonReader<String> {
        j() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public String d(JsonParser jsonParser) {
            try {
                String T = jsonParser.T();
                jsonParser.c0();
                return T;
            } catch (JsonParseException e10) {
                throw JsonReadException.b(e10);
            }
        }
    }

    /* loaded from: classes2.dex */
    static class k extends JsonReader<byte[]> {
        k() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public byte[] d(JsonParser jsonParser) {
            try {
                byte[] d10 = jsonParser.d();
                jsonParser.c0();
                return d10;
            } catch (JsonParseException e10) {
                throw JsonReadException.b(e10);
            }
        }
    }

    public static void a(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.END_OBJECT) {
            c(jsonParser);
            return;
        }
        throw new JsonReadException("expecting the end of an object (\"}\")", jsonParser.V());
    }

    public static com.fasterxml.jackson.core.c b(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.START_OBJECT) {
            com.fasterxml.jackson.core.c V = jsonParser.V();
            c(jsonParser);
            return V;
        }
        throw new JsonReadException("expecting the start of an object (\"{\")", jsonParser.V());
    }

    public static JsonToken c(JsonParser jsonParser) {
        try {
            return jsonParser.c0();
        } catch (JsonParseException e10) {
            throw JsonReadException.b(e10);
        }
    }

    public static boolean e(JsonParser jsonParser) {
        try {
            boolean k10 = jsonParser.k();
            jsonParser.c0();
            return k10;
        } catch (JsonParseException e10) {
            throw JsonReadException.b(e10);
        }
    }

    public static long i(JsonParser jsonParser) {
        try {
            long x10 = jsonParser.x();
            if (x10 >= 0) {
                jsonParser.c0();
                return x10;
            }
            throw new JsonReadException("expecting a non-negative number, got: " + x10, jsonParser.V());
        } catch (JsonParseException e10) {
            throw JsonReadException.b(e10);
        }
    }

    public static void j(JsonParser jsonParser) {
        try {
            jsonParser.i0();
            jsonParser.c0();
        } catch (JsonParseException e10) {
            throw JsonReadException.b(e10);
        }
    }

    public abstract T d(JsonParser jsonParser);

    public final T f(JsonParser jsonParser, String str, T t10) {
        if (t10 == null) {
            return d(jsonParser);
        }
        throw new JsonReadException("duplicate field \"" + str + "\"", jsonParser.V());
    }

    public T g(JsonParser jsonParser) {
        jsonParser.c0();
        T d10 = d(jsonParser);
        if (jsonParser.s() == null) {
            k(d10);
            return d10;
        }
        throw new AssertionError("The JSON library should ensure there's no tokens after the main value: " + jsonParser.s() + "@" + jsonParser.q());
    }

    public T h(InputStream inputStream) {
        try {
            return g(f15549l.w(inputStream));
        } catch (JsonParseException e10) {
            throw JsonReadException.b(e10);
        }
    }

    public void k(T t10) {
    }
}
