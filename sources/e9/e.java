package e9;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: Name.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    protected final String f41947a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f41948b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f41949c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f41950d;

    /* renamed from: e  reason: collision with root package name */
    protected final String f41951e;

    /* compiled from: Name.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f41952b = new a();

        @Override // q8.e
        /* renamed from: u */
        public e s(JsonParser jsonParser, boolean z10) {
            String str;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("given_name".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("surname".equals(r10)) {
                        str3 = q8.d.f().a(jsonParser);
                    } else if ("familiar_name".equals(r10)) {
                        str4 = q8.d.f().a(jsonParser);
                    } else if ("display_name".equals(r10)) {
                        str5 = q8.d.f().a(jsonParser);
                    } else if ("abbreviated_name".equals(r10)) {
                        str6 = q8.d.f().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    if (str3 != null) {
                        if (str4 != null) {
                            if (str5 != null) {
                                if (str6 != null) {
                                    e eVar = new e(str2, str3, str4, str5, str6);
                                    if (!z10) {
                                        q8.c.e(jsonParser);
                                    }
                                    q8.b.a(eVar, eVar.b());
                                    return eVar;
                                }
                                throw new JsonParseException(jsonParser, "Required field \"abbreviated_name\" missing.");
                            }
                            throw new JsonParseException(jsonParser, "Required field \"display_name\" missing.");
                        }
                        throw new JsonParseException(jsonParser, "Required field \"familiar_name\" missing.");
                    }
                    throw new JsonParseException(jsonParser, "Required field \"surname\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"given_name\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(e eVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("given_name");
            q8.d.f().k(eVar.f41947a, jsonGenerator);
            jsonGenerator.t("surname");
            q8.d.f().k(eVar.f41948b, jsonGenerator);
            jsonGenerator.t("familiar_name");
            q8.d.f().k(eVar.f41949c, jsonGenerator);
            jsonGenerator.t("display_name");
            q8.d.f().k(eVar.f41950d, jsonGenerator);
            jsonGenerator.t("abbreviated_name");
            q8.d.f().k(eVar.f41951e, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public e(String str, String str2, String str3, String str4, String str5) {
        if (str != null) {
            this.f41947a = str;
            if (str2 != null) {
                this.f41948b = str2;
                if (str3 != null) {
                    this.f41949c = str3;
                    if (str4 != null) {
                        this.f41950d = str4;
                        if (str5 != null) {
                            this.f41951e = str5;
                            return;
                        }
                        throw new IllegalArgumentException("Required value for 'abbreviatedName' is null");
                    }
                    throw new IllegalArgumentException("Required value for 'displayName' is null");
                }
                throw new IllegalArgumentException("Required value for 'familiarName' is null");
            }
            throw new IllegalArgumentException("Required value for 'surname' is null");
        }
        throw new IllegalArgumentException("Required value for 'givenName' is null");
    }

    public String a() {
        return this.f41950d;
    }

    public String b() {
        return a.f41952b.j(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        e eVar = (e) obj;
        String str9 = this.f41947a;
        String str10 = eVar.f41947a;
        if ((str9 == str10 || str9.equals(str10)) && (((str = this.f41948b) == (str2 = eVar.f41948b) || str.equals(str2)) && (((str3 = this.f41949c) == (str4 = eVar.f41949c) || str3.equals(str4)) && (((str5 = this.f41950d) == (str6 = eVar.f41950d) || str5.equals(str6)) && ((str7 = this.f41951e) == (str8 = eVar.f41951e) || str7.equals(str8)))))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f41947a, this.f41948b, this.f41949c, this.f41950d, this.f41951e});
    }

    public String toString() {
        return a.f41952b.j(this, false);
    }
}
