package q8;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
/* compiled from: StoneSerializer.java */
/* loaded from: classes2.dex */
public abstract class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private static final Charset f50974a = Charset.forName("UTF-8");

    /* JADX INFO: Access modifiers changed from: protected */
    public static void d(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.END_ARRAY) {
            jsonParser.c0();
            return;
        }
        throw new JsonParseException(jsonParser, "expected end of array value.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void e(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.END_OBJECT) {
            jsonParser.c0();
            return;
        }
        throw new JsonParseException(jsonParser, "expected end of object value.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void f(String str, JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.FIELD_NAME) {
            if (str.equals(jsonParser.r())) {
                jsonParser.c0();
                return;
            }
            throw new JsonParseException(jsonParser, "expected field '" + str + "', but was: '" + jsonParser.r() + "'");
        }
        throw new JsonParseException(jsonParser, "expected field name, but was: " + jsonParser.s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void g(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.START_ARRAY) {
            jsonParser.c0();
            return;
        }
        throw new JsonParseException(jsonParser, "expected array value.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void h(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.START_OBJECT) {
            jsonParser.c0();
            return;
        }
        throw new JsonParseException(jsonParser, "expected object value.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String i(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.VALUE_STRING) {
            return jsonParser.T();
        }
        throw new JsonParseException(jsonParser, "expected string value, but was " + jsonParser.s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void n(JsonParser jsonParser) {
        while (jsonParser.s() != null && !jsonParser.s().isStructEnd()) {
            if (jsonParser.s().isStructStart()) {
                jsonParser.i0();
            } else if (jsonParser.s() == JsonToken.FIELD_NAME) {
                jsonParser.c0();
            } else if (jsonParser.s().isScalarValue()) {
                jsonParser.c0();
            } else {
                throw new JsonParseException(jsonParser, "Can't skip token: " + jsonParser.s());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void o(JsonParser jsonParser) {
        if (jsonParser.s().isStructStart()) {
            jsonParser.i0();
            jsonParser.c0();
        } else if (jsonParser.s().isScalarValue()) {
            jsonParser.c0();
        } else {
            throw new JsonParseException(jsonParser, "Can't skip JSON value token: " + jsonParser.s());
        }
    }

    public abstract T a(JsonParser jsonParser);

    public T b(InputStream inputStream) {
        JsonParser w10 = g.f50984a.w(inputStream);
        w10.c0();
        return a(w10);
    }

    public T c(String str) {
        try {
            JsonParser y10 = g.f50984a.y(str);
            y10.c0();
            return a(y10);
        } catch (JsonParseException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new IllegalStateException("Impossible I/O exception", e11);
        }
    }

    public String j(T t10, boolean z10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m(t10, byteArrayOutputStream, z10);
            return new String(byteArrayOutputStream.toByteArray(), f50974a);
        } catch (JsonGenerationException e10) {
            throw new IllegalStateException("Impossible JSON exception", e10);
        } catch (IOException e11) {
            throw new IllegalStateException("Impossible I/O exception", e11);
        }
    }

    public abstract void k(T t10, JsonGenerator jsonGenerator);

    public void l(T t10, OutputStream outputStream) {
        m(t10, outputStream, false);
    }

    public void m(T t10, OutputStream outputStream, boolean z10) {
        JsonGenerator o10 = g.f50984a.o(outputStream);
        if (z10) {
            o10.n();
        }
        try {
            k(t10, o10);
            o10.flush();
        } catch (JsonGenerationException e10) {
            throw new IllegalStateException("Impossible JSON generation exception", e10);
        }
    }
}
