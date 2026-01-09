package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: SymlinkInfo.java */
/* loaded from: classes2.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15855a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SymlinkInfo.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<z> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15856b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public z s(JsonParser jsonParser, boolean z10) {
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
                    if ("target".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    z zVar = new z(str2);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(zVar, zVar.a());
                    return zVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"target\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(z zVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("target");
            q8.d.f().k(zVar.f15855a, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public z(String str) {
        if (str != null) {
            this.f15855a = str;
            return;
        }
        throw new IllegalArgumentException("Required value for 'target' is null");
    }

    public String a() {
        return a.f15856b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        String str = this.f15855a;
        String str2 = ((z) obj).f15855a;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15855a});
    }

    public String toString() {
        return a.f15856b.j(this, false);
    }
}
