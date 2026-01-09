package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DownloadArg.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15772a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15773b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<i> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15774b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public i s(JsonParser jsonParser, boolean z10) {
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
                    } else if ("rev".equals(r10)) {
                        str3 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    i iVar = new i(str2, str3);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(iVar, iVar.a());
                    return iVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"path\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(i iVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("path");
            q8.d.f().k(iVar.f15772a, jsonGenerator);
            if (iVar.f15773b != null) {
                jsonGenerator.t("rev");
                q8.d.d(q8.d.f()).k(iVar.f15773b, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public i(String str, String str2) {
        if (str != null) {
            if (Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
                this.f15772a = str;
                if (str2 != null) {
                    if (str2.length() >= 9) {
                        if (!Pattern.matches("[0-9a-f]+", str2)) {
                            throw new IllegalArgumentException("String 'rev' does not match pattern");
                        }
                    } else {
                        throw new IllegalArgumentException("String 'rev' is shorter than 9");
                    }
                }
                this.f15773b = str2;
                return;
            }
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'path' is null");
    }

    public String a() {
        return a.f15774b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        i iVar = (i) obj;
        String str = this.f15772a;
        String str2 = iVar.f15772a;
        if (str == str2 || str.equals(str2)) {
            String str3 = this.f15773b;
            String str4 = iVar.f15773b;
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
        return Arrays.hashCode(new Object[]{this.f15772a, this.f15773b});
    }

    public String toString() {
        return a.f15774b.j(this, false);
    }

    public i(String str) {
        this(str, null);
    }
}
