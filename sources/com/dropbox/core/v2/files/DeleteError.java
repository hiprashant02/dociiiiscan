package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.LookupError;
import com.dropbox.core.v2.files.WriteError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class DeleteError {

    /* renamed from: d  reason: collision with root package name */
    public static final DeleteError f15630d = new DeleteError().g(Tag.TOO_MANY_WRITE_OPERATIONS);

    /* renamed from: e  reason: collision with root package name */
    public static final DeleteError f15631e = new DeleteError().g(Tag.TOO_MANY_FILES);

    /* renamed from: f  reason: collision with root package name */
    public static final DeleteError f15632f = new DeleteError().g(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15633a;

    /* renamed from: b  reason: collision with root package name */
    private LookupError f15634b;

    /* renamed from: c  reason: collision with root package name */
    private WriteError f15635c;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH_LOOKUP,
        PATH_WRITE,
        TOO_MANY_WRITE_OPERATIONS,
        TOO_MANY_FILES,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15636a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15636a = iArr;
            try {
                iArr[Tag.PATH_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15636a[Tag.PATH_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15636a[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15636a[Tag.TOO_MANY_FILES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15636a[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<DeleteError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15637b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public DeleteError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            DeleteError deleteError;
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
                if ("path_lookup".equals(q10)) {
                    q8.c.f("path_lookup", jsonParser);
                    deleteError = DeleteError.d(LookupError.b.f15675b.a(jsonParser));
                } else if ("path_write".equals(q10)) {
                    q8.c.f("path_write", jsonParser);
                    deleteError = DeleteError.e(WriteError.b.f15720b.a(jsonParser));
                } else if ("too_many_write_operations".equals(q10)) {
                    deleteError = DeleteError.f15630d;
                } else if ("too_many_files".equals(q10)) {
                    deleteError = DeleteError.f15631e;
                } else {
                    deleteError = DeleteError.f15632f;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return deleteError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(DeleteError deleteError, JsonGenerator jsonGenerator) {
            int i10 = a.f15636a[deleteError.f().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            jsonGenerator.G0("other");
                            return;
                        } else {
                            jsonGenerator.G0("too_many_files");
                            return;
                        }
                    }
                    jsonGenerator.G0("too_many_write_operations");
                    return;
                }
                jsonGenerator.C0();
                r("path_write", jsonGenerator);
                jsonGenerator.t("path_write");
                WriteError.b.f15720b.k(deleteError.f15635c, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            jsonGenerator.C0();
            r("path_lookup", jsonGenerator);
            jsonGenerator.t("path_lookup");
            LookupError.b.f15675b.k(deleteError.f15634b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private DeleteError() {
    }

    public static DeleteError d(LookupError lookupError) {
        if (lookupError != null) {
            return new DeleteError().h(Tag.PATH_LOOKUP, lookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static DeleteError e(WriteError writeError) {
        if (writeError != null) {
            return new DeleteError().i(Tag.PATH_WRITE, writeError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private DeleteError g(Tag tag) {
        DeleteError deleteError = new DeleteError();
        deleteError.f15633a = tag;
        return deleteError;
    }

    private DeleteError h(Tag tag, LookupError lookupError) {
        DeleteError deleteError = new DeleteError();
        deleteError.f15633a = tag;
        deleteError.f15634b = lookupError;
        return deleteError;
    }

    private DeleteError i(Tag tag, WriteError writeError) {
        DeleteError deleteError = new DeleteError();
        deleteError.f15633a = tag;
        deleteError.f15635c = writeError;
        return deleteError;
    }

    public LookupError c() {
        if (this.f15633a == Tag.PATH_LOOKUP) {
            return this.f15634b;
        }
        throw new IllegalStateException("Invalid tag: required Tag.PATH_LOOKUP, but was Tag." + this.f15633a.name());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof DeleteError)) {
            return false;
        }
        DeleteError deleteError = (DeleteError) obj;
        Tag tag = this.f15633a;
        if (tag != deleteError.f15633a) {
            return false;
        }
        int i10 = a.f15636a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4 || i10 == 5) {
                    return true;
                }
                return false;
            }
            WriteError writeError = this.f15635c;
            WriteError writeError2 = deleteError.f15635c;
            if (writeError == writeError2 || writeError.equals(writeError2)) {
                return true;
            }
            return false;
        }
        LookupError lookupError = this.f15634b;
        LookupError lookupError2 = deleteError.f15634b;
        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
            return true;
        }
        return false;
    }

    public Tag f() {
        return this.f15633a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15633a, this.f15634b, this.f15635c});
    }

    public String toString() {
        return b.f15637b.j(this, false);
    }
}
