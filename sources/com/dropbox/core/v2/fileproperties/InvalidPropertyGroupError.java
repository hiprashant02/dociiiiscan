package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.v2.fileproperties.LookupError;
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
public final class InvalidPropertyGroupError {

    /* renamed from: d  reason: collision with root package name */
    public static final InvalidPropertyGroupError f15593d = new InvalidPropertyGroupError().f(Tag.RESTRICTED_CONTENT);

    /* renamed from: e  reason: collision with root package name */
    public static final InvalidPropertyGroupError f15594e = new InvalidPropertyGroupError().f(Tag.OTHER);

    /* renamed from: f  reason: collision with root package name */
    public static final InvalidPropertyGroupError f15595f = new InvalidPropertyGroupError().f(Tag.UNSUPPORTED_FOLDER);

    /* renamed from: g  reason: collision with root package name */
    public static final InvalidPropertyGroupError f15596g = new InvalidPropertyGroupError().f(Tag.PROPERTY_FIELD_TOO_LARGE);

    /* renamed from: h  reason: collision with root package name */
    public static final InvalidPropertyGroupError f15597h = new InvalidPropertyGroupError().f(Tag.DOES_NOT_FIT_TEMPLATE);

    /* renamed from: i  reason: collision with root package name */
    public static final InvalidPropertyGroupError f15598i = new InvalidPropertyGroupError().f(Tag.DUPLICATE_PROPERTY_GROUPS);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15599a;

    /* renamed from: b  reason: collision with root package name */
    private String f15600b;

    /* renamed from: c  reason: collision with root package name */
    private LookupError f15601c;

