package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxFolder;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
/* loaded from: classes2.dex */
public enum WriteConflictError {
    FILE,
    FOLDER,
    FILE_ANCESTOR,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15708a;

        static {
            int[] iArr = new int[WriteConflictError.values().length];
            f15708a = iArr;
            try {
                iArr[WriteConflictError.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15708a[WriteConflictError.FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15708a[WriteConflictError.FILE_ANCESTOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class b extends q8.f<WriteConflictError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15709b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public WriteConflictError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            WriteConflictError writeConflictError;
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
                if ("file".equals(q10)) {
                    writeConflictError = WriteConflictError.FILE;
                } else if (BoxFolder.TYPE.equals(q10)) {
                    writeConflictError = WriteConflictError.FOLDER;
                } else if ("file_ancestor".equals(q10)) {
                    writeConflictError = WriteConflictError.FILE_ANCESTOR;
                } else {
                    writeConflictError = WriteConflictError.OTHER;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return writeConflictError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(WriteConflictError writeConflictError, JsonGenerator jsonGenerator) {
            int i10 = a.f15708a[writeConflictError.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        jsonGenerator.G0("other");
                        return;
                    } else {
                        jsonGenerator.G0("file_ancestor");
                        return;
                    }
                }
                jsonGenerator.G0(BoxFolder.TYPE);
                return;
            }
            jsonGenerator.G0("file");
        }
    }
}
