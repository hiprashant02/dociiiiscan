package com.dropbox.core.v2.files;

import com.dropbox.core.v2.fileproperties.InvalidPropertyGroupError;
import com.dropbox.core.v2.files.UploadSessionLookupError;
import com.dropbox.core.v2.files.WriteError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class UploadSessionFinishError {

    /* renamed from: e  reason: collision with root package name */
    public static final UploadSessionFinishError f15688e = new UploadSessionFinishError().h(Tag.TOO_MANY_SHARED_FOLDER_TARGETS);

    /* renamed from: f  reason: collision with root package name */
    public static final UploadSessionFinishError f15689f = new UploadSessionFinishError().h(Tag.TOO_MANY_WRITE_OPERATIONS);

    /* renamed from: g  reason: collision with root package name */
    public static final UploadSessionFinishError f15690g = new UploadSessionFinishError().h(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15691a;

    /* renamed from: b  reason: collision with root package name */
    private UploadSessionLookupError f15692b;

    /* renamed from: c  reason: collision with root package name */
    private WriteError f15693c;

    /* renamed from: d  reason: collision with root package name */
    private InvalidPropertyGroupError f15694d;

    /* loaded from: classes2.dex */
    public enum Tag {
        LOOKUP_FAILED,
        PATH,
        PROPERTIES_ERROR,
        TOO_MANY_SHARED_FOLDER_TARGETS,
        TOO_MANY_WRITE_OPERATIONS,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15695a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15695a = iArr;
            try {
                iArr[Tag.LOOKUP_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15695a[Tag.PATH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15695a[Tag.PROPERTIES_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15695a[Tag.TOO_MANY_SHARED_FOLDER_TARGETS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15695a[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15695a[Tag.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<UploadSessionFinishError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15696b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public UploadSessionFinishError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            UploadSessionFinishError uploadSessionFinishError;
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
                if ("lookup_failed".equals(q10)) {
                    q8.c.f("lookup_failed", jsonParser);
                    uploadSessionFinishError = UploadSessionFinishError.d(UploadSessionLookupError.b.f15706b.a(jsonParser));
                } else if ("path".equals(q10)) {
                    q8.c.f("path", jsonParser);
                    uploadSessionFinishError = UploadSessionFinishError.e(WriteError.b.f15720b.a(jsonParser));
                } else if ("properties_error".equals(q10)) {
                    q8.c.f("properties_error", jsonParser);
                    uploadSessionFinishError = UploadSessionFinishError.f(InvalidPropertyGroupError.b.f15603b.a(jsonParser));
                } else if ("too_many_shared_folder_targets".equals(q10)) {
                    uploadSessionFinishError = UploadSessionFinishError.f15688e;
                } else if ("too_many_write_operations".equals(q10)) {
                    uploadSessionFinishError = UploadSessionFinishError.f15689f;
                } else {
                    uploadSessionFinishError = UploadSessionFinishError.f15690g;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return uploadSessionFinishError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(UploadSessionFinishError uploadSessionFinishError, JsonGenerator jsonGenerator) {
            int i10 = a.f15695a[uploadSessionFinishError.g().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                jsonGenerator.G0("other");
                                return;
                            } else {
                                jsonGenerator.G0("too_many_write_operations");
                                return;
                            }
                        }
                        jsonGenerator.G0("too_many_shared_folder_targets");
                        return;
                    }
                    jsonGenerator.C0();
                    r("properties_error", jsonGenerator);
                    jsonGenerator.t("properties_error");
                    InvalidPropertyGroupError.b.f15603b.k(uploadSessionFinishError.f15694d, jsonGenerator);
                    jsonGenerator.s();
                    return;
                }
                jsonGenerator.C0();
                r("path", jsonGenerator);
                jsonGenerator.t("path");
                WriteError.b.f15720b.k(uploadSessionFinishError.f15693c, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            jsonGenerator.C0();
            r("lookup_failed", jsonGenerator);
            jsonGenerator.t("lookup_failed");
            UploadSessionLookupError.b.f15706b.k(uploadSessionFinishError.f15692b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private UploadSessionFinishError() {
    }

    public static UploadSessionFinishError d(UploadSessionLookupError uploadSessionLookupError) {
        if (uploadSessionLookupError != null) {
            return new UploadSessionFinishError().i(Tag.LOOKUP_FAILED, uploadSessionLookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static UploadSessionFinishError e(WriteError writeError) {
        if (writeError != null) {
            return new UploadSessionFinishError().j(Tag.PATH, writeError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static UploadSessionFinishError f(InvalidPropertyGroupError invalidPropertyGroupError) {
        if (invalidPropertyGroupError != null) {
            return new UploadSessionFinishError().k(Tag.PROPERTIES_ERROR, invalidPropertyGroupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private UploadSessionFinishError h(Tag tag) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError.f15691a = tag;
        return uploadSessionFinishError;
    }

    private UploadSessionFinishError i(Tag tag, UploadSessionLookupError uploadSessionLookupError) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError.f15691a = tag;
        uploadSessionFinishError.f15692b = uploadSessionLookupError;
        return uploadSessionFinishError;
    }

    private UploadSessionFinishError j(Tag tag, WriteError writeError) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError.f15691a = tag;
        uploadSessionFinishError.f15693c = writeError;
        return uploadSessionFinishError;
    }

    private UploadSessionFinishError k(Tag tag, InvalidPropertyGroupError invalidPropertyGroupError) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError.f15691a = tag;
        uploadSessionFinishError.f15694d = invalidPropertyGroupError;
        return uploadSessionFinishError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof UploadSessionFinishError)) {
            return false;
        }
        UploadSessionFinishError uploadSessionFinishError = (UploadSessionFinishError) obj;
        Tag tag = this.f15691a;
        if (tag != uploadSessionFinishError.f15691a) {
            return false;
        }
        switch (a.f15695a[tag.ordinal()]) {
            case 1:
                UploadSessionLookupError uploadSessionLookupError = this.f15692b;
                UploadSessionLookupError uploadSessionLookupError2 = uploadSessionFinishError.f15692b;
                if (uploadSessionLookupError == uploadSessionLookupError2 || uploadSessionLookupError.equals(uploadSessionLookupError2)) {
                    return true;
                }
                return false;
            case 2:
                WriteError writeError = this.f15693c;
                WriteError writeError2 = uploadSessionFinishError.f15693c;
                if (writeError == writeError2 || writeError.equals(writeError2)) {
                    return true;
                }
                return false;
            case 3:
                InvalidPropertyGroupError invalidPropertyGroupError = this.f15694d;
                InvalidPropertyGroupError invalidPropertyGroupError2 = uploadSessionFinishError.f15694d;
                if (invalidPropertyGroupError == invalidPropertyGroupError2 || invalidPropertyGroupError.equals(invalidPropertyGroupError2)) {
                    return true;
                }
                return false;
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public Tag g() {
        return this.f15691a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15691a, this.f15692b, this.f15693c, this.f15694d});
    }

    public String toString() {
        return b.f15696b.j(this, false);
    }
}
