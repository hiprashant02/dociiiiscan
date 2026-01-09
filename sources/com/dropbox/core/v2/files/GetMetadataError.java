package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.LookupError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class GetMetadataError {

    /* renamed from: a  reason: collision with root package name */
    private Tag f15646a;

    /* renamed from: b  reason: collision with root package name */
    private LookupError f15647b;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15648a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15648a = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<GetMetadataError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15649b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public GetMetadataError a(JsonParser jsonParser) {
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
                    GetMetadataError d10 = GetMetadataError.d(LookupError.b.f15675b.a(jsonParser));
                    if (!z10) {
                        q8.c.n(jsonParser);
                        q8.c.e(jsonParser);
                    }
                    return d10;
                }
                throw new JsonParseException(jsonParser, "Unknown tag: " + q10);
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(GetMetadataError getMetadataError, JsonGenerator jsonGenerator) {
            if (a.f15648a[getMetadataError.e().ordinal()] == 1) {
                jsonGenerator.C0();
                r("path", jsonGenerator);
                jsonGenerator.t("path");
                LookupError.b.f15675b.k(getMetadataError.f15647b, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            throw new IllegalArgumentException("Unrecognized tag: " + getMetadataError.e());
        }
    }

    private GetMetadataError() {
    }

    public static GetMetadataError d(LookupError lookupError) {
        if (lookupError != null) {
            return new GetMetadataError().f(Tag.PATH, lookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private GetMetadataError f(Tag tag, LookupError lookupError) {
        GetMetadataError getMetadataError = new GetMetadataError();
        getMetadataError.f15646a = tag;
        getMetadataError.f15647b = lookupError;
        return getMetadataError;
    }

    public LookupError b() {
        if (this.f15646a == Tag.PATH) {
            return this.f15647b;
        }
        throw new IllegalStateException("Invalid tag: required Tag.PATH, but was Tag." + this.f15646a.name());
    }

    public boolean c() {
        if (this.f15646a == Tag.PATH) {
            return true;
        }
        return false;
    }

    public Tag e() {
        return this.f15646a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof GetMetadataError)) {
            return false;
        }
        GetMetadataError getMetadataError = (GetMetadataError) obj;
        Tag tag = this.f15646a;
        if (tag != getMetadataError.f15646a || a.f15648a[tag.ordinal()] != 1) {
            return false;
        }
        LookupError lookupError = this.f15647b;
        LookupError lookupError2 = getMetadataError.f15647b;
        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15646a, this.f15647b});
    }

    public String toString() {
        return b.f15649b.j(this, false);
    }
}
