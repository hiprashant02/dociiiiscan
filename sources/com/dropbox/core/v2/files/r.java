package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxIterator;
import com.dropbox.core.v2.fileproperties.TemplateFilterBase;
import com.dropbox.core.v2.files.x;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ListFolderArg.java */
/* loaded from: classes2.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15824a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f15825b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f15826c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f15827d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f15828e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f15829f;

    /* renamed from: g  reason: collision with root package name */
    protected final Long f15830g;

    /* renamed from: h  reason: collision with root package name */
    protected final x f15831h;

    /* renamed from: i  reason: collision with root package name */
    protected final TemplateFilterBase f15832i;

    /* renamed from: j  reason: collision with root package name */
    protected final boolean f15833j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListFolderArg.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<r> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15834b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public r s(JsonParser jsonParser, boolean z10) {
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
                Long l10 = null;
                x xVar = null;
                TemplateFilterBase templateFilterBase = null;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                Boolean bool4 = Boolean.TRUE;
                Boolean bool5 = bool4;
                Boolean bool6 = bool3;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("path".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("recursive".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else if ("include_media_info".equals(r10)) {
                        bool2 = q8.d.a().a(jsonParser);
                    } else if ("include_deleted".equals(r10)) {
                        bool6 = q8.d.a().a(jsonParser);
                    } else if ("include_has_explicit_shared_members".equals(r10)) {
                        bool3 = q8.d.a().a(jsonParser);
                    } else if ("include_mounted_folders".equals(r10)) {
                        bool4 = q8.d.a().a(jsonParser);
                    } else if (BoxIterator.FIELD_LIMIT.equals(r10)) {
                        l10 = (Long) q8.d.d(q8.d.h()).a(jsonParser);
                    } else if (BoxItem.FIELD_SHARED_LINK.equals(r10)) {
                        xVar = (x) q8.d.e(x.a.f15853b).a(jsonParser);
                    } else if ("include_property_groups".equals(r10)) {
                        templateFilterBase = (TemplateFilterBase) q8.d.d(TemplateFilterBase.b.f15623b).a(jsonParser);
                    } else if ("include_non_downloadable_files".equals(r10)) {
                        bool5 = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    r rVar = new r(str2, bool.booleanValue(), bool2.booleanValue(), bool6.booleanValue(), bool3.booleanValue(), bool4.booleanValue(), l10, xVar, templateFilterBase, bool5.booleanValue());
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(rVar, rVar.a());
                    return rVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"path\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(r rVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("path");
            q8.d.f().k(rVar.f15824a, jsonGenerator);
            jsonGenerator.t("recursive");
            q8.d.a().k(Boolean.valueOf(rVar.f15825b), jsonGenerator);
            jsonGenerator.t("include_media_info");
            q8.d.a().k(Boolean.valueOf(rVar.f15826c), jsonGenerator);
            jsonGenerator.t("include_deleted");
            q8.d.a().k(Boolean.valueOf(rVar.f15827d), jsonGenerator);
            jsonGenerator.t("include_has_explicit_shared_members");
            q8.d.a().k(Boolean.valueOf(rVar.f15828e), jsonGenerator);
            jsonGenerator.t("include_mounted_folders");
            q8.d.a().k(Boolean.valueOf(rVar.f15829f), jsonGenerator);
            if (rVar.f15830g != null) {
                jsonGenerator.t(BoxIterator.FIELD_LIMIT);
                q8.d.d(q8.d.h()).k(rVar.f15830g, jsonGenerator);
            }
            if (rVar.f15831h != null) {
                jsonGenerator.t(BoxItem.FIELD_SHARED_LINK);
                q8.d.e(x.a.f15853b).k(rVar.f15831h, jsonGenerator);
            }
            if (rVar.f15832i != null) {
                jsonGenerator.t("include_property_groups");
                q8.d.d(TemplateFilterBase.b.f15623b).k(rVar.f15832i, jsonGenerator);
            }
            jsonGenerator.t("include_non_downloadable_files");
            q8.d.a().k(Boolean.valueOf(rVar.f15833j), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public r(String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Long l10, x xVar, TemplateFilterBase templateFilterBase, boolean z15) {
        if (str != null) {
            if (Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
                this.f15824a = str;
                this.f15825b = z10;
                this.f15826c = z11;
                this.f15827d = z12;
                this.f15828e = z13;
                this.f15829f = z14;
                if (l10 != null) {
                    if (l10.longValue() >= 1) {
                        if (l10.longValue() > 2000) {
                            throw new IllegalArgumentException("Number 'limit' is larger than 2000L");
                        }
                    } else {
                        throw new IllegalArgumentException("Number 'limit' is smaller than 1L");
                    }
                }
                this.f15830g = l10;
                this.f15831h = xVar;
                this.f15832i = templateFilterBase;
                this.f15833j = z15;
                return;
            }
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'path' is null");
    }

    public String a() {
        return a.f15834b.j(this, true);
    }

    public boolean equals(Object obj) {
        Long l10;
        Long l11;
        x xVar;
        x xVar2;
        TemplateFilterBase templateFilterBase;
        TemplateFilterBase templateFilterBase2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        r rVar = (r) obj;
        String str = this.f15824a;
        String str2 = rVar.f15824a;
        if ((str == str2 || str.equals(str2)) && this.f15825b == rVar.f15825b && this.f15826c == rVar.f15826c && this.f15827d == rVar.f15827d && this.f15828e == rVar.f15828e && this.f15829f == rVar.f15829f && (((l10 = this.f15830g) == (l11 = rVar.f15830g) || (l10 != null && l10.equals(l11))) && (((xVar = this.f15831h) == (xVar2 = rVar.f15831h) || (xVar != null && xVar.equals(xVar2))) && (((templateFilterBase = this.f15832i) == (templateFilterBase2 = rVar.f15832i) || (templateFilterBase != null && templateFilterBase.equals(templateFilterBase2))) && this.f15833j == rVar.f15833j)))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15824a, Boolean.valueOf(this.f15825b), Boolean.valueOf(this.f15826c), Boolean.valueOf(this.f15827d), Boolean.valueOf(this.f15828e), Boolean.valueOf(this.f15829f), this.f15830g, this.f15831h, this.f15832i, Boolean.valueOf(this.f15833j)});
    }

    public String toString() {
        return a.f15834b.j(this, false);
    }

    public r(String str) {
        this(str, false, false, false, false, true, null, null, null, true);
    }
}
