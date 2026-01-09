package com.dropbox.core;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.ironsource.b9;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
/* compiled from: LocalizedText.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: c  reason: collision with root package name */
    static final q8.c<d> f15520c = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f15521a;

    /* renamed from: b  reason: collision with root package name */
    private final String f15522b;

    /* compiled from: LocalizedText.java */
    /* loaded from: classes2.dex */
    static class a extends q8.c<d> {
        a() {
        }

        @Override // q8.c
        /* renamed from: p */
        public d a(JsonParser jsonParser) {
            q8.c.h(jsonParser);
            String str = null;
            String str2 = null;
            while (jsonParser.s() == JsonToken.FIELD_NAME) {
                String r10 = jsonParser.r();
                jsonParser.c0();
                if (b9.h.K0.equals(r10)) {
                    str = q8.d.f().a(jsonParser);
                } else if (IDToken.LOCALE.equals(r10)) {
                    str2 = q8.d.f().a(jsonParser);
                } else {
                    q8.c.o(jsonParser);
                }
            }
            if (str != null) {
                if (str2 != null) {
                    d dVar = new d(str, str2);
                    q8.c.e(jsonParser);
                    return dVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"locale\" missing.");
            }
            throw new JsonParseException(jsonParser, "Required field \"text\" missing.");
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(d dVar, JsonGenerator jsonGenerator) {
            throw new UnsupportedOperationException("Error wrapper serialization not supported.");
        }
    }

    public d(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                this.f15521a = str;
                this.f15522b = str2;
                return;
            }
            throw new NullPointerException(IDToken.LOCALE);
        }
        throw new NullPointerException(b9.h.K0);
    }

    public String a() {
        return this.f15521a;
    }

    public String toString() {
        return this.f15521a;
    }
}
