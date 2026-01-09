package com.dropbox.core.v2.auth;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.ironsource.cc;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum InvalidAccountTypeError {
    ENDPOINT,
    FEATURE,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15575a;

        static {
            int[] iArr = new int[InvalidAccountTypeError.values().length];
            f15575a = iArr;
            try {
                iArr[InvalidAccountTypeError.ENDPOINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15575a[InvalidAccountTypeError.FEATURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<InvalidAccountTypeError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15576b = new b();

        @Override // q8.c
        /* renamed from: s */
        public InvalidAccountTypeError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            InvalidAccountTypeError invalidAccountTypeError;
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
                if (cc.f23845r.equals(q10)) {
                    invalidAccountTypeError = InvalidAccountTypeError.ENDPOINT;
                } else if ("feature".equals(q10)) {
                    invalidAccountTypeError = InvalidAccountTypeError.FEATURE;
                } else {
                    invalidAccountTypeError = InvalidAccountTypeError.OTHER;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return invalidAccountTypeError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(InvalidAccountTypeError invalidAccountTypeError, JsonGenerator jsonGenerator) {
            int i10 = a.f15575a[invalidAccountTypeError.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("feature");
                    return;
                }
            }
            jsonGenerator.G0(cc.f23845r);
        }
    }
}
