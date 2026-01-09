package com.dropbox.core.v2.auth;

import com.dropbox.core.v2.auth.InvalidAccountTypeError;
import com.dropbox.core.v2.auth.PaperAccessError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public final class AccessError {

    /* renamed from: d  reason: collision with root package name */
    public static final AccessError f15558d = new AccessError().f(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15559a;

    /* renamed from: b  reason: collision with root package name */
    private InvalidAccountTypeError f15560b;

    /* renamed from: c  reason: collision with root package name */
    private PaperAccessError f15561c;

    /* loaded from: classes2.dex */
    public enum Tag {
        INVALID_ACCOUNT_TYPE,
        PAPER_ACCESS_DENIED,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15562a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15562a = iArr;
            try {
                iArr[Tag.INVALID_ACCOUNT_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15562a[Tag.PAPER_ACCESS_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15562a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<AccessError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15563b = new b();

        @Override // q8.c
        /* renamed from: s */
        public AccessError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            AccessError accessError;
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
                if ("invalid_account_type".equals(q10)) {
                    c.f("invalid_account_type", jsonParser);
                    accessError = AccessError.c(InvalidAccountTypeError.b.f15576b.a(jsonParser));
                } else if ("paper_access_denied".equals(q10)) {
                    c.f("paper_access_denied", jsonParser);
                    accessError = AccessError.d(PaperAccessError.b.f15578b.a(jsonParser));
                } else {
                    accessError = AccessError.f15558d;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return accessError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(AccessError accessError, JsonGenerator jsonGenerator) {
            int i10 = a.f15562a[accessError.e().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                }
                jsonGenerator.C0();
                r("paper_access_denied", jsonGenerator);
                jsonGenerator.t("paper_access_denied");
                PaperAccessError.b.f15578b.k(accessError.f15561c, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            jsonGenerator.C0();
            r("invalid_account_type", jsonGenerator);
            jsonGenerator.t("invalid_account_type");
            InvalidAccountTypeError.b.f15576b.k(accessError.f15560b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private AccessError() {
    }

    public static AccessError c(InvalidAccountTypeError invalidAccountTypeError) {
        if (invalidAccountTypeError != null) {
            return new AccessError().g(Tag.INVALID_ACCOUNT_TYPE, invalidAccountTypeError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static AccessError d(PaperAccessError paperAccessError) {
        if (paperAccessError != null) {
            return new AccessError().h(Tag.PAPER_ACCESS_DENIED, paperAccessError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private AccessError f(Tag tag) {
        AccessError accessError = new AccessError();
        accessError.f15559a = tag;
        return accessError;
    }

    private AccessError g(Tag tag, InvalidAccountTypeError invalidAccountTypeError) {
        AccessError accessError = new AccessError();
        accessError.f15559a = tag;
        accessError.f15560b = invalidAccountTypeError;
        return accessError;
    }

    private AccessError h(Tag tag, PaperAccessError paperAccessError) {
        AccessError accessError = new AccessError();
        accessError.f15559a = tag;
        accessError.f15561c = paperAccessError;
        return accessError;
    }

    public Tag e() {
        return this.f15559a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessError)) {
            return false;
        }
        AccessError accessError = (AccessError) obj;
        Tag tag = this.f15559a;
        if (tag != accessError.f15559a) {
            return false;
        }
        int i10 = a.f15562a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return true;
                }
                return false;
            }
            PaperAccessError paperAccessError = this.f15561c;
            PaperAccessError paperAccessError2 = accessError.f15561c;
            if (paperAccessError == paperAccessError2 || paperAccessError.equals(paperAccessError2)) {
                return true;
            }
            return false;
        }
        InvalidAccountTypeError invalidAccountTypeError = this.f15560b;
        InvalidAccountTypeError invalidAccountTypeError2 = accessError.f15560b;
        if (invalidAccountTypeError == invalidAccountTypeError2 || invalidAccountTypeError.equals(invalidAccountTypeError2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15559a, this.f15560b, this.f15561c});
    }

    public String toString() {
        return b.f15563b.j(this, false);
    }
}
