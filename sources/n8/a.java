package n8;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.ironsource.b9;
import com.microsoft.identity.common.java.dto.Credential;
/* compiled from: DbxAppInfo.java */
/* loaded from: classes2.dex */
public class a extends r8.b {

    /* renamed from: d  reason: collision with root package name */
    public static final JsonReader<a> f49134d = new C0640a();

    /* renamed from: e  reason: collision with root package name */
    public static final JsonReader<String> f49135e = new b();

    /* renamed from: f  reason: collision with root package name */
    public static final JsonReader<String> f49136f = new c();

    /* renamed from: a  reason: collision with root package name */
    private final String f49137a;

    /* renamed from: b  reason: collision with root package name */
    private final String f49138b;

    /* renamed from: c  reason: collision with root package name */
    private final d f49139c;

    /* compiled from: DbxAppInfo.java */
    /* renamed from: n8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static class C0640a extends JsonReader<a> {
        C0640a() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public final a d(JsonParser jsonParser) {
            com.fasterxml.jackson.core.c b10 = JsonReader.b(jsonParser);
            String str = null;
            d dVar = null;
            String str2 = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                jsonParser.c0();
                try {
                    if (r10.equals(b9.h.W)) {
                        str = a.f49135e.f(jsonParser, r10, str);
                    } else if (r10.equals(Credential.SerializedNames.SECRET)) {
                        str2 = a.f49136f.f(jsonParser, r10, str2);
                    } else if (r10.equals("host")) {
                        dVar = d.f49157f.f(jsonParser, r10, dVar);
                    } else {
                        JsonReader.j(jsonParser);
                    }
                } catch (JsonReadException e10) {
                    throw e10.a(r10);
                }
            }
            JsonReader.a(jsonParser);
            if (str != null) {
                if (dVar == null) {
                    dVar = d.f49156e;
                }
                return new a(str, str2, dVar);
            }
            throw new JsonReadException("missing field \"key\"", b10);
        }
    }

    /* compiled from: DbxAppInfo.java */
    /* loaded from: classes2.dex */
    static class b extends JsonReader<String> {
        b() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public String d(JsonParser jsonParser) {
            try {
                String T = jsonParser.T();
                String f10 = a.f(T);
                if (f10 == null) {
                    jsonParser.c0();
                    return T;
                }
                throw new JsonReadException("bad format for app key: " + f10, jsonParser.V());
            } catch (JsonParseException e10) {
                throw JsonReadException.b(e10);
            }
        }
    }

    /* compiled from: DbxAppInfo.java */
    /* loaded from: classes2.dex */
    static class c extends JsonReader<String> {
        c() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public String d(JsonParser jsonParser) {
            try {
                String T = jsonParser.T();
                String f10 = a.f(T);
                if (f10 == null) {
                    jsonParser.c0();
                    return T;
                }
                throw new JsonReadException("bad format for app secret: " + f10, jsonParser.V());
            } catch (JsonParseException e10) {
                throw JsonReadException.b(e10);
            }
        }
    }

    public a(String str, String str2, d dVar) {
        d(str);
        e(str2);
        this.f49137a = str;
        this.f49138b = str2;
        this.f49139c = dVar;
    }

    public static void d(String str) {
        String g10;
        if (str == null) {
            g10 = "can't be null";
        } else {
            g10 = g(str);
        }
        if (g10 == null) {
            return;
        }
        throw new IllegalArgumentException("Bad 'key': " + g10);
    }

    public static void e(String str) {
        String g10 = g(str);
        if (g10 == null) {
            return;
        }
        throw new IllegalArgumentException("Bad 'secret': " + g10);
    }

    public static String f(String str) {
        return g(str);
    }

    public static String g(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "can't be empty";
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt < '!' || charAt > '~') {
                return "invalid character at index " + i10 + ": " + r8.d.h("" + charAt);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r8.b
    public void a(r8.a aVar) {
        aVar.a(b9.h.W).d(this.f49137a);
        aVar.a(Credential.SerializedNames.SECRET).d(this.f49138b);
    }
}
