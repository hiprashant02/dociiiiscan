package e9;

import com.dropbox.core.v2.common.a;
import com.dropbox.core.v2.userscommon.AccountType;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import e9.d;
import e9.e;
import java.util.Arrays;
/* compiled from: FullAccount.java */
/* loaded from: classes2.dex */
public class c extends e9.a {

    /* renamed from: g  reason: collision with root package name */
    protected final String f41935g;

    /* renamed from: h  reason: collision with root package name */
    protected final String f41936h;

    /* renamed from: i  reason: collision with root package name */
    protected final String f41937i;

    /* renamed from: j  reason: collision with root package name */
    protected final d f41938j;

    /* renamed from: k  reason: collision with root package name */
    protected final String f41939k;

    /* renamed from: l  reason: collision with root package name */
    protected final boolean f41940l;

    /* renamed from: m  reason: collision with root package name */
    protected final AccountType f41941m;

    /* renamed from: n  reason: collision with root package name */
    protected final com.dropbox.core.v2.common.a f41942n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FullAccount.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<c> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f41943b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public c s(JsonParser jsonParser, boolean z10) {
            String str;
            Boolean bool = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Boolean bool2 = null;
                Boolean bool3 = null;
                String str2 = null;
                e eVar = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                AccountType accountType = null;
                com.dropbox.core.v2.common.a aVar = null;
                String str6 = null;
                String str7 = null;
                d dVar = null;
                String str8 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("account_id".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("name".equals(r10)) {
                        eVar = e.a.f41952b.a(jsonParser);
                    } else if ("email".equals(r10)) {
                        str3 = q8.d.f().a(jsonParser);
                    } else if (IDToken.EMAIL_VERIFIED.equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else if ("disabled".equals(r10)) {
                        bool2 = q8.d.a().a(jsonParser);
                    } else if (IDToken.LOCALE.equals(r10)) {
                        str4 = q8.d.f().a(jsonParser);
                    } else if ("referral_link".equals(r10)) {
                        str5 = q8.d.f().a(jsonParser);
                    } else if ("is_paired".equals(r10)) {
                        bool3 = q8.d.a().a(jsonParser);
                    } else if ("account_type".equals(r10)) {
                        accountType = AccountType.b.f15870b.a(jsonParser);
                    } else if ("root_info".equals(r10)) {
                        aVar = a.C0308a.f15589b.a(jsonParser);
                    } else if ("profile_photo_url".equals(r10)) {
                        str6 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else if (ImpressionData.IMPRESSION_DATA_KEY_COUNTRY.equals(r10)) {
                        str7 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else if ("team".equals(r10)) {
                        dVar = (d) q8.d.e(d.a.f41946b).a(jsonParser);
                    } else if ("team_member_id".equals(r10)) {
                        str8 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    if (eVar != null) {
                        if (str3 != null) {
                            if (bool != null) {
                                if (bool2 != null) {
                                    if (str4 != null) {
                                        if (str5 != null) {
                                            if (bool3 != null) {
                                                if (accountType != null) {
                                                    if (aVar != null) {
                                                        c cVar = new c(str2, eVar, str3, bool.booleanValue(), bool2.booleanValue(), str4, str5, bool3.booleanValue(), accountType, aVar, str6, str7, dVar, str8);
                                                        if (!z10) {
                                                            q8.c.e(jsonParser);
                                                        }
                                                        q8.b.a(cVar, cVar.d());
                                                        return cVar;
                                                    }
                                                    throw new JsonParseException(jsonParser, "Required field \"root_info\" missing.");
                                                }
                                                throw new JsonParseException(jsonParser, "Required field \"account_type\" missing.");
                                            }
                                            throw new JsonParseException(jsonParser, "Required field \"is_paired\" missing.");
                                        }
                                        throw new JsonParseException(jsonParser, "Required field \"referral_link\" missing.");
                                    }
                                    throw new JsonParseException(jsonParser, "Required field \"locale\" missing.");
                                }
                                throw new JsonParseException(jsonParser, "Required field \"disabled\" missing.");
                            }
                            throw new JsonParseException(jsonParser, "Required field \"email_verified\" missing.");
                        }
                        throw new JsonParseException(jsonParser, "Required field \"email\" missing.");
                    }
                    throw new JsonParseException(jsonParser, "Required field \"name\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"account_id\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(c cVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("account_id");
            q8.d.f().k(cVar.f41928a, jsonGenerator);
            jsonGenerator.t("name");
            e.a.f41952b.k(cVar.f41929b, jsonGenerator);
            jsonGenerator.t("email");
            q8.d.f().k(cVar.f41930c, jsonGenerator);
            jsonGenerator.t(IDToken.EMAIL_VERIFIED);
            q8.d.a().k(Boolean.valueOf(cVar.f41931d), jsonGenerator);
            jsonGenerator.t("disabled");
            q8.d.a().k(Boolean.valueOf(cVar.f41933f), jsonGenerator);
            jsonGenerator.t(IDToken.LOCALE);
            q8.d.f().k(cVar.f41936h, jsonGenerator);
            jsonGenerator.t("referral_link");
            q8.d.f().k(cVar.f41937i, jsonGenerator);
            jsonGenerator.t("is_paired");
            q8.d.a().k(Boolean.valueOf(cVar.f41940l), jsonGenerator);
            jsonGenerator.t("account_type");
            AccountType.b.f15870b.k(cVar.f41941m, jsonGenerator);
            jsonGenerator.t("root_info");
            a.C0308a.f15589b.k(cVar.f41942n, jsonGenerator);
            if (cVar.f41932e != null) {
                jsonGenerator.t("profile_photo_url");
                q8.d.d(q8.d.f()).k(cVar.f41932e, jsonGenerator);
            }
            if (cVar.f41935g != null) {
                jsonGenerator.t(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY);
                q8.d.d(q8.d.f()).k(cVar.f41935g, jsonGenerator);
            }
            if (cVar.f41938j != null) {
                jsonGenerator.t("team");
                q8.d.e(d.a.f41946b).k(cVar.f41938j, jsonGenerator);
            }
            if (cVar.f41939k != null) {
                jsonGenerator.t("team_member_id");
                q8.d.d(q8.d.f()).k(cVar.f41939k, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public c(String str, e eVar, String str2, boolean z10, boolean z11, String str3, String str4, boolean z12, AccountType accountType, com.dropbox.core.v2.common.a aVar, String str5, String str6, d dVar, String str7) {
        super(str, eVar, str2, z10, z11, str5);
        if (str6 != null) {
            if (str6.length() >= 2) {
                if (str6.length() > 2) {
                    throw new IllegalArgumentException("String 'country' is longer than 2");
                }
            } else {
                throw new IllegalArgumentException("String 'country' is shorter than 2");
            }
        }
        this.f41935g = str6;
        if (str3 != null) {
            if (str3.length() >= 2) {
                this.f41936h = str3;
                if (str4 != null) {
                    this.f41937i = str4;
                    this.f41938j = dVar;
                    this.f41939k = str7;
                    this.f41940l = z12;
                    if (accountType != null) {
                        this.f41941m = accountType;
                        if (aVar != null) {
                            this.f41942n = aVar;
                            return;
                        }
                        throw new IllegalArgumentException("Required value for 'rootInfo' is null");
                    }
                    throw new IllegalArgumentException("Required value for 'accountType' is null");
                }
                throw new IllegalArgumentException("Required value for 'referralLink' is null");
            }
            throw new IllegalArgumentException("String 'locale' is shorter than 2");
        }
        throw new IllegalArgumentException("Required value for 'locale' is null");
    }

    public String a() {
        return this.f41930c;
    }

    public e b() {
        return this.f41929b;
    }

    public String c() {
        return this.f41932e;
    }

    public String d() {
        return a.f41943b.j(this, true);
    }

    public boolean equals(Object obj) {
        e eVar;
        e eVar2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        AccountType accountType;
        AccountType accountType2;
        com.dropbox.core.v2.common.a aVar;
        com.dropbox.core.v2.common.a aVar2;
        String str7;
        String str8;
        String str9;
        String str10;
        d dVar;
        d dVar2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        c cVar = (c) obj;
        String str11 = this.f41928a;
        String str12 = cVar.f41928a;
        if ((str11 == str12 || str11.equals(str12)) && (((eVar = this.f41929b) == (eVar2 = cVar.f41929b) || eVar.equals(eVar2)) && (((str = this.f41930c) == (str2 = cVar.f41930c) || str.equals(str2)) && this.f41931d == cVar.f41931d && this.f41933f == cVar.f41933f && (((str3 = this.f41936h) == (str4 = cVar.f41936h) || str3.equals(str4)) && (((str5 = this.f41937i) == (str6 = cVar.f41937i) || str5.equals(str6)) && this.f41940l == cVar.f41940l && (((accountType = this.f41941m) == (accountType2 = cVar.f41941m) || accountType.equals(accountType2)) && (((aVar = this.f41942n) == (aVar2 = cVar.f41942n) || aVar.equals(aVar2)) && (((str7 = this.f41932e) == (str8 = cVar.f41932e) || (str7 != null && str7.equals(str8))) && (((str9 = this.f41935g) == (str10 = cVar.f41935g) || (str9 != null && str9.equals(str10))) && ((dVar = this.f41938j) == (dVar2 = cVar.f41938j) || (dVar != null && dVar.equals(dVar2)))))))))))) {
            String str13 = this.f41939k;
            String str14 = cVar.f41939k;
            if (str13 == str14) {
                return true;
            }
            if (str13 != null && str13.equals(str14)) {
                return true;
            }
        }
        return false;
    }

    @Override // e9.a
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f41935g, this.f41936h, this.f41937i, this.f41938j, this.f41939k, Boolean.valueOf(this.f41940l), this.f41941m, this.f41942n});
    }

    public String toString() {
        return a.f41943b.j(this, false);
    }
}
