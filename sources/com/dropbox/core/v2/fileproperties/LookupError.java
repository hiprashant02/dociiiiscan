package com.dropbox.core.v2.fileproperties;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Arrays;
import q8.c;
import q8.d;
import q8.f;
/* loaded from: classes2.dex */
public final class LookupError {

    /* renamed from: c  reason: collision with root package name */
    public static final LookupError f15604c = new LookupError().d(Tag.NOT_FOUND);

    /* renamed from: d  reason: collision with root package name */
    public static final LookupError f15605d = new LookupError().d(Tag.NOT_FILE);

    /* renamed from: e  reason: collision with root package name */
    public static final LookupError f15606e = new LookupError().d(Tag.NOT_FOLDER);

    /* renamed from: f  reason: collision with root package name */
    public static final LookupError f15607f = new LookupError().d(Tag.RESTRICTED_CONTENT);

    /* renamed from: g  reason: collision with root package name */
    public static final LookupError f15608g = new LookupError().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15609a;

    /* renamed from: b  reason: collision with root package name */
    private String f15610b;

    /* loaded from: classes2.dex */
    public enum Tag {
        MALFORMED_PATH,
        NOT_FOUND,
        NOT_FILE,
        NOT_FOLDER,
        RESTRICTED_CONTENT,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15611a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15611a = iArr;
            try {
                iArr[Tag.MALFORMED_PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15611a[Tag.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15611a[Tag.NOT_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15611a[Tag.NOT_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15611a[Tag.RESTRICTED_CONTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15611a[Tag.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class b extends f<LookupError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15612b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public LookupError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            LookupError lookupError;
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
                if ("malformed_path".equals(q10)) {
                    c.f("malformed_path", jsonParser);
                    lookupError = LookupError.b(d.f().a(jsonParser));
                } else if (TelemetryEventStrings.Value.NOT_FOUND.equals(q10)) {
                    lookupError = LookupError.f15604c;
                } else if ("not_file".equals(q10)) {
                    lookupError = LookupError.f15605d;
                } else if ("not_folder".equals(q10)) {
                    lookupError = LookupError.f15606e;
                } else if ("restricted_content".equals(q10)) {
                    lookupError = LookupError.f15607f;
                } else {
                    lookupError = LookupError.f15608g;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return lookupError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(LookupError lookupError, JsonGenerator jsonGenerator) {
            int i10 = a.f15611a[lookupError.c().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                jsonGenerator.G0("other");
                                return;
                            } else {
                                jsonGenerator.G0("restricted_content");
                                return;
                            }
                        }
                        jsonGenerator.G0("not_folder");
                        return;
                    }
                    jsonGenerator.G0("not_file");
                    return;
                }
                jsonGenerator.G0(TelemetryEventStrings.Value.NOT_FOUND);
                return;
            }
            jsonGenerator.C0();
            r("malformed_path", jsonGenerator);
            jsonGenerator.t("malformed_path");
            d.f().k(lookupError.f15610b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private LookupError() {
    }

    public static LookupError b(String str) {
        if (str != null) {
            return new LookupError().e(Tag.MALFORMED_PATH, str);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private LookupError d(Tag tag) {
        LookupError lookupError = new LookupError();
        lookupError.f15609a = tag;
        return lookupError;
    }

    private LookupError e(Tag tag, String str) {
        LookupError lookupError = new LookupError();
        lookupError.f15609a = tag;
        lookupError.f15610b = str;
        return lookupError;
    }

    public Tag c() {
        return this.f15609a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof LookupError)) {
            return false;
        }
        LookupError lookupError = (LookupError) obj;
        Tag tag = this.f15609a;
        if (tag != lookupError.f15609a) {
            return false;
        }
        switch (a.f15611a[tag.ordinal()]) {
            case 1:
                String str = this.f15610b;
                String str2 = lookupError.f15610b;
                if (str == str2 || str.equals(str2)) {
                    return true;
                }
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15609a, this.f15610b});
    }

    public String toString() {
        return b.f15612b.j(this, false);
    }
}
