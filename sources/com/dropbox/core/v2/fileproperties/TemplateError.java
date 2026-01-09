package com.dropbox.core.v2.fileproperties;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
import q8.c;
import q8.d;
import q8.f;
/* loaded from: classes2.dex */
public final class TemplateError {

    /* renamed from: c  reason: collision with root package name */
    public static final TemplateError f15613c = new TemplateError().d(Tag.RESTRICTED_CONTENT);

    /* renamed from: d  reason: collision with root package name */
    public static final TemplateError f15614d = new TemplateError().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15615a;

    /* renamed from: b  reason: collision with root package name */
    private String f15616b;

    /* loaded from: classes2.dex */
    public enum Tag {
        TEMPLATE_NOT_FOUND,
        RESTRICTED_CONTENT,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15617a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15617a = iArr;
            try {
                iArr[Tag.TEMPLATE_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15617a[Tag.RESTRICTED_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15617a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<TemplateError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15618b = new b();

        @Override // q8.c
        /* renamed from: s */
        public TemplateError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            TemplateError templateError;
            if (jsonParser.s() == JsonToken.VALUE_STRING) {
                q10 = c.i(jsonParser);
                jsonParser.c0();
                z10 = true;
            } else {
                c.h(jsonParser);
                q10 = q8.a.q(jsonParser);
                z10 = false;
            }
            if (q10 != null) {
                if ("template_not_found".equals(q10)) {
                    c.f("template_not_found", jsonParser);
                    templateError = TemplateError.c(d.f().a(jsonParser));
                } else if ("restricted_content".equals(q10)) {
                    templateError = TemplateError.f15613c;
                } else {
                    templateError = TemplateError.f15614d;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return templateError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(TemplateError templateError, JsonGenerator jsonGenerator) {
            int i10 = a.f15617a[templateError.b().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("restricted_content");
                    return;
                }
            }
            jsonGenerator.C0();
            r("template_not_found", jsonGenerator);
            jsonGenerator.t("template_not_found");
            d.f().k(templateError.f15616b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private TemplateError() {
    }

    public static TemplateError c(String str) {
        if (str != null) {
            if (str.length() >= 1) {
                if (Pattern.matches("(/|ptid:).*", str)) {
                    return new TemplateError().e(Tag.TEMPLATE_NOT_FOUND, str);
                }
                throw new IllegalArgumentException("String does not match pattern");
            }
            throw new IllegalArgumentException("String is shorter than 1");
        }
        throw new IllegalArgumentException("Value is null");
    }

    private TemplateError d(Tag tag) {
        TemplateError templateError = new TemplateError();
        templateError.f15615a = tag;
        return templateError;
    }

    private TemplateError e(Tag tag, String str) {
        TemplateError templateError = new TemplateError();
        templateError.f15615a = tag;
        templateError.f15616b = str;
        return templateError;
    }

    public Tag b() {
        return this.f15615a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof TemplateError)) {
            return false;
        }
        TemplateError templateError = (TemplateError) obj;
        Tag tag = this.f15615a;
        if (tag != templateError.f15615a) {
            return false;
        }
        int i10 = a.f15617a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            return false;
        }
        String str = this.f15616b;
        String str2 = templateError.f15616b;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15615a, this.f15616b});
    }

    public String toString() {
        return b.f15618b.j(this, false);
    }
}
