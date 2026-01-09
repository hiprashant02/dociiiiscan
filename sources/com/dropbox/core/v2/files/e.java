package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* compiled from: DeleteArg.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15756a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15757b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeleteArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15758b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public e s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str3 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("path".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("parent_rev".equals(r10)) {
                        str3 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    e eVar = new e(str2, str3);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(eVar, eVar.a());
                    return eVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"path\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(e eVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("path");
            q8.d.f().k(eVar.f15756a, jsonGenerator);
            if (eVar.f15757b != null) {
                jsonGenerator.t("parent_rev");
                q8.d.d(q8.d.f()).k(eVar.f15757b, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public e(String str, String str2) {
        if (str != null) {
            if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
                this.f15756a = str;
                if (str2 != null) {
                    if (str2.length() >= 9) {
                        if (!Pattern.matches("[0-9a-f]+", str2)) {
                            throw new IllegalArgumentException("String 'parentRev' does not match pattern");
                        }
                    } else {
                        throw new IllegalArgumentException("String 'parentRev' is shorter than 9");
                    }
                }
                this.f15757b = str2;
                return;
            }
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'path' is null");
    }

    public String a() {
        return a.f15758b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.f15756a;
        String str2 = eVar.f15756a;
        if (str == str2 || str.equals(str2)) {
            String str3 = this.f15757b;
            String str4 = eVar.f15757b;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15756a, this.f15757b});
    }

    public String toString() {
        return a.f15758b.j(this, false);
    }

    public e(String str) {
        this(str, null);
    }
}
