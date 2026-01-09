package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class LookupError {

    /* renamed from: c  reason: collision with root package name */
    public static final LookupError f15665c = new LookupError().f(Tag.NOT_FOUND);

    /* renamed from: d  reason: collision with root package name */
    public static final LookupError f15666d = new LookupError().f(Tag.NOT_FILE);

    /* renamed from: e  reason: collision with root package name */
    public static final LookupError f15667e = new LookupError().f(Tag.NOT_FOLDER);

    /* renamed from: f  reason: collision with root package name */
    public static final LookupError f15668f = new LookupError().f(Tag.RESTRICTED_CONTENT);

    /* renamed from: g  reason: collision with root package name */
    public static final LookupError f15669g = new LookupError().f(Tag.UNSUPPORTED_CONTENT_TYPE);

    /* renamed from: h  reason: collision with root package name */
    public static final LookupError f15670h = new LookupError().f(Tag.LOCKED);

    /* renamed from: i  reason: collision with root package name */
    public static final LookupError f15671i = new LookupError().f(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15672a;

    /* renamed from: b  reason: collision with root package name */
    private String f15673b;

    /* loaded from: classes2.dex */
    public enum Tag {
        MALFORMED_PATH,
        NOT_FOUND,
        NOT_FILE,
        NOT_FOLDER,
        RESTRICTED_CONTENT,
        UNSUPPORTED_CONTENT_TYPE,
        LOCKED,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15674a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15674a = iArr;
            try {
                iArr[Tag.MALFORMED_PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15674a[Tag.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15674a[Tag.NOT_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15674a[Tag.NOT_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15674a[Tag.RESTRICTED_CONTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15674a[Tag.UNSUPPORTED_CONTENT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15674a[Tag.LOCKED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15674a[Tag.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends q8.f<LookupError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15675b = new b();

        @Override // q8.c
        /* renamed from: s */
        public LookupError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            LookupError lookupError;
            String str;
            if (jsonParser.s() == JsonToken.VALUE_STRING) {
                q10 = q8.c.i(jsonParser);
                jsonParser.c0();
                z10 = true;
            } else {
                q8.c.h(jsonParser);
                q10 = q8.a.q(jsonParser);
                z10 = false;
            }
            if (q10 != null) {
                if ("malformed_path".equals(q10)) {
                    if (jsonParser.s() != JsonToken.END_OBJECT) {
                        q8.c.f("malformed_path", jsonParser);
                        str = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        lookupError = LookupError.c();
                    } else {
                        lookupError = LookupError.d(str);
                    }
                } else if (TelemetryEventStrings.Value.NOT_FOUND.equals(q10)) {
                    lookupError = LookupError.f15665c;
                } else if ("not_file".equals(q10)) {
                    lookupError = LookupError.f15666d;
                } else if ("not_folder".equals(q10)) {
                    lookupError = LookupError.f15667e;
                } else if ("restricted_content".equals(q10)) {
                    lookupError = LookupError.f15668f;
                } else if ("unsupported_content_type".equals(q10)) {
                    lookupError = LookupError.f15669g;
                } else if ("locked".equals(q10)) {
                    lookupError = LookupError.f15670h;
                } else {
                    lookupError = LookupError.f15671i;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return lookupError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(LookupError lookupError, JsonGenerator jsonGenerator) {
            switch (a.f15674a[lookupError.e().ordinal()]) {
                case 1:
                    jsonGenerator.C0();
                    r("malformed_path", jsonGenerator);
                    jsonGenerator.t("malformed_path");
                    q8.d.d(q8.d.f()).k(lookupError.f15673b, jsonGenerator);
                    jsonGenerator.s();
                    return;
                case 2:
                    jsonGenerator.G0(TelemetryEventStrings.Value.NOT_FOUND);
                    return;
                case 3:
                    jsonGenerator.G0("not_file");
                    return;
                case 4:
                    jsonGenerator.G0("not_folder");
                    return;
                case 5:
                    jsonGenerator.G0("restricted_content");
                    return;
                case 6:
                    jsonGenerator.G0("unsupported_content_type");
                    return;
                case 7:
                    jsonGenerator.G0("locked");
                    return;
                default:
                    jsonGenerator.G0("other");
                    return;
            }
        }
    }

    private LookupError() {
    }

    public static LookupError c() {
        return d(null);
    }

    public static LookupError d(String str) {
        return new LookupError().g(Tag.MALFORMED_PATH, str);
    }

    private LookupError f(Tag tag) {
        LookupError lookupError = new LookupError();
        lookupError.f15672a = tag;
        return lookupError;
    }

    private LookupError g(Tag tag, String str) {
        LookupError lookupError = new LookupError();
        lookupError.f15672a = tag;
        lookupError.f15673b = str;
        return lookupError;
    }

    public boolean b() {
        if (this.f15672a == Tag.NOT_FOUND) {
            return true;
        }
        return false;
    }

    public Tag e() {
        return this.f15672a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof LookupError)) {
            return false;
        }
        LookupError lookupError = (LookupError) obj;
        Tag tag = this.f15672a;
        if (tag != lookupError.f15672a) {
            return false;
        }
        switch (a.f15674a[tag.ordinal()]) {
            case 1:
                String str = this.f15673b;
                String str2 = lookupError.f15673b;
                if (str == str2) {
                    return true;
                }
                if (str != null && str.equals(str2)) {
                    return true;
                }
                return false;
            case 2:
            case 3:
            case 4:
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
        return Arrays.hashCode(new Object[]{this.f15672a, this.f15673b});
    }

    public String toString() {
        return b.f15675b.j(this, false);
    }
}
