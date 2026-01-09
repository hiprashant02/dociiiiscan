package com.dropbox.core.v2.files;

import com.dropbox.core.v2.fileproperties.InvalidPropertyGroupError;
import com.dropbox.core.v2.files.j0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class UploadError {

    /* renamed from: d  reason: collision with root package name */
    public static final UploadError f15681d = new UploadError().f(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15682a;

    /* renamed from: b  reason: collision with root package name */
    private j0 f15683b;

    /* renamed from: c  reason: collision with root package name */
    private InvalidPropertyGroupError f15684c;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH,
        PROPERTIES_ERROR,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15685a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15685a = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15685a[Tag.PROPERTIES_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15685a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<UploadError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15686b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public UploadError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            UploadError uploadError;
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
                if ("path".equals(q10)) {
                    uploadError = UploadError.c(j0.a.f15779b.s(jsonParser, true));
                } else if ("properties_error".equals(q10)) {
                    q8.c.f("properties_error", jsonParser);
                    uploadError = UploadError.d(InvalidPropertyGroupError.b.f15603b.a(jsonParser));
                } else {
                    uploadError = UploadError.f15681d;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return uploadError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(UploadError uploadError, JsonGenerator jsonGenerator) {
            int i10 = a.f15685a[uploadError.e().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                }
                jsonGenerator.C0();
                r("properties_error", jsonGenerator);
                jsonGenerator.t("properties_error");
                InvalidPropertyGroupError.b.f15603b.k(uploadError.f15684c, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            jsonGenerator.C0();
            r("path", jsonGenerator);
            j0.a.f15779b.t(uploadError.f15683b, jsonGenerator, true);
            jsonGenerator.s();
        }
    }

    private UploadError() {
    }

    public static UploadError c(j0 j0Var) {
        if (j0Var != null) {
            return new UploadError().g(Tag.PATH, j0Var);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static UploadError d(InvalidPropertyGroupError invalidPropertyGroupError) {
        if (invalidPropertyGroupError != null) {
            return new UploadError().h(Tag.PROPERTIES_ERROR, invalidPropertyGroupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private UploadError f(Tag tag) {
        UploadError uploadError = new UploadError();
        uploadError.f15682a = tag;
        return uploadError;
    }

    private UploadError g(Tag tag, j0 j0Var) {
        UploadError uploadError = new UploadError();
        uploadError.f15682a = tag;
        uploadError.f15683b = j0Var;
        return uploadError;
    }

    private UploadError h(Tag tag, InvalidPropertyGroupError invalidPropertyGroupError) {
        UploadError uploadError = new UploadError();
        uploadError.f15682a = tag;
        uploadError.f15684c = invalidPropertyGroupError;
        return uploadError;
    }

    public Tag e() {
        return this.f15682a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof UploadError)) {
            return false;
        }
        UploadError uploadError = (UploadError) obj;
        Tag tag = this.f15682a;
        if (tag != uploadError.f15682a) {
            return false;
        }
        int i10 = a.f15685a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return true;
                }
                return false;
            }
            InvalidPropertyGroupError invalidPropertyGroupError = this.f15684c;
            InvalidPropertyGroupError invalidPropertyGroupError2 = uploadError.f15684c;
            if (invalidPropertyGroupError == invalidPropertyGroupError2 || invalidPropertyGroupError.equals(invalidPropertyGroupError2)) {
                return true;
            }
            return false;
        }
        j0 j0Var = this.f15683b;
        j0 j0Var2 = uploadError.f15683b;
        if (j0Var == j0Var2 || j0Var.equals(j0Var2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15682a, this.f15683b, this.f15684c});
    }

    public String toString() {
        return b.f15686b.j(this, false);
    }
}
