package com.dropbox.core.v2.userscommon;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum AccountType {
    BASIC,
    PRO,
    BUSINESS;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15869a;

        static {
            int[] iArr = new int[AccountType.values().length];
            f15869a = iArr;
            try {
                iArr[AccountType.BASIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15869a[AccountType.PRO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15869a[AccountType.BUSINESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<AccountType> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15870b = new b();

        @Override // q8.c
        /* renamed from: s */
        public AccountType a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            AccountType accountType;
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
                if ("basic".equals(q10)) {
                    accountType = AccountType.BASIC;
                } else if ("pro".equals(q10)) {
                    accountType = AccountType.PRO;
                } else if ("business".equals(q10)) {
                    accountType = AccountType.BUSINESS;
                } else {
                    throw new JsonParseException(jsonParser, "Unknown tag: " + q10);
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return accountType;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(AccountType accountType, JsonGenerator jsonGenerator) {
            int i10 = a.f15869a[accountType.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        jsonGenerator.G0("business");
                        return;
                    }
                    throw new IllegalArgumentException("Unrecognized tag: " + accountType);
                }
                jsonGenerator.G0("pro");
                return;
            }
            jsonGenerator.G0("basic");
        }
    }
}
