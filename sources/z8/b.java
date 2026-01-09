package z8;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import q8.c;
import q8.d;
import q8.e;
import z8.a;
/* compiled from: PropertyGroup.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final String f55831a;

    /* renamed from: b  reason: collision with root package name */
    protected final List<z8.a> f55832b;

    /* compiled from: PropertyGroup.java */
    /* loaded from: classes2.dex */
    public static class a extends e<b> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f55833b = new a();

        @Override // q8.e
        /* renamed from: u */
        public b s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                List list = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("template_id".equals(r10)) {
                        str2 = d.f().a(jsonParser);
                    } else if ("fields".equals(r10)) {
                        list = (List) d.c(a.C0764a.f55830b).a(jsonParser);
                    } else {
                        c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    if (list != null) {
                        b bVar = new b(str2, list);
                        if (!z10) {
                            c.e(jsonParser);
                        }
                        q8.b.a(bVar, bVar.a());
                        return bVar;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"fields\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"template_id\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(b bVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("template_id");
            d.f().k(bVar.f55831a, jsonGenerator);
            jsonGenerator.t("fields");
            d.c(a.C0764a.f55830b).k(bVar.f55832b, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public b(String str, List<z8.a> list) {
        if (str != null) {
            if (str.length() >= 1) {
                if (Pattern.matches("(/|ptid:).*", str)) {
                    this.f55831a = str;
                    if (list != null) {
                        for (z8.a aVar : list) {
                            if (aVar == null) {
                                throw new IllegalArgumentException("An item in list 'fields' is null");
                            }
                        }
                        this.f55832b = list;
                        return;
                    }
                    throw new IllegalArgumentException("Required value for 'fields' is null");
                }
                throw new IllegalArgumentException("String 'templateId' does not match pattern");
            }
            throw new IllegalArgumentException("String 'templateId' is shorter than 1");
        }
        throw new IllegalArgumentException("Required value for 'templateId' is null");
    }

    public String a() {
        return a.f55833b.j(this, true);
    }

    public boolean equals(Object obj) {
        List<z8.a> list;
        List<z8.a> list2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f55831a;
        String str2 = bVar.f55831a;
        if ((str == str2 || str.equals(str2)) && ((list = this.f55832b) == (list2 = bVar.f55832b) || list.equals(list2))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f55831a, this.f55832b});
    }

    public String toString() {
        return a.f55833b.j(this, false);
    }
}
