package n8;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
/* compiled from: DbxAuthFinish.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: j  reason: collision with root package name */
    public static final JsonReader<b> f49140j = new a();

    /* renamed from: k  reason: collision with root package name */
    public static final JsonReader<String> f49141k = new C0641b();

    /* renamed from: l  reason: collision with root package name */
    public static final JsonReader<String> f49142l = new c();

    /* renamed from: a  reason: collision with root package name */
    private final String f49143a;

    /* renamed from: b  reason: collision with root package name */
    private final Long f49144b;

    /* renamed from: c  reason: collision with root package name */
    private final String f49145c;

    /* renamed from: d  reason: collision with root package name */
    private final String f49146d;

    /* renamed from: e  reason: collision with root package name */
    private final String f49147e;

    /* renamed from: f  reason: collision with root package name */
    private final String f49148f;

    /* renamed from: g  reason: collision with root package name */
    private final String f49149g;

    /* renamed from: h  reason: collision with root package name */
    private long f49150h = System.currentTimeMillis();

    /* renamed from: i  reason: collision with root package name */
    private final String f49151i;

    /* compiled from: DbxAuthFinish.java */
    /* loaded from: classes2.dex */
    static class a extends JsonReader<b> {
        a() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public b d(JsonParser jsonParser) {
            com.fasterxml.jackson.core.c b10 = JsonReader.b(jsonParser);
            String str = null;
            String str2 = null;
            Long l10 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                JsonReader.c(jsonParser);
                try {
                    if (r10.equals("token_type")) {
                        str = b.f49141k.f(jsonParser, r10, str);
                    } else if (r10.equals("access_token")) {
                        str2 = b.f49142l.f(jsonParser, r10, str2);
                    } else if (r10.equals("expires_in")) {
                        l10 = JsonReader.f15541d.f(jsonParser, r10, l10);
                    } else if (r10.equals("refresh_token")) {
                        str3 = JsonReader.f15545h.f(jsonParser, r10, str3);
                    } else if (r10.equals("uid")) {
                        str4 = JsonReader.f15545h.f(jsonParser, r10, str4);
                    } else if (r10.equals("account_id")) {
                        str6 = JsonReader.f15545h.f(jsonParser, r10, str6);
                    } else if (r10.equals("team_id")) {
                        str5 = JsonReader.f15545h.f(jsonParser, r10, str5);
                    } else if (r10.equals("state")) {
                        str7 = JsonReader.f15545h.f(jsonParser, r10, str7);
                    } else if (r10.equals("scope")) {
                        str8 = JsonReader.f15545h.f(jsonParser, r10, str8);
                    } else {
                        JsonReader.j(jsonParser);
                    }
                } catch (JsonReadException e10) {
                    throw e10.a(r10);
                }
            }
            JsonReader.a(jsonParser);
            if (str != null) {
                if (str2 != null) {
                    if (str4 != null) {
                        if (str6 == null && str5 == null) {
                            throw new JsonReadException("missing field \"account_id\" and missing field \"team_id\"", b10);
                        }
                        if (str3 != null && l10 == null) {
                            throw new JsonReadException("missing field \"expires_in\"", b10);
                        }
                        return new b(str2, l10, str3, str4, str5, str6, str7, str8);
                    }
                    throw new JsonReadException("missing field \"uid\"", b10);
                }
                throw new JsonReadException("missing field \"access_token\"", b10);
            }
            throw new JsonReadException("missing field \"token_type\"", b10);
        }
    }

    /* compiled from: DbxAuthFinish.java */
    /* renamed from: n8.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static class C0641b extends JsonReader<String> {
        C0641b() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public String d(JsonParser jsonParser) {
            try {
                String T = jsonParser.T();
                if (!T.equals("Bearer") && !T.equals("bearer")) {
                    throw new JsonReadException("expecting \"Bearer\": got " + r8.d.h(T), jsonParser.V());
                }
                jsonParser.c0();
                return T;
            } catch (JsonParseException e10) {
                throw JsonReadException.b(e10);
            }
        }
    }

    /* compiled from: DbxAuthFinish.java */
    /* loaded from: classes2.dex */
    static class c extends JsonReader<String> {
        c() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public String d(JsonParser jsonParser) {
            try {
                String T = jsonParser.T();
                String g10 = n8.a.g(T);
                if (g10 == null) {
                    jsonParser.c0();
                    return T;
                }
                throw new JsonReadException(g10, jsonParser.V());
            } catch (JsonParseException e10) {
                throw JsonReadException.b(e10);
            }
        }
    }

    public b(String str, Long l10, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f49143a = str;
        this.f49144b = l10;
        this.f49145c = str2;
        this.f49146d = str3;
        this.f49147e = str5;
        this.f49148f = str4;
        this.f49149g = str6;
        this.f49151i = str7;
    }

    public String a() {
        return this.f49143a;
    }

    public Long b() {
        Long l10 = this.f49144b;
        if (l10 == null) {
            return null;
        }
        return Long.valueOf(this.f49150h + (l10.longValue() * 1000));
    }

    public String c() {
        return this.f49145c;
    }

    public String d() {
        return this.f49151i;
    }

    public String e() {
        return this.f49146d;
    }
}
