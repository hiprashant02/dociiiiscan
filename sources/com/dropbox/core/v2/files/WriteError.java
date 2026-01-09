package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.WriteConflictError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class WriteError {

    /* renamed from: d  reason: collision with root package name */
    public static final WriteError f15710d = new WriteError().g(Tag.NO_WRITE_PERMISSION);

    /* renamed from: e  reason: collision with root package name */
    public static final WriteError f15711e = new WriteError().g(Tag.INSUFFICIENT_SPACE);

    /* renamed from: f  reason: collision with root package name */
    public static final WriteError f15712f = new WriteError().g(Tag.DISALLOWED_NAME);

    /* renamed from: g  reason: collision with root package name */
    public static final WriteError f15713g = new WriteError().g(Tag.TEAM_FOLDER);

    /* renamed from: h  reason: collision with root package name */
    public static final WriteError f15714h = new WriteError().g(Tag.TOO_MANY_WRITE_OPERATIONS);

    /* renamed from: i  reason: collision with root package name */
    public static final WriteError f15715i = new WriteError().g(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15716a;

    /* renamed from: b  reason: collision with root package name */
    private String f15717b;

    /* renamed from: c  reason: collision with root package name */
    private WriteConflictError f15718c;

    /* loaded from: classes2.dex */
    public enum Tag {
        MALFORMED_PATH,
        CONFLICT,
        NO_WRITE_PERMISSION,
        INSUFFICIENT_SPACE,
        DISALLOWED_NAME,
        TEAM_FOLDER,
        TOO_MANY_WRITE_OPERATIONS,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15719a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15719a = iArr;
            try {
                iArr[Tag.MALFORMED_PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15719a[Tag.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15719a[Tag.NO_WRITE_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15719a[Tag.INSUFFICIENT_SPACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15719a[Tag.DISALLOWED_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15719a[Tag.TEAM_FOLDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15719a[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15719a[Tag.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<WriteError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15720b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public WriteError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            WriteError writeError;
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
                        writeError = WriteError.d();
                    } else {
                        writeError = WriteError.e(str);
                    }
                } else if ("conflict".equals(q10)) {
                    q8.c.f("conflict", jsonParser);
                    writeError = WriteError.c(WriteConflictError.b.f15709b.a(jsonParser));
                } else if ("no_write_permission".equals(q10)) {
                    writeError = WriteError.f15710d;
                } else if ("insufficient_space".equals(q10)) {
                    writeError = WriteError.f15711e;
                } else if ("disallowed_name".equals(q10)) {
                    writeError = WriteError.f15712f;
                } else if ("team_folder".equals(q10)) {
                    writeError = WriteError.f15713g;
                } else if ("too_many_write_operations".equals(q10)) {
                    writeError = WriteError.f15714h;
                } else {
                    writeError = WriteError.f15715i;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return writeError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(WriteError writeError, JsonGenerator jsonGenerator) {
            switch (a.f15719a[writeError.f().ordinal()]) {
                case 1:
                    jsonGenerator.C0();
                    r("malformed_path", jsonGenerator);
                    jsonGenerator.t("malformed_path");
                    q8.d.d(q8.d.f()).k(writeError.f15717b, jsonGenerator);
                    jsonGenerator.s();
                    return;
                case 2:
                    jsonGenerator.C0();
                    r("conflict", jsonGenerator);
                    jsonGenerator.t("conflict");
                    WriteConflictError.b.f15709b.k(writeError.f15718c, jsonGenerator);
                    jsonGenerator.s();
                    return;
                case 3:
                    jsonGenerator.G0("no_write_permission");
                    return;
                case 4:
                    jsonGenerator.G0("insufficient_space");
                    return;
                case 5:
                    jsonGenerator.G0("disallowed_name");
                    return;
                case 6:
                    jsonGenerator.G0("team_folder");
                    return;
                case 7:
                    jsonGenerator.G0("too_many_write_operations");
                    return;
                default:
                    jsonGenerator.G0("other");
                    return;
            }
        }
    }

    private WriteError() {
    }

    public static WriteError c(WriteConflictError writeConflictError) {
        if (writeConflictError != null) {
            return new WriteError().h(Tag.CONFLICT, writeConflictError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static WriteError d() {
        return e(null);
    }

    public static WriteError e(String str) {
        return new WriteError().i(Tag.MALFORMED_PATH, str);
    }

    private WriteError g(Tag tag) {
        WriteError writeError = new WriteError();
        writeError.f15716a = tag;
        return writeError;
    }

    private WriteError h(Tag tag, WriteConflictError writeConflictError) {
        WriteError writeError = new WriteError();
        writeError.f15716a = tag;
        writeError.f15718c = writeConflictError;
        return writeError;
    }

    private WriteError i(Tag tag, String str) {
        WriteError writeError = new WriteError();
        writeError.f15716a = tag;
        writeError.f15717b = str;
        return writeError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof WriteError)) {
            return false;
        }
        WriteError writeError = (WriteError) obj;
        Tag tag = this.f15716a;
        if (tag != writeError.f15716a) {
            return false;
        }
        switch (a.f15719a[tag.ordinal()]) {
            case 1:
                String str = this.f15717b;
                String str2 = writeError.f15717b;
                if (str == str2) {
                    return true;
                }
                if (str != null && str.equals(str2)) {
                    return true;
                }
                return false;
            case 2:
                WriteConflictError writeConflictError = this.f15718c;
                WriteConflictError writeConflictError2 = writeError.f15718c;
                if (writeConflictError == writeConflictError2 || writeConflictError.equals(writeConflictError2)) {
                    return true;
                }
                return false;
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

    public Tag f() {
        return this.f15716a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15716a, this.f15717b, this.f15718c});
    }

    public String toString() {
        return b.f15720b.j(this, false);
    }
}
