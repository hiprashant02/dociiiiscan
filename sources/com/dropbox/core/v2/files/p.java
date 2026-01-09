package com.dropbox.core.v2.files;

import com.dropbox.core.v2.fileproperties.TemplateFilterBase;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetMetadataArg.java */
/* loaded from: classes2.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15815a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f15816b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f15817c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f15818d;

    /* renamed from: e  reason: collision with root package name */
    protected final TemplateFilterBase f15819e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GetMetadataArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<p> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15820b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public p s(JsonParser jsonParser, boolean z10) {
            String str;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                TemplateFilterBase templateFilterBase = null;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("path".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("include_media_info".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else if ("include_deleted".equals(r10)) {
                        bool2 = q8.d.a().a(jsonParser);
                    } else if ("include_has_explicit_shared_members".equals(r10)) {
                        bool3 = q8.d.a().a(jsonParser);
                    } else if ("include_property_groups".equals(r10)) {
                        templateFilterBase = (TemplateFilterBase) q8.d.d(TemplateFilterBase.b.f15623b).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    p pVar = new p(str2, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), templateFilterBase);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(pVar, pVar.a());
                    return pVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"path\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(p pVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("path");
            q8.d.f().k(pVar.f15815a, jsonGenerator);
            jsonGenerator.t("include_media_info");
            q8.d.a().k(Boolean.valueOf(pVar.f15816b), jsonGenerator);
            jsonGenerator.t("include_deleted");
            q8.d.a().k(Boolean.valueOf(pVar.f15817c), jsonGenerator);
            jsonGenerator.t("include_has_explicit_shared_members");
            q8.d.a().k(Boolean.valueOf(pVar.f15818d), jsonGenerator);
            if (pVar.f15819e != null) {
                jsonGenerator.t("include_property_groups");
                q8.d.d(TemplateFilterBase.b.f15623b).k(pVar.f15819e, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public p(String str, boolean z10, boolean z11, boolean z12, TemplateFilterBase templateFilterBase) {
        if (str != null) {
            if (Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
                this.f15815a = str;
                this.f15816b = z10;
                this.f15817c = z11;
                this.f15818d = z12;
                this.f15819e = templateFilterBase;
                return;
            }
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'path' is null");
    }

    public String a() {
        return a.f15820b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        p pVar = (p) obj;
        String str = this.f15815a;
        String str2 = pVar.f15815a;
        if ((str == str2 || str.equals(str2)) && this.f15816b == pVar.f15816b && this.f15817c == pVar.f15817c && this.f15818d == pVar.f15818d) {
            TemplateFilterBase templateFilterBase = this.f15819e;
            TemplateFilterBase templateFilterBase2 = pVar.f15819e;
            if (templateFilterBase == templateFilterBase2) {
                return true;
            }
            if (templateFilterBase != null && templateFilterBase.equals(templateFilterBase2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15815a, Boolean.valueOf(this.f15816b), Boolean.valueOf(this.f15817c), Boolean.valueOf(this.f15818d), this.f15819e});
    }

    public String toString() {
        return a.f15820b.j(this, false);
    }

    public p(String str) {
        this(str, false, false, false, null);
    }
}
