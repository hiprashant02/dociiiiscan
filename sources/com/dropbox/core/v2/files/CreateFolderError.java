package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.WriteError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class CreateFolderError {

    /* renamed from: a  reason: collision with root package name */
    private Tag f15625a;

    /* renamed from: b  reason: collision with root package name */
    private WriteError f15626b;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15627a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15627a = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<CreateFolderError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15628b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public CreateFolderError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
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
                    q8.c.f("path", jsonParser);
                    CreateFolderError b10 = CreateFolderError.b(WriteError.b.f15720b.a(jsonParser));
                    if (!z10) {
                        q8.c.n(jsonParser);
                        q8.c.e(jsonParser);
                    }
                    return b10;
                }
                throw new JsonParseException(jsonParser, "Unknown tag: " + q10);
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(CreateFolderError createFolderError, JsonGenerator jsonGenerator) {
            if (a.f15627a[createFolderError.c().ordinal()] == 1) {
                jsonGenerator.C0();
                r("path", jsonGenerator);
                jsonGenerator.t("path");
                WriteError.b.f15720b.k(createFolderError.f15626b, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            throw new IllegalArgumentException("Unrecognized tag: " + createFolderError.c());
        }
    }

    private CreateFolderError() {
    }

    public static CreateFolderError b(WriteError writeError) {
        if (writeError != null) {
            return new CreateFolderError().d(Tag.PATH, writeError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private CreateFolderError d(Tag tag, WriteError writeError) {
        CreateFolderError createFolderError = new CreateFolderError();
        createFolderError.f15625a = tag;
        createFolderError.f15626b = writeError;
        return createFolderError;
    }

    public Tag c() {
        return this.f15625a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateFolderError)) {
            return false;
        }
        CreateFolderError createFolderError = (CreateFolderError) obj;
        Tag tag = this.f15625a;
        if (tag != createFolderError.f15625a || a.f15627a[tag.ordinal()] != 1) {
            return false;
        }
        WriteError writeError = this.f15626b;
        WriteError writeError2 = createFolderError.f15626b;
        if (writeError == writeError2 || writeError.equals(writeError2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15625a, this.f15626b});
    }

    public String toString() {
        return b.f15628b.j(this, false);
    }
}
