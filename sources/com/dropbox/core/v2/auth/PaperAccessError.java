package com.dropbox.core.v2.auth;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum PaperAccessError {
    PAPER_DISABLED,
    NOT_PAPER_USER,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15577a;

        static {
            int[] iArr = new int[PaperAccessError.values().length];
            f15577a = iArr;
            try {
                iArr[PaperAccessError.PAPER_DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15577a[PaperAccessError.NOT_PAPER_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<PaperAccessError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15578b = new b();

        @Override // q8.c
        /* renamed from: s */
        public PaperAccessError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            PaperAccessError paperAccessError;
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
                if ("paper_disabled".equals(q10)) {
                    paperAccessError = PaperAccessError.PAPER_DISABLED;
                } else if ("not_paper_user".equals(q10)) {
                    paperAccessError = PaperAccessError.NOT_PAPER_USER;
                } else {
                    paperAccessError = PaperAccessError.OTHER;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return paperAccessError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(PaperAccessError paperAccessError, JsonGenerator jsonGenerator) {
            int i10 = a.f15577a[paperAccessError.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("not_paper_user");
                    return;
                }
            }
            jsonGenerator.G0("paper_disabled");
        }
    }
}
