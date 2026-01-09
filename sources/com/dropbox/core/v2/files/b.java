package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CreateFolderArg.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15744a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f15745b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreateFolderArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<b> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15746b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public b s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("path".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("autorename".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    b bVar = new b(str2, bool.booleanValue());
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(bVar, bVar.a());
                    return bVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"path\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(b bVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("path");
            q8.d.f().k(bVar.f15744a, jsonGenerator);
            jsonGenerator.t("autorename");
            q8.d.a().k(Boolean.valueOf(bVar.f15745b), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public b(String str, boolean z10) {
        if (str != null) {
            if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)", str)) {
                this.f15744a = str;
                this.f15745b = z10;
                return;
            }
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'path' is null");
    }

    public String a() {
        return a.f15746b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f15744a;
        String str2 = bVar.f15744a;
        if ((str == str2 || str.equals(str2)) && this.f15745b == bVar.f15745b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15744a, Boolean.valueOf(this.f15745b)});
    }

    public String toString() {
        return a.f15746b.j(this, false);
    }

    public b(String str) {
        this(str, false);
    }
}
