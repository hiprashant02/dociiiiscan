package com.dropbox.core.v2.auth;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.b;
import q8.c;
import q8.d;
import q8.e;
/* compiled from: TokenScopeError.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15579a;

    /* compiled from: TokenScopeError.java */
    /* renamed from: com.dropbox.core.v2.auth.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0307a extends e<a> {

        /* renamed from: b  reason: collision with root package name */
        public static final C0307a f15580b = new C0307a();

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
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("required_scope".equals(r10)) {
                        str2 = d.f().a(jsonParser);
                    } else {
                        c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    a aVar = new a(str2);
                    if (!z10) {
                        c.e(jsonParser);
                    }
                    b.a(aVar, aVar.a());
                    return aVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"required_scope\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(a aVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("required_scope");
            d.f().k(aVar.f15579a, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public a(String str) {
        if (str != null) {
            this.f15579a = str;
            return;
        }
        throw new IllegalArgumentException("Required value for 'requiredScope' is null");
    }

    public String a() {
        return C0307a.f15580b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        String str = this.f15579a;
        String str2 = ((a) obj).f15579a;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15579a});
    }

    public String toString() {
        return C0307a.f15580b.j(this, false);
    }
}
