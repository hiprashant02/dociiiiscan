package p8;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/* compiled from: DbxOAuthError.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    public static final Set<String> f50077c = new HashSet(Arrays.asList("invalid_request", "invalid_grant", "unsupported_grant_type"));

    /* renamed from: d  reason: collision with root package name */
    public static final JsonReader<b> f50078d = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f50079a;

    /* renamed from: b  reason: collision with root package name */
    private final String f50080b;

    /* compiled from: DbxOAuthError.java */
    /* loaded from: classes2.dex */
    static class a extends JsonReader<b> {
        a() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public final b d(JsonParser jsonParser) {
            com.fasterxml.jackson.core.c b10 = JsonReader.b(jsonParser);
            String str = null;
            String str2 = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                jsonParser.c0();
                try {
                    if (r10.equals("error")) {
                        str = JsonReader.f15545h.f(jsonParser, r10, str);
                    } else if (r10.equals("error_description")) {
                        str2 = JsonReader.f15545h.f(jsonParser, r10, str2);
                    } else {
                        JsonReader.j(jsonParser);
                    }
                } catch (JsonReadException e10) {
                    throw e10.a(r10);
                }
            }
            JsonReader.a(jsonParser);
            if (str != null) {
                return new b(str, str2);
            }
            throw new JsonReadException("missing field \"error\"", b10);
        }
    }

    public b(String str, String str2) {
        if (f50077c.contains(str)) {
            this.f50079a = str;
        } else {
            this.f50079a = "unknown";
        }
        this.f50080b = str2;
    }

    public String a() {
        return this.f50079a;
    }

    public String b() {
        return this.f50080b;
    }
}
