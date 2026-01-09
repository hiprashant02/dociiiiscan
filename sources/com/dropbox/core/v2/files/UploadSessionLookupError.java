package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.g0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class UploadSessionLookupError {

    /* renamed from: c  reason: collision with root package name */
    public static final UploadSessionLookupError f15698c = new UploadSessionLookupError().d(Tag.NOT_FOUND);

    /* renamed from: d  reason: collision with root package name */
    public static final UploadSessionLookupError f15699d = new UploadSessionLookupError().d(Tag.CLOSED);

    /* renamed from: e  reason: collision with root package name */
    public static final UploadSessionLookupError f15700e = new UploadSessionLookupError().d(Tag.NOT_CLOSED);

    /* renamed from: f  reason: collision with root package name */
    public static final UploadSessionLookupError f15701f = new UploadSessionLookupError().d(Tag.TOO_LARGE);

    /* renamed from: g  reason: collision with root package name */
    public static final UploadSessionLookupError f15702g = new UploadSessionLookupError().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15703a;

    /* renamed from: b  reason: collision with root package name */
    private g0 f15704b;

    /* loaded from: classes2.dex */
    public enum Tag {
        NOT_FOUND,
        INCORRECT_OFFSET,
        CLOSED,
        NOT_CLOSED,
        TOO_LARGE,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15705a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15705a = iArr;
            try {
                iArr[Tag.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15705a[Tag.INCORRECT_OFFSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15705a[Tag.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15705a[Tag.NOT_CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15705a[Tag.TOO_LARGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15705a[Tag.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<UploadSessionLookupError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15706b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public UploadSessionLookupError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            UploadSessionLookupError uploadSessionLookupError;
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
                if (TelemetryEventStrings.Value.NOT_FOUND.equals(q10)) {
                    uploadSessionLookupError = UploadSessionLookupError.f15698c;
                } else if ("incorrect_offset".equals(q10)) {
                    uploadSessionLookupError = UploadSessionLookupError.b(g0.a.f15766b.s(jsonParser, true));
                } else if ("closed".equals(q10)) {
                    uploadSessionLookupError = UploadSessionLookupError.f15699d;
                } else if ("not_closed".equals(q10)) {
                    uploadSessionLookupError = UploadSessionLookupError.f15700e;
                } else if ("too_large".equals(q10)) {
                    uploadSessionLookupError = UploadSessionLookupError.f15701f;
                } else {
                    uploadSessionLookupError = UploadSessionLookupError.f15702g;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return uploadSessionLookupError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(UploadSessionLookupError uploadSessionLookupError, JsonGenerator jsonGenerator) {
            int i10 = a.f15705a[uploadSessionLookupError.c().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                jsonGenerator.G0("other");
                                return;
                            } else {
                                jsonGenerator.G0("too_large");
                                return;
                            }
                        }
                        jsonGenerator.G0("not_closed");
                        return;
                    }
                    jsonGenerator.G0("closed");
                    return;
                }
                jsonGenerator.C0();
                r("incorrect_offset", jsonGenerator);
                g0.a.f15766b.t(uploadSessionLookupError.f15704b, jsonGenerator, true);
                jsonGenerator.s();
                return;
            }
            jsonGenerator.G0(TelemetryEventStrings.Value.NOT_FOUND);
        }
    }

    private UploadSessionLookupError() {
    }

    public static UploadSessionLookupError b(g0 g0Var) {
        if (g0Var != null) {
            return new UploadSessionLookupError().e(Tag.INCORRECT_OFFSET, g0Var);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private UploadSessionLookupError d(Tag tag) {
        UploadSessionLookupError uploadSessionLookupError = new UploadSessionLookupError();
        uploadSessionLookupError.f15703a = tag;
        return uploadSessionLookupError;
    }

    private UploadSessionLookupError e(Tag tag, g0 g0Var) {
        UploadSessionLookupError uploadSessionLookupError = new UploadSessionLookupError();
        uploadSessionLookupError.f15703a = tag;
        uploadSessionLookupError.f15704b = g0Var;
        return uploadSessionLookupError;
    }

    public Tag c() {
        return this.f15703a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof UploadSessionLookupError)) {
            return false;
        }
        UploadSessionLookupError uploadSessionLookupError = (UploadSessionLookupError) obj;
        Tag tag = this.f15703a;
        if (tag == uploadSessionLookupError.f15703a) {
            switch (a.f15705a[tag.ordinal()]) {
                case 1:
                    return true;
                case 2:
                    g0 g0Var = this.f15704b;
                    g0 g0Var2 = uploadSessionLookupError.f15704b;
                    if (g0Var == g0Var2 || g0Var.equals(g0Var2)) {
                        return true;
                    }
                    return false;
                case 3:
                case 4:
                case 5:
                case 6:
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15703a, this.f15704b});
    }

    public String toString() {
        return b.f15706b.j(this, false);
    }
}
