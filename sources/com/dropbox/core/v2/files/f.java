package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.v;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: DeleteResult.java */
/* loaded from: classes2.dex */
public class f extends b9.a {

    /* renamed from: a  reason: collision with root package name */
    protected final v f15762a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeleteResult.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<f> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15763b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public f s(JsonParser jsonParser, boolean z10) {
            String str;
            v vVar = null;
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
                    if ("metadata".equals(r10)) {
                        vVar = v.a.f15849b.a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (vVar != null) {
                    f fVar = new f(vVar);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(fVar, fVar.a());
                    return fVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"metadata\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(f fVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("metadata");
            v.a.f15849b.k(fVar.f15762a, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public f(v vVar) {
        if (vVar != null) {
            this.f15762a = vVar;
            return;
        }
        throw new IllegalArgumentException("Required value for 'metadata' is null");
    }

    public String a() {
        return a.f15763b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        v vVar = this.f15762a;
        v vVar2 = ((f) obj).f15762a;
        if (vVar == vVar2 || vVar.equals(vVar2)) {
            return true;
        }
        return false;
    }

    @Override // b9.a
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15762a});
    }

    public String toString() {
        return a.f15763b.j(this, false);
    }
}
