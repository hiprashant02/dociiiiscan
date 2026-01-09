package com.dropbox.core.v2.auth;

import com.dropbox.core.v2.auth.a;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public final class AuthError {

    /* renamed from: c  reason: collision with root package name */
    public static final AuthError f15564c = new AuthError().d(Tag.INVALID_ACCESS_TOKEN);

    /* renamed from: d  reason: collision with root package name */
    public static final AuthError f15565d = new AuthError().d(Tag.INVALID_SELECT_USER);

    /* renamed from: e  reason: collision with root package name */
    public static final AuthError f15566e = new AuthError().d(Tag.INVALID_SELECT_ADMIN);

    /* renamed from: f  reason: collision with root package name */
    public static final AuthError f15567f = new AuthError().d(Tag.USER_SUSPENDED);

    /* renamed from: g  reason: collision with root package name */
    public static final AuthError f15568g = new AuthError().d(Tag.EXPIRED_ACCESS_TOKEN);

    /* renamed from: h  reason: collision with root package name */
    public static final AuthError f15569h = new AuthError().d(Tag.ROUTE_ACCESS_DENIED);

    /* renamed from: i  reason: collision with root package name */
    public static final AuthError f15570i = new AuthError().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15571a;

    /* renamed from: b  reason: collision with root package name */
    private com.dropbox.core.v2.auth.a f15572b;

    /* loaded from: classes2.dex */
    public enum Tag {
        INVALID_ACCESS_TOKEN,
        INVALID_SELECT_USER,
        INVALID_SELECT_ADMIN,
        USER_SUSPENDED,
        EXPIRED_ACCESS_TOKEN,
        MISSING_SCOPE,
        ROUTE_ACCESS_DENIED,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15573a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15573a = iArr;
            try {
                iArr[Tag.INVALID_ACCESS_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15573a[Tag.INVALID_SELECT_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15573a[Tag.INVALID_SELECT_ADMIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15573a[Tag.USER_SUSPENDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15573a[Tag.EXPIRED_ACCESS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15573a[Tag.MISSING_SCOPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15573a[Tag.ROUTE_ACCESS_DENIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15573a[Tag.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<AuthError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15574b = new b();

        @Override // q8.c
        /* renamed from: s */
        public AuthError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            AuthError authError;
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
                if ("invalid_access_token".equals(q10)) {
                    authError = AuthError.f15564c;
                } else if ("invalid_select_user".equals(q10)) {
                    authError = AuthError.f15565d;
                } else if ("invalid_select_admin".equals(q10)) {
                    authError = AuthError.f15566e;
                } else if ("user_suspended".equals(q10)) {
                    authError = AuthError.f15567f;
                } else if ("expired_access_token".equals(q10)) {
                    authError = AuthError.f15568g;
                } else if ("missing_scope".equals(q10)) {
                    authError = AuthError.b(a.C0307a.f15580b.s(jsonParser, true));
                } else if ("route_access_denied".equals(q10)) {
                    authError = AuthError.f15569h;
                } else {
                    authError = AuthError.f15570i;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return authError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(AuthError authError, JsonGenerator jsonGenerator) {
            switch (a.f15573a[authError.c().ordinal()]) {
                case 1:
                    jsonGenerator.G0("invalid_access_token");
                    return;
                case 2:
                    jsonGenerator.G0("invalid_select_user");
                    return;
                case 3:
                    jsonGenerator.G0("invalid_select_admin");
                    return;
                case 4:
                    jsonGenerator.G0("user_suspended");
                    return;
                case 5:
                    jsonGenerator.G0("expired_access_token");
                    return;
                case 6:
                    jsonGenerator.C0();
                    r("missing_scope", jsonGenerator);
                    a.C0307a.f15580b.t(authError.f15572b, jsonGenerator, true);
                    jsonGenerator.s();
                    return;
                case 7:
                    jsonGenerator.G0("route_access_denied");
                    return;
                default:
                    jsonGenerator.G0("other");
                    return;
            }
        }
    }

    private AuthError() {
    }

    public static AuthError b(com.dropbox.core.v2.auth.a aVar) {
        if (aVar != null) {
            return new AuthError().e(Tag.MISSING_SCOPE, aVar);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private AuthError d(Tag tag) {
        AuthError authError = new AuthError();
        authError.f15571a = tag;
        return authError;
    }

    private AuthError e(Tag tag, com.dropbox.core.v2.auth.a aVar) {
        AuthError authError = new AuthError();
        authError.f15571a = tag;
        authError.f15572b = aVar;
        return authError;
    }

    public Tag c() {
        return this.f15571a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof AuthError)) {
            return false;
        }
        AuthError authError = (AuthError) obj;
        Tag tag = this.f15571a;
        if (tag == authError.f15571a) {
            switch (a.f15573a[tag.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    return true;
                case 6:
                    com.dropbox.core.v2.auth.a aVar = this.f15572b;
                    com.dropbox.core.v2.auth.a aVar2 = authError.f15572b;
                    if (aVar == aVar2 || aVar.equals(aVar2)) {
                        return true;
                    }
                    return false;
                case 7:
                case 8:
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15571a, this.f15572b});
    }

    public String toString() {
        return b.f15574b.j(this, false);
    }
}
