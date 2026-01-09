package z8;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.c;
import q8.d;
import q8.e;
/* compiled from: PropertyField.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f55828a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f55829b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PropertyField.java */
    /* renamed from: z8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0764a extends e<a> {

        /* renamed from: b  reason: collision with root package name */
        public static final C0764a f55830b = new C0764a();

        C0764a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public a s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str3 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("name".equals(r10)) {
                        str2 = d.f().a(jsonParser);
                    } else if ("value".equals(r10)) {
                        str3 = d.f().a(jsonParser);
                    } else {
                        c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    if (str3 != null) {
                        a aVar = new a(str2, str3);
                        if (!z10) {
                            c.e(jsonParser);
                        }
                        q8.b.a(aVar, aVar.a());
                        return aVar;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"value\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"name\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(a aVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("name");
            d.f().k(aVar.f55828a, jsonGenerator);
            jsonGenerator.t("value");
            d.f().k(aVar.f55829b, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public a(String str, String str2) {
        if (str != null) {
            this.f55828a = str;
            if (str2 != null) {
                this.f55829b = str2;
                return;
            }
            throw new IllegalArgumentException("Required value for 'value' is null");
        }
        throw new IllegalArgumentException("Required value for 'name' is null");
    }

    public String a() {
        return C0764a.f55830b.j(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        a aVar = (a) obj;
        String str3 = this.f55828a;
        String str4 = aVar.f55828a;
        if ((str3 == str4 || str3.equals(str4)) && ((str = this.f55829b) == (str2 = aVar.f55829b) || str.equals(str2))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f55828a, this.f55829b});
    }

    public String toString() {
        return C0764a.f55830b.j(this, false);
    }
}
