package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxEvent;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: UploadSessionCursor.java */
/* loaded from: classes2.dex */
public class d0 {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15753a;

    /* renamed from: b  reason: collision with root package name */
    protected final long f15754b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadSessionCursor.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<d0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15755b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public d0 s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Long l10 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if (BoxEvent.FIELD_SESSION_ID.equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("offset".equals(r10)) {
                        l10 = q8.d.i().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    if (l10 != null) {
                        d0 d0Var = new d0(str2, l10.longValue());
                        if (!z10) {
                            q8.c.e(jsonParser);
                        }
                        q8.b.a(d0Var, d0Var.a());
                        return d0Var;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"offset\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"session_id\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(d0 d0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t(BoxEvent.FIELD_SESSION_ID);
            q8.d.f().k(d0Var.f15753a, jsonGenerator);
            jsonGenerator.t("offset");
            q8.d.i().k(Long.valueOf(d0Var.f15754b), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public d0(String str, long j10) {
        if (str != null) {
            this.f15753a = str;
            this.f15754b = j10;
            return;
        }
        throw new IllegalArgumentException("Required value for 'sessionId' is null");
    }

    public String a() {
        return a.f15755b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        d0 d0Var = (d0) obj;
        String str = this.f15753a;
        String str2 = d0Var.f15753a;
        if ((str == str2 || str.equals(str2)) && this.f15754b == d0Var.f15754b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15753a, Long.valueOf(this.f15754b)});
    }

    public String toString() {
        return a.f15755b.j(this, false);
    }
}
