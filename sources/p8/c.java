package p8;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
/* compiled from: DbxRefreshResult.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: e  reason: collision with root package name */
    public static final JsonReader<c> f50081e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f50082a;

    /* renamed from: b  reason: collision with root package name */
    private final long f50083b;

    /* renamed from: c  reason: collision with root package name */
    private long f50084c;

    /* renamed from: d  reason: collision with root package name */
    private String f50085d;

    /* compiled from: DbxRefreshResult.java */
    /* loaded from: classes2.dex */
    static class a extends JsonReader<c> {
        a() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public c d(JsonParser jsonParser) {
            com.fasterxml.jackson.core.c b10 = JsonReader.b(jsonParser);
            String str = null;
            String str2 = null;
            Long l10 = null;
            String str3 = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                JsonReader.c(jsonParser);
                try {
                    if (r10.equals("token_type")) {
                        str = n8.b.f49141k.f(jsonParser, r10, str);
                    } else if (r10.equals("access_token")) {
                        str2 = n8.b.f49142l.f(jsonParser, r10, str2);
                    } else if (r10.equals("expires_in")) {
                        l10 = JsonReader.f15541d.f(jsonParser, r10, l10);
                    } else if (r10.equals("scope")) {
                        str3 = JsonReader.f15545h.f(jsonParser, r10, str3);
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
                    if (l10 != null) {
                        return new c(str2, l10.longValue(), str3);
                    }
                    throw new JsonReadException("missing field \"expires_in\"", b10);
                }
                throw new JsonReadException("missing field \"access_token\"", b10);
            }
            throw new JsonReadException("missing field \"token_type\"", b10);
        }
    }

    public c(String str, long j10) {
        this(str, j10, null);
    }

    public String a() {
        return this.f50082a;
    }

    public Long b() {
        return Long.valueOf(this.f50084c + (this.f50083b * 1000));
    }

    public c(String str, long j10, String str2) {
        if (str != null) {
            this.f50082a = str;
            this.f50083b = j10;
            this.f50084c = System.currentTimeMillis();
            this.f50085d = str2;
            return;
        }
        throw new IllegalArgumentException("access token can't be null.");
    }
}
