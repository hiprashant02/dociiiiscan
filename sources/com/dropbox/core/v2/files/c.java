package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: CreateFolderResult.java */
/* loaded from: classes2.dex */
public class c extends b9.a {

    /* renamed from: a  reason: collision with root package name */
    protected final n f15750a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreateFolderResult.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<c> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15751b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public c s(JsonParser jsonParser, boolean z10) {
            String str;
            n nVar = null;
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
                        nVar = n.a.f15809b.a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (nVar != null) {
                    c cVar = new c(nVar);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(cVar, cVar.b());
                    return cVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"metadata\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(c cVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("metadata");
            n.a.f15809b.k(cVar.f15750a, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public c(n nVar) {
        if (nVar != null) {
            this.f15750a = nVar;
            return;
        }
        throw new IllegalArgumentException("Required value for 'metadata' is null");
    }

    public n a() {
        return this.f15750a;
    }

    public String b() {
        return a.f15751b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        n nVar = this.f15750a;
        n nVar2 = ((c) obj).f15750a;
        if (nVar == nVar2 || nVar.equals(nVar2)) {
            return true;
        }
        return false;
    }

    @Override // b9.a
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15750a});
    }

    public String toString() {
        return a.f15751b.j(this, false);
    }
}
