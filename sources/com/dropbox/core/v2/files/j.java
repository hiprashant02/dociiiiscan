package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: ExportInfo.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15775a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExportInfo.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<j> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15776b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public j s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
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
                    if ("export_as".equals(r10)) {
                        str2 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                j jVar = new j(str2);
                if (!z10) {
                    q8.c.e(jsonParser);
                }
                q8.b.a(jVar, jVar.a());
                return jVar;
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(j jVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            if (jVar.f15775a != null) {
                jsonGenerator.t("export_as");
                q8.d.d(q8.d.f()).k(jVar.f15775a, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public j(String str) {
        this.f15775a = str;
    }

    public String a() {
        return a.f15776b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        String str = this.f15775a;
        String str2 = ((j) obj).f15775a;
        if (str == str2) {
            return true;
        }
        if (str != null && str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15775a});
    }

    public String toString() {
        return a.f15776b.j(this, false);
    }

    public j() {
        this(null);
    }
}
