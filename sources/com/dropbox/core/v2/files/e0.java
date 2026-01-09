package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxUploadSessionEndpoints;
import com.dropbox.core.v2.files.a;
import com.dropbox.core.v2.files.d0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: UploadSessionFinishArg.java */
/* loaded from: classes2.dex */
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    protected final d0 f15759a;

    /* renamed from: b  reason: collision with root package name */
    protected final com.dropbox.core.v2.files.a f15760b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadSessionFinishArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<e0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15761b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public e0 s(JsonParser jsonParser, boolean z10) {
            String str;
            d0 d0Var = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                com.dropbox.core.v2.files.a aVar = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("cursor".equals(r10)) {
                        d0Var = d0.a.f15755b.a(jsonParser);
                    } else if (BoxUploadSessionEndpoints.FIELD_COMMIT.equals(r10)) {
                        aVar = a.b.f15741b.a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (d0Var != null) {
                    if (aVar != null) {
                        e0 e0Var = new e0(d0Var, aVar);
                        if (!z10) {
                            q8.c.e(jsonParser);
                        }
                        q8.b.a(e0Var, e0Var.a());
                        return e0Var;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"commit\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"cursor\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(e0 e0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("cursor");
            d0.a.f15755b.k(e0Var.f15759a, jsonGenerator);
            jsonGenerator.t(BoxUploadSessionEndpoints.FIELD_COMMIT);
            a.b.f15741b.k(e0Var.f15760b, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public e0(d0 d0Var, com.dropbox.core.v2.files.a aVar) {
        if (d0Var != null) {
            this.f15759a = d0Var;
            if (aVar != null) {
                this.f15760b = aVar;
                return;
            }
            throw new IllegalArgumentException("Required value for 'commit' is null");
        }
        throw new IllegalArgumentException("Required value for 'cursor' is null");
    }

    public String a() {
        return a.f15761b.j(this, true);
    }

    public boolean equals(Object obj) {
        com.dropbox.core.v2.files.a aVar;
        com.dropbox.core.v2.files.a aVar2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        e0 e0Var = (e0) obj;
        d0 d0Var = this.f15759a;
        d0 d0Var2 = e0Var.f15759a;
        if ((d0Var == d0Var2 || d0Var.equals(d0Var2)) && ((aVar = this.f15760b) == (aVar2 = e0Var.f15760b) || aVar.equals(aVar2))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15759a, this.f15760b});
    }

    public String toString() {
        return a.f15761b.j(this, false);
    }
}
