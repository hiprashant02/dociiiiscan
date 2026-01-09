package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: SharedLink.java */
/* loaded from: classes2.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15851a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15852b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SharedLink.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<x> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15853b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public x s(JsonParser jsonParser, boolean z10) {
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
                    if ("url".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("password".equals(r10)) {
                        str3 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    x xVar = new x(str2, str3);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(xVar, xVar.a());
                    return xVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"url\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(x xVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("url");
            q8.d.f().k(xVar.f15851a, jsonGenerator);
            if (xVar.f15852b != null) {
                jsonGenerator.t("password");
                q8.d.d(q8.d.f()).k(xVar.f15852b, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public x(String str, String str2) {
        if (str != null) {
            this.f15851a = str;
            this.f15852b = str2;
            return;
        }
        throw new IllegalArgumentException("Required value for 'url' is null");
    }

    public String a() {
        return a.f15853b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        x xVar = (x) obj;
        String str = this.f15851a;
        String str2 = xVar.f15851a;
        if (str == str2 || str.equals(str2)) {
            String str3 = this.f15852b;
            String str4 = xVar.f15852b;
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
        return Arrays.hashCode(new Object[]{this.f15851a, this.f15852b});
    }

    public String toString() {
        return a.f15853b.j(this, false);
    }
}
