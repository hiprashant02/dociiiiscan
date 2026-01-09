package n8;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: DbxHost.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: e  reason: collision with root package name */
    public static final d f49156e = new d("api.dropboxapi.com", "content.dropboxapi.com", "www.dropbox.com", "notify.dropboxapi.com");

    /* renamed from: f  reason: collision with root package name */
    public static final JsonReader<d> f49157f = new a();

    /* renamed from: g  reason: collision with root package name */
    public static final com.dropbox.core.json.a<d> f49158g = new b();

    /* renamed from: a  reason: collision with root package name */
    private final String f49159a;

    /* renamed from: b  reason: collision with root package name */
    private final String f49160b;

    /* renamed from: c  reason: collision with root package name */
    private final String f49161c;

    /* renamed from: d  reason: collision with root package name */
    private final String f49162d;

    /* compiled from: DbxHost.java */
    /* loaded from: classes2.dex */
    static class a extends JsonReader<d> {
        a() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public d d(JsonParser jsonParser) {
            JsonToken s10 = jsonParser.s();
            if (s10 == JsonToken.VALUE_STRING) {
                String T = jsonParser.T();
                JsonReader.c(jsonParser);
                return d.g(T);
            } else if (s10 == JsonToken.START_OBJECT) {
                com.fasterxml.jackson.core.c V = jsonParser.V();
                JsonReader.c(jsonParser);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    try {
                        if (r10.equals("api")) {
                            str = JsonReader.f15545h.f(jsonParser, r10, str);
                        } else if (r10.equals("content")) {
                            str2 = JsonReader.f15545h.f(jsonParser, r10, str2);
                        } else if (r10.equals("web")) {
                            str3 = JsonReader.f15545h.f(jsonParser, r10, str3);
                        } else if (r10.equals("notify")) {
                            str4 = JsonReader.f15545h.f(jsonParser, r10, str4);
                        } else {
                            throw new JsonReadException("unknown field", jsonParser.q());
                        }
                    } catch (JsonReadException e10) {
                        throw e10.a(r10);
                    }
                }
                JsonReader.a(jsonParser);
                if (str != null) {
                    if (str2 != null) {
                        if (str3 != null) {
                            if (str4 != null) {
                                return new d(str, str2, str3, str4);
                            }
                            throw new JsonReadException("missing field \"notify\"", V);
                        }
                        throw new JsonReadException("missing field \"web\"", V);
                    }
                    throw new JsonReadException("missing field \"content\"", V);
                }
                throw new JsonReadException("missing field \"api\"", V);
            } else {
                throw new JsonReadException("expecting a string or an object", jsonParser.V());
            }
        }
    }

    /* compiled from: DbxHost.java */
    /* loaded from: classes2.dex */
    static class b extends com.dropbox.core.json.a<d> {
        b() {
        }

        @Override // com.dropbox.core.json.a
        /* renamed from: d */
        public void a(d dVar, JsonGenerator jsonGenerator) {
            String l10 = dVar.l();
            if (l10 != null) {
                jsonGenerator.G0(l10);
                return;
            }
            jsonGenerator.C0();
            jsonGenerator.I0("api", dVar.f49159a);
            jsonGenerator.I0("content", dVar.f49160b);
            jsonGenerator.I0("web", dVar.f49161c);
            jsonGenerator.I0("notify", dVar.f49162d);
            jsonGenerator.s();
        }
    }

    public d(String str, String str2, String str3, String str4) {
        this.f49159a = str;
        this.f49160b = str2;
        this.f49161c = str3;
        this.f49162d = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d g(String str) {
        return new d("api-" + str, "api-content-" + str, "meta-" + str, "api-notify-" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String l() {
        if (this.f49161c.startsWith("meta-") && this.f49159a.startsWith("api-") && this.f49160b.startsWith("api-content-") && this.f49162d.startsWith("api-notify-")) {
            String substring = this.f49161c.substring(5);
            String substring2 = this.f49159a.substring(4);
            String substring3 = this.f49160b.substring(12);
            String substring4 = this.f49162d.substring(11);
            if (substring.equals(substring2) && substring.equals(substring3) && substring.equals(substring4)) {
                return substring;
            }
            return null;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f49159a.equals(this.f49159a) && dVar.f49160b.equals(this.f49160b) && dVar.f49161c.equals(this.f49161c) && dVar.f49162d.equals(this.f49162d)) {
            return true;
        }
        return false;
    }

    public String h() {
        return this.f49159a;
    }

    public int hashCode() {
        return Arrays.hashCode(new String[]{this.f49159a, this.f49160b, this.f49161c, this.f49162d});
    }

    public String i() {
        return this.f49160b;
    }

    public String j() {
        return this.f49162d;
    }

    public String k() {
        return this.f49161c;
    }
}
