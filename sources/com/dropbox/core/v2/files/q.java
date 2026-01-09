package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: GpsCoordinates.java */
/* loaded from: classes2.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    protected final double f15821a;

    /* renamed from: b  reason: collision with root package name */
    protected final double f15822b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GpsCoordinates.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<q> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15823b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public q s(JsonParser jsonParser, boolean z10) {
            String str;
            Double d10 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Double d11 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("latitude".equals(r10)) {
                        d10 = q8.d.b().a(jsonParser);
                    } else if ("longitude".equals(r10)) {
                        d11 = q8.d.b().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (d10 != null) {
                    if (d11 != null) {
                        q qVar = new q(d10.doubleValue(), d11.doubleValue());
                        if (!z10) {
                            q8.c.e(jsonParser);
                        }
                        q8.b.a(qVar, qVar.a());
                        return qVar;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"longitude\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"latitude\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(q qVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("latitude");
            q8.d.b().k(Double.valueOf(qVar.f15821a), jsonGenerator);
            jsonGenerator.t("longitude");
            q8.d.b().k(Double.valueOf(qVar.f15822b), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public q(double d10, double d11) {
        this.f15821a = d10;
        this.f15822b = d11;
    }

    public String a() {
        return a.f15823b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f15821a == qVar.f15821a && this.f15822b == qVar.f15822b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f15821a), Double.valueOf(this.f15822b)});
    }

    public String toString() {
        return a.f15823b.j(this, false);
    }
}
