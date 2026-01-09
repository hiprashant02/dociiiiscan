package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;
import java.lang.ref.SoftReference;
import l9.i;
/* loaded from: classes2.dex */
public class JsonFactory implements Serializable {

    /* renamed from: g  reason: collision with root package name */
    protected static final int f16076g = Feature.collectDefaults();

    /* renamed from: h  reason: collision with root package name */
    protected static final int f16077h = JsonParser.Feature.collectDefaults();

    /* renamed from: i  reason: collision with root package name */
    protected static final int f16078i = JsonGenerator.Feature.collectDefaults();

    /* renamed from: j  reason: collision with root package name */
    private static final g f16079j = n9.d.f49193f;

    /* renamed from: k  reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<n9.a>> f16080k = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    protected final transient m9.b f16081a;

    /* renamed from: b  reason: collision with root package name */
    protected final transient m9.a f16082b;

    /* renamed from: c  reason: collision with root package name */
    protected int f16083c;

    /* renamed from: d  reason: collision with root package name */
    protected int f16084d;

    /* renamed from: e  reason: collision with root package name */
    protected int f16085e;

    /* renamed from: f  reason: collision with root package name */
    protected g f16086f;

    /* loaded from: classes2.dex */
    public enum Feature {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);
        
        private final boolean _defaultState;

        Feature(boolean z10) {
            this._defaultState = z10;
        }

        public static int collectDefaults() {
            Feature[] values;
            int i10 = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    i10 |= feature.getMask();
                }
            }
            return i10;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i10) {
            if ((i10 & getMask()) != 0) {
                return true;
            }
            return false;
        }

        public int getMask() {
            return 1 << ordinal();
        }
    }

    public JsonFactory() {
        this(null);
    }

    public JsonFactory A(JsonGenerator.Feature feature) {
        this.f16085e = feature.getMask() | this.f16085e;
        return this;
    }

    public final boolean B(Feature feature) {
        if ((feature.getMask() & this.f16083c) != 0) {
            return true;
        }
        return false;
    }

    protected k9.b a(Object obj, boolean z10) {
        return new k9.b(l(), obj, z10);
    }

    protected JsonGenerator b(Writer writer, k9.b bVar) {
        i iVar = new i(bVar, this.f16085e, null, writer);
        g gVar = this.f16086f;
        if (gVar != f16079j) {
            iVar.a1(gVar);
        }
        return iVar;
    }

    protected JsonParser c(InputStream inputStream, k9.b bVar) {
        return new l9.a(bVar, inputStream).c(this.f16084d, null, this.f16082b, this.f16081a, this.f16083c);
    }

    protected JsonParser d(Reader reader, k9.b bVar) {
        return new l9.f(bVar, this.f16084d, reader, null, this.f16081a.n(this.f16083c));
    }

    protected JsonParser e(char[] cArr, int i10, int i11, k9.b bVar, boolean z10) {
        return new l9.f(bVar, this.f16084d, null, null, this.f16081a.n(this.f16083c), cArr, i10, i10 + i11, z10);
    }

    protected JsonGenerator f(OutputStream outputStream, k9.b bVar) {
        l9.g gVar = new l9.g(bVar, this.f16085e, null, outputStream);
        g gVar2 = this.f16086f;
        if (gVar2 != f16079j) {
            gVar.a1(gVar2);
        }
        return gVar;
    }

    protected Writer g(OutputStream outputStream, JsonEncoding jsonEncoding, k9.b bVar) {
        if (jsonEncoding == JsonEncoding.UTF8) {
            return new k9.i(bVar, outputStream);
        }
        return new OutputStreamWriter(outputStream, jsonEncoding.getJavaName());
    }

    public n9.a l() {
        n9.a aVar;
        if (B(Feature.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING)) {
            ThreadLocal<SoftReference<n9.a>> threadLocal = f16080k;
            SoftReference<n9.a> softReference = threadLocal.get();
            if (softReference == null) {
                aVar = null;
            } else {
                aVar = softReference.get();
            }
            if (aVar == null) {
                n9.a aVar2 = new n9.a();
                threadLocal.set(new SoftReference<>(aVar2));
                return aVar2;
            }
            return aVar;
        }
        return new n9.a();
    }

    public boolean m() {
        return true;
    }

    public final JsonFactory n(JsonGenerator.Feature feature, boolean z10) {
        if (z10) {
            return A(feature);
        }
        return z(feature);
    }

    public JsonGenerator o(OutputStream outputStream) {
        return p(outputStream, JsonEncoding.UTF8);
    }

    public JsonGenerator p(OutputStream outputStream, JsonEncoding jsonEncoding) {
        k9.b a10 = a(outputStream, false);
        a10.r(jsonEncoding);
        if (jsonEncoding == JsonEncoding.UTF8) {
            return f(i(outputStream, a10), a10);
        }
        return b(k(g(outputStream, jsonEncoding, a10), a10), a10);
    }

    public JsonGenerator q(Writer writer) {
        k9.b a10 = a(writer, false);
        return b(k(writer, a10), a10);
    }

    @Deprecated
    public JsonGenerator r(OutputStream outputStream, JsonEncoding jsonEncoding) {
        return p(outputStream, jsonEncoding);
    }

    @Deprecated
    public JsonGenerator s(Writer writer) {
        return q(writer);
    }

    @Deprecated
    public JsonParser t(InputStream inputStream) {
        return w(inputStream);
    }

    @Deprecated
    public JsonParser u(Reader reader) {
        return x(reader);
    }

    @Deprecated
    public JsonParser v(String str) {
        return y(str);
    }

    public JsonParser w(InputStream inputStream) {
        k9.b a10 = a(inputStream, false);
        return c(h(inputStream, a10), a10);
    }

    public JsonParser x(Reader reader) {
        k9.b a10 = a(reader, false);
        return d(j(reader, a10), a10);
    }

    public JsonParser y(String str) {
        int length = str.length();
        if (length <= 32768 && m()) {
            k9.b a10 = a(str, true);
            char[] g10 = a10.g(length);
            str.getChars(0, length, g10, 0);
            return e(g10, 0, length, a10, true);
        }
        return x(new StringReader(str));
    }

    public JsonFactory z(JsonGenerator.Feature feature) {
        this.f16085e = (~feature.getMask()) & this.f16085e;
        return this;
    }

    public JsonFactory(e eVar) {
        this.f16081a = m9.b.i();
        this.f16082b = m9.a.t();
        this.f16083c = f16076g;
        this.f16084d = f16077h;
        this.f16085e = f16078i;
        this.f16086f = f16079j;
    }

    protected final InputStream h(InputStream inputStream, k9.b bVar) {
        return inputStream;
    }

    protected final OutputStream i(OutputStream outputStream, k9.b bVar) {
        return outputStream;
    }

    protected final Reader j(Reader reader, k9.b bVar) {
        return reader;
    }

    protected final Writer k(Writer writer, k9.b bVar) {
        return writer;
    }
}
