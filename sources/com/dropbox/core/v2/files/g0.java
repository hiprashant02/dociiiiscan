package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: UploadSessionOffsetError.java */
/* loaded from: classes2.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    protected final long f15765a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadSessionOffsetError.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<g0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15766b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public g0 s(JsonParser jsonParser, boolean z10) {
            String str;
            Long l10 = null;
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
                    if ("correct_offset".equals(r10)) {
                        l10 = q8.d.i().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (l10 != null) {
                    g0 g0Var = new g0(l10.longValue());
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(g0Var, g0Var.a());
                    return g0Var;
                }
                throw new JsonParseException(jsonParser, "Required field \"correct_offset\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(g0 g0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("correct_offset");
            q8.d.i().k(Long.valueOf(g0Var.f15765a), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public g0(long j10) {
        this.f15765a = j10;
    }

    public String a() {
        return a.f15766b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && this.f15765a == ((g0) obj).f15765a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f15765a)});
    }

    public String toString() {
        return a.f15766b.j(this, false);
    }
}
