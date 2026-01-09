package p8;

import com.box.androidsdk.content.models.BoxCollaboration;
import com.dropbox.core.c;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.oauth.DbxOAuthException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import n8.d;
import n8.e;
import o8.a;
/* compiled from: DbxCredential.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    public static final JsonReader<a> f50069f = new b();

    /* renamed from: g  reason: collision with root package name */
    public static final com.dropbox.core.json.a<a> f50070g = new c();

    /* renamed from: a  reason: collision with root package name */
    private String f50071a;

    /* renamed from: b  reason: collision with root package name */
    private Long f50072b;

    /* renamed from: c  reason: collision with root package name */
    private final String f50073c;

    /* renamed from: d  reason: collision with root package name */
    private final String f50074d;

    /* renamed from: e  reason: collision with root package name */
    private final String f50075e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DbxCredential.java */
    /* renamed from: p8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0661a extends c.AbstractC0306c<p8.c> {
        C0661a() {
        }

        @Override // com.dropbox.core.c.AbstractC0306c
        /* renamed from: b */
        public p8.c a(a.b bVar) {
            if (bVar.d() == 200) {
                return (p8.c) com.dropbox.core.c.u(p8.c.f50081e, bVar);
            }
            throw new DbxOAuthException(com.dropbox.core.c.q(bVar), (p8.b) com.dropbox.core.c.u(p8.b.f50078d, bVar));
        }
    }

    /* compiled from: DbxCredential.java */
    /* loaded from: classes2.dex */
    static class b extends JsonReader<a> {
        b() {
        }

        @Override // com.dropbox.core.json.JsonReader
        /* renamed from: l */
        public final a d(JsonParser jsonParser) {
            com.fasterxml.jackson.core.c b10 = JsonReader.b(jsonParser);
            String str = null;
            Long l10 = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                jsonParser.c0();
                try {
                    if (r10.equals("access_token")) {
                        str = JsonReader.f15545h.f(jsonParser, r10, str);
                    } else if (r10.equals(BoxCollaboration.FIELD_EXPIRES_AT)) {
                        l10 = JsonReader.f15539b.f(jsonParser, r10, l10);
                    } else if (r10.equals("refresh_token")) {
                        str2 = JsonReader.f15545h.f(jsonParser, r10, str2);
                    } else if (r10.equals("app_key")) {
                        str3 = JsonReader.f15545h.f(jsonParser, r10, str3);
                    } else if (r10.equals("app_secret")) {
                        str4 = JsonReader.f15545h.f(jsonParser, r10, str4);
                    } else {
                        JsonReader.j(jsonParser);
                    }
                } catch (JsonReadException e10) {
                    throw e10.a(r10);
                }
            }
            JsonReader.a(jsonParser);
            if (str != null) {
                return new a(str, l10, str2, str3, str4);
            }
            throw new JsonReadException("missing field \"access_token\"", b10);
        }
    }

    /* compiled from: DbxCredential.java */
    /* loaded from: classes2.dex */
    static class c extends com.dropbox.core.json.a<a> {
        c() {
        }

        @Override // com.dropbox.core.json.a
        /* renamed from: d */
        public void a(a aVar, JsonGenerator jsonGenerator) {
            jsonGenerator.C0();
            jsonGenerator.I0("access_token", aVar.f50071a);
            if (aVar.f50072b != null) {
                jsonGenerator.c0(BoxCollaboration.FIELD_EXPIRES_AT, aVar.f50072b.longValue());
            }
            if (aVar.f50073c != null) {
                jsonGenerator.I0("refresh_token", aVar.f50073c);
            }
            if (aVar.f50074d != null) {
                jsonGenerator.I0("app_key", aVar.f50074d);
            }
            if (aVar.f50075e != null) {
                jsonGenerator.I0("app_secret", aVar.f50075e);
            }
            jsonGenerator.s();
        }
    }

    public a(String str) {
        this(str, null, null, null, null);
    }

    public boolean a() {
        if (h() == null || System.currentTimeMillis() + 300000 <= h().longValue()) {
            return false;
        }
        return true;
    }

    public String g() {
        return this.f50071a;
    }

    public Long h() {
        return this.f50072b;
    }

    public String i() {
        return this.f50073c;
    }

    public p8.c j(e eVar) {
        return k(eVar, d.f49156e, null);
    }

    public p8.c k(e eVar, d dVar, Collection<String> collection) {
        if (this.f50073c != null) {
            if (this.f50074d != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("grant_type", "refresh_token");
                hashMap.put("refresh_token", this.f50073c);
                hashMap.put(IDToken.LOCALE, eVar.d());
                ArrayList arrayList = new ArrayList();
                String str = this.f50075e;
                if (str == null) {
                    hashMap.put("client_id", this.f50074d);
                } else {
                    com.dropbox.core.c.b(arrayList, this.f50074d, str);
                }
                if (collection != null) {
                    hashMap.put("scope", r8.d.g(collection, TokenAuthenticationScheme.SCHEME_DELIMITER));
                }
                p8.c cVar = (p8.c) com.dropbox.core.c.j(eVar, "OfficialDropboxJavaSDKv2", dVar.h(), "oauth2/token", com.dropbox.core.c.z(hashMap), arrayList, new C0661a());
                synchronized (this) {
                    this.f50071a = cVar.a();
                    this.f50072b = cVar.b();
                }
                return cVar;
            }
            throw new IllegalStateException("DbxCredential's constructor should always guarantee appKey is not null if refreshToken is not null.");
        }
        throw new DbxOAuthException(null, new p8.b("invalid_request", "Cannot refresh becasue there is no refresh token"));
    }

    public String toString() {
        return f50070g.b(this);
    }

    public a(String str, Long l10, String str2, String str3) {
        this(str, l10, str2, str3, null);
    }

    public a(String str, Long l10, String str2, String str3, String str4) {
        if (str == null) {
            throw new IllegalArgumentException("Missing access token.");
        }
        if (str2 != null && str3 == null) {
            throw new IllegalArgumentException("Can't refresh without app Key.");
        }
        if (str2 != null && l10 == null) {
            throw new IllegalArgumentException("Missing expireAt.");
        }
        this.f50071a = str;
        this.f50072b = l10;
        this.f50073c = str2;
        this.f50074d = str3;
        this.f50075e = str4;
    }
}
