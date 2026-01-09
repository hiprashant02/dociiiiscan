package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: Dimensions.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    protected final long f15767a;

    /* renamed from: b  reason: collision with root package name */
    protected final long f15768b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Dimensions.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<h> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15769b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public h s(JsonParser jsonParser, boolean z10) {
            String str;
            Long l10 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Long l11 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("height".equals(r10)) {
                        l10 = q8.d.i().a(jsonParser);
                    } else if ("width".equals(r10)) {
                        l11 = q8.d.i().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (l10 != null) {
                    if (l11 != null) {
                        h hVar = new h(l10.longValue(), l11.longValue());
                        if (!z10) {
                            q8.c.e(jsonParser);
                        }
                        q8.b.a(hVar, hVar.a());
                        return hVar;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"width\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"height\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(h hVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("height");
            q8.d.i().k(Long.valueOf(hVar.f15767a), jsonGenerator);
            jsonGenerator.t("width");
            q8.d.i().k(Long.valueOf(hVar.f15768b), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public h(long j10, long j11) {
        this.f15767a = j10;
        this.f15768b = j11;
    }

    public String a() {
        return a.f15769b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f15767a == hVar.f15767a && this.f15768b == hVar.f15768b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f15767a), Long.valueOf(this.f15768b)});
    }

    public String toString() {
        return a.f15769b.j(this, false);
    }
}
