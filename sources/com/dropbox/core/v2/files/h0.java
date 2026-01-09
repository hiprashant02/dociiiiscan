package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UploadSessionStartArg.java */
/* loaded from: classes2.dex */
public class h0 {

    /* renamed from: a  reason: collision with root package name */
    protected final boolean f15770a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadSessionStartArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<h0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15771b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public h0 s(JsonParser jsonParser, boolean z10) {
            String str;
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
                    if (com.vungle.ads.internal.presenter.i.CLOSE.equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                h0 h0Var = new h0(bool.booleanValue());
                if (!z10) {
                    q8.c.e(jsonParser);
                }
                q8.b.a(h0Var, h0Var.a());
                return h0Var;
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(h0 h0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t(com.vungle.ads.internal.presenter.i.CLOSE);
            q8.d.a().k(Boolean.valueOf(h0Var.f15770a), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public h0(boolean z10) {
        this.f15770a = z10;
    }

    public String a() {
        return a.f15771b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && this.f15770a == ((h0) obj).f15770a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15770a)});
    }

    public String toString() {
        return a.f15771b.j(this, false);
    }

    public h0() {
        this(false);
    }
}
