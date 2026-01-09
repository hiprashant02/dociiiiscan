package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.d0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UploadSessionAppendArg.java */
/* loaded from: classes2.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    protected final d0 f15747a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f15748b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadSessionAppendArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<b0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15749b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public b0 s(JsonParser jsonParser, boolean z10) {
            String str;
            d0 d0Var = null;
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
                    if ("cursor".equals(r10)) {
                        d0Var = d0.a.f15755b.a(jsonParser);
                    } else if (com.vungle.ads.internal.presenter.i.CLOSE.equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (d0Var != null) {
                    b0 b0Var = new b0(d0Var, bool.booleanValue());
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(b0Var, b0Var.a());
                    return b0Var;
                }
                throw new JsonParseException(jsonParser, "Required field \"cursor\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(b0 b0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("cursor");
            d0.a.f15755b.k(b0Var.f15747a, jsonGenerator);
            jsonGenerator.t(com.vungle.ads.internal.presenter.i.CLOSE);
            q8.d.a().k(Boolean.valueOf(b0Var.f15748b), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public b0(d0 d0Var, boolean z10) {
        if (d0Var != null) {
            this.f15747a = d0Var;
            this.f15748b = z10;
            return;
        }
        throw new IllegalArgumentException("Required value for 'cursor' is null");
    }

    public String a() {
        return a.f15749b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        b0 b0Var = (b0) obj;
        d0 d0Var = this.f15747a;
        d0 d0Var2 = b0Var.f15747a;
        if ((d0Var == d0Var2 || d0Var.equals(d0Var2)) && this.f15748b == b0Var.f15748b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15747a, Boolean.valueOf(this.f15748b)});
    }

    public String toString() {
        return a.f15749b.j(this, false);
    }

    public b0(d0 d0Var) {
        this(d0Var, false);
    }
}