    /* loaded from: classes2.dex */
    public enum Tag {
        TEMPLATE_NOT_FOUND,
        RESTRICTED_CONTENT,
        OTHER,
        PATH,
        UNSUPPORTED_FOLDER,
        PROPERTY_FIELD_TOO_LARGE,
        DOES_NOT_FIT_TEMPLATE,
        DUPLICATE_PROPERTY_GROUPS
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15602a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15602a = iArr;
            try {
                iArr[Tag.TEMPLATE_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15602a[Tag.RESTRICTED_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15602a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15602a[Tag.PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15602a[Tag.UNSUPPORTED_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15602a[Tag.PROPERTY_FIELD_TOO_LARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15602a[Tag.DOES_NOT_FIT_TEMPLATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15602a[Tag.DUPLICATE_PROPERTY_GROUPS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<InvalidPropertyGroupError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15603b = new b();

        @Override // q8.c
        /* renamed from: s */
        public InvalidPropertyGroupError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            InvalidPropertyGroupError invalidPropertyGroupError;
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
                    invalidPropertyGroupError = InvalidPropertyGroupError.e(d.f().a(jsonParser));
                } else if ("restricted_content".equals(q10)) {
                    invalidPropertyGroupError = InvalidPropertyGroupError.f15593d;
                } else if ("other".equals(q10)) {
                    invalidPropertyGroupError = InvalidPropertyGroupError.f15594e;
                } else if ("path".equals(q10)) {
                    c.f("path", jsonParser);
                    invalidPropertyGroupError = InvalidPropertyGroupError.c(LookupError.b.f15612b.a(jsonParser));
                } else if ("unsupported_folder".equals(q10)) {
                    invalidPropertyGroupError = InvalidPropertyGroupError.f15595f;
                } else if ("property_field_too_large".equals(q10)) {
                    invalidPropertyGroupError = InvalidPropertyGroupError.f15596g;
                } else if ("does_not_fit_template".equals(q10)) {
                    invalidPropertyGroupError = InvalidPropertyGroupError.f15597h;
                } else if ("duplicate_property_groups".equals(q10)) {
                    invalidPropertyGroupError = InvalidPropertyGroupError.f15598i;
                } else {
                    throw new JsonParseException(jsonParser, "Unknown tag: " + q10);
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return invalidPropertyGroupError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(InvalidPropertyGroupError invalidPropertyGroupError, JsonGenerator jsonGenerator) {
            switch (a.f15602a[invalidPropertyGroupError.d().ordinal()]) {
                case 1:
                    jsonGenerator.C0();
                    r("template_not_found", jsonGenerator);
                    jsonGenerator.t("template_not_found");
                    d.f().k(invalidPropertyGroupError.f15600b, jsonGenerator);
                    jsonGenerator.s();
                    return;
                case 2:
                    jsonGenerator.G0("restricted_content");
                    return;
                case 3:
                    jsonGenerator.G0("other");
                    return;
                case 4:
                    jsonGenerator.C0();
                    r("path", jsonGenerator);
                    jsonGenerator.t("path");
                    LookupError.b.f15612b.k(invalidPropertyGroupError.f15601c, jsonGenerator);
                    jsonGenerator.s();
                    return;
                case 5:
                    jsonGenerator.G0("unsupported_folder");
                    return;
                case 6:
                    jsonGenerator.G0("property_field_too_large");
                    return;
                case 7:
                    jsonGenerator.G0("does_not_fit_template");
                    return;
                case 8:
                    jsonGenerator.G0("duplicate_property_groups");
                    return;
                default:
                    throw new IllegalArgumentException("Unrecognized tag: " + invalidPropertyGroupError.d());
            }
        }
    }

    private InvalidPropertyGroupError() {
    }

    public static InvalidPropertyGroupError c(LookupError lookupError) {
        if (lookupError != null) {
            return new InvalidPropertyGroupError().g(Tag.PATH, lookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static InvalidPropertyGroupError e(String str) {
        if (str != null) {
            if (str.length() >= 1) {
                if (Pattern.matches("(/|ptid:).*", str)) {
                    return new InvalidPropertyGroupError().h(Tag.TEMPLATE_NOT_FOUND, str);
                }
                throw new IllegalArgumentException("String does not match pattern");
            }
            throw new IllegalArgumentException("String is shorter than 1");
        }
        throw new IllegalArgumentException("Value is null");
    }

    private InvalidPropertyGroupError f(Tag tag) {
        InvalidPropertyGroupError invalidPropertyGroupError = new InvalidPropertyGroupError();
        invalidPropertyGroupError.f15599a = tag;
        return invalidPropertyGroupError;
    }

    private InvalidPropertyGroupError g(Tag tag, LookupError lookupError) {
        InvalidPropertyGroupError invalidPropertyGroupError = new InvalidPropertyGroupError();
        invalidPropertyGroupError.f15599a = tag;
        invalidPropertyGroupError.f15601c = lookupError;
        return invalidPropertyGroupError;
    }

    private InvalidPropertyGroupError h(Tag tag, String str) {
        InvalidPropertyGroupError invalidPropertyGroupError = new InvalidPropertyGroupError();
        invalidPropertyGroupError.f15599a = tag;
        invalidPropertyGroupError.f15600b = str;
        return invalidPropertyGroupError;
    }

    public Tag d() {
        return this.f15599a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof InvalidPropertyGroupError)) {
            return false;
        }
        InvalidPropertyGroupError invalidPropertyGroupError = (InvalidPropertyGroupError) obj;
        Tag tag = this.f15599a;
        if (tag != invalidPropertyGroupError.f15599a) {
            return false;
        }
        switch (a.f15602a[tag.ordinal()]) {
            case 1:
                String str = this.f15600b;
                String str2 = invalidPropertyGroupError.f15600b;
                if (str == str2 || str.equals(str2)) {
                    return true;
                }
                return false;
            case 2:
            case 3:
                return true;
            case 4:
                LookupError lookupError = this.f15601c;
                LookupError lookupError2 = invalidPropertyGroupError.f15601c;
                if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                    return true;
                }
                return false;
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15599a, this.f15600b, this.f15601c});
    }

    public String toString() {
        return b.f15603b.j(this, false);
    }
}
