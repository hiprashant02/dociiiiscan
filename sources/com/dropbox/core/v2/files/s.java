package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ListFolderContinueArg.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15835a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListFolderContinueArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<s> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15836b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public s s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("cursor".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    s sVar = new s(str2);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(sVar, sVar.a());
                    return sVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"cursor\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(s sVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("cursor");
            q8.d.f().k(sVar.f15835a, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public s(String str) {
        if (str != null) {
            if (str.length() >= 1) {
                this.f15835a = str;
                return;
            }
            throw new IllegalArgumentException("String 'cursor' is shorter than 1");
        }
        throw new IllegalArgumentException("Required value for 'cursor' is null");
    }

    public String a() {
        return a.f15836b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        String str = this.f15835a;
        String str2 = ((s) obj).f15835a;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15835a});
    }

    public String toString() {
        return a.f15836b.j(this, false);
    }
}
